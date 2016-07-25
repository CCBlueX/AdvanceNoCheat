/**
 * 
 */
package net.ccbluex.advancenocheat.utils;

/**
 * @author Izuna Seikatsu
 *
 */
public class Counter {

	private int count;
	
	/**
	 * 
	 */
	public void updateCount() {
		count++;
	}
	
	/**
	 * 
	 */
	public void resetCount() {
		count = 0;
	}
	
	/**
	 * @return the count
	 */
	public int getCount() {
		return count;
	}
}