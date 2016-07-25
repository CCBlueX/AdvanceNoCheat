/**
 * 
 */
package net.ccbluex.advancenocheat.module.modules;

import java.util.HashMap;

import org.bukkit.Bukkit;
import org.bukkit.Location;
import org.bukkit.entity.EntityType;
import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.entity.EntityDamageEvent;
import org.bukkit.event.entity.EntityDamageEvent.DamageCause;
import org.inventivetalent.packetlistener.handler.PacketAbstract;

import net.ccbluex.advancenocheat.AdvanceNoCheat;
import net.ccbluex.advancenocheat.module.Module;
import net.ccbluex.advancenocheat.utils.Counter;
import net.ccbluex.advancenocheat.utils.PlayerUtils;

/**
 * @author Izuna Seikatsu
 *
 */
public class AntiNoKnockback extends Module {
	
	private HashMap<String, Counter> counters = new HashMap<>();
	
	/**
	 * 
	 */
	public AntiNoKnockback() {
		super("AntiNoKnockback", "NoKnockback");
	}
	
	@EventHandler
	public void onEntityDamage(EntityDamageEvent entityDamageEvent) {
		if(entityDamageEvent.getEntityType() == EntityType.PLAYER) {
			Player player = (Player) entityDamageEvent.getEntity();
			if(isAllowed(player))
				return;
			
			if(!isToggled())
				return;
			
			if(entityDamageEvent.isCancelled())
				return;
			
			if(entityDamageEvent.getCause() == DamageCause.ENTITY_ATTACK)
				checkKnockback(player, player.getLocation());
		}
	}
	
	private void checkKnockback(final Player player, final Location location) {
		Bukkit.getScheduler().runTaskLater(AdvanceNoCheat.advanceNoCheat, new Runnable() {
			
			@Override
			public void run() {
				Location location2 = player.getLocation();
				if(location.getX() == location2.getX() && location.getY() == location2.getY() && location.getZ() == location2.getZ()) {
					Counter counter = counters.get(player.getName());
					if(counter == null)
						counter = new Counter();
					counter.updateCount();
					if(counter.getCount() > 6) {
						PlayerUtils.kick(player, AntiNoKnockback.this);
						counter.resetCount();
					}
					counters.put(player.getName(), counter);
					PlayerUtils.detect(player, AntiNoKnockback.this);
				}
			}
		}, 10L);
	}
	
	/* (non-Javadoc)
	 * @see net.ccbluex.advancenocheat.module.Module#onPacket(org.inventivetalent.packetlistener.handler.PacketAbstract)
	 */
	@Override
	public void onPacket(PacketAbstract packetAbstract) { }
}