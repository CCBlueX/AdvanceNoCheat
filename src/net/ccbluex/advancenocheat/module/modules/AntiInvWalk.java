/**
 * 
 */
package net.ccbluex.advancenocheat.module.modules;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

import org.bukkit.Bukkit;
import org.bukkit.Location;
import org.bukkit.entity.EntityType;
import org.bukkit.entity.HumanEntity;
import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.entity.EntityDamageEvent;
import org.bukkit.event.inventory.InventoryCloseEvent;
import org.bukkit.event.player.PlayerMoveEvent;
import org.bukkit.event.player.PlayerTeleportEvent;
import org.inventivetalent.packetlistener.handler.PacketAbstract;

import net.ccbluex.advancenocheat.AdvanceNoCheat;
import net.ccbluex.advancenocheat.module.Module;
import net.ccbluex.advancenocheat.utils.Counter;
import net.ccbluex.advancenocheat.utils.PlayerUtils;

/**
 * @author Izuna Seikatsu
 *
 */
public class AntiInvWalk extends Module {
	
	private List<String> damage = new ArrayList<>();
	private List<String> teleport = new ArrayList<>();
	private List<String> invOpen = new ArrayList<>();
	private HashMap<String, Counter> counters = new HashMap<>();
	
	/**
	 * 
	 */
	public AntiInvWalk() {
		super("AntiInventoryWalk", "InventoryWalk");
	}
	
	@EventHandler
	public void onMove(PlayerMoveEvent event) {
		Player player = event.getPlayer();
		
		if(isAllowed(player))
			return;
		
		if(player.isFlying() || player.isInsideVehicle() || damage.contains(player.getName()) || teleport.contains(player.getName()))
			return;
		
		Location from = event.getFrom();
		Location to = event.getTo();
		
		if((from.getBlockZ() != to.getBlockZ() || from.getBlockX() != to.getBlockX()) && player.getFallDistance() < 0.5F && invOpen.contains(player.getName())) {
			PlayerUtils.detect(player, this);
			Counter counter = counters.get(player.getName());
			if(counter == null)
				counter = new Counter();
			counter.updateCount();
			if(counter.getCount() > 6) {
				event.setCancelled(true);
				PlayerUtils.kick(player, this);
				counter.resetCount();
			}
			counters.put(player.getName(), counter);
		}
	}
	
	@EventHandler
	public void onDamage(EntityDamageEvent event) {
		if(event.getEntityType() == EntityType.PLAYER) {
			final Player player = (Player) event.getEntity();
			damage.add(player.getName());
			Bukkit.getScheduler().runTaskLater(AdvanceNoCheat.advanceNoCheat, new Runnable() {
				
				@Override
				public void run() {
					damage.remove(player.getName());
				}
			}, 20);
		}
	}
	
	@EventHandler
	public void onTeleport(PlayerTeleportEvent event) {
		final Player player = event.getPlayer();
		teleport.add(player.getName());
		Bukkit.getScheduler().runTaskLater(AdvanceNoCheat.advanceNoCheat, new Runnable() {
			
			@Override
			public void run() {
				teleport.remove(player.getName());
			}
		}, 20);
	}
	
	@EventHandler
	public void onCloseInventory(InventoryCloseEvent event) {
		HumanEntity humanEntity = event.getPlayer();
		
		if(invOpen.contains(humanEntity.getName())) {
			invOpen.remove(humanEntity.getName());
			counters.remove(humanEntity.getName());
		}
	}

	/* (non-Javadoc)
	 * @see net.ccbluex.advancenocheat.module.Module#onPacket(org.inventivetalent.packetlistener.handler.PacketAbstract)
	 */
	@Override
	public void onPacket(PacketAbstract packetAbstract) {
		String packetname = packetAbstract.getPacketName();
		if(packetname.equalsIgnoreCase("PacketPlayInClientCommand") && packetAbstract.getPacketValue("a").toString().equalsIgnoreCase("OPEN_INVENTORY_ACHIEVEMENT"))
			invOpen.add(packetAbstract.getPlayername());
	}
}