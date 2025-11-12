package de.hotkeyyy.instantServerSwitcher.client.mixin

import de.hotkeyyy.instantServerSwitcher.client.Server
import de.hotkeyyy.instantServerSwitcher.client.connection.ServerSwitcher
import de.hotkeyyy.instantServerSwitcher.client.logger
import de.hotkeyyy.instantServerSwitcher.client.settings.SettingsManager
import de.hotkeyyy.instantServerSwitcher.client.utils.toHostPortPair
import net.minecraft.client.network.ServerAddress
import net.minecraft.network.packet.s2c.common.DisconnectS2CPacket

object ClientCommandNetworkHandlerMixinImpl {

    fun onDisconnect(packet: DisconnectS2CPacket) {
        if (!SettingsManager.settings.useSwitchAsFallback) return
        val firstServer = SettingsManager.settings.firstServer.toHostPortPair()
        val firstPort = try {
            firstServer.second.toInt()
        } catch (_: NumberFormatException) {
            logger.error("Invalid Port for First Server")
            return
        }
        ServerSwitcher.switchTo(
            Server(
                ServerAddress(firstServer.first, firstPort), null
            ), false
        )
    }

}