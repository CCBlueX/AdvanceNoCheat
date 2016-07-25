/**
 * 
 */
package net.ccbluex.advancenocheat.config.configs;

import java.io.File;

import org.bukkit.configuration.file.FileConfiguration;

import net.ccbluex.advancenocheat.AdvanceNoCheat;
import net.ccbluex.advancenocheat.config.ANCConfiguration;
import net.ccbluex.advancenocheat.module.Module;

/**
 * @author Izuna Seikatsu
 *
 */
public class SettingsConfiguration extends ANCConfiguration {

	/**
	 * @param file
	 */
	public SettingsConfiguration() {
		super(new File(AdvanceNoCheat.FILEPATH, "settings.yml"));
		init();
	}

	/**
	 * 
	 */
	private void init() {
		FileConfiguration configuration = getConfiguration();
		configuration.addDefault("MySQL.enable", false);
		configuration.addDefault("MySQL.host", "localhost:3306");
		configuration.addDefault("MySQL.database", "");
		configuration.addDefault("MySQL.user", "root");
		configuration.addDefault("MySQL.password", "root");
		configuration.addDefault("Logger.console.active", true);
		configuration.addDefault("Logger.ingamechat.active", true);
		configuration.addDefault("Logger.file.active", true);
		configuration.addDefault("Logger.file.filename", "advancenocheat.log");
		for(Module module : AdvanceNoCheat.advanceNoCheat.moduleManager.modules)
			module.onConfigInit(configuration);
		configuration.options().copyDefaults(true);
		save();
	}
}