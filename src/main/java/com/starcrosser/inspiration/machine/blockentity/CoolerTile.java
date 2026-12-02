package com.starcrosser.inspiration.machine.blockentity;

import com.hrznstudio.titanium.annotation.Save;
import com.hrznstudio.titanium.block.BasicTileBlock;
import com.hrznstudio.titanium.component.fluid.FluidTankComponent;
import com.hrznstudio.titanium.component.fluid.SidedFluidTankComponent;
import com.hrznstudio.titanium.component.inventory.SidedInventoryComponent;
import com.hrznstudio.titanium.component.progress.ProgressBarComponent;
import com.starcrosser.inspiration.machine.plugin.PluginEnergyStorage;
import com.starcrosser.inspiration.machine.recipe.CoolingInput;
import com.starcrosser.inspiration.machine.recipe.CoolingRecipe;
import com.starcrosser.inspiration.machine.spec.MachineSpec;
import com.starcrosser.inspiration.recipe.ModRecipes;
import net.minecraft.core.BlockPos;
import net.minecraft.world.item.DyeColor;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.crafting.RecipeHolder;
import net.minecraft.world.item.crafting.RecipeManager;
import net.minecraft.world.level.block.entity.BlockEntityType;
import net.minecraft.world.level.block.state.BlockState;
import net.neoforged.api.distmarker.Dist;
import net.neoforged.api.distmarker.OnlyIn;
import net.neoforged.neoforge.fluids.FluidStack;
import net.neoforged.neoforge.fluids.capability.IFluidHandler.FluidAction;

import java.util.Comparator;

public final class CoolerTile extends BatchProcessingTile<CoolerTile> {
    private static final int ENERGY_CAPACITY = 60_000;
    private static final int ENERGY_INPUT = 1_000;
    private static final int TANK_CAPACITY = 8_000;

    @Save private final SidedInventoryComponent<CoolerTile> itemInput;
    @Save private final SidedInventoryComponent<CoolerTile> itemOutput;
    @Save private final SidedFluidTankComponent<CoolerTile> fluidInput;
    @Save private final SidedFluidTankComponent<CoolerTile> fluidOutput;
    @Save private final ProgressBarComponent<CoolerTile> progress;
    private final RecipeManager.CachedCheck<CoolingInput, CoolingRecipe> recipes =
            RecipeManager.createCheck(ModRecipes.COOLING_TYPE.get());

    public CoolerTile(MachineSpec spec, BasicTileBlock<CoolerTile> block, BlockEntityType<?> type,
                      BlockPos pos, BlockState state) {
        super(spec, block, type, pos, state);
        itemInput = new SidedInventoryComponent<>("input", 53, 35, 1, 0);
        itemInput.setRange(1, 1);
        itemInput.setColor(DyeColor.LIGHT_BLUE);
        itemInput.setFacingHandlerPos(8, 84);
        addInventory(itemInput);
        itemOutput = new SidedInventoryComponent<>("output", 99, 35, 1, 1);
        itemOutput.setRange(1, 1);
        itemOutput.setColor(DyeColor.LIME);
        itemOutput.setInputFilter((stack, slot) -> false);
        itemOutput.setFacingHandlerPos(26, 84);
        addInventory(itemOutput);
        fluidInput = addProcessTank("fluid_input", 29, 4, 80, FluidTankComponent.Action.FILL, DyeColor.BLUE);
        // Keep fuel and unrelated pipe fluids out of the process tank; accept small partial fills.
        fluidInput.setValidator(stack -> level != null && level.getRecipeManager()
                .getAllRecipesFor(ModRecipes.COOLING_TYPE.get()).stream()
                .anyMatch(holder -> holder.value().fluidInput()
                        .map(input -> input.ingredient().test(stack)).orElse(false)));
        fluidOutput = addProcessTank("fluid_output", 123, 5, 98, FluidTankComponent.Action.DRAIN, DyeColor.CYAN);

        progress = new ProgressBarComponent<>(75, 37, 100);
        progress.setBarDirection(ProgressBarComponent.BarDirection.ARROW_RIGHT);
        progress.setColor(spec.barColor());
        progress.setCanIncrease(tile -> tile.canCool());
        progress.setCanReset(tile -> tile.progress.getProgress() >= tile.progress.getMaxProgress() || tile.findRecipe() == null);
        progress.setOnTickWork(this::consumeBatchEnergy);
        progress.setOnFinishWork(this::finishCooling);
        addProgressBar(progress);
    }

