/**
 * 
 */
package net.ccbluex.advancenocheat.database;

import java.sql.DriverManager;
import java.sql.SQLException;

import net.ccbluex.advancenocheat.AdvanceNoCheat;

/**
 * @author Izuna Seikatsu
 *
 */
public class MySQL extends Database {

	public String HOST = "";
	public String DATABASE = "";
	public String USERNAME = "";
	public String PASSWORD = "";
	
	/**
	 * @param HOST
	 * @param DATABASE
	 * @param USERNAME
	 * @param PASSWORD
	 */
	public MySQL(String HOST, String DATABASE, String USERNAME, String PASSWORD) {
		this.HOST = HOST;
		this.DATABASE = DATABASE;
		this.USERNAME = USERNAME;
		this.PASSWORD = PASSWORD;
		
		openConnection();
	}
	
	/* (non-Javadoc)
	 * @see net.ccbluex.advancenocheat.database.Database#openConnection()
	 */
	@Override
	public void openConnection() {
		try{
			System.out.println(AdvanceNoCheat.PREFIX + "Es wird eine Verbindung zur MySQL Datenbank aufgebaut.");
			Class.forName("com.mysql.jdbc.Driver");
			connection = DriverManager.getConnection("jdbc:mysql://" + HOST + "/" + DATABASE, USERNAME, PASSWORD);
			System.out.println(AdvanceNoCheat.PREFIX + "Die Verbindung zur MySQL Datenbank wurde erfolgreich hergestellt.");
		}catch(SQLException sqlException) {
			sqlException.printStackTrace();
			System.err.println(AdvanceNoCheat.PREFIX + "Die Verbindung zur MySQL Datenbank konnte nicht hergestellt werden. Prüfen sie ihre Einstellung oder Internet verbindung.");
		}catch(ClassNotFoundException classNotFoundException) {
			classNotFoundException.printStackTrace();
			System.err.println(AdvanceNoCheat.PREFIX + "Die Verbindung zur MySQL Datenbank konnte nicht hergestellt werden.");
		}
	}
}