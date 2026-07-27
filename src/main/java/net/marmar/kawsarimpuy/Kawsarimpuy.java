package net.marmar.kawsarimpuy;

import com.mojang.logging.LogUtils;
import net.marmar.kawsarimpuy.block.KawBlocks;
import net.marmar.kawsarimpuy.entity.KawEntityTypes;
import net.marmar.kawsarimpuy.item.KawItems;
import net.marmar.kawsarimpuy.util.KawSounds;
import net.marmar.kawsarimpuy.util.KawTabs;
import net.minecraftforge.common.MinecraftForge;
import net.minecraftforge.eventbus.api.IEventBus;
import net.minecraftforge.fml.ModLoadingContext;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.fml.config.ModConfig;
import net.minecraftforge.fml.javafmlmod.FMLJavaModLoadingContext;
import org.slf4j.Logger;

@Mod(Kawsarimpuy.MOD_ID)
@SuppressWarnings("removal")
public class Kawsarimpuy {
    public static final String MOD_ID = "kawsarimpuy";
    public static final Logger LOGGER = LogUtils.getLogger();

    public Kawsarimpuy() {
        IEventBus modEventBus = FMLJavaModLoadingContext.get().getModEventBus();

        KawItems.register(modEventBus);
        KawBlocks.register(modEventBus);
        KawTabs.register(modEventBus);

        KawSounds.register(modEventBus);

        KawEntityTypes.register(modEventBus);

        ModLoadingContext.get().registerConfig(ModConfig.Type.COMMON, Config.SPEC);

        MinecraftForge.EVENT_BUS.register(this);
    }
}
