package wsmc.utils;

import com.mojang.logging.LogUtils;
import net.minecraft.client.multiplayer.ServerData;
import org.slf4j.Logger;

public final class ServerDataPatcher {
    private static final Logger LOGGER = LogUtils.getLogger();

    private ServerDataPatcher() {}

    public static ServerData patchWsScheme(String prefix, ServerData sd) {
        if (sd == null || sd.isRealm()) {
            LOGGER.info("[{}] ServerData is null or isRealm, skip it...", prefix);
            return sd;
        }
        if (sd.ip.startsWith("ws://") || sd.ip.startsWith("wss://")) {
            sd.ip = sd.ip.replaceFirst("^(?i)wss?://", "");
            LOGGER.info("[{}] fxxk Xaero map! ip became {}", prefix, sd.ip);
        } else {
            LOGGER.info("[{}] ip = {}, so don't need patch...", prefix, sd.ip);
        }
        return sd;
    }
}
