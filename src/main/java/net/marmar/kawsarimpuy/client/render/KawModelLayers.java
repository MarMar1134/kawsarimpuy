package net.marmar.kawsarimpuy.client.render;

import net.marmar.kawsarimpuy.Kawsarimpuy;
import net.minecraft.client.model.geom.ModelLayerLocation;
import net.minecraft.resources.ResourceLocation;

public class KawModelLayers {
    //Puma
    public static final ModelLayerLocation PUMA = registerMainLayer("puma");

    private static ResourceLocation modLoc(String pPath){
        return ResourceLocation.fromNamespaceAndPath(Kawsarimpuy.MOD_ID, pPath);
    }

    private static ModelLayerLocation registerMainLayer(String pLayer){
        return new ModelLayerLocation(modLoc(pLayer), "main");
    }
}
