/**
 * 
 */
package net.ccbluex.advancenocheat.module.modules;

import java.util.HashMap;

import org.bukkit.entity.Entity;
import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.entity.EntityDamageByEntityEvent;
import org.bukkit.event.entity.EntityDamageEvent.DamageCause;
import org.inventivetalent.packetlistener.handler.PacketAbstract;

import net.ccbluex.advancenocheat.module.Module;
import net.ccbluex.advancenocheat.utils.PlayerUtils;

/**
 * @author Izuna Seikatsu
 *
 */
public class AntiMultiAura extends Module {
	
	private HashMap<String, Long> lastAttacks = new HashMap<>();
	private HashMap<String, Integer> lastAttackedEntity = new HashMap<>();
	
	/**
	 * 
	 */
	public AntiMultiAura() {
		super("AntiMultiAura", "MultiAura(KillAura)");
	}
	
	@EventHandler
	public void onDamageByEntityEvent(EntityDamageByEntityEvent event) {
		if(event.getDamager() instanceof Player) {
			Player damager = (Player) event.getDamager();
			Entity entity = event.getEntity();
			if(event.getCause() == DamageCause.ENTITY_ATTACK) {
				long currentTime = System.currentTimeMillis();
				
				long lastAttack = 0;
				int lastAttackedEntityID = 0;
				
				if(lastAttackedEntity.containsKey(damager.getName()))
					lastAttackedEntityID = lastAttackedEntity.get(damager.getName());
				lastAttackedEntity.put(damager.getName(), entity.getEntityId());
				
				if(lastAttacks.containsKey(damager.getName()))
					lastAttack = lastAttacks.get(damager.getName());
				lastAttacks.put(damager.getName(), currentTime);
				
				if(!isToggled())
					return;
				
				if(isAllowed(damager))
					return;
				
				if(currentTime == lastAttack && entity.getEntityId() != lastAttackedEntityID) {
					event.setCancelled(true);
					PlayerUtils.detect(damager, this);
				}
			}
		}
	}
	
	/* (non-Javadoc)
	 * @see net.ccbluex.advancenocheat.module.Module#onPacket(org.inventivetalent.packetlistener.handler.PacketAbstract)
	 */
	@Override
	public void onPacket(PacketAbstract packetAbstract) { }
}