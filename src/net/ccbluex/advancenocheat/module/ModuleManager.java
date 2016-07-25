/**
 * 
 */
package net.ccbluex.advancenocheat.module;

import java.util.ArrayList;
import java.util.List;

import org.bukkit.Bukkit;
import org.bukkit.event.Listener;
import org.inventivetalent.packetlistener.handler.PacketHandler;
import org.inventivetalent.packetlistener.handler.ReceivedPacket;
import org.inventivetalent.packetlistener.handler.SentPacket;

import net.ccbluex.advancenocheat.AdvanceNoCheat;
import net.ccbluex.advancenocheat.module.modules.*;

/**
 * @author Izuna Seikatsu
 *
 */
public class ModuleManager extends PacketHandler implements Listener {

	public List<Module> modules = new ArrayList<>();
	
	/**
	 * 
	 */
	public ModuleManager() {
		super(AdvanceNoCheat.advanceNoCheat);
		addHandler(this);
		init();
	}

	/**
	 * 
	 */
	private void init() {
		registerModule(new AntiKillAura());
		registerModule(new AntiBedFucker());
		registerModule(new AntiNoKnockback());
		registerModule(new AntiFastLadder());
		registerModule(new AntiReach());
		registerModule(new AntiMultiAura());
		registerModule(new AntiNoFall());
		registerModule(new AntiSpeed());
		registerModule(new AntiLiquidWalk());
		registerModule(new AntiFly());
		registerModule(new AntiStep());
		registerModule(new AntiAdvertising());
		registerModule(new AntiInvWalk());
		registerModule(new AntiAutoClicker());
	}
	
	/**
	 * Register a module
	 * @param module
	 */
	public void registerModule(Module module) {
		modules.add(module);
		Bukkit.getPluginManager().registerEvents(module, AdvanceNoCheat.advanceNoCheat);
	}
	
	/**
	 * Unregister a module
	 * @param module
	 */
	public void unregisterModule(Module module) {
		modules.remove(module);
	}
	
	/* (non-Javadoc)
	 * @see org.inventivetalent.packetlistener.handler.PacketHandler#onReceive(org.inventivetalent.packetlistener.handler.ReceivedPacket)
	 */
	@Override
	public void onReceive(ReceivedPacket receivedPacket) {
		if(receivedPacket.getPlayer() == null)
			return;
		
		for(Module module : modules)
			module.onPacket(receivedPacket);
	}

	/* (non-Javadoc)
	 * @see org.inventivetalent.packetlistener.handler.PacketHandler#onSend(org.inventivetalent.packetlistener.handler.SentPacket)
	 */
	@Override
	public void onSend(SentPacket sentPacket) {
		if(sentPacket.getPlayer() == null)
			return;
		
		for(Module module : modules)
			module.onPacket(sentPacket);
	}

	/**
	 * @param name
	 * @return
	 */
	public Module getModule(String name) {
		for(Module module : modules)
			if(module.getName().equalsIgnoreCase(name) || module.getHack().equalsIgnoreCase(name))
				return module;
		return null;
	}
}