package iamnotmega.ntmrw.handler;

import iamnotmega.ntmrw.lib.RefStrings;
import iamnotmega.ntmrw.main.MainRegistry;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.net.URL;
import java.util.ArrayList;
import java.util.List;

public class HTTPHandler {
	public static List<String> tipOfTheDay = new ArrayList();
	public static boolean updateAvailable = false;
	public static String versionNumber = "";
	
	public static void loadStats() {
		Thread versionChecker = new Thread("NTM Rewind Version Checker") {
			@Override
			public void run() {
				try {
					loadVersion();
					loadTips();
				} catch(IOException e) {
					MainRegistry.logger.logWarning("Version checker failed!");
				}
			}
		};
		
		versionChecker.start();
	}
	
	private static void loadVersion() throws IOException {
		URL github = new URL("https://raw.githubusercontent.com/iamnotmega/NTMRewind/master/src/main/java/iamnotmega/ntmrw/lib/RefStrings.java");
		BufferedReader in = new BufferedReader(new InputStreamReader(github.openStream()));
		
		MainRegistry.logger.logInfo("Searching for new versions...");
		String line;
		
		while ((line = in.readLine()) != null) {
			if (line.contains("String VERSION")) {
				int begin = line.indexOf('"');
				int end = line.lastIndexOf('"');
				
				String sub = line.substring(begin + 1, end);
				
				updateAvailable = !RefStrings.VERSION.equals(sub);
				versionNumber = sub;
				MainRegistry.logger.logInfo("Found version " + sub);
				
				if (updateAvailable) {
					MainRegistry.logger.logInfo("Update available!");
				} else {
					MainRegistry.logger.logInfo("Up to date.");
				}
				
				break;
			}
		}
		
		MainRegistry.logger.logInfo("Version checker ended.");
		in.close();
	}
	
	private static void loadTips() throws IOException {
		URL github = new URL("https://gist.githubusercontent.com/HbmMods/a03c66ba160184e12f43de826b30c096/raw/tip_of_the_day");
		BufferedReader in = new BufferedReader(new InputStreamReader(github.openStream()));
		
		String line;
		while((line = in.readLine()) != null) tipOfTheDay.add(line);
		in.close();
	}
}
