/**
 * 
 */
package net.ccbluex.advancenocheat.command;

import org.bukkit.command.CommandExecutor;

import net.ccbluex.advancenocheat.AdvanceNoCheat;

/**
 * @author Izuna Seikatsu
 *
 */
public class CommandManager {

	/**
	 * 
	 */
	public CommandManager() {
		init();
	}

	/**
	 * 
	 */
	private void init() {
		registerCommandExecutor("advancenocheat", new ANCCommand());
	}
	
	public void registerCommandExecutor(String cmd, CommandExecutor commandExecutor) {
		AdvanceNoCheat.advanceNoCheat.getCommand(cmd).setExecutor(commandExecutor);
	}
}