/**
 * 
 */
package net.ccbluex.advancenocheat.module.modules;

import java.util.HashMap;

import org.bukkit.GameMode;
import org.bukkit.Material;
import org.bukkit.block.Block;
import org.bukkit.configuration.file.FileConfiguration;
import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.player.PlayerMoveEvent;
import org.inventivetalent.packetlistener.handler.PacketAbstract;

import net.ccbluex.advancenocheat.AdvanceNoCheat;
import net.ccbluex.advancenocheat.module.Module;
import net.ccbluex.advancenocheat.utils.Counter;
import net.ccbluex.advancenocheat.utils.Information;
import net.ccbluex.advancenocheat.utils.PlayerUtils;

/**
 * @author Izuna Seikatsu
 *
 */
public class AntiFastLadder extends Module {
	
	private HashMap<String, Counter> counters = new HashMap<>();

	/**
	 * 
	 */
	public AntiFastLadder() {
		super("AntiFastLadder", "FastLadder");
	}
	
	@EventHandler
	public void onMove(PlayerMoveEvent e) {
		Player player = e.getPlayer();
		
		if(!isToggled())
			return;
		
		if(isAllowed(player))
			return;
		
		Block block = player.getLocation().getBlock();
		if(block.getType() == Material.LADDER || block.getType() == Material.VINE) {
			double motion = e.getTo().getY() - e.getFrom().getY();
			if((player.getGameMode() == GameMode.SURVIVAL || player.getGameMode() == GameMode.ADVENTURE) && motion > AdvanceNoCheat.advanceNoCheat.settingsConfiguration.getConfiguration().getDouble("modules." + getName() + ".maxClimbSpeed")) {
				e.setCancelled(true);
				PlayerUtils.detect(player, this, new Information("ClimbSpeed: " + motion));
				
				Counter counter = counters.get(player.getName());
				if(counter == null)
					counter = new Counter();
				counter.updateCount();
				counters.put(player.getName(), counter);
				if(counter.getCount() > 10) {
					PlayerUtils.kick(player, this);
					counters.remove(player.getName());
				}
			}
		}
	}
	
	/* (non-Javadoc)
	 * @see net.ccbluex.advancenocheat.module.Module#onConfigInit(org.bukkit.configuration.file.FileConfiguration)
	 */
	@Override
	public void onConfigInit(FileConfiguration configuration) {
		configuration.addDefault("modules." + getName() + ".maxClimbSpeed", 0.11760000928882461D);
		super.onConfigInit(configuration);
	}
	
	/* (non-Javadoc)
	 * @see net.ccbluex.advancenocheat.module.Module#onPacket(org.inventivetalent.packetlistener.handler.PacketAbstract)
	 */
	@Override
	public void onPacket(PacketAbstract packetAbstract) { }
}