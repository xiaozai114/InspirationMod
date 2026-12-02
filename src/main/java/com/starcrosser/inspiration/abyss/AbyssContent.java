package com.starcrosser.inspiration.abyss;

import com.starcrosser.inspiration.Inspiration;
import com.starcrosser.inspiration.abyss.flora.AbyssFlora;
import com.starcrosser.inspiration.abyss.ore.AbyssOres;
import com.starcrosser.inspiration.abyss.travel.AbyssTeleportStone;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.ResourceKey;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.tags.BlockTags;
import net.minecraft.tags.ItemTags;
import net.minecraft.tags.TagKey;
import net.minecraft.world.item.CreativeModeTab;
import net.minecraft.world.item.Item;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.registries.DeferredBlock;
import net.neoforged.neoforge.registries.DeferredItem;
import net.neoforged.neoforge.registries.DeferredRegister;

public final class AbyssContent {
    private static final DeferredRegister.Blocks BLOCKS = DeferredRegister.createBlocks(Inspiration.MODID);
    private static final DeferredRegister.Items ITEMS = DeferredRegister.createItems(Inspiration.MODID);
    public static final ResourceKey<Level> DIMENSION = ResourceKey.create(Registries.DIMENSION, id("abyss"));
    public static final TagKey<Block> STONE_TAG = BlockTags.create(id("abyssal_stone"));
    public static final TagKey<Block> COBBLE_TAG = BlockTags.create(id("abyssal_cobblestone"));
    public static final TagKey<Item> STONE_ITEM_TAG = ItemTags.create(id("abyssal_stone"));
    public static final TagKey<Item> COBBLE_ITEM_TAG = ItemTags.create(id("abyssal_cobblestone"));

    public static final DeferredBlock<Block> ABYSSAL_STONE = rock("abyssal_stone",
            BlockBehaviour.Properties.ofFullCopy(Blocks.STONE).strength(3.5F, 6F));
    public static final DeferredBlock<Block> ABYSSAL_COBBLESTONE = rock("abyssal_cobblestone",
            BlockBehaviour.Properties.ofFullCopy(Blocks.COBBLESTONE).strength(3.5F, 6F));
    public static final DeferredBlock<Block> HARDENED_BEDROCK = rock("hardened_bedrock",
            BlockBehaviour.Properties.ofFullCopy(Blocks.BEDROCK).strength(-1F, 3600000F).noLootTable());
    public static final DeferredItem<AbyssTeleportStone> TELEPORT_STONE =
            ITEMS.registerItem("abyss_teleport_stone", AbyssTeleportStone::new, new Item.Properties().stacksTo(1));

    private AbyssContent() {}

    public static ResourceLocation id(String path) {
        return ResourceLocation.fromNamespaceAndPath(Inspiration.MODID, path);
    }

    private static DeferredBlock<Block> rock(String name, BlockBehaviour.Properties properties) {
        var block = BLOCKS.registerSimpleBlock(name, properties.requiresCorrectToolForDrops());
        ITEMS.registerSimpleBlockItem(block);
        return block;
    }

    public static void register(IEventBus bus) {
        BLOCKS.register(bus);
        ITEMS.register(bus);
        AbyssFlora.register(bus);
        AbyssOres.register(bus);
    }

    public static void addCreativeItems(CreativeModeTab.Output output) {
        output.accept(TELEPORT_STONE.get());
        output.accept(ABYSSAL_STONE.get());
        output.accept(ABYSSAL_COBBLESTONE.get());
        output.accept(HARDENED_BEDROCK.get());
        AbyssFlora.addCreativeItems(output);
        AbyssOres.addCreativeItems(output);
    }
}
