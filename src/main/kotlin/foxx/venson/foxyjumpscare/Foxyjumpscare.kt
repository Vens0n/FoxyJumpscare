package foxx.venson.foxyjumpscare

import net.fabricmc.api.ModInitializer
import net.minecraft.registry.Registries
import net.minecraft.registry.Registry.register
import net.minecraft.sound.SoundEvent
import net.minecraft.util.Identifier

class Foxyjumpscare : ModInitializer {

    override fun onInitialize() {
        ModSounds.registerSounds()
    }
}

object ModSounds {
    val JUMPSCARE_ID = Identifier("foxyjumpscare", "foxy-jumpscare")
    val JUMPSCARE_EVENT: SoundEvent = SoundEvent.of(JUMPSCARE_ID)

    fun registerSounds() {
        register(Registries.SOUND_EVENT, JUMPSCARE_ID, JUMPSCARE_EVENT)
    }
}
