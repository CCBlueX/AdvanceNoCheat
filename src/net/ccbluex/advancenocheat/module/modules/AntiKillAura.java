/**
 * 
 */
package net.ccbluex.advancenocheat.module.modules;

import java.util.HashMap;

import org.bukkit.Bukkit;
import org.bukkit.Location;
import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.entity.EntityDamageByEntityEvent;
import org.bukkit.event.player.PlayerMoveEvent;
import org.bukkit.event.player.PlayerQuitEvent;
import org.inventivetalent.packetlistener.handler.PacketAbstract;

import net.ccbluex.advancenocheat.AdvanceNoCheat;
import net.ccbluex.advancenocheat.module.Module;
import net.ccbluex.advancenocheat.utils.Counter;
import net.ccbluex.advancenocheat.utils.Information;
import net.ccbluex.advancenocheat.utils.NPC;
import net.ccbluex.advancenocheat.utils.PlayerUtils;

/**
 * @author Izuna Seikatsu
 *
 */
public class AntiKillAura extends Module {
	
	private HashMap<String, Counter> counters = new HashMap<>();
	private HashMap<String, NPC> npcs = new HashMap<>();
	
	/**
	 * 
	 */
	public AntiKillAura() {
		super("AntiKillAura", "KillAura");
		if(!AdvanceNoCheat.SERVERVERSION.contains("v1_8_R3")) {
			setWorking(false);
			System.err.println("[ANC] AntiKillaura couldn't be loaded since you are not using Spigot/CraftBukkit v1_8_R3");
		}
	}

	@EventHandler
	public void onEntityDamageByEntityEvent(EntityDamageByEntityEvent entityDamageByEntityEvent) {
		if(entityDamageByEntityEvent.getDamager() != null && entityDamageByEntityEvent.getDamager() instanceof Player) {
			final Player damager = (Player) entityDamageByEntityEvent.getDamager();
			
			if(!isToggled() || !isWorking())
				return;
			
			if(isAllowed(damager))
				return;
			
			if(npcs.containsKey(damager.getName()))
				return;
			
			if(damager.isBlocking()) {
				entityDamageByEntityEvent.setCancelled(true);
				PlayerUtils.detect(damager, AntiKillAura.this, new Information("The player is hitting an entity with a blocked sword"));
			}
			
			final NPC npc = new NPC("", getNPCLocation(damager), damager);
			npc.spawn();
			npcs.put(damager.getName(), npc);
			Bukkit.getScheduler().runTaskLater(AdvanceNoCheat.advanceNoCheat, new Runnable() {
				
				@Override
				public void run() {
					npc.destroy();
					npcs.remove(damager.getName());
					counters.remove(damager.getName());
				}
			}, 5L);
		}
	}
	
	@EventHandler
	public void onMove(PlayerMoveEvent event) {
		Player player = event.getPlayer();
		
		if(npcs.containsKey(player.getName())) {
			NPC npc = npcs.get(player.getName());
			npc.teleport(getNPCLocation(player));
		}
	}
	
	@EventHandler
	public void onQuit(PlayerQuitEvent event) {
		Player player = event.getPlayer();
		
		if(npcs.containsKey(player.getName())) {
			NPC npc = npcs.get(player.getName());
			npc.destroy();
			npcs.remove(player.getName());
		}
	}
	
	/* (non-Javadoc)
	 * @see net.ccbluex.advancenocheat.module.Module#onPacket(org.inventivetalent.packetlistener.handler.PacketAbstract)
	 */
	@Override
	public void onPacket(PacketAbstract packetAbstract) {
		final Player player = packetAbstract.getPlayer();
		
		if(!isToggled() || !isWorking())
			return;
		
		if(isAllowed(player))
			return;
		
		if(packetAbstract.getPacketName().equalsIgnoreCase("PacketPlayInUseEntity")) {
			final String action = packetAbstract.getPacketValue("action").toString();
			final int id = Integer.parseInt(packetAbstract.getPacketValue("a").toString());
			
			Bukkit.getScheduler().runTaskLater(AdvanceNoCheat.advanceNoCheat, new Runnable() {
				
				@Override
				public void run() {
					if(action.equalsIgnoreCase("ATTACK") && npcs.containsKey(player.getName())) {
						NPC npc = npcs.get(player.getName());
						if(npc.getEntityID() == id) {
							npc.animation(1);
							PlayerUtils.detect(player, AntiKillAura.this, new Information("The player is hitting the AntiKillAuraNPC"));
							Counter counter = counters.get(player.getName());
							if(counter == null)
								counter = new Counter();
							counter.updateCount();
							if(counter.getCount() > 2)
								PlayerUtils.kick(player, AntiKillAura.this);
							counters.put(player.getName(), counter);
						}
					}
				}
			}, 1L);
		}
	}
	
	private Location getNPCLocation(Player player) {
		Location location = player.getLocation();
		
		if(location.getPitch() <= 0)
			location.subtract(0.0D, 3.0D, 0.0D);
		
		if(location.getPitch() >= 0)
			location.add(0.0D, 3.0D, 0.0D);
		return location;
	}
}