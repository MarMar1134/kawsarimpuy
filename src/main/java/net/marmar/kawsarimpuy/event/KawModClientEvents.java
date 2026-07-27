package net.marmar.kawsarimpuy.event;

import net.marmar.kawsarimpuy.Kawsarimpuy;
import net.marmar.kawsarimpuy.client.model.entity.puma.PumaModel;
import net.marmar.kawsarimpuy.client.render.KawModelLayers;
import net.marmar.kawsarimpuy.client.render.entity.puma.PumaRenderer;
import net.marmar.kawsarimpuy.entity.KawEntityTypes;
import net.minecraft.client.renderer.entity.EntityRenderers;
import net.minecraftforge.api.distmarker.Dist;
import net.minecraftforge.client.event.EntityRenderersEvent;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.fml.event.lifecycle.FMLClientSetupEvent;

@Mod.EventBusSubscriber(modid = Kawsarimpuy.MOD_ID, bus = Mod.EventBusSubscriber.Bus.MOD, value = Dist.CLIENT)
public class KawModClientEvents {
    @SubscribeEvent
    public static void registerEntityRenderers(FMLClientSetupEvent event){
        //Puma
        EntityRenderers.register(KawEntityTypes.PUMA.get(), PumaRenderer::new);
    }

    @SubscribeEvent
    public static void registerLayerDefinitions(EntityRenderersEvent.RegisterLayerDefinitions event){
        //Puma
        event.registerLayerDefinition(KawModelLayers.PUMA, PumaModel::createBodyLayer);
    }
}
