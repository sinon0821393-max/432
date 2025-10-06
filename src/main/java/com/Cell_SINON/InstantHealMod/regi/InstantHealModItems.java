
package com.Cell_SINON.InstantHealMod.regi;

import com.Cell_SINON.InstantHealMod.item.electrode.GoldElectrodeItem;
import com.Cell_SINON.InstantHealMod.item.electrode.IronElectrodeItem;
import com.Cell_SINON.InstantHealMod.item.FoodEmeraldApple;
import com.Cell_SINON.InstantHealMod.item.Heroitem;
import com.Cell_SINON.InstantHealMod.item.ItemInstantRecoveryagents;
import com.Cell_SINON.InstantHealMod.main.InstantHealMod;
import net.minecraft.world.item.BlockItem;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.Items;
import net.minecraftforge.eventbus.api.IEventBus;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.ForgeRegistries;
import net.minecraftforge.registries.RegistryObject;

public class InstantHealModItems {
    public static final DeferredRegister<Item> ITEMS = DeferredRegister.create(ForgeRegistries.ITEMS, InstantHealMod.MOD_id);



    public static final RegistryObject<Item> INSTANTRECOVERYAGENTS = ITEMS.register("instantrecoveryagents",
            () -> new ItemInstantRecoveryagents(new Item.Properties()
                    .stacksTo(20)));
//    回復パック


    public static final RegistryObject<Item> HEROITEM = ITEMS.register("heroitem",
            ()->new FoodEmeraldApple(new Item.Properties().food(Heroitem.HEROITEM)));
//  エメラルドリンゴ





    public static final RegistryObject<Item> MATERIAL = ITEMS.register("material",
            () -> new Item(new Item.Properties().stacksTo(20)));
//    仮材料


    public static final RegistryObject<Item> CHLORINE_BOTTLE = ITEMS.register("chlorine_bottle",
            () -> new Item(new Item.Properties()
                    .stacksTo(1)
                    .craftRemainder(Items.GLASS_BOTTLE)
            ));
//    塩素瓶


    public static final RegistryObject<Item> HYDROGEN_BOTTLE = ITEMS.register("hydrogen_bottle",
            () -> new Item(new Item.Properties()
                    .stacksTo(1)
            ));
    //  水素瓶



    public static final RegistryObject<Item> WASTE_ITEM = ITEMS.register("waste_item",
            () -> new Item(new Item.Properties()));
//廃材

    public static final RegistryObject<Item> FERMENTED_LIQUID_BUCKET = ITEMS.register("fermented_liquid_bucket",
            () -> new Item(new Item.Properties()
                    .stacksTo(1)
                    .craftRemainder(Items.BUCKET)
            ));
    // 発酵液入りバケツ



    public static final RegistryObject<Item> ETHANOL_BOTTLE = ITEMS.register("ethanol_bottle",
            () -> new Item(new Item.Properties().stacksTo(1).craftRemainder(Items.GLASS_BOTTLE)));
//    エタノール瓶



    public static final RegistryObject<Item> WASTE_LIQUID_BUCKET = ITEMS.register("waste_liquid_bucket",
            () -> new Item(new Item.Properties().stacksTo(1).craftRemainder(Items.BUCKET)));
//    廃液入りバケツ


    public static final RegistryObject<Item> FERMENTATIONBLOCkITEM = ITEMS.register("fermentationblock",
            ()->new BlockItem(InstantHealModBlocks.FERMENTATIONBLOCK.get(), new Item.Properties()));
//    発酵炉


    public static final RegistryObject<Item> ELECTROLYSIS_BLOCK_ITEM  = ITEMS.register("electrolysis_block",
            ()->new BlockItem(InstantHealModBlocks.ELECTROLYSIS_BLOCK.get(), new Item.Properties()));
//    電気分解機

    public static final RegistryObject<Item> DISTILLER_BLOCK_ITEM = ITEMS.register("distiller_block",
            ()->new BlockItem(InstantHealModBlocks.DISTILlER_BLOCK.get(), new Item.Properties()));
//    蒸留機

    public static final RegistryObject<Item> CHEMICAL_REACTOR_BLOCK_ITEM = ITEMS.register("chemical_reactor_block",
            ()->new BlockItem(InstantHealModBlocks.CHEMICAL_REACTOR_BLOCK.get(), new Item.Properties()));
//    化学反応機

    public static final RegistryObject<Item> PYROLYZER_BLOCK_ITEM  = ITEMS.register("pyrolyzer_block",
            ()->new BlockItem(InstantHealModBlocks.PYROLYZER_BLOCK.get(), new Item.Properties()));
//    熱分解炉



    public static final RegistryObject<Item> IRON_ELECTRODE_ITEM = ITEMS.register("iron_electrode_item",
            ()->new IronElectrodeItem(new Item.Properties()));
//    鉄の電極

    public static final RegistryObject<Item> GOLD_ELECTRODE_ITEM = ITEMS.register("gold_electrode_item",
            ()->new GoldElectrodeItem(new Item.Properties()));
//    金の電極




    public static void register(IEventBus eventBus) {
        ITEMS.register(eventBus);
    }






    public static final String MOD_id = "instanthealmod";




}