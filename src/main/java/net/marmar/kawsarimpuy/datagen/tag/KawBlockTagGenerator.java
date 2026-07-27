package net.marmar.kawsarimpuy.datagen.tag;

import net.marmar.kawsarimpuy.Kawsarimpuy;
import net.marmar.kawsarimpuy.block.KawBlocks;
import net.minecraft.core.HolderLookup;
import net.minecraft.data.PackOutput;
import net.minecraft.tags.BlockTags;
import net.minecraftforge.common.Tags;
import net.minecraftforge.common.data.BlockTagsProvider;
import net.minecraftforge.common.data.ExistingFileHelper;
import org.jetbrains.annotations.Nullable;

import java.util.concurrent.CompletableFuture;

public class KawBlockTagGenerator extends BlockTagsProvider {
    public KawBlockTagGenerator(PackOutput output, CompletableFuture<HolderLookup.Provider> lookupProvider, @Nullable ExistingFileHelper existingFileHelper) {
        super(output, lookupProvider, Kawsarimpuy.MOD_ID, existingFileHelper);
    }

    @Override
    protected void addTags(HolderLookup.Provider pProvider) {
        this.tag(BlockTags.MINEABLE_WITH_PICKAXE).add(
                //Chiseled D, A, G
                KawBlocks.CHISELED_DIORITE.get(),
                KawBlocks.CHISELED_ANDESITE.get(),
                KawBlocks.CHISELED_GRANITE.get(),

                //Chiseled polished D, A, G
                KawBlocks.CHISELED_POLISHED_DIORITE.get(),
                KawBlocks.CHISELED_POLISHED_ANDESITE.get(),
                KawBlocks.CHISELED_POLISHED_GRANITE.get()
        );

        this.tag(Tags.Blocks.NEEDS_WOOD_TOOL).add(
                //Chiseled D, A, G
                KawBlocks.CHISELED_DIORITE.get(),
                KawBlocks.CHISELED_ANDESITE.get(),
                KawBlocks.CHISELED_GRANITE.get(),

                //Chiseled polished D, A, G
                KawBlocks.CHISELED_POLISHED_DIORITE.get(),
                KawBlocks.CHISELED_POLISHED_ANDESITE.get(),
                KawBlocks.CHISELED_POLISHED_GRANITE.get()
        );
    }
}
