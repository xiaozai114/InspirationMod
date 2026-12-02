package com.starcrosser.inspiration.abyss.ore;

import com.starcrosser.inspiration.Inspiration;
import net.minecraft.util.valueproviders.UniformInt;
import net.minecraft.world.item.CreativeModeTab;
import net.minecraft.world.item.Item;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.DropExperienceBlock;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.common.data.LanguageProvider;
import net.neoforged.neoforge.registries.DeferredBlock;
import net.neoforged.neoforge.registries.DeferredItem;
import net.neoforged.neoforge.registries.DeferredRegister;

public final class AbyssOres {
    private static final DeferredRegister.Blocks BLOCKS = DeferredRegister.createBlocks(Inspiration.MODID);
    private static final DeferredRegister.Items ITEMS = DeferredRegister.createItems(Inspiration.MODID);

    public static final DeferredBlock<Block> COPPER = ore("abyss_copper_ore", 0, 0);
    public static final DeferredBlock<Block> NICKEL = ore("abyss_nickel_ore", 0, 0);
    public static final DeferredBlock<Block> DIAMOND = ore("abyss_diamond_ore", 3, 7);
    public static final DeferredBlock<Block> MITHRIL = ore("abyss_mithril_ore", 0, 0);
    public static final DeferredBlock<Block> MEMORY_CRYSTAL = ore("abyss_memory_crystal_ore", 2, 5);

    public static final DeferredItem<Item> RAW_NICKEL = ITEMS.registerSimpleItem("raw_nickel");
    public static final DeferredItem<Item> RAW_MITHRIL = ITEMS.registerSimpleItem("raw_mithril");
    public static final DeferredItem<Item> MITHRIL_INGOT = ITEMS.registerSimpleItem("mithril_ingot");
    public static final DeferredItem<Item> CRYSTAL = ITEMS.registerSimpleItem("memory_crystal");

    private AbyssOres() {}

    private static DeferredBlock<Block> ore(String name, int minExperience, int maxExperience) {
        DeferredBlock<Block> block = BLOCKS.register(name, () -> new DropExperienceBlock(UniformInt.of(minExperience, maxExperience),
                BlockBehaviour.Properties.ofFullCopy(Blocks.DEEPSLATE_IRON_ORE).requiresCorrectToolForDrops()));
        ITEMS.registerSimpleBlockItem(block);
        return block;
    }

    public static void register(IEventBus bus) {
        BLOCKS.register(bus);
        ITEMS.register(bus);
    }

    public static Block[] oreBlocks() {
        return new Block[]{COPPER.get(), NICKEL.get(), DIAMOND.get(), MITHRIL.get(), MEMORY_CRYSTAL.get()};
    }

    public static void addCreativeItems(CreativeModeTab.Output output) {
        for (Block block : oreBlocks()) {
            output.accept(block);
        }
        output.accept(RAW_NICKEL.get());
        output.accept(RAW_MITHRIL.get());
        output.accept(MITHRIL_INGOT.get());
        output.accept(CRYSTAL.get());
    }

    public static void addTranslations(LanguageProvider provider, boolean chinese) {
        provider.add(COPPER.get(), chinese ? "深渊铜矿石" : "Abyssal Copper Ore");
        provider.add(NICKEL.get(), chinese ? "深渊镍矿石" : "Abyssal Nickel Ore");
        provider.add(DIAMOND.get(), chinese ? "深渊钻石矿石" : "Abyssal Diamond Ore");
        provider.add(MITHRIL.get(), chinese ? "深渊秘银矿石" : "Abyssal Mithril Ore");
        provider.add(MEMORY_CRYSTAL.get(), chinese ? "深渊回忆水晶矿石" : "Abyssal Memory Crystal Ore");
        provider.add(RAW_NICKEL.get(), chinese ? "粗镍" : "Raw Nickel");
        provider.add(RAW_MITHRIL.get(), chinese ? "粗秘银" : "Raw Mithril");
        provider.add(MITHRIL_INGOT.get(), chinese ? "秘银锭" : "Mithril Ingot");
        provider.add(CRYSTAL.get(), chinese ? "回忆水晶" : "Memory Crystal");
    }
}
