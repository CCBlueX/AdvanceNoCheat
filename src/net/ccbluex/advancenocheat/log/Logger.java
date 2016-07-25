/**
 * 
 */
package net.ccbluex.advancenocheat.log;

import java.io.File;
import java.io.FileWriter;
import java.io.IOException;

import org.bukkit.Bukkit;
import org.bukkit.configuration.file.FileConfiguration;
import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;

import net.ccbluex.advancenocheat.AdvanceNoCheat;
import net.ccbluex.advancenocheat.event.events.ANCDetectEvent;
import net.ccbluex.advancenocheat.event.events.ANCKickEvent;
import net.ccbluex.advancenocheat.module.Module;
import net.ccbluex.advancenocheat.utils.Format;
import net.ccbluex.advancenocheat.utils.Information;

/**
 * @author Izuna Seikatsu
 *
 */
public class Logger implements Listener {
	
	/**
	 * 
	 */
	public Logger() {
		Bukkit.getPluginManager().registerEvents(this, AdvanceNoCheat.advanceNoCheat);
		try{
			File logFile = new File(AdvanceNoCheat.FILEPATH, AdvanceNoCheat.advanceNoCheat.settingsConfiguration.getConfiguration().getString("Logger.file.filename"));
			if(!logFile.exists())
				logFile.createNewFile();
		}catch(IOException e) {
			e.printStackTrace();
		}
	}
	
	@EventHandler
	public void onDetect(ANCDetectEvent event) {
		Player player = event.getPlayer();
		final Module module = event.getModule();
		Information[] informations = event.getInformations();
		
		@SuppressWarnings("deprecation")
		String message = AdvanceNoCheat.PREFIX + AdvanceNoCheat.advanceNoCheat.messageConfiguration.getMessage("DetectMessage", new Format("{player}", player.getName()), new Format("{module}", module.getName()), new Format("{hack}", module.getHack()), new Format("{health}", String.valueOf(player.getHealth())), new Format("{onground}", String.valueOf(player.isOnGround())));
		for(Information information : informations)
			message += " | " + information.getInfo();
		
		log(message);
	}
	
	@EventHandler
	public void onKick(ANCKickEvent event) { }
	
	public void log(String message) {
		FileConfiguration settings = AdvanceNoCheat.advanceNoCheat.settingsConfiguration.getConfiguration();
		
		if(settings.getString("Logger.ingamechat.active").equalsIgnoreCase("true")) {
			for(final Player player2 : Bukkit.getOnlinePlayers()) {
				if(player2.hasPermission("ANC.logger") || player2.hasPermission("ANC.admin")) {
					player2.sendMessage(message);
				}
			}
		}
		if(settings.getString("Logger.console.active").equalsIgnoreCase("true"))
			System.out.println(message);
		
		if(settings.getString("Logger.file.active").equalsIgnoreCase("true")) {
			try{
				File logFile = new File(AdvanceNoCheat.FILEPATH, settings.getString("Logger.file.filename"));
				if(!logFile.exists())
					logFile.createNewFile();
				FileWriter fileWriter = new FileWriter(logFile, true);
				fileWriter.write(message + "\n");
				fileWriter.flush();
				fileWriter.close();
			}catch(IOException e) {
				e.printStackTrace();
				System.err.println(AdvanceNoCheat.PREFIX + "Es konnt nicht in die Log datei geschrieben werden.");
			}
		}
	}
}