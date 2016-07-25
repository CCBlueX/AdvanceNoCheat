/**
 * 
 */
package net.ccbluex.advancenocheat.module.modules;

import java.util.HashMap;

import org.bukkit.Location;
import org.bukkit.Material;
import org.bukkit.block.Block;
import org.bukkit.block.BlockFace;
import org.bukkit.configuration.file.FileConfiguration;
import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.player.PlayerMoveEvent;
import org.bukkit.potion.PotionEffectType;
import org.inventivetalent.packetlistener.handler.PacketAbstract;

import net.ccbluex.advancenocheat.AdvanceNoCheat;
import net.ccbluex.advancenocheat.module.Module;
import net.ccbluex.advancenocheat.utils.PlayerUtils;

/**
 * @author Izuna Seikatsu
 *
 */
public class AntiFly extends Module {
	
	private HashMap<String, Double> cordinate = new HashMap<>();
	private HashMap<String, Integer> checks = new HashMap<>();
	
	/**
	 * 
	 */
	public AntiFly() {
		super("AntiFly", "Fly");
	}
	
	@SuppressWarnings("deprecation")
	@EventHandler
	public void onMove(PlayerMoveEvent event) {
		Player player = event.getPlayer();
		
		if(!isToggled())
			return;
		
		if(isAllowed(player) ||
				player.isFlying() || 
				player.getLocation().getBlock().getType() == Material.VINE || 
				player.getLocation().getBlock().getType() == Material.WEB || 
				player.getLocation().getBlock().getRelative(0, -1, 0).getType() == Material.WEB || 
				player.hasPotionEffect(PotionEffectType.JUMP) || 
				player.getLocation().getBlock().getType() == Material.LADDER || 
				player.getLocation().getBlock().getType() == Material.WATER || 
				player.getLocation().getBlock().getType() == Material.STATIONARY_WATER || 
				player.isInsideVehicle()) {
			return;
		}
		
		if(event.isCancelled())
			return;
		
		if(!player.isOnGround() || checkNotOnGround(player)) {
			if(this.cordinate.containsKey(player.getName()) && this.cordinate.get(player.getName()) <= player.getLocation().getY()) {
				if(this.checks.containsKey(player.getName())) {
					int checks = this.checks.get(player.getName());
					checks++;
					this.checks.put(player.getName(), checks);
					if(checks > AdvanceNoCheat.advanceNoCheat.settingsConfiguration.getConfiguration().getInt("modules." + getName() + ".checks")) {
						PlayerUtils.detect(player, this);
						Location lastSafeLocation = PlayerUtils.getLastSafeLocation(player);
						if(lastSafeLocation != null)
							player.teleport(lastSafeLocation);
						else
							PlayerUtils.teleportPlayerToGround(player, 4);
						this.checks.remove(player.getName());
					}
				}else{
					this.checks.put(player.getName(), 1);
				}
			}
			this.cordinate.put(player.getName(), player.getLocation().getY());
		}else{
			this.cordinate.remove(player.getName());
			this.checks.remove(player.getName());
		}
	}
	
	/**
	 * Check is player not on ground
	 * @param player
	 * @return
	 */
	private boolean checkNotOnGround(Player player) {
		Block block1 = player.getLocation().getBlock().getRelative(BlockFace.DOWN);
		Block block2 = block1.getRelative(BlockFace.EAST);
		Block block3 = block1.getRelative(BlockFace.SOUTH);
		Block block4 = block1.getRelative(BlockFace.WEST);
		Block block5 = block1.getRelative(BlockFace.NORTH);
		return block1.getType() == Material.AIR && block2.getType() == Material.AIR && block3.getType() == Material.AIR && block4.getType() == Material.AIR && block5.getType() == Material.AIR;
	}
	
	/* (non-Javadoc)
	 * @see net.ccbluex.advancenocheat.module.Module#onConfigInit(org.bukkit.configuration.file.FileConfiguration)
	 */
	@Override
	public void onConfigInit(FileConfiguration configuration) {
		configuration.addDefault("modules." + getName() + ".checks", 10);
		super.onConfigInit(configuration);
	}
	
	/* (non-Javadoc)
	 * @see net.ccbluex.advancenocheat.module.Module#onPacket(org.inventivetalent.packetlistener.handler.PacketAbstract)
	 */
	@Override
	public void onPacket(PacketAbstract packetAbstract) { }
}