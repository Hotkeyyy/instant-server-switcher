package de.hotkeyyy.instantServerSwitcher.client.connection

import de.hotkeyyy.instantServerSwitcher.client.Server
import net.minecraft.client.MinecraftClient
import net.minecraft.client.gui.screen.TitleScreen
import net.minecraft.client.gui.screen.multiplayer.ConnectScreen
import net.minecraft.client.gui.screen.multiplayer.MultiplayerScreen
import net.minecraft.client.network.ServerInfo
import net.minecraft.client.world.ClientWorld

object ServerSwitcher {
    private val client = MinecraftClient.getInstance()
    fun switchTo(server: Server, disconnect: Boolean = true) {
        if (disconnect) {
            if (client.world != null) client.world!!.disconnect(ClientWorld.QUITTING_MULTIPLAYER_TEXT)
            client.disconnect(MultiplayerScreen(TitleScreen(false)), false)
        }
        MinecraftClient.getInstance().execute {
            ConnectScreen.connect(
                client.currentScreen,
                client,
                server.serverAddress,
                server.serverInfo ?: ServerInfo(null, server.serverAddress.address, ServerInfo.ServerType.OTHER),
                false,
                null
            )
        }
    }

}