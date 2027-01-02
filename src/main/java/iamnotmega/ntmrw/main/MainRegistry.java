package iamnotmega.ntmrw.main;

import cpw.mods.fml.common.Mod;
import cpw.mods.fml.common.event.FMLPreInitializationEvent;
import iamnotmega.ntmrw.handler.HTTPHandler;
import iamnotmega.ntmrw.items.ModItems;
import iamnotmega.ntmrw.lib.RefStrings;
import net.minecraft.logging.LogAgent;

@Mod(modid = RefStrings.MODID, name = RefStrings.NAME, version = RefStrings.VERSION)
public class MainRegistry {
	public static LogAgent logger = new LogAgent("NTMRewind", "NTMRewind", "NTMRewind");
    
	@Mod.EventHandler
	public void PreLoad(FMLPreInitializationEvent PreEvent) {
		logger.logInfo("The logger finally works again!");

		ModItems.mainRegistry();
		HTTPHandler.loadStats();
	}
}
