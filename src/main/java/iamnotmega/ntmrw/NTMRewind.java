package iamnotmega.ntmrw;

import cpw.mods.fml.common.Mod;
import iamnotmega.ntmrw.lib.RefStrings;
import net.minecraft.logging.LogAgent;

@Mod(modid = RefStrings.MODID, name = RefStrings.NAME, version = RefStrings.VERSION)
public class NTMRewind {
	LogAgent LOGGER = new LogAgent("NTMRewind", "NTMRewind", "NTMRewind");

	public NTMRewind() {
		LOGGER.logInfo("Successfully loaded mod NTMRewind");
	}
}
