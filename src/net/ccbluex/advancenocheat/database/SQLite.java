/**
 * 
 */
package net.ccbluex.advancenocheat.database;

import java.io.File;
import java.io.IOException;
import java.sql.DriverManager;
import java.sql.SQLException;

import net.ccbluex.advancenocheat.AdvanceNoCheat;

/**
 * @author Izuna Seikatsu
 *
 */
public class SQLite extends Database {

	private String databaseLocation;
	
	/**
	 * 
	 */
	public SQLite(String databaseLocation) {
		this.databaseLocation = databaseLocation;
	}
	
	/* (non-Javadoc)
	 * @see net.ccbluex.advancenocheat.database.Database#openConnection()
	 */
	@Override
	public void openConnection() {
		try{
			if(this.checkConnection())
				return;
			
			File file = new File(databaseLocation);
			if(!file.exists()) {
				try{
					file.createNewFile();
				}catch(IOException e) {
					System.err.println(AdvanceNoCheat.PREFIX + "Die SQLite Datenbank konnte nicht erstellt werden.");
				}
			}
			
			Class.forName("org.sqlite.JDBC");
			this.connection = DriverManager.getConnection("jdbc:sqlite:" + databaseLocation);
		}catch(SQLException sqlException) {
			sqlException.printStackTrace();
			System.err.println(AdvanceNoCheat.PREFIX + "Die SQLite Datenbank konnte nicht geladen werden.");
		}catch(ClassNotFoundException classNotFoundException) {
			classNotFoundException.printStackTrace();
			System.err.println(AdvanceNoCheat.PREFIX + "Die SQLite Datenbank konnte nicht geladen werden.");
		}
	}
}