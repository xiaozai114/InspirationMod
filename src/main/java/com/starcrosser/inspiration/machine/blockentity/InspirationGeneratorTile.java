package com.starcrosser.inspiration.machine.blockentity;

import com.hrznstudio.titanium.annotation.Save;
import com.hrznstudio.titanium.block.BasicTileBlock;
import com.hrznstudio.titanium.component.inventory.SidedInventoryComponent;
import com.hrznstudio.titanium.component.progress.ProgressBarComponent;
import com.starcrosser.inspiration.item.ModItems;
import com.starcrosser.inspiration.machine.plugin.PluginEnergyStorage;
import com.starcrosser.inspiration.machine.spec.MachineSpec;
import net.minecraft.core.BlockPos;
import net.minecraft.world.item.DyeColor;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.block.entity.BlockEntityType;
import net.minecraft.world.level.block.state.BlockState;
import net.neoforged.api.distmarker.Dist;
import net.neoforged.api.distmarker.OnlyIn;

import javax.annotation.Nonnull;

/**
 * 灵感发生器：固定行为，没有配方类型。
 * <p>
 * 每 80 刻（4 秒）产出一批灵感碎片，每刻消耗「1 灵感充能 + 100 FE」乘以并行数。
 * 并行 = 1 + 红石线圈数量，线圈槽最多 15 个，因此并行上限 16。
 * 产物是挖灵感凝胶掉的那种碎片（{@link ModItems#INSPIRATION_SHARD}）。
 */
public class InspirationGeneratorTile extends InspiredMachineTile<InspirationGeneratorTile> {

    public static final int ENERGY_CAPACITY = 200_000;
    public static final int MAX_ENERGY_INPUT = 20_000;
    /** 单条产线的每刻消耗。 */
    public static final int ENERGY_PER_TICK = 100;
    public static final int CHARGE_PER_TICK = 1;
    public static final int DURATION = 80;
    /** 线圈槽上限，也是并行的加数上限。 */
    public static final int MAX_COILS = 15;

    @Save
    private SidedInventoryComponent<InspirationGeneratorTile> coilSlot;
    @Save
    private SidedInventoryComponent<InspirationGeneratorTile> outputSlot;
    @Save
    private ProgressBarComponent<InspirationGeneratorTile> progressBar;

    public InspirationGeneratorTile(MachineSpec spec, BasicTileBlock<InspirationGeneratorTile> block,
                                    BlockEntityType<?> type, BlockPos pos, BlockState state) {
        super(spec, block, type, pos, state);

        SidedInventoryComponent<InspirationGeneratorTile> coils =
                new SidedInventoryComponent<>("coils", 26, 22, 1, 0);
        coils.setRange(MAX_COILS, MAX_COILS);
        coils.setColor(DyeColor.RED);
        coils.setInputFilter((stack, index) -> stack.is(ModItems.REDSTONE_COIL.get()));
        coils.setFacingHandlerPos(8, 84);
        this.coilSlot = coils;
        addInventory(this.coilSlot);

        SidedInventoryComponent<InspirationGeneratorTile> output =
                new SidedInventoryComponent<>("output", 116, 39, 1, 1);
        output.setRange(1, 1);
        output.setColor(DyeColor.LIME);
        output.setFacingHandlerPos(26, 84);
        this.outputSlot = output;
        addInventory(this.outputSlot);

        ProgressBarComponent<InspirationGeneratorTile> bar =
                new ProgressBarComponent<>(78, 38, DURATION);
        bar.setBarDirection(ProgressBarComponent.BarDirection.ARROW_RIGHT);
        bar.setColor(spec.barColor());
        bar.setCanIncrease(this::canProcess);
        bar.setCanReset(tile -> tile.progressBar.getProgress() >= tile.progressBar.getMaxProgress());
        bar.setOnTickWork(this::consume);
        bar.setOnFinishWork(this::produce);
        this.progressBar = bar;
        addProgressBar(this.progressBar);
    }

    @Nonnull
    @Override
    protected PluginEnergyStorage<InspirationGeneratorTile> createEnergyStorage() {
        return new PluginEnergyStorage<>(ENERGY_CAPACITY, MAX_ENERGY_INPUT, 0, 8, 14);
    }

    @Override
    public int chargePerTick() {
        return CHARGE_PER_TICK;
    }

    @Override
    protected int baseEnergyCapacity() {
        return ENERGY_CAPACITY;
    }

    @Override
    protected int maxEnergyInput() {
        return MAX_ENERGY_INPUT;
    }

    @Nonnull
    @Override
    public InspirationGeneratorTile getSelf() {
        return this;
    }

    @Override
    public ProgressBarComponent<InspirationGeneratorTile> getProgressBar() {
        return progressBar;
    }

    /** 并行数：1 条底子 + 每个线圈 1 条。 */
    public int parallel() {
        return 1 + Math.min(MAX_COILS, coilSlot.getStackInSlot(0).getCount());
    }

    public int coilCount() {
        return coilSlot.getStackInSlot(0).getCount();
    }

    private boolean canProcess(InspirationGeneratorTile tile) {
        if (level == null || level.isClientSide) {
            return false;
        }
        int parallel = parallel();
        ItemStack current = outputSlot.getStackInSlot(0);
        int room = current.isEmpty() ? outputSlot.getSlotLimit(0)
                : current.is(ModItems.INSPIRATION_SHARD.get())
                ? outputSlot.getSlotLimit(0) - current.getCount() : 0;
        return room >= parallel
                && getEnergyStorage().getEnergyStored() >= (long) ENERGY_PER_TICK * parallel
                && getChargeAmount() >= (long) CHARGE_PER_TICK * parallel;
    }

    private void consume() {
        int parallel = parallel();
        int energyCost = effectiveEnergyPerTick(ENERGY_PER_TICK) * parallel;
        int chargeCost = effectiveChargePerTick() * parallel;
        getEnergyStorage().setEnergyStored(
                Math.max(0, getEnergyStorage().getEnergyStored() - energyCost));
        consumeCharge(chargeCost);
        setChanged();
    }

    private void produce() {
        int parallel = parallel();
        outputSlot.insertItem(0, new ItemStack(ModItems.INSPIRATION_SHARD.get(), parallel), false);
        markForUpdate();
    }

    @OnlyIn(Dist.CLIENT)
    @Override
    public void initClient() {
        super.initClient();
        addFacingLabels(coilSlot, outputSlot);
    }
}
