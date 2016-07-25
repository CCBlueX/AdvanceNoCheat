/**
 * 
 */
package net.ccbluex.advancenocheat.database;

import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;

import net.ccbluex.advancenocheat.AdvanceNoCheat;

/**
 * @author Izuna Seikatsu
 *
 */
public abstract class Database {

	protected Connection connection;
	
	public abstract void openConnection();
	
	public boolean closeConnection() {
		try{
			if(this.connection == null)
				return false;
			System.out.println(AdvanceNoCheat.PREFIX + "Die Datenbank wird geschlossen.");
			connection.close();
			System.out.println(AdvanceNoCheat.PREFIX + "Die Datenbank wurde erfolgreich geschlossen.");
			return true;
		}catch(SQLException e) {
			e.printStackTrace();
			System.out.println(AdvanceNoCheat.PREFIX + "Die Datenbank konnte nicht geschlossen werden.");
		}
		return false;
	}
	
	public boolean checkConnection() {
		return this.connection != null;
	}

	public ResultSet querySQL(String query) {
		try{
			if(!this.checkConnection())
				this.openConnection();
			
			Statement statement = connection.createStatement();
			ResultSet resultSet = statement.executeQuery(query);
			return resultSet;
		}catch(SQLException e) {
			e.printStackTrace();
		}
		return null;
	}
	
	public int updateSQL(String query) {
		try{
			if(!this.checkConnection())
				this.openConnection();
			
			Statement statement = connection.createStatement();
			int result = statement.executeUpdate(query);
			statement.close();
	        return result;
		}catch(SQLException e) {
			e.printStackTrace();
		}
		return 0;
    }
}