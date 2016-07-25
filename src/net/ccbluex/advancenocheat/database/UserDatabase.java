/**
 * 
 */
package net.ccbluex.advancenocheat.database;

import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.UUID;

import org.bukkit.Bukkit;
import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.player.PlayerJoinEvent;

import net.ccbluex.advancenocheat.AdvanceNoCheat;
import net.ccbluex.advancenocheat.event.events.ANCDetectEvent;
import net.ccbluex.advancenocheat.event.events.ANCKickEvent;
import net.ccbluex.advancenocheat.module.Module;

/**
 * @author Izuna Seikatsu
 *
 */
public class UserDatabase implements Listener {

	/**
	 * 
	 */
	public UserDatabase() {
		init();
	}

	/**
	 * 
	 */
	private void init() {
		Bukkit.getPluginManager().registerEvents(this, AdvanceNoCheat.advanceNoCheat);
	}
	
	@EventHandler
	public void onJoin(PlayerJoinEvent event) {
		Player player = event.getPlayer();
		
		for(Module module : AdvanceNoCheat.advanceNoCheat.moduleManager.modules)
			AdvanceNoCheat.advanceNoCheat.database.updateSQL("CREATE TABLE IF NOT EXISTS ANC_USER_" + player.getUniqueId().toString().replace("-", "") + "_MODULE_" + module.getName() + "( DETECTS int, KICKS int )");
	}
	
	@EventHandler
	public void onDetect(ANCDetectEvent event) {
		Player player = event.getPlayer();
		Module module = event.getModule();
		
		int detects = getDetects(player.getUniqueId(), module);
		detects++;
		AdvanceNoCheat.advanceNoCheat.database.updateSQL("INSERT INTO ANC_USER_" + player.getUniqueId().toString().replace("-", "") + "_MODULE_" + module.getName() + " (DETECTS) VALUES (" + detects + ")");
	}
	
	@EventHandler
	public void onKick(ANCKickEvent event) {
		Player player = event.getPlayer();
		Module module = event.getModule();
		
		int kicks = getKicks(player.getUniqueId(), module);
		kicks++;
		AdvanceNoCheat.advanceNoCheat.database.updateSQL("INSERT INTO ANC_USER_" + player.getUniqueId().toString().replace("-", "") + "_MODULE_" + module.getName() + " (KICKS) VALUES (" + kicks + ")");
	}
	
	public ResultSet getValues(String table) {
		Database database = AdvanceNoCheat.advanceNoCheat.database;
		ResultSet resultSet = database.querySQL("SELECT * FROM " + table + ";");
		return resultSet;
	}
	
	/**
	 * Get the kicks of a player
	 * @param uuid
	 * @param module
	 * @return
	 */
	public int getKicks(UUID uuid, Module module) {
		ResultSet resultSet = getValues("ANC_USER_" + uuid.toString().replace("-", "") + "_MODULE_" + module.getName());
		int kicks = 0;
		try{
			while(resultSet.next())
				kicks = resultSet.getInt("KICKS");
		}catch(SQLException e) {
			e.printStackTrace();
		}finally{
			try{
				resultSet.close();
			}catch(SQLException e) { }
		}
		return kicks;
	}
	
	/**
	 * Get the detects of a player
	 * @param uuid
	 * @param module
	 * @return
	 */
	public int getDetects(UUID uuid, Module module) {
		ResultSet resultSet = getValues("ANC_USER_" + uuid.toString().replace("-", "") + "_MODULE_" + module.getName());
		int detects = 0;
		try{
			while(resultSet.next())
				detects = resultSet.getInt("DETECTS");
		}catch(SQLException e) {
			e.printStackTrace();
		}finally{
			try{
				resultSet.close();
			}catch(SQLException e) { }
		}
		return detects;
	}
}