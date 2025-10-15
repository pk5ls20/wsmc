package wsmc.mixin;

import net.minecraft.client.multiplayer.ClientPacketListener;
import net.minecraft.client.multiplayer.ServerData;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Redirect;

import static wsmc.utils.ServerDataPatcher.patchWsScheme;


@Mixin(targets = "xaero.hud.minimap.world.state.MinimapWorldStateUpdater", remap = false)
public abstract class MixinFuckedXaeroMinimapWorldStateUpdater {
    @Redirect(
            method = "getAutoRootContainerPath(I)Lxaero/hud/path/XaeroPath;",
            at = @At(
                    value = "INVOKE",
                    target = "Lnet/minecraft/client/multiplayer/ClientPacketListener;getServerData()Lnet/minecraft/client/multiplayer/ServerData;"
            ),
            require = 0
    )
    private ServerData wsmc$redirectGetServerData_Minimap(ClientPacketListener connection) {
        ServerData sd = connection.getServerData();
        return patchWsScheme("MixinXaeroMinimapWorldStateUpdater", sd);
    }
}
