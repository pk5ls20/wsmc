package wsmc.mixin;

import net.minecraft.client.multiplayer.ClientPacketListener;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import net.minecraft.client.multiplayer.ServerData;
import org.spongepowered.asm.mixin.injection.Redirect;

import static wsmc.utils.ServerDataPatcher.patchWsScheme;


@Mixin(targets = "xaero.map.MapProcessor", remap = false)
public abstract class MixinFuckedXaeroMap {
    @Redirect(
            method = "getMainId(ILnet/minecraft/client/multiplayer/ClientPacketListener;)Ljava/lang/String;",
            at = @At(
                    value = "INVOKE",
                    target = "Lnet/minecraft/client/multiplayer/ClientPacketListener;getServerData()Lnet/minecraft/client/multiplayer/ServerData;"
            ),
            require = 0
    )
    private ServerData wsmc$redirectGetServerData(ClientPacketListener connection) {
        ServerData sd = connection.getServerData();
        return patchWsScheme("MixinFuckedXaeroMap", sd);
    }
}
