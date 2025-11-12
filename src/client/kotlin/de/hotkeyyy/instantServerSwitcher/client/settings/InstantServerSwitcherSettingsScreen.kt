package de.hotkeyyy.instantServerSwitcher.client.settings

import de.hotkeyyy.instantServerSwitcher.client.utils.toHostPort
import net.minecraft.client.MinecraftClient
import net.minecraft.client.gui.DrawContext
import net.minecraft.client.gui.screen.Screen
import net.minecraft.client.gui.widget.CheckboxWidget
import net.minecraft.client.gui.widget.TextFieldWidget
import net.minecraft.client.gui.widget.TextWidget
import net.minecraft.text.Text

class InstantServerSwitcherConfigScreen(private val parent: Screen?) :
    Screen(Text.of("Instant Server Switcher Settings")) {

    private lateinit var useSwitchAsFallbackBox: CheckboxWidget
    private lateinit var fixedServersBox: CheckboxWidget
    private lateinit var firstServerText: TextWidget
    private lateinit var firstServerField: TextFieldWidget
    private lateinit var secondServerText: TextWidget
    private lateinit var secondServerField: TextFieldWidget

    override fun init() {
        val settings = SettingsManager.settings
        val centerX = width / 2
        var y = height / 4

        // Checkboxes
        useSwitchAsFallbackBox = CheckboxWidget.builder(
            Text.literal("Use Server Switch as Fallback"), MinecraftClient.getInstance().textRenderer
        ).pos(centerX - 100, y).maxWidth(200).checked(settings.useSwitchAsFallback).build()
        addDrawableChild(useSwitchAsFallbackBox)
        y += 25

        fixedServersBox = CheckboxWidget.builder(
            Text.literal("Use fixed Servers"), MinecraftClient.getInstance().textRenderer
        ).pos(centerX - 100, y).maxWidth(200).checked(settings.fixedServers).build()
        addDrawableChild(fixedServersBox)
        y += 30

        // Textfields

        firstServerText = TextWidget(centerX - 100, y, 200, 20, Text.literal("First Server Address:"), textRenderer)
        addDrawableChild(firstServerText)
        y += 25

        firstServerField = TextFieldWidget(textRenderer, centerX - 100, y, 200, 20, Text.of("First Server"))
        firstServerField.setPlaceholder(Text.literal("First Server"))
        firstServerField.text = settings.firstServer
        addDrawableChild(firstServerField)
        y += 25

        secondServerText = TextWidget(centerX - 100, y, 200, 20, Text.literal("Second Server Address:"), textRenderer)
        addDrawableChild(secondServerText)
        y += 25

        secondServerField = TextFieldWidget(textRenderer, centerX - 100, y, 200, 20, Text.of("Second Server"))
        secondServerField.setPlaceholder(Text.literal("Second Server"))
        secondServerField.text = settings.secondServer
        addDrawableChild(secondServerField)
    }

    override fun close() {
        saveSettings()
        client?.setScreen(parent)
    }

    private fun saveSettings() {
        SettingsManager.settings = InstantServerSwitcherSettings(
            useSwitchAsFallback = useSwitchAsFallbackBox.isChecked,
            fixedServers = fixedServersBox.isChecked,
            firstServer = firstServerField.text.toHostPort(),
            secondServer = secondServerField.text.toHostPort()
        )
    }

    override fun render(context: DrawContext, mouseX: Int, mouseY: Int, delta: Float) {
        super.render(context, mouseX, mouseY, delta)
        context.drawCenteredTextWithShadow(textRenderer, title, width / 2, height / 8, 0xFFFFFF)
    }
}
