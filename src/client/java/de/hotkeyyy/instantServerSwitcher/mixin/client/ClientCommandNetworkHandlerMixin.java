package de.hotkeyyy.instantServerSwitcher.mixin.client;

import de.hotkeyyy.instantServerSwitcher.client.mixin.ClientCommandNetworkHandlerMixinImpl;
import net.minecraft.network.packet.s2c.common.DisconnectS2CPacket;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(net.minecraft.client.network.ClientCommonNetworkHandler.class)
public class ClientCommandNetworkHandlerMixin {

    @Inject(at = @At("RETURN"), method = "onDisconnect")
    public void onOnDisconnect(DisconnectS2CPacket packet, CallbackInfo ci) {
        ClientCommandNetworkHandlerMixinImpl.INSTANCE.onDisconnect(packet);
    }

}
