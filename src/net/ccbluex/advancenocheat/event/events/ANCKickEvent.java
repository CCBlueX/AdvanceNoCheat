/**
 * 
 */
package net.ccbluex.advancenocheat.event.events;

import org.bukkit.entity.Player;

import net.ccbluex.advancenocheat.event.ANCEvent;
import net.ccbluex.advancenocheat.module.Module;

/**
 * @author Izuna Seikatsu
 *
 */
public class ANCKickEvent extends ANCEvent {
	
	private Player player;
	private Module module;
	
	/**
	 * 
	 */
	public ANCKickEvent(Player player, Module module) {
		this.player = player;
		this.module = module;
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
}