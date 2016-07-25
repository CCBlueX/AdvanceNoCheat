/**
 * 
 */
package net.ccbluex.advancenocheat.module.modules;

import java.util.Set;

import org.bukkit.Material;
import org.bukkit.block.Block;
import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.block.BlockBreakEvent;
import org.inventivetalent.packetlistener.handler.PacketAbstract;

import net.ccbluex.advancenocheat.module.Module;
import net.ccbluex.advancenocheat.utils.PlayerUtils;

/**
 * @author Izuna Seikatsu
 *
 */
public class AntiBedFucker extends Module {

	/**
	 * 
	 */
	public AntiBedFucker() {
		super("AntiBedFucker", "BedFucker");
	}
	
	@EventHandler
	public void onBlockBreakEvent(BlockBreakEvent blockBreakEvent) {
		Player player = blockBreakEvent.getPlayer();
		
		if(!isToggled())
			return;
		
		if(isAllowed(player))
			return;
		
		Block block = blockBreakEvent.getBlock();
		if(block.getType() == Material.BED_BLOCK && player.getTargetBlock((Set<Material>)null, 5).getType() != block.getType()) {
			blockBreakEvent.setCancelled(true);
			PlayerUtils.detect(player, this);
		}
	}
	
	/* (non-Javadoc)
	 * @see net.ccbluex.advancenocheat.module.Module#onPacket(org.inventivetalent.packetlistener.handler.PacketAbstract)
	 */
	@Override
	public void onPacket(PacketAbstract packetAbstract) { }
}