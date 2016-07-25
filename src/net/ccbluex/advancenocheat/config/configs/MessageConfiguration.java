/**
 * 
 */
package net.ccbluex.advancenocheat.config.configs;

import java.io.File;

import org.bukkit.ChatColor;
import org.bukkit.configuration.file.FileConfiguration;

import net.ccbluex.advancenocheat.AdvanceNoCheat;
import net.ccbluex.advancenocheat.config.ANCConfiguration;
import net.ccbluex.advancenocheat.utils.Format;

/**
 * @author Izuna Seikatsu
 *
 */
public class MessageConfiguration extends ANCConfiguration {
	
	/**
	 * 
	 */
	public MessageConfiguration() {
		super(new File(AdvanceNoCheat.FILEPATH, "messages.yml"));
		init();
	}

	/**
	 * 
	 */
	private void init() {
		FileConfiguration configuration = getConfiguration();
		configuration.addDefault("Prefix", "&7[&cANC&7] &c");
		configuration.addDefault("NoPermissions", "You don't have permmission to execute this command.");
		configuration.addDefault("StartReloadingConfigs", "Reloading configurations... Please wait.");
		configuration.addDefault("StopReloadingConfigs", "Successfully reloaded configurations.");
		configuration.addDefault("YouMustBeAPlayer", "You have to be a player.");
		configuration.addDefault("PlayerNotFound", "Player {player} not found.");
		configuration.addDefault("OpenMenu", "Successfully opened menu");
		configuration.addDefault("AdsNotAllowed", "Advertising is forbidden. Please stop.");
		configuration.addDefault("Playerstriedmakeadvertising", "Player {player} tried advertising.");
		configuration.addDefault("DetectMessage", "Detected: Player: {player} | Module: {module} | Hack: {hack} | " + "Health: {health} | Onground: {onground}");
		configuration.options().copyDefaults(true);
		save();
	}
	
	public String getMessage(String key, Format... formats) {
		String message = getConfiguration().getString(key);
		for(Format format : formats)
			if(message.contains(format.getKey()))
				message = message.replace(format.getKey(), format.getOutput());
		return ChatColor.translateAlternateColorCodes('&', message);
	}
}