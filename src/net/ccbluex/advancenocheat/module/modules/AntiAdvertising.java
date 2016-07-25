/**
 * 
 */
package net.ccbluex.advancenocheat.module.modules;

import java.util.Arrays;
import java.util.List;

import org.bukkit.Bukkit;
import org.bukkit.configuration.file.FileConfiguration;
import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.player.AsyncPlayerChatEvent;
import org.inventivetalent.packetlistener.handler.PacketAbstract;

import net.ccbluex.advancenocheat.AdvanceNoCheat;
import net.ccbluex.advancenocheat.module.Module;
import net.ccbluex.advancenocheat.utils.Format;

/**
 * @author Izuna Seikatsu
 *
 */
public class AntiAdvertising extends Module {

	/**
	 * 
	 */
	public AntiAdvertising() {
		super("AntiAdvertising", "Advertising");
	}
	
	/* (non-Javadoc)
	 * @see net.ccbluex.advancenocheat.module.Module#onConfigInit(org.bukkit.configuration.file.FileConfiguration)
	 */
	@Override
	public void onConfigInit(FileConfiguration configuration) {
		configuration.addDefault("modules." + getName() + ".allowedIPs", Arrays.asList("myserver.eu"));
		configuration.addDefault("modules." + getName() + ".blockedDomains", Arrays.asList("arpa", "at", "to", "tk", "eu", "me", "biz", "com", "info", "name", "net", "org", "pro", "aero", "asia", "cat", "coop", "edu", "gov", "int", "jobs", "mil", "mobi", "museum", "post", "tel", "de", "travel", "xxx", "joint", "gs"));
		
		super.onConfigInit(configuration);
	}
	
	@EventHandler
	public void onChat(AsyncPlayerChatEvent event) {
		Player player = event.getPlayer();
		String message = event.getMessage().toLowerCase();
		
		if(!isToggled())
			return;
		
		if(isAllowed(player))
			return;
		
		FileConfiguration configuration = AdvanceNoCheat.advanceNoCheat.settingsConfiguration.getConfiguration();
		List<String> allowedIPs = configuration.getStringList("modules." + getName() + ".allowedIPs");
		List<String> blockedDomains = configuration.getStringList("modules." + getName() + ".blockedDomains");
		
		for(String blockedDomain : blockedDomains) {
			for(String allowedIP : allowedIPs) {
				if(message.contains(allowedIP))
					return;
			}
			
			if(message.contains("." + blockedDomain) || message.contains("," + blockedDomain) || message.contains(". " + blockedDomain)) {
				event.setCancelled(true);
				player.sendMessage(AdvanceNoCheat.PREFIX + AdvanceNoCheat.advanceNoCheat.messageConfiguration.getMessage("AdsNotAllowed"));
				for(Player player2 : Bukkit.getOnlinePlayers())
					if(player2.hasPermission("ANC.logger"))
						AdvanceNoCheat.advanceNoCheat.logger.log(AdvanceNoCheat.PREFIX + AdvanceNoCheat.advanceNoCheat.messageConfiguration.getMessage("Playerstriedmakeadvertising", new Format("{player}", player.getName())));
				return;
			}
		}
	}

	/* (non-Javadoc)
	 * @see net.ccbluex.advancenocheat.module.Module#onPacket(org.inventivetalent.packetlistener.handler.PacketAbstract)
	 */
	@Override
	public void onPacket(PacketAbstract packetAbstract) { }
}