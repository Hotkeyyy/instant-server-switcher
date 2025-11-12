package de.hotkeyyy.instantServerSwitcher.mixin.client;

import de.hotkeyyy.instantServerSwitcher.client.Server;
import de.hotkeyyy.instantServerSwitcher.client.ValueHolder;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.gui.screen.multiplayer.ConnectScreen;
import net.minecraft.client.network.CookieStorage;
import net.minecraft.client.network.ServerAddress;
import net.minecraft.client.network.ServerInfo;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(ConnectScreen.class)
public class ConnectScreenMixin {

    @Inject(method = "connect(Lnet/minecraft/client/MinecraftClient;Lnet/minecraft/client/network/ServerAddress;Lnet/minecraft/client/network/ServerInfo;Lnet/minecraft/client/network/CookieStorage;)V", at = @At("RETURN"))
    public void onConnect(MinecraftClient client, ServerAddress address, ServerInfo info, CookieStorage cookieStorage, CallbackInfo ci) {
        if (ValueHolder.INSTANCE.getServers().stream().filter(server -> server.getServerAddress().getAddress().equals(address.getAddress())).toList().isEmpty()) {
            ValueHolder.INSTANCE.getServers().add(new Server(address, info));
            if (ValueHolder.INSTANCE.getServers().size() <= 2) return;
            ValueHolder.INSTANCE.getServers().removeFirst();
        }
    }

}
