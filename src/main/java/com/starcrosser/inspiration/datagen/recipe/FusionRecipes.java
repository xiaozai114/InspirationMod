package com.starcrosser.inspiration.datagen.recipe;

import com.starcrosser.inspiration.material.ModMaterials;
import com.starcrosser.inspiration.Inspiration;
import com.starcrosser.inspiration.item.ModItems;
import com.starcrosser.inspiration.machine.recipe.FusionRecipe;
import net.minecraft.data.recipes.RecipeOutput;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.crafting.Ingredient;

/**
 * 物质融合机的专属配方。
 * <p>
 * 材料种类为 3 的配方只有**强能**机型（三个输入槽）做得了，老机型凑不齐；
 * 每种材料还能单独声明消耗数量（见 {@link FusionRecipe}）。
 */
public final class FusionRecipes {

    private FusionRecipes() {
    }

    public static void build(RecipeOutput recipeOutput) {
        recipeOutput.accept(ResourceLocation.fromNamespaceAndPath(Inspiration.MODID, "fusion/planetary_alloy_billet"),
                new FusionRecipe(Ingredient.of(ModItems.FIRE_BATHED_MIND_LATTICE.get()), 1,
                        Ingredient.of(ModMaterials.SPECTRUM_ALLOY.item().get()), 1,
                        new ItemStack(ModItems.PLANETARY_ALLOY_BILLET.get()), 48_000, 4_000,
                        Ingredient.of(Items.IRON_BLOCK), 9, Ingredient.of(Items.OBSIDIAN), 16), null);

        recipeOutput.accept(ResourceLocation.fromNamespaceAndPath(Inspiration.MODID, "fusion/cold_steel"),
                new FusionRecipe(Ingredient.of(Items.PACKED_ICE), Ingredient.of(Items.IRON_INGOT),
                        new ItemStack(ModMaterials.COLD_STEEL.item().get()), 200, 40), null);
        recipeOutput.accept(ResourceLocation.fromNamespaceAndPath(Inspiration.MODID, "fusion/blue_steel"),
                new FusionRecipe(Ingredient.of(ModMaterials.COLD_STEEL.item().get()), Ingredient.of(Items.BLUE_ICE),
                        new ItemStack(ModMaterials.BLUE_STEEL.item().get()), 400, 80), null);

        // 绿宝石 + 铁锭 -> 翡翠钢锭
        recipeOutput.accept(
                ResourceLocation.fromNamespaceAndPath(Inspiration.MODID, "jade_steel_ingot_from_fusion"),
                new FusionRecipe(Ingredient.of(Items.EMERALD), Ingredient.of(Items.IRON_INGOT),
                        new ItemStack(ModMaterials.JADE_STEEL.item().get(), 2), 200, 40),
                null);

        // 玄武岩 + 远古残骸 -> 玄武岩合金
        recipeOutput.accept(
                ResourceLocation.fromNamespaceAndPath(Inspiration.MODID, "basalt_alloy_from_fusion"),
                new FusionRecipe(Ingredient.of(Items.BASALT), Ingredient.of(Items.ANCIENT_DEBRIS),
                        new ItemStack(ModMaterials.BASALT_ALLOY.item().get(), 2), 400, 120),
                null);

        // 铜锭 + 镍锭 -> 2 白铜锭
        recipeOutput.accept(
                ResourceLocation.fromNamespaceAndPath(Inspiration.MODID, "cupronickel_from_fusion"),
                new FusionRecipe(Ingredient.of(Items.COPPER_INGOT),
                        Ingredient.of(ModMaterials.NICKEL.item().get()),
                        new ItemStack(ModMaterials.CUPRONICKEL.item().get(), 2), 400, 120),
                null);

        // 思维晶体 + 紫水晶 + 下界石英 -> 思维矩阵锭（三材料配方，只有强能机型能做）
        recipeOutput.accept(
                ResourceLocation.fromNamespaceAndPath(Inspiration.MODID, "mind_matrix_ingot_from_fusion"),
                new FusionRecipe(Ingredient.of(ModItems.MIND_CRYSTAL.get()),
                        Ingredient.of(Items.AMETHYST_SHARD),
                        new ItemStack(ModMaterials.MIND_MATRIX.item().get()),
                        600, 300,
                        Ingredient.of(Items.QUARTZ)),
                null);

        // 4 黑曜石 + 末影珍珠 + 4 紫珀块 -> 末地合金
        // 三种材料各自声明消耗数量（4/1/4），同样只有三槽的强能机型能凑齐
        recipeOutput.accept(
                ResourceLocation.fromNamespaceAndPath(Inspiration.MODID, "end_alloy_from_fusion"),
                new FusionRecipe(Ingredient.of(Items.OBSIDIAN), 4,
                        Ingredient.of(Items.ENDER_PEARL), 1,
                        Ingredient.of(Items.PURPUR_BLOCK), 4,
                        new ItemStack(ModMaterials.END_ALLOY.item().get()),
                        800, 600),
                null);

        // 镍 + 钍 + 虚空露珠 + 思维矩阵 -> 光谱合金（四材料，只有四槽的高能物质融合器能做）
        recipeOutput.accept(
                ResourceLocation.fromNamespaceAndPath(Inspiration.MODID, "spectrum_alloy_from_fusion"),
                new FusionRecipe(Ingredient.of(ModMaterials.NICKEL.item().get()),
                        Ingredient.of(ModMaterials.THORIUM.item().get()),
                        Ingredient.of(ModItems.VOID_DEW.get()),
                        Ingredient.of(ModMaterials.MIND_MATRIX.item().get()),
                        new ItemStack(ModMaterials.SPECTRUM_ALLOY.item().get()),
                        1000, 800),
                null);

        // 回响碎片 + 强化深板岩 -> 幽匿合金 ×2
        // 强化深板岩只有地核钻探者能挖，所以这是中期之后才做得出来的材料
        recipeOutput.accept(
                ResourceLocation.fromNamespaceAndPath(Inspiration.MODID, "sculk_alloy_from_fusion"),
                new FusionRecipe(Ingredient.of(Items.ECHO_SHARD),
                        Ingredient.of(Items.REINFORCED_DEEPSLATE),
                        new ItemStack(ModMaterials.SCULK_ALLOY.item().get(), 2), 400, 200),
                null);

        // 焦煤 + 钙粉 -> 还原粉 ×3
        // 两槽机型就能做，不额外吃灵感
        recipeOutput.accept(
                ResourceLocation.fromNamespaceAndPath(Inspiration.MODID, "reduction_powder_from_fusion"),
                new FusionRecipe(Ingredient.of(ModItems.COKE.get()),
                        Ingredient.of(ModItems.CALCIUM_DUST.get()),
                        new ItemStack(ModItems.REDUCTION_POWDER.get(), 3), 200, 40),
                null);
    }
}
