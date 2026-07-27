package net.marmar.kawsarimpuy.entity.puma;

import net.marmar.kawsarimpuy.Kawsarimpuy;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.util.ByIdMap;

import java.util.function.IntFunction;

public enum PumaVariant {
    BROWN(0,"brown", ResourceLocation.fromNamespaceAndPath(Kawsarimpuy.MOD_ID,
            "textures/entity/puma/brown_puma.png")),
    YELLOW(1,"yellow", ResourceLocation.fromNamespaceAndPath(Kawsarimpuy.MOD_ID,
            "textures/entity/puma/yellow_puma.png")),
    GREY(2, "grey", ResourceLocation.fromNamespaceAndPath(Kawsarimpuy.MOD_ID,
            "textures/entity/puma/grey_puma.png")),
    BLACK(3, "black", ResourceLocation.fromNamespaceAndPath(Kawsarimpuy.MOD_ID,
            "textures/entity/puma/black_puma.png"));

    private final int id;
    private final String name;
    private final ResourceLocation texture;

    private static final IntFunction<PumaVariant> BY_ID = ByIdMap.continuous(PumaVariant::getId, values(), ByIdMap.OutOfBoundsStrategy.WRAP);

    PumaVariant(int pId, String pName, ResourceLocation pTexture){
        this.id = pId;
        this.name = pName;
        this.texture = pTexture;
    }

    public int getId() {
        return this.id;
    }

    public String getName() {
        return this.name;
    }

    public ResourceLocation getTexture() {
        return this.texture;
    }

    public static PumaVariant byId(int pId){
        return BY_ID.apply(pId);
    }
}
