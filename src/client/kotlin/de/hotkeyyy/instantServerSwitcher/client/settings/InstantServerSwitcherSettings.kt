package de.hotkeyyy.instantServerSwitcher.client.settings

import kotlinx.serialization.Serializable
import kotlinx.serialization.json.Json
import net.minecraft.client.MinecraftClient
import java.io.File

object SettingsManager {
    private val json = Json {
        prettyPrint = true
        ignoreUnknownKeys = true
        encodeDefaults = true
    }

    private val configFile: File by lazy {
        val dir = MinecraftClient.getInstance().runDirectory
        File(dir, "config/instant_server_switcher.json")
    }

    var settings: InstantServerSwitcherSettings = InstantServerSwitcherSettings()
        set(value) {
            field = value
            saveConfig(value)
        }

    fun init() {
        settings = loadConfig()
    }

    private fun loadConfig(): InstantServerSwitcherSettings {
        return try {
            if (configFile.exists()) {
                json.decodeFromString(
                    InstantServerSwitcherSettings.serializer(), configFile.readText()
                )
            } else {
                val defaults = InstantServerSwitcherSettings()
                saveConfig(defaults)
                defaults
            }
        } catch (e: Exception) {
            e.printStackTrace()
            val defaults = InstantServerSwitcherSettings()
            saveConfig(defaults)
            defaults
        }
    }

    private fun saveConfig(settings: InstantServerSwitcherSettings) {
        try {
            configFile.parentFile?.mkdirs()
            configFile.writeText(
                json.encodeToString(
                    InstantServerSwitcherSettings.serializer(), settings
                )
            )
        } catch (e: Exception) {
            e.printStackTrace()
        }
    }
}

@Serializable
data class InstantServerSwitcherSettings(
    val useSwitchAsFallback: Boolean = false,
    val fixedServers: Boolean = false,
    val firstServer: String = "",
    val secondServer: String = ""
)
