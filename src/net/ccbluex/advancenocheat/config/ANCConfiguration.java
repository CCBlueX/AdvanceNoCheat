/**
 * 
 */
package net.ccbluex.advancenocheat.config;

import java.io.File;
import java.io.IOException;

import org.bukkit.configuration.InvalidConfigurationException;
import org.bukkit.configuration.file.FileConfiguration;
import org.bukkit.configuration.file.YamlConfiguration;

/**
 * @author Izuna Seikatsu
 *
 */
public class ANCConfiguration {

	private File file;
	private FileConfiguration configuration;
	
	/**
	 * 
	 */
	public ANCConfiguration(String path) {
		this.file = new File(path);
		configuration = YamlConfiguration.loadConfiguration(file);
	}
	
	/**
	 * 
	 */
	public ANCConfiguration(File file) {
		this.file = file;
		if(!file.exists()) {
			try{
				file.createNewFile();
			}catch(IOException e) {
				e.printStackTrace();
			}
		}
		configuration = YamlConfiguration.loadConfiguration(file);
	}
	
	/**
	 * @return the configuration
	 */
	public FileConfiguration getConfiguration() {
		return configuration;
	}
	
	/**
	 * @return the file
	 */
	public File getFile() {
		return file;
	}
	
	/**
	 * Save the configuration
	 */
	public void save() {
		try{
			configuration.save(file);
		}catch(IOException exception) {
			exception.printStackTrace();
		}
	}
	
	/**
	 * Reload the configuration
	 */
	public void reload() {
		try{
			configuration.load(file);
		}catch(IOException exception) {
			exception.printStackTrace();
		}catch(InvalidConfigurationException e) {
			e.printStackTrace();
		}
	}
}