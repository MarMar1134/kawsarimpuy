package net.marmar.kawsarimpuy.util;

import net.marmar.kawsarimpuy.Kawsarimpuy;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.sounds.SoundEvent;
import net.minecraftforge.eventbus.api.IEventBus;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.ForgeRegistries;
import net.minecraftforge.registries.RegistryObject;

public class KawSounds {
    public static final DeferredRegister<SoundEvent> SOUND_EVENTS = DeferredRegister.create(
            ForgeRegistries.SOUND_EVENTS, Kawsarimpuy.MOD_ID);

    //Puma
    public static final RegistryObject<SoundEvent> PUMA_AMBIENT = registerSoundEvents("puma_ambient");
    public static final RegistryObject<SoundEvent> PUMA_STEP = registerSoundEvents("puma_step");
    public static final RegistryObject<SoundEvent> PUMA_HURT = registerSoundEvents("puma_hurt");
    public static final RegistryObject<SoundEvent> PUMA_DEATH = registerSoundEvents("puma_death");

    @SuppressWarnings("removal")
    private static RegistryObject<SoundEvent> registerSoundEvents(String sound_name){
        return SOUND_EVENTS.register(sound_name, () -> SoundEvent.createVariableRangeEvent(
                ResourceLocation.fromNamespaceAndPath(Kawsarimpuy.MOD_ID, sound_name)));
    }

    public static void register(IEventBus eventBus){
        Kawsarimpuy.LOGGER.info("Registering Kawsarimpuy sound events...");
        SOUND_EVENTS.register(eventBus);
    }
}
