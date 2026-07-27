package net.marmar.kawsarimpuy.datagen.loot.block;

import net.marmar.kawsarimpuy.block.KawBlocks;
import net.minecraft.data.loot.BlockLootSubProvider;
import net.minecraft.world.flag.FeatureFlags;

import java.util.Set;

public class KawBlockLootTables extends BlockLootSubProvider {
    protected KawBlockLootTables() {
        super(Set.of(), FeatureFlags.REGISTRY.allFlags());
    }

    @Override
    protected void generate() {
        //Chiseled D, A, G
        this.dropSelf(KawBlocks.CHISELED_DIORITE.get());
        this.dropSelf(KawBlocks.CHISELED_ANDESITE.get());
        this.dropSelf(KawBlocks.CHISELED_GRANITE.get());

        //Chiseled polished D, A, G
        this.dropSelf(KawBlocks.CHISELED_POLISHED_DIORITE.get());
        this.dropSelf(KawBlocks.CHISELED_POLISHED_ANDESITE.get());
        this.dropSelf(KawBlocks.CHISELED_POLISHED_GRANITE.get());
    }
}
