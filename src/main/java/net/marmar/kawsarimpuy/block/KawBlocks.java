package net.marmar.kawsarimpuy.block;

import net.marmar.kawsarimpuy.Kawsarimpuy;
import net.marmar.kawsarimpuy.item.KawItems;
import net.minecraft.world.item.BlockItem;
import net.minecraft.world.item.Item;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraftforge.eventbus.api.IEventBus;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.ForgeRegistries;
import net.minecraftforge.registries.RegistryObject;

import java.util.function.Supplier;

public class KawBlocks {
    public static final DeferredRegister<Block> BLOCKS = DeferredRegister.create(
            ForgeRegistries.BLOCKS, Kawsarimpuy.MOD_ID);

    //Chiseled D, A, G
    public static final RegistryObject<Block> CHISELED_DIORITE = registerBlockWithItem(
      "chiseled_diorite", () -> new Block(BlockBehaviour.Properties.copy(Blocks.DIORITE)));
    public static final RegistryObject<Block> CHISELED_ANDESITE = registerBlockWithItem(
            "chiseled_andesite", () -> new Block(BlockBehaviour.Properties.copy(Blocks.ANDESITE)));
    public static final RegistryObject<Block> CHISELED_GRANITE = registerBlockWithItem(
            "chiseled_granite", () -> new Block(BlockBehaviour.Properties.copy(Blocks.GRANITE)));

    //Chiseled polished D, A, G
    public static final RegistryObject<Block> CHISELED_POLISHED_DIORITE = registerBlockWithItem(
            "chiseled_polished_diorite", () -> new Block(BlockBehaviour.Properties.copy(Blocks.POLISHED_DIORITE)));
    public static final RegistryObject<Block> CHISELED_POLISHED_ANDESITE = registerBlockWithItem(
            "chiseled_polished_andesite", () -> new Block(BlockBehaviour.Properties.copy(Blocks.POLISHED_ANDESITE)));
    public static final RegistryObject<Block> CHISELED_POLISHED_GRANITE = registerBlockWithItem(
            "chiseled_polished_granite", () -> new Block(BlockBehaviour.Properties.copy(Blocks.POLISHED_GRANITE)));

    private static <T extends Block> RegistryObject<T> registerBlockWithItem(String name, Supplier<T> block){
        RegistryObject<T> blockWithItem = BLOCKS.register(name, block);
        registerBlockItem(name, blockWithItem);
        return blockWithItem;
    }

    private static <T extends Block> void registerBlockItem(String name, RegistryObject<T> block){
        KawItems.ITEMS.register(name, () -> new BlockItem(block.get(), new Item.Properties()));
    }

    public static void register(IEventBus eventBus){
        Kawsarimpuy.LOGGER.info("Registering Kawsarimpuy blocks...");
        BLOCKS.register(eventBus);
    }
}
