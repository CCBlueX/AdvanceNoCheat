/**
 * 
 */
package net.ccbluex.advancenocheat;

import java.io.File;

import org.bukkit.Bukkit;
import org.bukkit.plugin.java.JavaPlugin;

import net.ccbluex.advancenocheat.command.CommandManager;
import net.ccbluex.advancenocheat.config.configs.MessageConfiguration;
import net.ccbluex.advancenocheat.config.configs.SettingsConfiguration;
import net.ccbluex.advancenocheat.database.Database;
import net.ccbluex.advancenocheat.database.MySQL;
import net.ccbluex.advancenocheat.database.SQLite;
import net.ccbluex.advancenocheat.database.UserDatabase;
import net.ccbluex.advancenocheat.log.Logger;
import net.ccbluex.advancenocheat.module.ModuleManager;
import net.ccbluex.advancenocheat.utils.NetworkUtils;
import net.ccbluex.advancenocheat.utils.PlayerUtils;

/**
 * @author Izuna Seikatsu
 *
 */
public class AdvanceNoCheat extends JavaPlugin {
	
	public static AdvanceNoCheat advanceNoCheat;
	
	public static String NAME;
	public static String PREFIX;
	public static String FILEPATH;
	public static String SERVERVERSION;
	public static int PROTOCOLVERSION = 2;
	
	public CommandManager commandManager;
	public ModuleManager moduleManager;
	
	public SettingsConfiguration settingsConfiguration;
	public MessageConfiguration messageConfiguration;
	
	public Database database;
	public UserDatabase userDatabase;
	
	public Logger logger;
	
	public Thread checkVersion;
	
	/**
	 * 
	 */
	public AdvanceNoCheat() {
		AdvanceNoCheat.advanceNoCheat = this;
	}

	/* (non-Javadoc)
	 * @see org.bukkit.plugin.java.JavaPlugin#onEnable()
	 */
	@Override
	public void onEnable() {
		NAME = getDescription().getName();
		FILEPATH = "plugins/" + NAME + "/";
		SERVERVERSION = Bukkit.getServer().getClass().getPackage().getName().replace(".", ",").split(",")[3];
		System.out.println("[" + NAME + "] Das plugin wird gestartet.");
		/* Managers */
		commandManager = new CommandManager();
		moduleManager = new ModuleManager();
		/* Listeners */
		Bukkit.getPluginManager().registerEvents(new PlayerUtils(), this);
		/* Create plugin folder */
		new File(FILEPATH).mkdir();
		/* Configurations */
		settingsConfiguration = new SettingsConfiguration();
		messageConfiguration = new MessageConfiguration();
		PREFIX = messageConfiguration.getMessage("Prefix");
		/* User logger */
		logger = new Logger();
		/* DATABASE */
		if(settingsConfiguration.getConfiguration().getString("MySQL.enable").equalsIgnoreCase("true")) {
			database = new MySQL(settingsConfiguration.getConfiguration().getString("MySQL.host"), settingsConfiguration.getConfiguration().getString("MySQL.database"), settingsConfiguration.getConfiguration().getString("MySQL.username"), settingsConfiguration.getConfiguration().getString("MySQL.password"));
			database.openConnection();
		}else{
			database = new SQLite(FILEPATH + "ANC.db");
			database.openConnection();
		}
		userDatabase = new UserDatabase();
		System.out.println("[" + NAME + "] Das plugin wurde gestartet.");
		/* Check for updates */
		checkVersion = new Thread(new Runnable() {
			
			@Override
			public void run() {
				System.out.println("[" + NAME + "] Es wird nach Updates gesucht...");
				int newVersion = Integer.parseInt(NetworkUtils.readURL("https://raw.githubusercontent.com/CCBlueX/FileCloud/master/AdvanceNoCheat/update.txt"));
				if(newVersion > PROTOCOLVERSION)
					System.out.println("[" + NAME + "] Ein Update ist verfügbar.");
				else
					System.out.println("[" + NAME + "] Du hast die aktuellste Version");
			}
		}, NAME + " - Update check");
		checkVersion.start();
		super.onEnable();
	}
	
	/* (non-Javadoc)
	 * @see org.bukkit.plugin.java.JavaPlugin#onDisable()
	 */
	@SuppressWarnings("deprecation")
	@Override
	public void onDisable() {
		System.out.println("[" + NAME + "] Das plugin wird gestopt.");
		if(checkVersion != null) {
			checkVersion.stop();
			checkVersion = null;
		}
		commandManager = null;
		moduleManager = null;
		settingsConfiguration.save();
		settingsConfiguration = null;
		messageConfiguration.save();
		messageConfiguration = null;
		logger = null;
		database.closeConnection();
		database = null;
		userDatabase = null;
		System.out.println("[" + NAME + "] Das plugin wurde gestopt.");
		super.onDisable();
	}
}