package iamnotmega.ntmrw.main;

import cpw.mods.fml.common.Mod;
import iamnotmega.ntmrw.lib.RefStrings;
import net.minecraft.logging.LogAgent;

@Mod(modid = RefStrings.MODID, name = RefStrings.NAME, version = RefStrings.VERSION)
public class MainRegistry {
	public static LogAgent logger = new LogAgent("NTMRewind", "NTMRewind", "NTMRewind");

	public MainRegistry() {
		logger.logInfo("Successfully loaded mod");
	}
}
