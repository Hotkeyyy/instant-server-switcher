package de.hotkeyyy.instantServerSwitcher.client.utils

fun String.toHostPort(): String {
    val trimmed = this.trim()
    if (trimmed.isEmpty()) return ""
    val host = trimmed.substringBefore(":")
    val port = trimmed.substringAfter(":", "25565")
    return "$host:$port"
}

fun String.toHostPortPair(): Pair<String, String> {
    val hostPort = this.toHostPort().split(":")
    val host = hostPort.first()
    val port = hostPort.last()
    return host to port
}