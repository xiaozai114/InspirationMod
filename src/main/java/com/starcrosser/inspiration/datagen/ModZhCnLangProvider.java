// 文件：ModZhCnLangProvider.java
package com.starcrosser.inspiration.datagen;

import com.starcrosser.inspiration.abyss.AbyssContent;
import com.starcrosser.inspiration.abyss.ore.AbyssOres;

import com.starcrosser.inspiration.Inspiration;
import com.starcrosser.inspiration.block.ModBlocks;
import com.starcrosser.inspiration.fluid.ModFluids;
import com.starcrosser.inspiration.injection.ModInjection;
import com.starcrosser.inspiration.item.ModItems;
import com.starcrosser.inspiration.multiblock.ModMultiblocks;
import com.starcrosser.inspiration.registry.MachineRegistry;
import com.starcrosser.inspiration.material.ModMaterials;
import com.starcrosser.inspiration.material.InspirationMaterial;
import net.minecraft.data.PackOutput;
import net.neoforged.neoforge.common.data.LanguageProvider;

public class ModZhCnLangProvider extends LanguageProvider {

    public ModZhCnLangProvider(PackOutput output) {
        super(output, Inspiration.MODID, "zh_cn");
    }

    @Override
    protected void addTranslations() {
        add("block.inspiration.abyss_log", "深渊原木");
        add("block.inspiration.abyss_planks", "深渊木板");
        add("block.inspiration.abyss_leaves", "深渊树叶");
        add("block.inspiration.abyss_sapling", "深渊树苗");
        add("block.inspiration.hanging_light_vines", "垂光藤");
        add("block.inspiration.hanging_light_vines_plant", "垂光藤茎");

        AbyssOres.addTranslations(this, true);
        add(AbyssContent.ABYSSAL_STONE.get(), "邃渊石");
        add(AbyssContent.ABYSSAL_COBBLESTONE.get(), "邃渊原石");
        add(AbyssContent.HARDENED_BEDROCK.get(), "硬化基岩");
        add(AbyssContent.TELEPORT_STONE.get(), "深渊传送石");
        add("biome.inspiration.abyss", "深渊");
        add("dimension.inspiration.abyss", "深渊");
        add("message.inspiration.abyss_no_landing", "目的地附近没有安全落脚点，传送失败。");
        add("tooltip.inspiration.abyss_teleport_stone", "在当前位置前往深渊。在深渊使用可返回主世界。");
        // 物品
        add(ModItems.INSPIRATION.get(), "灵感");
        add(ModItems.COOKED_INSPIRATION.get(), "烤灵感");
        add(ModItems.LIGNITE.get(), "褐煤");
        add(ModItems.INSPIREAD.get(), "灵感面包");
        add(ModItems.INSPIRRY.get(), "灵感浆果");
        add(ModItems.COKE.get(), "焦煤");
        add(ModItems.EXP_SWORD.get(), "灵感之剑");
        add(ModItems.EPHEMERAL_ALLOY_SWORD.get(), "无恒合金剑");
        add(ModItems.EPHEMERAL_ALLOY_PICKAXE.get(), "无恒合金镐");
        add(ModItems.EPHEMERAL_ALLOY_UPGRADE_TEMPLATE.get(), "无恒合金升级模板");
        add("upgrade.inspiration.ephemeral_alloy_upgrade", "无恒合金升级");
        add("item.inspiration.ephemeral_alloy_upgrade.applies_to", "灵感之剑或灵感之镐");
        add("item.inspiration.ephemeral_alloy_upgrade.ingredients", "无恒合金");
        add("item.inspiration.ephemeral_alloy_upgrade.base_slot_description", "在此放置灵感之剑或灵感之镐");
        add("item.inspiration.ephemeral_alloy_upgrade.additions_slot_description", "在此放置无恒合金");
        add("tooltip.inspiration.ephemeral_alloy_sword.magic", "直接命中时额外造成目标最大生命值 %s%% 的魔法伤害。");
        add("tooltip.inspiration.ephemeral_alloy_pickaxe.speed", "对钻石镐可采收的方块，基础挖掘速度提升至 %s 倍。");
        add(ModItems.STORM_SWORD.get(), "风暴军刀");
        add(ModItems.STICKY_AXE.get(), "灵感之斧");
        add(ModItems.HEAD_HUNTER_AXE.get(), "斩首者");
        add(ModItems.EXP_PICKAXE.get(), "灵感之镐");
        add(ModItems.UNSTABLE_CORE.get(), "§7不稳核心");
        add(ModItems.UNSTABLE_SMITHING_TEMPLATE.get(), "§7不稳锻造模板");
        add(ModItems.EPHEMERAL_MATERIAL.get(), "§5无恒物质");
        add(ModItems.SOD.get(), "草皮");
        add(ModItems.EXP_HOE.get(), "灵感之锄");
        add(ModItems.EXP_SHOVEL.get(), "灵感之铲");
        add(ModItems.SCYTHE_OF_DEATH.get(), "死神之镰");
        add(ModItems.EMPTY_BEACON.get(), "空信标");
        add(ModItems.CESIUM_SALT.get(), "铯盐");
        add(ModBlocks.CESIUM_SALT_ORE.get(), "铯盐矿");
        add(ModItems.RAW_CESIUM_SALT.get(), "粗铯盐");
        add(ModItems.EXPLODING_CANDY.get(),"跳跳糖");
        add(ModBlocks.MIND_FLUID_BLOCK.get(),"思维流体");
        add(ModItems.MIND_FLUID_BUCKET.get(),"思维流体桶");
        add(ModItems.MOLTEN_PLASMA_BUCKET.get(),"液态等离子桶");
        add(ModItems.NUTRIENT_FLUID_BUCKET.get(), "营养液桶");
        add(ModItems.VILLAGER_BRAIN.get(), "村民大脑");
        add(ModItems.ENDERMAN_BRAIN.get(), "末影人大脑");
        add(ModItems.INACTIVE_BRAIN.get(), "失活的大脑");
        add(ModItems.PARASITE.get(), "寄生虫");
        add(ModItems.MECHANICAL_PARASITE.get(), "机械寄生虫");
        add("fluid_type.inspiration.nutrient_fluid", "营养液");
        add("effect.inspiration.parasite", "寄生");
        add("effect.inspiration.mechanical_parasite", "机械寄生");
        add("block.inspiration.cracked_bedrock", "开裂的基岩");
        add("block.inspiration.void_energy_extractor", "虚空能量提取器");
        add("block.inspiration.void_energy_collector", "虚空能量汇流器");
        add("block.inspiration.void_injection_gun", "虚空注入枪");
        add("block.inspiration.void_energy_relay", "虚空能量中继器");
        add("item.inspiration.sculk_alloy_drill_bit", "幽匿合金钻头");
        add("item.inspiration.unstable_metal", "不稳金属");
        add("item.inspiration.weakened_core", "弱化核心");
        add("item.inspiration.void_plasma_ingot", "虚空等离子锭");
        add("item.inspiration.void_dew", "虚空露珠");
        add("item.inspiration.null_point_module", "零点模块");
        add("item.inspiration.zero_point_amplifier", "零点能量增幅器");
        add("item.inspiration.compressed_redstone_ingot", "压缩红石锭");
        add("item.inspiration.void_goggles", "虚空护目镜");
        add("item.inspiration.mineshaft_data", "废弃矿井数据");
        add("item.inspiration.monster_room_data", "地牢数据");
        add("item.inspiration.desert_pyramid_data", "沙漠神殿数据");
        add("item.inspiration.desert_well_data", "沙漠水井数据");
        add("item.inspiration.jungle_temple_data", "丛林神庙数据");
        add("item.inspiration.igloo_data", "雪屋数据");
        add("item.inspiration.ocean_ruin_data", "海底废墟数据");
        add("item.inspiration.trail_ruins_data", "古迹废墟数据");
        add("item.inspiration.buried_treasure_data", "埋藏的宝藏数据");
        add("item.inspiration.village_data", "村庄数据");
        add("item.inspiration.pillager_outpost_data", "掠夺者前哨站数据");
        add("item.inspiration.stronghold_data", "要塞数据");
        add("item.inspiration.woodland_mansion_data", "林地府邸数据");
        add("item.inspiration.ancient_city_data", "远古城市数据");
        add("item.inspiration.ruined_portal_data", "废弃传送门数据");
        add("item.inspiration.nether_fortress_data", "下界要塞数据");
        add("item.inspiration.bastion_remnant_data", "堡垒遗迹数据");
        add("item.inspiration.end_city_data", "末地城数据");
        add("item.inspiration.trial_chambers_data", "试炼密室数据");
        add("item.inspiration.trial_vault_data", "普通宝库数据");
        add("item.inspiration.ominous_vault_data", "不祥宝库数据");
        add("item.inspiration.nether_data", "下界数据");
        add("item.inspiration.end_data", "末地数据");
        add("block.inspiration.tungsten_ore", "钨矿石");
        add("fluid_type.inspiration.void_fluid", "虚空流体");
        add("block.inspiration.void_fluid", "虚空流体");
        add("item.inspiration.void_fluid_bucket", "虚空流体桶");
        add("jei.inspiration.loot.minecraft.chests.abandoned_mineshaft", "运输矿车箱");
        add("jei.inspiration.loot.minecraft.chests.simple_dungeon", "地牢宝箱");
        add("jei.inspiration.loot.minecraft.chests.desert_pyramid", "神殿宝箱");
        add("jei.inspiration.loot.minecraft.archaeology.desert_pyramid", "神殿可疑的沙子");
        add("jei.inspiration.loot.minecraft.archaeology.desert_well", "水井可疑的沙子");
        add("jei.inspiration.loot.minecraft.chests.jungle_temple", "神庙宝箱");
        add("jei.inspiration.loot.minecraft.chests.jungle_temple_dispenser", "机关发射器");
        add("jei.inspiration.loot.minecraft.chests.igloo_chest", "地下室宝箱");
        add("jei.inspiration.loot.minecraft.chests.underwater_ruin_big", "大型废墟宝箱");
        add("jei.inspiration.loot.minecraft.chests.underwater_ruin_small", "小型废墟宝箱");
        add("jei.inspiration.loot.minecraft.archaeology.ocean_ruin_warm", "暖水废墟可疑的沙子");
        add("jei.inspiration.loot.minecraft.archaeology.ocean_ruin_cold", "冷水废墟可疑的沙砾");
        add("jei.inspiration.loot.minecraft.archaeology.trail_ruins_common", "普通考古发现");
        add("jei.inspiration.loot.minecraft.archaeology.trail_ruins_rare", "稀有考古发现");
        add("jei.inspiration.loot.minecraft.chests.buried_treasure", "宝藏箱");
        add("jei.inspiration.loot.minecraft.chests.pillager_outpost", "哨站宝箱");
        add("jei.inspiration.loot.minecraft.chests.stronghold_corridor", "走廊宝箱");
        add("jei.inspiration.loot.minecraft.chests.stronghold_crossing", "十字路口宝箱");
        add("jei.inspiration.loot.minecraft.chests.stronghold_library", "图书馆宝箱");
        add("jei.inspiration.loot.minecraft.chests.woodland_mansion", "府邸宝箱");
        add("jei.inspiration.loot.minecraft.chests.ancient_city", "城市宝箱");
        add("jei.inspiration.loot.minecraft.chests.ancient_city_ice_box", "冰窖宝箱");
        add("jei.inspiration.loot.minecraft.chests.ruined_portal", "传送门宝箱");
        add("jei.inspiration.loot.minecraft.chests.nether_bridge", "下界要塞宝箱");
        add("jei.inspiration.loot.minecraft.chests.bastion_bridge", "桥梁宝箱");
        add("jei.inspiration.loot.minecraft.chests.bastion_hoglin_stable", "疣猪兽棚宝箱");
        add("jei.inspiration.loot.minecraft.chests.bastion_other", "普通堡垒宝箱");
        add("jei.inspiration.loot.minecraft.chests.bastion_treasure", "藏宝室宝箱");
        add("jei.inspiration.loot.minecraft.chests.end_city_treasure", "末地城宝箱");
        add("jei.inspiration.loot.minecraft.chests.trial_chambers.entrance", "入口宝箱");
        add("jei.inspiration.loot.minecraft.chests.trial_chambers.corridor", "走廊宝箱");
        add("jei.inspiration.loot.minecraft.chests.trial_chambers.intersection", "路口宝箱");
        add("jei.inspiration.loot.minecraft.chests.trial_chambers.intersection_barrel", "路口木桶");
        add("jei.inspiration.loot.minecraft.chests.trial_chambers.supply", "补给箱");
        add("jei.inspiration.loot.minecraft.pots.trial_chambers.corridor", "走廊饰纹陶罐");
        add("jei.inspiration.loot.minecraft.dispensers.trial_chambers.chamber", "试炼房间发射器");
        add("jei.inspiration.loot.minecraft.dispensers.trial_chambers.corridor", "走廊发射器");
        add("jei.inspiration.loot.minecraft.dispensers.trial_chambers.water", "水流发射器");
        add("jei.inspiration.loot.minecraft.chests.trial_chambers.reward", "宝库奖励");
        add("jei.inspiration.loot.minecraft.chests.trial_chambers.reward_ominous", "不祥宝库奖励");
        add("jei.inspiration.loot.minecraft.chests.village.village_armorer", "盔甲匠箱");
        add("jei.inspiration.loot.minecraft.chests.village.village_butcher", "屠夫箱");
        add("jei.inspiration.loot.minecraft.chests.village.village_cartographer", "制图师箱");
        add("jei.inspiration.loot.minecraft.chests.village.village_desert_house", "沙漠民居箱");
        add("jei.inspiration.loot.minecraft.chests.village.village_fisher", "渔夫箱");
        add("jei.inspiration.loot.minecraft.chests.village.village_fletcher", "制箭师箱");
        add("jei.inspiration.loot.minecraft.chests.village.village_mason", "石匠箱");
        add("jei.inspiration.loot.minecraft.chests.village.village_plains_house", "平原民居箱");
        add("jei.inspiration.loot.minecraft.chests.village.village_savanna_house", "热带草原民居箱");
        add("jei.inspiration.loot.minecraft.chests.village.village_shepherd", "牧羊人箱");
        add("jei.inspiration.loot.minecraft.chests.village.village_snowy_house", "雪原民居箱");
        add("jei.inspiration.loot.minecraft.chests.village.village_taiga_house", "针叶林民居箱");
        add("jei.inspiration.loot.minecraft.chests.village.village_tannery", "制革匠箱");
        add("jei.inspiration.loot.minecraft.chests.village.village_temple", "教堂箱");
        add("jei.inspiration.loot.minecraft.chests.village.village_toolsmith", "工具匠箱");
        add("jei.inspiration.loot.minecraft.chests.village.village_weaponsmith", "武器匠箱");
        add("item.inspiration.overworld_data", "主世界数据");
        add("item.inspiration.void_alloy", "虚空合金");
        add(ModItems.RESONANT_MIND_LATTICE.get(), "谐振思维晶格");
        add(ModItems.FIRE_BATHED_MIND_LATTICE.get(), "浴火思维晶格");
        add(ModItems.ICE_BATHED_MIND_LATTICE.get(), "浴冰思维晶格");
        add(ModItems.PLANETARY_ALLOY_BILLET.get(), "行星合金粗胚");
        add(ModBlocks.FRIGID_ICE.get(), "极寒冰");
        add("fluid_type.inspiration.supercooled_water", "超冷水");
        add(ModBlocks.SUPERCOOLED_WATER.get(), "超冷水");
        add(ModItems.SUPERCOOLED_WATER_BUCKET.get(), "超冷水桶");
        add("fluid_type.inspiration.molten_planetary_alloy", "液态行星合金");
        add(ModBlocks.MOLTEN_PLANETARY_ALLOY.get(), "液态行星合金");
        add(ModItems.MOLTEN_PLANETARY_ALLOY_BUCKET.get(), "液态行星合金桶");
        add(ModItems.RESONANT_INSPIRATION.get(), "谐振灵感");
        add(ModItems.RESONANT_END_ALLOY.get(), "谐振末地合金");
        add(ModItems.QUANTUM_INGOT.get(), "量子锭");
        add("tooltip.inspiration.sculk_drill_bit.cracks", "挖到底时会把那一格基岩裂成开裂的基岩。");
        add("void_energy.stage.weak", "虚弱");
        add("void_energy.stage.climbing", "攀升");
        add("void_energy.stage.plateau", "高原");
        add("void_energy.stage.peak", "山巅");
        add("void_energy.stage.dangerous", "危险");
        add("void_energy.stage.celestial", "天界");
        add("message.inspiration.void_cluster", "虚空能量：%s ve（%s）");
        add(ModItems.POWER_BEACON.get(),"动力信标");
        add(ModItems.CALCIUM_HYDROXIDE_DUST.get(),"氢氧化钙粉");
        add(ModItems.CALCIUM_DUST.get(),"钙粉");
        add(ModItems.CESIUM_DUST.get(),"铯粉");
        // 材料：锭 / 方块 / 粒 / 尘，遍历清单（语言文件按 key 排序输出，这里的顺序不影响生成结果）
        for (InspirationMaterial material : ModMaterials.ALL) {
            add(material.item().get(), material.zhItem());
            if (material.hasBlock()) {
                add(material.block().get(), material.zhBlock());
            }
            if (material.hasNugget()) {
                add(material.nugget().get(), material.zhNugget());
            }
            if (material.hasGrit()) {
                add(material.grit().get(), material.zhGrit());
            }
        }
        add(ModItems.REDUCTION_POWDER.get(),"还原粉");
        add(ModItems.REINFORCED_CORE.get(),"强化核心");
        add(ModItems.POWERFUL_CORE.get(),"强能核心");
        add(ModItems.HIGH_ENERGY_CORE.get(),"高能核心");
        add(ModItems.GENERATION_CORE.get(),"发电核心");
        add(ModItems.REACTION_CORE.get(),"反应核心");
        add(ModItems.NUCLEAR_WASTE.get(),"核废料");
        add(ModItems.JADE_STEEL_UPGRADE_TEMPLATE.get(),"翡翠钢升级模板");
        add(ModItems.BASALT_ALLOY_FIRESTRIKER.get(),"玄武岩合金打火石");
        add(ModItems.BASALT_ALLOY_DRILL_BIT.get(),"玄武岩合金钻头");
        add(ModItems.CAPACITOR_PLUGIN.get(),"电容插件");
        add(ModItems.HIGH_ENERGY_CAPACITOR_PLUGIN.get(), "高能电容插件");
        add(ModItems.INSPIRATION_PLUGIN.get(),"灵感插件");
        add(ModItems.HIGH_ENERGY_INSPIRATION_PLUGIN.get(), "高能灵感插件");
        add(ModItems.SPEED_PLUGIN.get(),"速度插件");
        add(ModItems.HIGH_ENERGY_SPEED_PLUGIN.get(), "高能速度插件");
        add(ModItems.CAPACITOR_DOWNGRADE_PLUGIN.get(),"电容降级插件");
        add(ModItems.RECYCLING_PLUGIN.get(),"回收升级");
        add(ModItems.INSPIRATION_SHARD.get(),"灵感碎片");
        add(ModItems.MIND_CRYSTAL.get(),"思维晶体");
        add(ModItems.JADE_STEEL_SWORD.get(),"翡翠钢剑");
        add(ModItems.JADE_STEEL_AXE.get(),"翡翠钢斧");
        add(ModItems.JADE_STEEL_PICKAXE.get(),"翡翠钢镐");
        add(ModItems.JADE_STEEL_HOE.get(),"翡翠钢锄");
        add(ModItems.JADE_STEEL_SHOVEL.get(),"翡翠钢铲");
        add(ModItems.ENERGIZED_JADE_STEEL_UPGRADE_TEMPLATE.get(),"注能翡翠钢升级模板");
        add(ModItems.ENERGIZED_JADE_STEEL_SWORD.get(),"注能翡翠钢剑");
        add(ModItems.ENERGIZED_JADE_STEEL_AXE.get(),"注能翡翠钢斧");
        add(ModItems.ENERGIZED_JADE_STEEL_PICKAXE.get(),"注能翡翠钢镐");
        add(ModItems.ENERGIZED_JADE_STEEL_HOE.get(),"注能翡翠钢锄");
        add(ModItems.ENERGIZED_JADE_STEEL_SHOVEL.get(),"注能翡翠钢铲");
        add(ModBlocks.DILUTED_INSPIRATION_CRYSTAL.get(),"稀释灵感结晶");
        add(ModBlocks.CONCENTRATED_INSPIRATION_CRYSTAL.get(),"浓缩灵感结晶");
        add(ModBlocks.INSPIRATION_GEL.get(),"灵感凝胶");
        add(ModBlocks.MIND_CRYSTAL_ROCK.get(),"思维水晶岩");
        add(ModBlocks.CESIUM_SALT_BLOCK.get(),"铯盐块");
        add(ModBlocks.EMPOWERED_TNT_ITEM.get(),"强能TNT");
        // 注入合成
        add(ModInjection.MATTER_BINDER.getBlock(),"物质束缚器");
        add(ModInjection.INJECTION_GUN.getBlock(),"注入枪");
        add(ModItems.BINDING_WAND.get(),"绑定器");
        add(ModItems.BASALT_BASE.get(),"玄武岩基底");
        // 辐射：钫盐系列与盖革计数器
        add(ModBlocks.FRANCIUM_SALT_ORE.get(),"钫盐矿");
        add(ModItems.RAW_FRANCIUM_SALT.get(),"粗钫盐");
        add(ModItems.FRANCIUM_SALT.get(),"钫盐");
        add(ModBlocks.FRANCIUM_SALT_BLOCK.get(),"钫盐块");
        add(ModItems.FRANCIUM_DUST.get(),"钫粉");
        add(ModItems.GEIGER_COUNTER.get(),"盖革计数器");
        add(ModItems.END_ALLOY_SHIELD.get(),"末地合金盾牌");
        add(ModItems.WORLD_DATA_DETECTOR.get(),"世界数据探测器");
        add(ModItems.GUIDE_BOOK.get(),"灵感指导书");
        // 高能阶段

        // 多方块：结构模拟机
        add(ModBlocks.HIGH_ENERGY_MACHINE_CASING.get(),"高能机器外壳");
        add(ModMultiblocks.INPUT_HATCH.getBlock(),"输入仓");
        add(ModMultiblocks.OUTPUT_HATCH.getBlock(),"输出仓");
        add(ModMultiblocks.ENERGY_PORT.getBlock(),"能量端口");
        add(ModMultiblocks.INSPIRATION_HATCH.getBlock(),"灵感提供仓");
        add(ModMultiblocks.DATA_HATCH.getBlock(),"数据仓");
        add(ModItems.BLANK_DATA.get(),"空白数据");
        add(ModItems.SHIPWRECK_DATA.get(),"沉船数据");
        add(ModItems.PROJECTOR.get(),"结构投影仪");

        // 机器：显示名写在注册处（MachineRegistry），这里只管遍历
        for (MachineRegistry.MachineEntry machine : MachineRegistry.machines()) {
            add(machine.block(), machine.zhName());
        }
        add(ModMultiblocks.STRUCTURE_SIMULATOR.getBlock(),"结构模拟机");
        add(ModMultiblocks.MINERAL_SIMULATOR.getBlock(),"矿物模拟机");

        // 流体
        add("fluid_type.inspiration.inspiration_charge", "灵感充能");
        add("fluid_type.inspiration.molten_ephemeral_alloy", "液态无恒合金");
        add("item.inspiration.molten_ephemeral_alloy_bucket", "液态无恒合金桶");
        add("fluid_type.inspiration.molten_plasma", "液态等离子");

        // 方块
        add(ModBlocks.LIGNITE_BLOCK.get(), "褐煤块");
        add(ModBlocks.INTENSIFIED_TNT.get(), "强化TNT");
        add(ModBlocks.EPHEMERAL_ORE.get(), "§5无恒矿石");


        // JEI 配方分类
        add("jei.inspiration.fusion", "物质融合");
        add("jei.inspiration.reshaping", "物质重塑");
        add("jei.inspiration.right_click_block", "右键转化");
        add("jei.inspiration.right_click_block.hint", "手持物品右键点击方块");
        add("jei.inspiration.right_click_block.consume", "每次消耗 %s 个手持物品");
        add("jei.inspiration.twisting", "矿物扭曲");
        add("jei.inspiration.twisting.fortune", "等效时运 %s：产量 %s~%s，期望 %s");
        add("jei.inspiration.assembling", "灵感装配");
        add("jei.inspiration.assembling.fluid", "流体原料：%s mB %s");
        // 单方块机器共用的两行：基准耗时与基准每刻耗电
        add("jei.inspiration.machine.duration", "耗时：%s 刻");
        add("jei.inspiration.machine.energy_per_tick", "每刻耗电：%s FE");
        add("jei.inspiration.fluid_extracting", "流体提取");
        add("tooltip.inspiration.machine.cooler", "配方类型：冷却\n速度 ×1，灵感充能 1 mB/刻，工艺流体单罐 8 B。");
        add("tooltip.inspiration.machine.energized_cooler", "配方类型：冷却\n速度 ×2，灵感充能 2 mB/刻，工艺流体单罐 16 B。");
        add("tooltip.inspiration.machine.high_energy_cooler", "配方类型：冷却\n速度 ×4，灵感充能 4 mB/刻，工艺流体单罐 32 B。");
        add("jei.inspiration.fluid_extracting.output", "产物：%s mB");
        add("jei.inspiration.refining", "原料精炼");
        add("jei.inspiration.refining.byproduct", "副产物");
        add("jei.inspiration.refining.recycling", "装回收升级可让副产物翻倍");
        add("jei.inspiration.void_injection", "虚空注入");
        add("jei.inspiration.void_injection.cost", "团簇能量 × 10%（向下取整，最低 1 VE）");
        add("jei.inspiration.void_injection.window", "有效消耗：%s 至 %s VE");
        add("jei.inspiration.void_injection.cluster", "团簇能量：%s 至 %s VE");
        add("jei.inspiration.void_injection.outcome", "低于下限会损失材料，高于上限会爆炸。");
        add("jei.inspiration.void_injection.unreachable", "没有团簇能量能满足此配方");
        add("jei.inspiration.void_condensation", "虚空能量凝聚");
        add("jei.inspiration.void_condensation.intake", "每刻 16 ve + 500 FE");
        add("jei.inspiration.void_condensation.ratio", "每 %s ve（%s 刻）产出 1 个");
        add("jei.inspiration.injection", "物质注入");
        add("jei.inspiration.injection.role_inject", "注入物质");
        add("jei.inspiration.injection.role_base", "基底物质");
        add("jei.inspiration.injection.tier", "需求等级 %s 级");
        add("jei.inspiration.planetary_alloy_block.base", "放在物质束缚器正下方，可进行三级及以下的注入。");
        add("jei.inspiration.lattice_bath", "晶格浸泡");
        add("jei.inspiration.lattice_bath.hint", "将谐振思维晶格扔进这种流体中。流体可重复使用。");
        add("jei.inspiration.injection.min_energy", "最小能量 %s FE");
        add("jei.inspiration.injection.max_energy", "最大能量 %s FE");

        // 侧向配置按钮上方的短标签；两个汉字以内，否则会挤到隔壁按钮
        add("gui.inspiration.facing.input", "输入");
        add("gui.inspiration.facing.output", "输出");
        add("gui.inspiration.facing.inspiration", "灵感");
        add("gui.inspiration.facing.inspiration_charge", "充能");
        add("gui.inspiration.facing.fluid_input", "流体");
        add("gui.inspiration.facing.fluid_input_2", "流体");
        add("gui.inspiration.facing.fluid_output", "液出");
        add("gui.inspiration.facing.drill", "钻头");
        add("gui.inspiration.facing.fuel", "燃料");
        // Titanium 悬停提示：键是 tooltip.titanium.facing_handler.<组件名小写>
        add("tooltip.titanium.facing_handler.input", "物品输入");
        add("tooltip.titanium.facing_handler.output", "物品输出");
        add("tooltip.titanium.facing_handler.inspiration", "灵感充能物品");
        add("tooltip.titanium.facing_handler.inspiration_charge", "灵感充能罐");
        add("tooltip.titanium.facing_handler.fluid_input", "流体输入");
        add("tooltip.titanium.facing_handler.fluid_input_2", "第二个流体输入");
        add("tooltip.titanium.facing_handler.fluid_output", "流体输出");
        add("tooltip.titanium.facing_handler.drill", "钻头槽");
        add("tooltip.titanium.facing_handler.fuel", "燃料输入");
        add("tooltip.titanium.facing_handler.inject", "待注入材料");
        add("tooltip.titanium.facing_handler.base", "基底材料");

        // 工具提示
        add("tooltip.inspiration.exp_sword.description", "攻击敌人时掉落 %s 点经验");
        add("tooltip.inspiration.storm_sowrd.description", "右键发射风弹攻击");
        add("tooltip.inspiration.sticky_axe.description", "为什么要给树木去皮？");
        add("tooltip.inspiration.sticky_axe.experience", "剥皮时掉落 %s 点经验");
        add("tooltip.inspiration.exp_pickaxe.description", "挖掘方块时掉落 %s 点经验");
        add("tooltip.inspiration.exp_hoe.description", "锄掉草方块时掉落草皮与 %s 点经验");
        add("tooltip.inspiration.exp_shovel.description", "把草方块压成土径时掉落草皮与 %s 点经验");
        add("tooltip.inspiration.energized_jade_steel.charged_buff",
                "长按右键蓄力 1.5 秒：获得 %s（消耗 %s 点经验，持续 %s 秒）");
        add("tooltip.inspiration.exploding_candy.description", "好吃到爆炸！");
        add("tooltip.inspiration.inspiration_shard.description", "放入机器的灵感槽，可提供 %s mB 灵感充能");

        // 绑定器
        add("tooltip.inspiration.binding_wand.description", "右键物质束缚器记下位置，再右键注入枪完成绑定；潜行右键注入枪可解除");
        add("tooltip.inspiration.binding_wand.none", "当前未选中物质束缚器");
        add("tooltip.inspiration.binding_wand.selected", "当前选中：(%s, %s, %s)");
        add("message.inspiration.binding_wand.selected", "已记下物质束缚器 (%s, %s, %s)");
        add("message.inspiration.binding_wand.bound", "已将该注入枪绑定到物质束缚器 (%s, %s, %s)");
        add("message.inspiration.binding_wand.unbound", "已解除该注入枪的绑定");
        add("message.inspiration.binding_wand.not_bound", "该注入枪尚未绑定任何物质束缚器");
        add("message.inspiration.binding_wand.no_selection", "请先用绑定器右键一台物质束缚器");
        add("message.inspiration.binding_wand.out_of_range", "超出物质束缚器周围 %s 的范围");
        add("message.inspiration.binding_wand.target_lost", "原先选中的物质束缚器已不存在");

        // 翡翠钢升级模板（文案结构对齐下界合金升级模板）
        add("upgrade.inspiration.jade_steel_upgrade", "翡翠钢升级");
        add("item.inspiration.energized_jade_steel_upgrade.applies_to",
                "翡翠钢工具、下界合金盔甲");
        add("item.inspiration.energized_jade_steel_upgrade.ingredients", "注能翡翠钢");
        add("item.inspiration.energized_jade_steel_upgrade.base_slot_description", "放入翡翠钢工具或下界合金盔甲");
        add("item.inspiration.energized_jade_steel_upgrade.additions_slot_description", "放入注能翡翠钢");
        add("upgrade.inspiration.energized_jade_steel_upgrade", "注能翡翠钢升级");
        add("item.inspiration.jade_steel_upgrade.applies_to", "灵感之剑、灵感之斧、灵感之镐、灵感之锄、灵感之铲");
        add("item.inspiration.jade_steel_upgrade.ingredients", "翡翠钢锭");
        add("item.inspiration.jade_steel_upgrade.base_slot_description", "放入一件灵感系列工具");
        add("item.inspiration.jade_steel_upgrade.additions_slot_description", "放入翡翠钢锭");

        // 机器插件
        add("tooltip.inspiration.plugin.slot", "放入机器右侧的插件槽后生效");
        add("tooltip.inspiration.plugin.energy_capacity", "机器能量缓冲容量 ×%1$s");
        add("tooltip.inspiration.plugin.charge_capacity", "机器灵感充能上限 ×%1$s");
        add("tooltip.inspiration.plugin.speed", "运行速度 ×%1$s，每刻耗电 ×%2$s，每刻灵感充能消耗 ×%1$s");
        add("tooltip.inspiration.plugin.energy_capacity_downgrade", "机器能量缓冲容量 ×0.67");
        add(ModItems.PARALLEL_PLUGIN.get(), "并行插件");
        add("tooltip.inspiration.plugin.parallel", "单次加工份数上限 ×%1$s，按实际份数消耗电力与灵感充能。");
        add("tooltip.inspiration.plugin.byproduct", "原料精炼机副产物产量 +100%（加算叠加）");
        add("tooltip.inspiration.plugin.stack", "同类插件可叠加，每个 ×%s");
        add("tooltip.inspiration.brain.villager", "放入培养缸：100 FE/刻 + 1 mB/刻营养液，每 10 秒 1 灵感。\\n营养液耗尽会失活。");
        add("tooltip.inspiration.brain.enderman", "放入培养缸：1000 FE/刻 + 10 mB/刻营养液，每 20 秒 1 思维晶体。\\n不会失活。");
        add("tooltip.inspiration.brain.inactive", "放进原料精炼机可回收 2 个寄生虫。");
        add("tooltip.inspiration.parasite", "右键村民使其寄生；击杀寄生村民大概率掉落村民大脑。");
        add("tooltip.inspiration.mechanical_parasite", "右键末影人 / 村民使其寄生。\\n击杀寄生末影人掉末影人大脑；寄生村民被杀时回收它。");
        add("gui.inspiration.zero_point_generator.status", "电量 %s / %s GFE ・ 增幅器 %s/%s");
        add("gui.inspiration.inspiration_value", "灵感值");
        add("gui.inspiration.inspiration_value.tip", "灵感值：%s / %s");
        add("gui.inspiration.inspiration_value.extract", "点击提取 100 点 → 1 灵感");
        // 物品组
        // 辐射机制
        add("tooltip.inspiration.radiation", "辐射值：%s /秒");
        add("tooltip.inspiration.radiation.period", "辐射值：每 %2$s 秒 %1$s 点");
        // 碱性值（碱性发电机的燃料强度）
        add("tooltip.inspiration.alkalinity", "碱性值：%s");

        // 机器 tooltip：加工类写配方类型，发电类写发电机制；一个键可写多行，用 \n 分隔
        add("tooltip.inspiration.machine.matter_fusion_machine", "配方类型：物质融合");
        add("tooltip.inspiration.machine.energized_matter_fusion_machine", "配方类型：物质融合\n第三个输入槽，可做三材料配方；速度 ×2。");
        add("tooltip.inspiration.machine.matter_reshaper", "配方类型：物质重塑\n也执行右键转化配方。");
        add("tooltip.inspiration.machine.mineral_twister", "配方类型：矿物扭曲");
        add("tooltip.inspiration.machine.inspiration_assembler", "配方类型：灵感装配");
        add("tooltip.inspiration.machine.core_driller", "一次作业耗尽电量与钻头耐久，向下挖到不可破坏方块。\n能挖强化深板岩。");
        add("tooltip.inspiration.machine.high_energy_matter_reshaper", "配方类型：物质重塑\n也可以执行右键转化配方；速度 ×2。");
        add("tooltip.inspiration.machine.high_energy_mineral_twister", "配方类型：矿物扭曲\n产出等效时运 12；速度 ×2。");
        add("tooltip.inspiration.machine.high_energy_inspiration_assembler", "配方类型：灵感装配\n有六个输入槽与两个流体罐，可做材料更多的配方；速度 ×2。");
        add("tooltip.inspiration.machine.combustion_generator", "熔炉燃料按原燃烧时长发电，基础功率 40 FE/刻。紧贴机器即可供电。");
        add("tooltip.inspiration.machine.alkaline_reactor", "烧碱性物品发电：100x FE/刻，12000 刻。\nx 为碱性值。");
        add("tooltip.inspiration.machine.rtg_generator", "烧放射性物品发电：1000x FE/刻，24000 刻。\n每分钟向区块放 (x-1)³ 辐射，x>9 时另有 (x-9)/1000 概率爆炸；产出 x 个核废料。");
        add("tooltip.inspiration.machine.fluid_extractor", "配方类型：流体提取\n把材料熔成流体，一锭 = 144 mB，产物存输出罐。");
        add("tooltip.inspiration.machine.raw_refiner", "配方类型：原料精炼\n一进三出，后两格是副产物；回收升级让其翻倍。");
        add("tooltip.inspiration.machine.culture_tank", "用营养液与电力养脑：村民脑 10 秒 1 灵感，末影人脑 20 秒 1 思维晶体。");
        add("tooltip.inspiration.machine.inspiration_furnace", "熔炉 / 高炉 / 烟熏三类配方通用，统一 5 秒。\\n耗 10 FE/刻 + 1 mB/刻灵感充能，产物不给经验。");
        add("tooltip.inspiration.machine.energized_inspiration_furnace", "同灵感高炉；速度 ×2，耗电与耗充能 ×2。");
        add("tooltip.inspiration.machine.void_condenser", "把团簇的能量凝成虚空露珠：16 ve + 500 FE/刻，1024 ve 出 1 个。\n需要中继器或直接站在团簇上。");
        add("jei.inspiration.resonance.cost", "%s FE/刻，%s VE/刻");
        add("jei.inspiration.resonance.failure", "开工后断供 VE 会损失当前这一件原料。");
        add("tooltip.inspiration.machine.resonance_chamber", "每刻消耗电力和 2 VE。开工后断供 VE 会损失正在加工的一件原料。");
        add("item.inspiration.energized_jade_steel_helmet", "注能翡翠钢头盔");
        add("item.inspiration.energized_jade_steel_chestplate", "注能翡翠钢胸甲");
        add("item.inspiration.energized_jade_steel_leggings", "注能翡翠钢护腿");
        add("item.inspiration.energized_jade_steel_boots", "注能翡翠钢靴子");
        add("item.inspiration.energized_golden_apple", "注能金苹果");
        add("item.inspiration.energized_enchanted_golden_apple", "注能附魔金苹果");
        add("effect.inspiration.radiation_resistance", "辐射抵抗");
        add("tooltip.inspiration.radiation_armor", "每件减少 %s%% 的新增体内辐射");
        add("tooltip.inspiration.radiation_apple", "减少 %s 点体内辐射，获得 %s 分钟辐射抵抗");
        add("tooltip.inspiration.machine.radiation_absorber", "消耗 400 FE/刻，每 60 秒吸收所在区块 1 点辐射。累计吸收 64 点产出 1 个核废料。");
        add("jei.inspiration.absorber.rate", "每 %s 秒吸收 1 点区块辐射");
        add("jei.inspiration.absorber.waste", "累计 %s 点产出 1 个核废料");
        add("tooltip.inspiration.machine.void_energy_collector", "从周围 5×5×5 内的每个团簇最多抽取 16 VE/刻，汇入正上方团簇。");
        add("tooltip.inspiration.machine.zero_point_generator", "每分钟按增幅器数量产出 1 + n×1.2G FE（最多 64 个），缓冲 128 GFE。\n不会自己攒电：缓冲满了就只往邻居送。");
        add("tooltip.inspiration.machine.void_energy_extractor", "站在开裂的基岩上，每刻把 1 ve 送进上方那一格。\n需要 50 FE/刻；没有电就不产出。");
        add("tooltip.inspiration.machine.void_energy_relay", "必须放在团簇所在的那一格；让 5×5×5 内的机器取到它的能量。");
        add("tooltip.inspiration.machine.void_injection_gun", "虚空注入：只消耗团簇能量（能量的 10%），不耗 FE。\n低于配方的下限不生效、高于上限会过载爆炸。");
        add("tooltip.inspiration.machine.mineral_simulator", "3×5×3，按数据仓里那份维度数据的权重产矿。\\n数据不消耗；只吃能量端口送来的电。");
        add("tooltip.inspiration.machine.high_energy_matter_fusion_machine", "配方：物质融合（四种材料）。\\n四个输入槽，属性是强能机型的又一级翻倍。");
        add("tooltip.inspiration.machine.inspiration_generator", "每 4 秒产出一批灵感碎片：每刻 1 灵感充能 + 100 FE，按并行结算。\\n并行 = 1 + 红石线圈数量（最多 15 个线圈 → 16 并行）。");
        add("tooltip.inspiration.machine.redstone_coil", "装进灵感发生器，每个 +1 并行（最多 15 个）。");
        add("item.inspiration.redstone_coil", "红石线圈");
        add("tooltip.inspiration.machine.high_energy_inspiration_furnace", "同灵感高炉；速度 ×4，耗电与耗充能 ×4。");
        add("tooltip.inspiration.machine.structure_simulator", "按结构数据模拟掉落，另耗 8 mB/刻灵感充能。\n4×3×3 中空高能外壳 + 五种仓室。");
        // ===================== 结构模拟机 =====================
        // 结构数据物品的三行参数
        add("tooltip.inspiration.dimension_data.duration", "耗时 %s 刻");
        add("tooltip.inspiration.dimension_data.energy", "每刻 %s FE");
        add("tooltip.inspiration.dimension_data.ores", "共 %s 种矿物");
        add("tooltip.inspiration.dimension_data.unconsumed", "不消耗");
        add("tooltip.inspiration.structure_data.duration", "模拟时长：%s tick");
        add("tooltip.inspiration.structure_data.energy", "耗电：%s FE/tick");
        add("tooltip.inspiration.structure_data.charge", "灵感充能：%s mB/tick");
        add("tooltip.inspiration.structure_data.unconsumed", "放入数据仓即可运行，不会被消耗");
        // 结构投影仪
        add("tooltip.inspiration.projector.usage", "手持右键结构模拟机的主方块，投影出完整结构。");
        add("tooltip.inspiration.projector.duration", "虚影持续 30 秒，不消耗物品。");
        add("jei.inspiration.structure_preview", "多方块搭建");
        add("jei.inspiration.preview.title", "%s  %s×%s×%s");
        add("jei.inspiration.preview.all", "完整结构");
        add("jei.inspiration.preview.floor", "第 %s / %s 层");
        add("jei.inspiration.preview.hint", "拖动旋转 · 仓室可换到其他外壳位");
        add("jei.inspiration.preview.parts", "示例用量：%s × %s");
        add("jei.inspiration.sim.retained", "放入数据仓，可重复使用");
        add("jei.inspiration.sim.time_power", "%s 刻 · %s FE/刻");
        add("jei.inspiration.sim.total_fe", "每轮用电 %s FE");
        add("jei.inspiration.sim.total_charge", "每轮灵感充能 %s mB");
        add("jei.inspiration.sim.charge", "灵感充能 %s mB/刻");
        add("jei.inspiration.sim.loot", "每轮抽取一张战利品表");
        add("jei.inspiration.sim.table_chance", "%s  ·  %s/%s");
        add("jei.inspiration.loot.minecraft.chests.shipwreck_supply", "沉船补给箱");
        add("jei.inspiration.loot.minecraft.chests.shipwreck_treasure", "沉船宝藏箱");
        add("jei.inspiration.loot.minecraft.chests.shipwreck_map", "沉船地图箱");
        add("jei.inspiration.sim.one_ore", "每轮随机产出以下一组矿石");
        add("jei.inspiration.sim.weight", "抽取权重 %s / %s");
        // 主方块界面上的运行状态（顺序即优先级，见 SimulatorStatus）
        add("gui.inspiration.structure_simulator.status.not_formed", "结构未成型");
        add("gui.inspiration.structure_simulator.status.no_data", "数据仓里没有结构数据");
        add("gui.inspiration.structure_simulator.status.no_energy", "电力不足");
        add("gui.inspiration.structure_simulator.status.no_charge", "灵感充能不足");
        add("gui.inspiration.structure_simulator.status.output_full", "输出仓已满");
        add("gui.inspiration.structure_simulator.status.working", "正在模拟");

        add("tooltip.inspiration.drill_bit.description", "地核钻探者的耗材：每次作业消耗 1 点耐久");
        add("item.inspiration.geiger_counter.desc", "手持右键测量所在区块的辐射值");
        add("item.inspiration.geiger_counter.reading", "区块 %s ・ 体内 %s（%s）");
        add("item.inspiration.world_data_detector.desc", "仅创造模式可得：右键读出本存档种子随机的注入能量窗口");
        add("item.inspiration.world_data_detector.header", "本存档的种子随机注入能量（种子 %s）：");
        add("item.inspiration.world_data_detector.line", "%s：%s");
        add("item.inspiration.world_data_detector.empty", "本存档没有种子随机的注入配方。");
        // ===================== 灵感指导书 =====================
        add("container.inspiration.guide_book", "灵感指导书");
        add("guide.inspiration.chapter.inspiration", "灵感");
        add("guide.inspiration.chapter.inspiration.body",
                "灵感是玩家思维力量的具体化：\n"
                        + "头脑里那些说不清的想法凝成实体，\n"
                        + "就成了这样一枚能握在手里的东西。\n\n"
                        + "它既是合成材料，也是机器的燃料 ——\n"
                        + "只有电、没有灵感的机器是转不动的。\n\n"
                        + "合成、吃东西、拿经验都会攒下灵感值，\n"
                        + "满 100 点就能在物品栏右侧按按钮换出一枚。");
        add("guide.inspiration.chapter.machines", "机器总览");
        add("guide.inspiration.chapter.machines.body",
                "物质融合器：把几样材料融成一样。\n"
                        + "强能物质融合机：融合器的上位机型。\n"
                        + "物质重塑机：把材料重塑成另一种。\n"
                        + "矿物扭曲机：扭曲矿物，产量随机。\n"
                        + "灵感装配台：把多份材料组装成成品。\n"
                        + "地核钻探者：向下掏出一条竖井。\n\n"
                        + "机器都只进不出，需要从外部接电，\n"
                        + "多数还要持续补充灵感充能。");
        add("guide.inspiration.chapter.energy", "能量与充能");
        add("guide.inspiration.chapter.energy.body",
                "熔炉、三个铁锭和一个红石可合成简易火力发电机。\n"
                        + "把机器放在发电机旁边，放入煤即可供电。每块煤共发 64,000 FE。\n"
                        + "加工机还要补灵感充能。灵感提供 1,000 mB，碎片提供 100 mB。");
        add("guide.inspiration.chapter.plugins", "插件");
        add("guide.inspiration.chapter.plugins.body",
                "四槽可混装，倍率相乘。\n"
                        + "电容扩储电，灵感扩充能。速度提高时两项消耗都增加。\n"
                        + "普通 ×2，高能 ×4。\n"
                        + "每个并行插件使单轮加工份数上限翻倍。\n"
                        + "电容降级插件将储电降至 67%。");
        add("guide.inspiration.chapter.injection", "注入合成");
        add("guide.inspiration.chapter.injection.body",
                "在物质束缚器下方摆好底座、四周放上注入枪，\n"
                        + "就搭成了一套注入结构。\n\n"
                        + "底材放进束缚器，注入物放进枪，\n"
                        + "红石脉冲触发一次放电。\n\n"
                        + "放电量必须落在配方要求的窗口内：\n"
                        + "低了不反应，高了会炸。");
        add("guide.inspiration.chapter.radiation", "辐射");
        add("guide.inspiration.chapter.radiation.body",
                "钫系材料会向区块泄漏辐射，\n"
                        + "也会在体内一点一点累积。\n\n"
                        + "把钫盐矿留在地狱，别在矿区久留；\n"
                        + "随身的盖革计数器能读出区块与体内的数值。");

        add("radiation.inspiration.severity.0", "无症状");
        add("radiation.inspiration.severity.1", "轻度辐射病");
        add("radiation.inspiration.severity.2", "中度辐射病");
        add("radiation.inspiration.severity.3", "重度辐射病");
        add("radiation.inspiration.severity.4", "急性辐射病");
        add("radiation.inspiration.severity.5", "致命辐射病");

        add("itemGroup.inspire_tab", "灵感");
        add("itemGroup.material_tab", "材料");

        // 配置界面（保持与英文相同，未汉化）
        add("inspiration.configuration.title", "Inspiration Configs");
        add("inspiration.configuration.section.inspiration.common.toml", "Inspiration Configs");
        add("inspiration.configuration.section.inspiration.common.toml.title", "Inspiration Configs");
        add("inspiration.configuration.items", "Item List");
        add("inspiration.configuration.logDirtBlock", "Log Dirt Block");
        add("inspiration.configuration.magicNumberIntroduction", "Magic Number Text");
        add("inspiration.configuration.magicNumber", "Magic Number");
    }
}
