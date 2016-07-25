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
		configuration.addDefault("NoPermissions", "Du hast keine berechtigung diesen Befehl auszuführen.");
		configuration.addDefault("StartReloadingConfigs", "Die Konfigurationen werden neu geladen... Bitte warten.");
		configuration.addDefault("StopReloadingConfigs", "Die Konfigurationen wurden erfolgreich neugeladen.");
		configuration.addDefault("YouMustBeAPlayer", "Du musst ein Spieler sein.");
		configuration.addDefault("PlayerNotFound", "Der Spieler mit dem Namen {player} wurde nicht gefunden.");
		configuration.addDefault("OpenMenu", "Das Menü wurde erfolgreich geöffnet.");
		configuration.addDefault("AdsNotAllowed", "Werbung ist nicht erlaubt. Bitte unterlasse das.");
		configuration.addDefault("Playerstriedmakeadvertising", "Spieler {player} hat versucht Werbung zu machen.");
		configuration.addDefault("DetectMessage", "Erkannt: Spieler: {player} | Modul: {module} | Hack: {hack} | " + "Leben: {health} | Auf dem Boden: {onground}");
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