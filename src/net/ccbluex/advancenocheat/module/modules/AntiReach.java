/**
 * 
 */
package net.ccbluex.advancenocheat.module.modules;

import org.bukkit.configuration.file.FileConfiguration;
import org.bukkit.entity.Entity;
import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.entity.EntityDamageByEntityEvent;
import org.bukkit.event.entity.EntityDamageEvent.DamageCause;
import org.inventivetalent.packetlistener.handler.PacketAbstract;

import net.ccbluex.advancenocheat.AdvanceNoCheat;
import net.ccbluex.advancenocheat.module.Module;
import net.ccbluex.advancenocheat.utils.Information;
import net.ccbluex.advancenocheat.utils.PlayerUtils;

/**
 * @author Izuna Seikatsu
 *
 */
public class AntiReach extends Module {

	/**
	 * 
	 */
	public AntiReach() {
		super("AntiReach", "Reach(KillAura)");
	}
	
	@EventHandler
	public void onDamageByEntityEvent(EntityDamageByEntityEvent event) {
		Entity entity = event.getEntity();
		if(event.getDamager() instanceof Player) {
			Player damager = (Player) event.getDamager();
			if(event.getCause() == DamageCause.ENTITY_ATTACK) {
				double reach = entity.getLocation().distance(damager.getLocation());
				
				if(isAllowed(damager))
					return;
				
				if(!isToggled())
					return;
				
				if(reach > AdvanceNoCheat.advanceNoCheat.settingsConfiguration.getConfiguration().getDouble("modules." + getName() + ".maxReach")) {
					event.setCancelled(true);
					PlayerUtils.detect(damager, this, new Information("DistanceToEntity: " + reach));
				}
			}
		}
	}
	
	/* (non-Javadoc)
	 * @see net.ccbluex.advancenocheat.module.Module#onConfigInit(org.bukkit.configuration.file.FileConfiguration)
	 */
	@Override
	public void onConfigInit(FileConfiguration configuration) {
		configuration.addDefault("modules." + getName() + ".maxReach", 3.9166406304466193D);
		super.onConfigInit(configuration);
	}
	
	/* (non-Javadoc)
	 * @see net.ccbluex.advancenocheat.module.Module#onPacket(org.inventivetalent.packetlistener.handler.PacketAbstract)
	 */
	@Override
	public void onPacket(PacketAbstract packetAbstract) { }
}