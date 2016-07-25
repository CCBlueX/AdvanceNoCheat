/**
 * 
 */
package net.ccbluex.advancenocheat.module.modules;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

import org.bukkit.Bukkit;
import org.bukkit.Location;
import org.bukkit.Material;
import org.bukkit.block.Block;
import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.player.PlayerMoveEvent;
import org.inventivetalent.packetlistener.handler.PacketAbstract;

import net.ccbluex.advancenocheat.AdvanceNoCheat;
import net.ccbluex.advancenocheat.module.Module;
import net.ccbluex.advancenocheat.utils.PlayerUtils;

/**
 * @author Izuna Seikatsu
 *
 */
public class AntiNoFall extends Module {
	
	private HashMap<String, Double> falling = new HashMap<>();
	private HashMap<String, Location> fallingLoc = new HashMap<>();
	
	private List<String> cancel = new ArrayList<>();
	
	/**
	 * 
	 */
	public AntiNoFall() {
		super("AntiNoFall", "NoFall");
	}
	
	@SuppressWarnings("deprecation")
	@EventHandler
	public void onMove(PlayerMoveEvent event) {
		final Player player = event.getPlayer();
		
		if(isAllowed(player) || !isToggled())
			return;
		
		if(player.getFallDistance() > 1.5D && !this.falling.containsKey(player.getName())) {
			this.falling.put(player.getName(), player.getHealth());
			this.fallingLoc.put(player.getName(), player.getLocation());
		}
		
		Block block = player.getLocation().getBlock();
		Block block2 = player.getLocation().getBlock().getRelative(0, -1, 0);
		
		if(cancel.contains(player.getName()))
			cancel.remove(player.getName());
		
		if(block2.getType() == Material.WEB || block2.getType() == Material.SLIME_BLOCK || block.getType() == Material.WATER || block.getType() == Material.STATIONARY_WATER || block.getType() == Material.VINE || block.getType() == Material.LADDER)
			cancel.add(player.getName());
		
		if(this.falling.containsKey(player.getName()) && player.isOnGround() && block.getType() != Material.AIR) {
			Bukkit.getScheduler().runTaskLater(AdvanceNoCheat.advanceNoCheat, new Runnable() {

				@Override
				public void run() {
					if(cancel.contains(player.getName())) {
						cancel.remove(player.getName());
						return;
					}
					
					if(falling.containsKey(player.getName()) && player.getHealth() == falling.get(player.getName())) {
						if(((Location)fallingLoc.get(player.getName())).getY() - player.getLocation().getY() > 4.0D)
							PlayerUtils.kick(player, AntiNoFall.this);
						falling.remove(player.getName());
					}else{
						falling.remove(player.getName());
					}
				}
			}, 2L);
		}
	}
	
	/* (non-Javadoc)
	 * @see net.ccbluex.advancenocheat.module.Module#onPacket(org.inventivetalent.packetlistener.handler.PacketAbstract)
	 */
	@Override
	public void onPacket(PacketAbstract packetAbstract) { }
}