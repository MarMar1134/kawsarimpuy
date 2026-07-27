package net.marmar.kawsarimpuy.client.model.item;

import net.marmar.kawsarimpuy.Kawsarimpuy;
import net.marmar.kawsarimpuy.item.KawItems;
import net.minecraft.data.PackOutput;
import net.minecraft.world.item.Item;
import net.minecraft.world.level.block.Block;
import net.minecraftforge.client.model.generators.ItemModelBuilder;
import net.minecraftforge.client.model.generators.ItemModelProvider;
import net.minecraftforge.common.data.ExistingFileHelper;
import net.minecraftforge.registries.ForgeRegistries;
import net.minecraftforge.registries.RegistryObject;

public class KawItemModelProvider extends ItemModelProvider {
    public KawItemModelProvider(PackOutput output, ExistingFileHelper existingFileHelper) {
        super(output, Kawsarimpuy.MOD_ID, existingFileHelper);
    }

    @Override
    protected void registerModels() {
        //Spawn eggs
        spawnEggItem(KawItems.PUMA_SPAWN_EGG);

        //Food
        simpleItem(KawItems.LLAMA_MEAT);
        simpleItem(KawItems.COOKED_LLAMA_MEAT);
    }

    private ItemModelBuilder simpleItem(RegistryObject<Item> item){
        return withExistingParent(item.getId().getPath(),
                mcLoc("item/generated")).texture ("layer0",
                modLoc("item/" + item.getId().getPath()));
    }

    private ItemModelBuilder handheldItem(RegistryObject<Item> item){
        return withExistingParent(item.getId().getPath(),
                mcLoc("item/handheld")).texture("layer0",
                modLoc("item/" + item.getId().getPath()));
    }

    private ItemModelBuilder spawnEggItem(RegistryObject<Item> pItem){
        return withExistingParent(pItem.getId().getPath(), mcLoc("item/template_spawn_egg"));
    }

    public void blockWithItem(RegistryObject<Block> block) {
        this.withExistingParent(Kawsarimpuy.MOD_ID + ":" + ForgeRegistries.BLOCKS.getKey(block.get()).getPath(),
                modLoc("block/" + ForgeRegistries.BLOCKS.getKey(block.get()).getPath()));
    }
}
