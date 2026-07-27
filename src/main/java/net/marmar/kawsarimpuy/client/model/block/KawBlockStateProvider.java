package net.marmar.kawsarimpuy.client.model.block;

import net.marmar.kawsarimpuy.Kawsarimpuy;
import net.marmar.kawsarimpuy.block.KawBlocks;
import net.minecraft.data.PackOutput;
import net.minecraft.world.level.block.Block;
import net.minecraftforge.client.model.generators.BlockStateProvider;
import net.minecraftforge.common.data.ExistingFileHelper;
import net.minecraftforge.registries.RegistryObject;

public class KawBlockStateProvider extends BlockStateProvider {
    public KawBlockStateProvider(PackOutput output, ExistingFileHelper exFileHelper) {
        super(output, Kawsarimpuy.MOD_ID, exFileHelper);
    }

    @Override
    protected void registerStatesAndModels() {
        //Chiseled D, A, G
        blockWithItem(KawBlocks.CHISELED_DIORITE);
        blockWithItem(KawBlocks.CHISELED_ANDESITE);
        blockWithItem(KawBlocks.CHISELED_GRANITE);

        //Chiseled polished D, A, G
        blockWithItem(KawBlocks.CHISELED_POLISHED_DIORITE);
        blockWithItem(KawBlocks.CHISELED_POLISHED_ANDESITE);
        blockWithItem(KawBlocks.CHISELED_POLISHED_GRANITE);
    }

    public void blockWithItem(RegistryObject<Block> pBlock){
        simpleBlockWithItem(pBlock.get(), cubeAll(pBlock.get()));
    }
}
