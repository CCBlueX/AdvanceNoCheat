/**
 * 
 */
package net.ccbluex.advancenocheat.module.modules;

import java.util.HashMap;
import java.util.Iterator;

import org.bukkit.Location;
import org.bukkit.Material;
import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.player.PlayerMoveEvent;
import org.inventivetalent.packetlistener.handler.PacketAbstract;

import net.ccbluex.advancenocheat.module.Module;
import net.ccbluex.advancenocheat.utils.PlayerUtils;

/**
 * @author Izuna Seikatsu
 *
 */
public class AntiLiquidWalk extends Module {
	
	private HashMap<Integer, Material> locations = new HashMap<>();
	
	/**
	 * 
	 */
	public AntiLiquidWalk() {
		super("AntiLiquidWalk", "LiquidWalk");
	}
	
	@SuppressWarnings("deprecation")
	@EventHandler
	public void onMove(PlayerMoveEvent event) {
		Player player = event.getPlayer();
		
		if(!isToggled())
			return;
		
		if(isAllowed(player))
			return;
		
		if(player.isFlying())
			return;
		
		Material loc1 = event.getFrom().getBlock().getRelative(0, -1, 0).getType();
		Material loc2 = event.getTo().getBlock().getRelative(0, -1, 0).getType();
		if((loc1 == Material.WATER && loc2 == Material.WATER) || (loc1 == Material.STATIONARY_WATER && loc2 == Material.STATIONARY_WATER)) {
			Material l = event.getFrom().getBlock().getType();
			Material l1 = event.getFrom().getBlock().getRelative(1, 0, 0).getType();
			Material l2 = event.getFrom().getBlock().getRelative(-1, 0, 0).getType();
			Material l3 = event.getFrom().getBlock().getRelative(0, 0, 1).getType();
			Material l4 = event.getFrom().getBlock().getRelative(0, 0, -1).getType();
			Material l5 = event.getFrom().getBlock().getRelative(1, 0, 1).getType();
			Material l6 = event.getFrom().getBlock().getRelative(-1, 0, -1).getType();
			Material l7 = event.getFrom().getBlock().getRelative(-1, 0, 1).getType();
			Material l8 = event.getFrom().getBlock().getRelative(1, 0, -1).getType();
			if(l == Material.WATER_LILY || l1 == Material.WATER_LILY || l2 == Material.WATER_LILY || l3 == Material.WATER_LILY || l4 == Material.WATER_LILY || l5 == Material.WATER_LILY || l6 == Material.WATER_LILY || l7 == Material.WATER_LILY || l8 == Material.WATER_LILY)
				return;
			
			if(!player.isInsideVehicle() && player.isOnGround() && isOnWater(player.getLocation().getBlock().getRelative(0, -1, 0).getLocation())) {
				PlayerUtils.detect(player, this);
				event.setCancelled(true);
			}
		}
	}
	
	public boolean isOnWater(Location location) {
		Location l = location.getBlock().getLocation();
		Location l1 = location.getBlock().getRelative(1, 0, 0).getLocation();
		Location l2 = location.getBlock().getRelative(-1, 0, 0).getLocation();
		Location l3 = location.getBlock().getRelative(0, 0, 1).getLocation();
		Location l4 = location.getBlock().getRelative(0, 0, -1).getLocation();
		Location l5 = location.getBlock().getRelative(1, 0, 1).getLocation();
		Location l6 = location.getBlock().getRelative(-1, 0, -1).getLocation();
		Location l7 = location.getBlock().getRelative(-1, 0, 1).getLocation();
		Location l8 = location.getBlock().getRelative(1, 0, -1).getLocation();
		
		this.locations.put(Integer.valueOf(0), l.getBlock().getType());
		this.locations.put(Integer.valueOf(1), l1.getBlock().getType());
		this.locations.put(Integer.valueOf(2), l2.getBlock().getType());
		this.locations.put(Integer.valueOf(3), l3.getBlock().getType());
		this.locations.put(Integer.valueOf(4), l4.getBlock().getType());
		this.locations.put(Integer.valueOf(5), l5.getBlock().getType());
		this.locations.put(Integer.valueOf(6), l6.getBlock().getType());
		this.locations.put(Integer.valueOf(7), l7.getBlock().getType());
		this.locations.put(Integer.valueOf(8), l8.getBlock().getType());
		
		int j = 0;
		for(Iterator<Integer> localIterator = this.locations.keySet().iterator(); localIterator.hasNext();) {
			int i = localIterator.next();
			if(this.locations.get(i) == Material.WATER || this.locations.get(i) == Material.STATIONARY_WATER || this.locations.get(i) == Material.LAVA || this.locations.get(i) == Material.STATIONARY_LAVA)
				j++;
		}
		
		if(j == 9)
			return true;
		return false;
	}
	
	/* (non-Javadoc)
	 * @see net.ccbluex.advancenocheat.module.Module#onPacket(org.inventivetalent.packetlistener.handler.PacketAbstract)
	 */
	@Override
	public void onPacket(PacketAbstract packetAbstract) { }
}