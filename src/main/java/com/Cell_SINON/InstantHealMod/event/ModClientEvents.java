package com.Cell_SINON.InstantHealMod.event;

import com.Cell_SINON.InstantHealMod.main.InstantHealMod;
import com.Cell_SINON.InstantHealMod.regi.InstantHealModMenuTypes;
import com.Cell_SINON.InstantHealMod.screen.*;
//import com.Cell_SINON.InstantHealMod.screen.ElectrolysisScreen;
//import com.Cell_SINON.InstantHealMod.screen.FermentationScreen;
//import com.Cell_SINON.InstantHealMod.screen.PyrolysisScreen;
import net.minecraft.client.gui.screens.MenuScreens;
import net.minecraftforge.api.distmarker.Dist;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.fml.event.lifecycle.FMLClientSetupEvent;

@Mod.EventBusSubscriber(modid = InstantHealMod.MOD_id, bus = Mod.EventBusSubscriber.Bus.MOD, value = Dist.CLIENT)

public class ModClientEvents {



    @SubscribeEvent
    public static void onClientSetup(FMLClientSetupEvent event) {
        event.enqueueWork(() -> {



            MenuScreens.register(InstantHealModMenuTypes.FERMENTATION_MENU.get(), FermentationScreen::new);
            MenuScreens.register(InstantHealModMenuTypes.ELECTROLYSIS_MENU.get(), ElectrolysisScreen::new);
            MenuScreens.register(InstantHealModMenuTypes.DISTILLER_MENU.get(), DistillerScreen::new);
            MenuScreens.register(InstantHealModMenuTypes.CHEMICAL_REACTOR_MENU.get(), ChemicalReactorScreen::new);
            MenuScreens.register(InstantHealModMenuTypes.PYROLYSIS_MENU.get(), PyrolyzerScreen::new);

        });
    }
}
