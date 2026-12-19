package foxx.venson.foxyjumpscare.client

import foxx.venson.foxyjumpscare.ModSounds
import net.fabricmc.api.ClientModInitializer
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientTickEvents
import net.fabricmc.fabric.api.client.rendering.v1.HudRenderCallback
import net.minecraft.client.MinecraftClient
import net.minecraft.client.gui.DrawContext
import net.minecraft.client.sound.PositionedSoundInstance
import net.minecraft.text.Text
import net.minecraft.util.Identifier
import kotlin.math.floor

class FoxyjumpscareClient : ClientModInitializer {

    private val myImage = Identifier("foxyjumpscare", "textures/gui/fox.jpg")

    // User editable settings.
    val forceGuiClosed = true

    val filepath = "textures/foxy_jumpscare/frame"
    val frameammount = 14
    var frames = emptyArray<Identifier>()


    var startTimeMil: Long = 0
    var jumpscaring = false

    override fun onInitializeClient() {

        // Actually Randomize when the jumpscare happens
        ClientTickEvents.END_CLIENT_TICK.register(ClientTickEvents.EndTick { client ->
            println("Tick")
            if ((1..200000).random() == 1) { // 1 in 10,000 Chance every second  (Hopefully my math is right)
                println("Tock")
                jumpscaring = true
            }
        })


        for (i in 1..<frameammount) {
            frames += Identifier("foxyjumpscare", "$filepath$i.png")
            MinecraftClient.getInstance().player?.sendMessage(Text.literal("Printing frame $i"), false)
        }

        HudRenderCallback.EVENT.register(HudRenderCallback { drawContext, tickDelta ->
            if (jumpscaring) {
                doJumpscare(drawContext, tickDelta)
            }
        })
    }

    private fun doJumpscare(context: DrawContext, tickDelta: Float) {
        val client = MinecraftClient.getInstance()


        // Get the display size.
        val textureWidth = client.window.scaledWidth
        val textureHeight = client.window.scaledHeight

        if (startTimeMil == 0L) {
            startTimeMil = System.currentTimeMillis()
            client.soundManager.play(
                PositionedSoundInstance.master(ModSounds.JUMPSCARE_EVENT, 1.0f)
            )
        }

        var elapsedSeconds = (System.currentTimeMillis() - startTimeMil) / 1000.0
        var frameToDraw = floor((elapsedSeconds * 20)).toInt()

        // Fallback if all the frames have played
        if (frameToDraw >= frames.size) {
            jumpscaring = false
            startTimeMil = 0L
            frameToDraw = 0
        }

        // If a gui menu is open, close it.
        if (forceGuiClosed) client.currentScreen?.close()

        context.drawTexture(
            frames[frameToDraw],
            0, 0,
            0f, 0f,
            textureWidth, textureHeight,
            textureWidth, textureHeight
        )

    }
}
