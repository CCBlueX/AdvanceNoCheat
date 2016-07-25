/**
 * 
 */
package net.ccbluex.advancenocheat.event;

import org.bukkit.event.Event;
import org.bukkit.event.HandlerList;

/**
 * @author Izuna Seikatsu
 *
 */
public class ANCEvent extends Event {
	
	private static final HandlerList handlers = new HandlerList();

	/* (non-Javadoc)
	 * @see org.bukkit.event.Event#getHandlers()
	 */
	@Override
	public HandlerList getHandlers() {
		return handlers;
	}

	public static HandlerList getHandlerList() {
		return handlers;
	}
}