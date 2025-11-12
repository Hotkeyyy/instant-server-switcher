package de.hotkeyyy.instantServerSwitcher.client

import net.minecraft.client.network.ServerAddress
import net.minecraft.client.network.ServerInfo

object ValueHolder {
    val servers = mutableListOf<Server>()

}

data class Server(val serverAddress: ServerAddress, val serverInfo: ServerInfo?)