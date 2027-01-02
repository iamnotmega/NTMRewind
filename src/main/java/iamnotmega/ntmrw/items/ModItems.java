package iamnotmega.ntmrw.items;

import cpw.mods.fml.common.registry.GameRegistry;
import iamnotmega.ntmrw.lib.RefStrings;
import net.minecraft.creativetab.CreativeTabs;
import net.minecraft.item.Item;

import java.util.HashSet;

public class ModItems {
	public static HashSet<Item> excludeNEI = new HashSet();
	
	public static void mainRegistry() {
		initializeItem();
		registerItem();
	}
	
	public static Item niter;
	
	public static void initializeItem() {
		niter = new Item(0).setUnlocalizedName("niter").setCreativeTab(CreativeTabs.tabMaterials).setTextureName(RefStrings.MODID + ":salpeter");
	}
	
	public static void registerItem() {
		GameRegistry.registerItem(niter, niter.getUnlocalizedName());
	}
}
