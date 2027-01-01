package iamnotmega.ntmrw;

import cpw.mods.fml.common.Mod;
import iamnotmega.ntmrw.lib.RefStrings;
import net.minecraft.logging.LogAgent;

@Mod(modid = RefStrings.MODID, name = RefStrings.NAME, version = RefStrings.VERSION)
public class NTMRewind {
	// Create a LogAgent named LOGGER
	LogAgent LOGGER = new LogAgent("NTMRewind", "NTMRewind", "NTMRewind");

	// Define the main function
	public NTMRewind() {
		// Log some messages
		LOGGER.logInfo("Hello from the NTMRewind mod!");
		LOGGER.logInfo("This is a second line.");
	}
}
