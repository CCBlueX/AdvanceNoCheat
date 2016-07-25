/**
 * 
 */
package net.ccbluex.advancenocheat.module.modules;

import java.util.ArrayList;
import java.util.List;

import org.bukkit.Bukkit;
import org.bukkit.Location;
import org.bukkit.configuration.file.FileConfiguration;
import org.bukkit.entity.EntityType;
import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.entity.EntityDamageByEntityEvent;
import org.bukkit.event.entity.EntityDamageEvent;
import org.bukkit.event.player.PlayerMoveEvent;
import org.bukkit.event.player.PlayerTeleportEvent;
import org.bukkit.event.player.PlayerToggleSneakEvent;
import org.bukkit.event.player.PlayerToggleSprintEvent;
import org.bukkit.potion.PotionEffect;
import org.bukkit.util.NumberConversions;
import org.inventivetalent.packetlistener.handler.PacketAbstract;

import net.ccbluex.advancenocheat.AdvanceNoCheat;
import net.ccbluex.advancenocheat.module.Module;
import net.ccbluex.advancenocheat.utils.Information;
import net.ccbluex.advancenocheat.utils.PlayerUtils;

/**
 * @author Izuna Seikatsu
 *
 */
public class AntiSpeed extends Module {
	
	private List<String> damage = new ArrayList<>();
	private List<String> teleport = new ArrayList<>();
	private List<String> toggledSneak = new ArrayList<>();
	private List<String> attackSlowdown = new ArrayList<>();
	private List<String> toggledSprint = new ArrayList<>();
	
	/**
	 * 
	 */
	public AntiSpeed() {
		super("AntiSpeed", "Speed");
	}
	
	@EventHandler
	public void onMove(PlayerMoveEvent event) {
		final Player player = event.getPlayer();
		Location from = event.getFrom();
		Location to = event.getTo();
		
		if(isAllowed(player))
			return;
		
		if(!isToggled())
			return;
		
		if(player.isFlying() || player.isInsideVehicle() || damage.contains(player.getName()) || teleport.contains(player.getName()) || event.isCancelled())
			return;
		
		double speed = Math.sqrt(NumberConversions.square(from.getX() - to.getX()) + NumberConversions.square(from.getZ() - to.getZ()));
		
		if(calculateNormalSpeed(player) < speed) {
			event.setCancelled(true);
			damage.add(player.getName());
			Bukkit.getScheduler().runTaskLater(AdvanceNoCheat.advanceNoCheat, new Runnable() {
				
				@Override
				public void run() {
					damage.remove(player.getName());
				}
			}, 2L);
			PlayerUtils.detect(player, this, new Information("Speed: " + speed));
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
	public void onToggleSneak(PlayerToggleSneakEvent event) {
		final Player player = event.getPlayer();
		toggledSneak.add(player.getName());
		Bukkit.getScheduler().runTaskLater(AdvanceNoCheat.advanceNoCheat, new Runnable() {
			
			@Override
			public void run() {
				toggledSneak.remove(player.getName());
			}
		}, 20);
	}
	
	@EventHandler
	public void onToggleSprint(PlayerToggleSprintEvent event) {
		final Player player = event.getPlayer();
		toggledSprint.add(player.getName());
		Bukkit.getScheduler().runTaskLater(AdvanceNoCheat.advanceNoCheat, new Runnable() {
			
			@Override
			public void run() {
				toggledSprint.remove(player.getName());
			}
		}, 20);
	}
	
	@EventHandler
	public void onDamageEntityByEntity(EntityDamageByEntityEvent event) {
		if(event.getDamager() instanceof Player) {
			final Player player = (Player) event.getDamager();
			attackSlowdown.add(player.getName());
			Bukkit.getScheduler().runTaskLater(AdvanceNoCheat.advanceNoCheat, new Runnable() {
				
				@Override
				public void run() {
					attackSlowdown.remove(player.getName());
				}
			}, 20);
		}
	}
	
	/* (non-Javadoc)
	 * @see net.ccbluex.advancenocheat.module.Module#onConfigInit(org.bukkit.configuration.file.FileConfiguration)
	 */
	@Override
	public void onConfigInit(FileConfiguration configuration) {
		configuration.addDefault("modules." + getName() + ".maxWalkSpeed", 0.28584614233621203D);
		configuration.addDefault("modules." + getName() + ".maxSprintSpeed", 0.8121144501524864D);
		configuration.addDefault("modules." + getName() + ".maxSneakSpeed", 0.16471363077968124D);
		configuration.addDefault("modules." + getName() + ".maxBlockSpeed", 0.286316017535856D);
		configuration.addDefault("modules." + getName() + ".SpeedEffectMultiply", 0.37537434710849205D);
		super.onConfigInit(configuration);
	}
	
	/**
	 * Calculate the player speed
	 * @param player
	 * @return
	 */
	private double calculateNormalSpeed(Player player) {
		FileConfiguration configuration = AdvanceNoCheat.advanceNoCheat.settingsConfiguration.getConfiguration();
		
		double speed = configuration.getDouble("modules." + getName() + ".maxWalkSpeed");
		
		if(player.isSprinting() || toggledSneak.contains(player.getName()) || attackSlowdown.contains(player.getName()) || toggledSprint.contains(player.getName()))
			speed = configuration.getDouble("modules." + getName() + ".maxSprintSpeed");
		
		if(player.isSneaking() && !toggledSneak.contains(player.getName()))
			speed = configuration.getDouble("modules." + getName() + ".maxSneakSpeed");
		
		if(player.isBlocking())
			speed = configuration.getDouble("modules." + getName() + ".maxBlockSpeed");
		
		for(PotionEffect effect : player.getActivePotionEffects())
			if(effect.getType().getName() == "SPEED")
				speed += (configuration.getDouble("modules." + getName() + ".SpeedEffectMultiply") * (effect.getAmplifier() + 1));
		return speed;
	}
	
	/* (non-Javadoc)
	 * @see net.ccbluex.advancenocheat.module.Module#onPacket(org.inventivetalent.packetlistener.handler.PacketAbstract)
	 */
	@Override
	public void onPacket(PacketAbstract packetAbstract) { }
}