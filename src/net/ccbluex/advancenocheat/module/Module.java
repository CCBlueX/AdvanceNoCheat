/**
 * 
 */
package net.ccbluex.advancenocheat.module;

import org.bukkit.configuration.file.FileConfiguration;
import org.bukkit.entity.Player;
import org.bukkit.event.Listener;
import org.inventivetalent.packetlistener.handler.PacketAbstract;

import net.ccbluex.advancenocheat.AdvanceNoCheat;

/**
 * @author Izuna Seikatsu
 *
 */
public abstract class Module implements Listener {
	
	private String name;
	private String hack;
	private boolean working;
	
	/**
	 * 
	 */
	public Module(String name, String hack) {
		this.name = name;
		this.hack = hack;
		this.working = true;
	}
	
	/**
	 * @return the name
	 */
	public String getName() {
		return name;
	}
	
	/**
	 * @return the hack
	 */
	public String getHack() {
		return hack;
	}
	
	/**
	 * @return
	 */
	public boolean isToggled() {
		return AdvanceNoCheat.advanceNoCheat.settingsConfiguration.getConfiguration().getString("modules." + getName() + ".toggled").equalsIgnoreCase("true");
	}
	
	/**
	 * @param working the working to set
	 */
	public void setWorking(boolean working) {
		this.working = working;
	}
	
	/**
	 * @return the working
	 */
	public boolean isWorking() {
		return working;
	}
	
	/**
	 * check is player allowed
	 * @param player
	 * @return
	 */
	public boolean isAllowed(Player player) {
		return player.hasPermission("ANC.bypass." + getName()) || player.hasPermission("ANC.admin");
	}
	
	public abstract void onPacket(PacketAbstract packetAbstract);
	
	public void onConfigInit(FileConfiguration configuration) {
		configuration.addDefault("modules." + getName() + ".toggled", true);
	}
}