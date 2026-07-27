package net.marmar.kawsarimpuy.item;

import net.marmar.kawsarimpuy.Kawsarimpuy;
import net.marmar.kawsarimpuy.entity.KawEntityTypes;
import net.marmar.kawsarimpuy.item.food.KawFoodProperties;
import net.minecraft.world.item.Item;
import net.minecraftforge.common.ForgeSpawnEggItem;
import net.minecraftforge.eventbus.api.IEventBus;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.ForgeRegistries;
import net.minecraftforge.registries.RegistryObject;

public class KawItems {
    public static final DeferredRegister<Item> ITEMS = DeferredRegister.create(
            ForgeRegistries.ITEMS, Kawsarimpuy.MOD_ID);

    //Spawn eggs
    public static final RegistryObject<Item> PUMA_SPAWN_EGG = ITEMS.register(
            "puma_spawn_egg", () -> new ForgeSpawnEggItem(KawEntityTypes.PUMA, 0x7f5727,
                    0x8e8270, new Item.Properties()));

    //Food
    public static final RegistryObject<Item> LLAMA_MEAT = ITEMS.register(
            "llama_meat", () -> new Item(new Item.Properties().food(KawFoodProperties.LLAMA_MEAT)));
    public static final RegistryObject<Item> COOKED_LLAMA_MEAT = ITEMS.register(
            "cooked_llama_meat", () -> new Item(new Item.Properties().food(KawFoodProperties.COOKED_LLAMA_MEAT)));

    public static void register(IEventBus eventBus){
        Kawsarimpuy.LOGGER.info("Registering Kawsarimpuy items...");
        ITEMS.register(eventBus);
    }
}
