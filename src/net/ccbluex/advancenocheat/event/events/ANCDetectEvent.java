/**
 * 
 */
package net.ccbluex.advancenocheat.event.events;

import org.bukkit.entity.Player;

import net.ccbluex.advancenocheat.event.ANCEvent;
import net.ccbluex.advancenocheat.module.Module;
import net.ccbluex.advancenocheat.utils.Information;

/**
 * @author Izuna Seikatsu
 *
 */
public class ANCDetectEvent extends ANCEvent {
	
	private Player player;
	private Module module;
	private Information[] informations;
	
	/**
	 * 
	 */
	public ANCDetectEvent(Player player, Module module, Information... informations) {
		this.player = player;
		this.module = module;
		this.informations = informations;
	}
	
	/**
	 * @return the player
	 */
	public Player getPlayer() {
		return player;
	}
	
	/**
	 * @return the module
	 */
	public Module getModule() {
		return module;
	}
	
	/**
	 * @return the informations
	 */
	public Information[] getInformations() {
		return informations;
	}
}