    private SidedFluidTankComponent<CoolerTile> addProcessTank(String name, int x, int index, int facingX,
                                                               FluidTankComponent.Action action, DyeColor color) {
        var tank = new SidedFluidTankComponent<CoolerTile>(name, spec().scale(TANK_CAPACITY), x, 16, index);
        tank.setTankType(FluidTankComponent.Type.NORMAL);
        tank.setTankAction(action);
        tank.setColor(color);
        tank.setFacingHandlerPos(facingX, 84);
        addTank(tank);
        return tank;
    }

    private CoolingRecipe findRecipe() {
        if (level == null || level.isClientSide) {
            return null;
        }
        var input = new CoolingInput(itemInput.getStackInSlot(0), fluidInput.getFluid());
        if (input.item().isEmpty() || input.fluid().isEmpty()) {
            return recipes.getRecipeFor(input, level).map(this::trackRecipe).orElse(null);
        }
        // With both ports occupied, prefer a runnable combined recipe, then item, then fluid.
        // A full output must not hide another recipe that can still use the available space.
        return level.getRecipeManager().getAllRecipesFor(ModRecipes.COOLING_TYPE.get()).stream()
                .filter(holder -> holder.value().matches(input, level))
                .max(Comparator.<RecipeHolder<CoolingRecipe>, Boolean>comparing(holder -> fits(holder.value(), 1))
                        .thenComparing(holder -> holder.value().itemInput().isPresent())
                        .thenComparing(holder -> holder.value().fluidInput().isPresent())
                        .thenComparing(RecipeHolder::id, Comparator.reverseOrder()))
                .map(this::trackRecipe).orElse(null);
    }

    private boolean canCool() {
        CoolingRecipe recipe = findRecipe();
        return recipe != null && prepareBatch(recipe.duration(), recipe.energyPerTick(), n -> fits(recipe, n));
    }

    private boolean fits(CoolingRecipe recipe, int count) {
        long items = (long) recipe.itemInput().map(input -> input.count()).orElse(0) * count;
        long fluid = (long) recipe.fluidInput().map(input -> input.amount()).orElse(0) * count;
        if (items > itemInput.getStackInSlot(0).getCount() || fluid > fluidInput.getFluidAmount()
                || !fitsOutput(itemOutput, 0, recipe.result(), count)) {
            return false;
        }
        FluidStack produced = recipe.fluidOutput();
        return produced.isEmpty() || ((fluidOutput.isEmpty()
                || FluidStack.isSameFluidSameComponents(fluidOutput.getFluid(), produced))
                && (long) produced.getAmount() * count <= fluidOutput.getCapacity() - fluidOutput.getFluidAmount());
    }

    private void finishCooling() {
        CoolingRecipe recipe = findRecipe();
        int count = batchSize();
        if (recipe == null || !fits(recipe, count)) {
            return;
        }
        recipe.itemInput().ifPresent(input -> itemInput.extractItem(0, input.count() * count, false));
        recipe.fluidInput().ifPresent(input -> fluidInput.drainForced(input.amount() * count, FluidAction.EXECUTE));
        if (!recipe.result().isEmpty()) {
            ItemStack existing = itemOutput.getStackInSlot(0);
            itemOutput.setStackInSlot(0, recipe.result().copyWithCount(existing.getCount() + recipe.result().getCount() * count));
        }
        FluidStack produced = recipe.fluidOutput();
        if (!produced.isEmpty()) {
            fluidOutput.fillForced(produced.copyWithAmount(produced.getAmount() * count), FluidAction.EXECUTE);
        }
        markForUpdate();
    }

    @Override
    protected PluginEnergyStorage<CoolerTile> createEnergyStorage() {
        return new PluginEnergyStorage<>(ENERGY_CAPACITY, ENERGY_INPUT, 0, 8, 14);
    }

    @Override
    protected int baseEnergyCapacity() {
        return ENERGY_CAPACITY;
    }

    @Override
    protected int maxEnergyInput() {
        return ENERGY_INPUT;
    }

    @Override
    public int chargePerTick() {
        return 1;
    }

    @Override
    public ProgressBarComponent<CoolerTile> getProgressBar() {
        return progress;
    }

    @Override
    public boolean isActive() {
        return progress != null && progress.getProgress() > 0;
    }

    @Override
    public CoolerTile getSelf() {
        return this;
    }

    @OnlyIn(Dist.CLIENT)
    @Override
    public void initClient() {
        super.initClient();
        addFacingLabels(itemInput, itemOutput, fluidInput, fluidOutput);
    }
}
