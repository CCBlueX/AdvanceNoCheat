/**
 * 
 */
package net.ccbluex.advancenocheat.utils;

import java.util.HashMap;

import org.bukkit.Bukkit;
import org.bukkit.Location;
import org.bukkit.Material;
import org.bukkit.block.Block;
import org.bukkit.block.BlockFace;
import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.player.PlayerMoveEvent;

import net.ccbluex.advancenocheat.AdvanceNoCheat;
import net.ccbluex.advancenocheat.event.events.ANCDetectEvent;
import net.ccbluex.advancenocheat.event.events.ANCKickEvent;
import net.ccbluex.advancenocheat.module.Module;

/**
 * @author Izuna Seikatsu
 *
 */
public class PlayerUtils implements Listener {
	
	static HashMap<String, Location> lastSafeLocation = new HashMap<>();

	/**
	 * Kick the player and call a KickEvent
	 * @param player
	 * @param module
	 */
	public static void kick(Player player, Module module) {
		player.kickPlayer(AdvanceNoCheat.PREFIX + "\nHACK DETECTED\n§7HACK§c: " + module.getHack());
		Bukkit.getPluginManager().callEvent(new ANCDetectEvent(player, module));
		Bukkit.getPluginManager().callEvent(new ANCKickEvent(player, module));
	}
	
	/**
	 * Call a detect event
	 * @param player
	 * @param module
	 */
	public static void detect(Player player, Module module, Information... informations) {
		Bukkit.getPluginManager().callEvent(new ANCDetectEvent(player, module, informations));
	}
	
	/**
	 * Teleport the player to the ground
	 * @param player
	 * @param lenght
	 */
	public static void teleportPlayerToGround(Player player, int lenght) {
		Location location = player.getLocation();
		for(int i = 0; i < lenght; i++) {
			Block block = location.subtract(0, i, 0).getBlock();
			if(block.getType() == Material.AIR) {
				player.teleport(block.getLocation());
			}else{
				return;
			}
		}
	}
	
	public static Location getLastSafeLocation(Player player) {
		return lastSafeLocation.get(player.getName());
	}
	
	@SuppressWarnings("deprecation")
	@EventHandler
	public void onMove(PlayerMoveEvent event) {
		Player player = event.getPlayer();
		Location location = player.getLocation();
		
		if(location.getBlock().getRelative(BlockFace.DOWN).getType() != Material.AIR && player.isOnGround()) {
			lastSafeLocation.put(player.getName(), new Location(location.getWorld(), location.getX(), location.getBlockY(), location.getZ()));
		}
	}
}