package com.starcrosser.inspiration.abyss.flora;

import com.starcrosser.inspiration.Inspiration;
import java.util.Optional;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.ResourceKey;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.tags.BlockTags;
import net.minecraft.tags.TagKey;
import net.minecraft.world.item.CreativeModeTab;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.LeavesBlock;
import net.minecraft.world.level.block.RotatedPillarBlock;
import net.minecraft.world.level.block.grower.TreeGrower;
import net.minecraft.world.level.block.state.BlockBehaviour.Properties;
import net.minecraft.world.level.levelgen.feature.ConfiguredFeature;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.registries.DeferredBlock;
import net.neoforged.neoforge.registries.DeferredRegister;

public final class AbyssFlora {
    private static final DeferredRegister.Blocks BLOCKS = DeferredRegister.createBlocks(Inspiration.MODID);
    private static final DeferredRegister.Items ITEMS = DeferredRegister.createItems(Inspiration.MODID);

    static final TagKey<Block> STONE = BlockTags.create(ResourceLocation.fromNamespaceAndPath(Inspiration.MODID, "abyssal_stone"));
    private static final ResourceKey<ConfiguredFeature<?, ?>> TREE = ResourceKey.create(Registries.CONFIGURED_FEATURE,
            ResourceLocation.fromNamespaceAndPath(Inspiration.MODID, "abyss_tree"));
    static final TreeGrower GROWER = new TreeGrower("inspiration:abyss_tree", Optional.empty(), Optional.of(TREE), Optional.empty());

    public static final DeferredBlock<RotatedPillarBlock> ABYSS_LOG = BLOCKS.register("abyss_log",
            () -> new RotatedPillarBlock(Properties.ofFullCopy(Blocks.OAK_LOG)));
    public static final DeferredBlock<Block> ABYSS_PLANKS = BLOCKS.register("abyss_planks",
            () -> new Block(Properties.ofFullCopy(Blocks.OAK_PLANKS)));
    public static final DeferredBlock<LeavesBlock> ABYSS_LEAVES = BLOCKS.register("abyss_leaves",
            () -> new LeavesBlock(Properties.ofFullCopy(Blocks.OAK_LEAVES)));
    public static final DeferredBlock<AbyssSaplingBlock> ABYSS_SAPLING = BLOCKS.register("abyss_sapling",
            () -> new AbyssSaplingBlock(Properties.ofFullCopy(Blocks.OAK_SAPLING)));
    public static final DeferredBlock<HangingLightVinesBlock> HANGING_LIGHT_VINES = BLOCKS.register("hanging_light_vines",
            () -> new HangingLightVinesBlock(Properties.ofFullCopy(Blocks.WEEPING_VINES).lightLevel(state -> 9)));
    public static final DeferredBlock<HangingLightVinesPlantBlock> HANGING_LIGHT_VINES_PLANT = BLOCKS.register("hanging_light_vines_plant",
            () -> new HangingLightVinesPlantBlock(Properties.ofFullCopy(Blocks.WEEPING_VINES_PLANT)));

    private AbyssFlora() {}

    public static void register(IEventBus bus) {
        ITEMS.registerSimpleBlockItem(ABYSS_LOG);
        ITEMS.registerSimpleBlockItem(ABYSS_PLANKS);
        ITEMS.registerSimpleBlockItem(ABYSS_LEAVES);
        ITEMS.registerSimpleBlockItem(ABYSS_SAPLING);
        ITEMS.registerSimpleBlockItem(HANGING_LIGHT_VINES);
        BLOCKS.register(bus);
        ITEMS.register(bus);
    }

    public static void addCreativeItems(CreativeModeTab.Output output) {
        output.accept(ABYSS_LOG.get());
        output.accept(ABYSS_PLANKS.get());
        output.accept(ABYSS_LEAVES.get());
        output.accept(ABYSS_SAPLING.get());
        output.accept(HANGING_LIGHT_VINES.get());
    }
}
