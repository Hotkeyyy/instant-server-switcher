package de.hotkeyyy.instantServerSwitcher.client

import de.hotkeyyy.instantServerSwitcher.client.connection.ServerSwitcher
import de.hotkeyyy.instantServerSwitcher.client.settings.SettingsManager
import de.hotkeyyy.instantServerSwitcher.client.utils.toHostPortPair
import net.fabricmc.api.ClientModInitializer
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientTickEvents
import net.fabricmc.fabric.api.client.keybinding.v1.KeyBindingHelper
import net.minecraft.client.MinecraftClient
import net.minecraft.client.gui.screen.SplashOverlay
import net.minecraft.client.network.ServerAddress
import net.minecraft.client.option.KeyBinding
import net.minecraft.client.util.InputUtil
import net.minecraft.util.Identifier
import org.lwjgl.glfw.GLFW
import org.slf4j.LoggerFactory

val logger = LoggerFactory.getLogger("InstantServerSwitcher")

class InstantServerSwitcherClient : ClientModInitializer {
    val client = MinecraftClient.getInstance()
    override fun onInitializeClient() {
        val switchServerBinding = KeyBindingHelper.registerKeyBinding(
            KeyBinding(
                "Switch Server",
                InputUtil.Type.KEYSYM,
                GLFW.GLFW_KEY_APOSTROPHE, // 'Ü' key
                KeyBinding.Category.create(Identifier.of("instant-server-switcher", "Instant Server Switcher"))
            )
        )

        SettingsManager.init()

        ClientTickEvents.END_CLIENT_TICK.register {
            while (switchServerBinding.wasPressed()) {
                if (client.overlay is SplashOverlay) continue
                val currentServer = client.currentServerEntry ?: continue
                if (SettingsManager.settings.fixedServers) {

                    val firstServer = SettingsManager.settings.firstServer.toHostPortPair()
                    val secondServer = SettingsManager.settings.secondServer.toHostPortPair()
                    val currentServerPair = currentServer.address.toHostPortPair()
                    val firstPort = try {
                        firstServer.second.toInt()
                    } catch (_: NumberFormatException) {
                        logger.error("Invalid Port for First Server")
                        continue
                    }
                    val secondPort = try {
                        secondServer.second.toInt()
                    } catch (_: NumberFormatException) {
                        logger.error("Invalid Port for Second Server")
                        continue
                    }
                    if (currentServerPair == firstServer) {

                        ServerSwitcher.switchTo(
                            Server(
                                ServerAddress(
                                    secondServer.first,
                                    secondPort
                                ),
                                null
                            )
                        )

                    } else {
                        ServerSwitcher.switchTo(
                            Server(
                                ServerAddress(
                                    firstServer.first,
                                    firstPort
                                ),
                                null
                            )
                        )
                    }

                    continue
                }
                if (ValueHolder.servers.size == 2) {
                    val targetServer =
                        ValueHolder.servers.first { !it.serverInfo?.address.equals(currentServer.address) }
                    ServerSwitcher.switchTo(targetServer)
                }
            }

        }
    }
}
