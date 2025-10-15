package wsmc.neoforge;

import com.mojang.logging.LogUtils;
import net.neoforged.fml.common.Mod;
import org.slf4j.Logger;
import wsmc.WSMC;

@Mod(WSMC.MODID)
public class NeoforgeEntry {
	private static final Logger LOGGER = LogUtils.getLogger();

	public NeoforgeEntry() {
		String ts = null;
		try (var in = NeoforgeEntry.class.getResourceAsStream("/META-INF/MANIFEST.MF")) {
			if (in != null) {
				ts = new java.util.jar.Manifest(in).getMainAttributes().getValue("Implementation-Timestamp");
			}
		} catch (Exception ignored) {}
		LOGGER.info("Ciallo～(∠・ω< )⌒★! WSMC qwq builtAt={}", ts);
	}
}
