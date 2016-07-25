/**
 * 
 */
package net.ccbluex.advancenocheat.module.modules;

import org.bukkit.Location;
import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.player.PlayerMoveEvent;
import org.inventivetalent.packetlistener.handler.PacketAbstract;

import net.ccbluex.advancenocheat.module.Module;
import net.ccbluex.advancenocheat.utils.Information;
import net.ccbluex.advancenocheat.utils.PlayerUtils;

/**
 * @author Izuna Seikatsu
 *
 */
public class AntiStep extends Module {
	
	/**
	 * 
	 */
	public AntiStep() {
		super("AntiStep", "Step(Fly, FastLadder)");
	}
	
	@EventHandler
	public void onMove(PlayerMoveEvent event) {
		Player player = event.getPlayer();
		
		if(isAllowed(player) || !isToggled())
			return;
		
		Location from = event.getFrom();
		Location to = event.getTo();
		
		double prevY = from.getY();
		double newY = to.getY();
		
		double distance = newY - prevY;
		
		if(distance == 1.0D) {
			event.setCancelled(true);
			PlayerUtils.detect(player, this, new Information("Step distance: " + distance));
		}
	}
	
	/* (non-Javadoc)
	 * @see net.ccbluex.advancenocheat.module.Module#onPacket(org.inventivetalent.packetlistener.handler.PacketAbstract)
	 */
	@Override
	public void onPacket(PacketAbstract packetAbstract) { }
}