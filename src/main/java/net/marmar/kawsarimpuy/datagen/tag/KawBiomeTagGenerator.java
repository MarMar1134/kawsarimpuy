package net.marmar.kawsarimpuy.datagen.tag;

import net.marmar.kawsarimpuy.Kawsarimpuy;
import net.minecraft.core.HolderLookup;
import net.minecraft.data.PackOutput;
import net.minecraft.data.tags.BiomeTagsProvider;
import net.minecraft.world.level.biome.Biomes;
import net.minecraftforge.common.data.ExistingFileHelper;
import org.jetbrains.annotations.Nullable;

import java.util.concurrent.CompletableFuture;

public class KawBiomeTagGenerator extends BiomeTagsProvider {
    public KawBiomeTagGenerator(PackOutput packOutput, CompletableFuture<HolderLookup.Provider> provider, @Nullable ExistingFileHelper existingFileHelper) {
        super(packOutput, provider, Kawsarimpuy.MOD_ID, existingFileHelper);
    }

    @Override
    protected void addTags(HolderLookup.Provider pProvider) {
        this.tag(KawTags.Biomes.CAN_SPAWN_PUMA).add(
                Biomes.WINDSWEPT_FOREST,
                Biomes.WINDSWEPT_HILLS,
                Biomes.WINDSWEPT_GRAVELLY_HILLS,
                Biomes.WINDSWEPT_SAVANNA
        );
    }
}
