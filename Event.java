/**
 * @author Simon Ormond
 * Class used to create arrival and departure events
 */
package assg8_ormonds24;

public class Event implements Comparable<Event>{
	private int time;
	private int transactionTime;
	private char flag;
	
	/**
	 * Two parameter constructor for arrival events. Takes in the arrival time and transaction time and sets the flag to 'A'.
	 * @param time Arrival time.
	 * @param transactionTime The transaction time.
	 */
	public Event(int time, int transactionTime) {
		flag = 'A';
		this.time = time;
		this.transactionTime = transactionTime;
	}
	
	/**
	 * One parameter constructor for departure events. Takes in the departure time and sets the flag to 'D' and transactionTime to zero.
	 * @param departureTime The departure time.
	 */
	public Event(int departureTime) {
		flag = 'D';
		this.time = departureTime;
		transactionTime = 0;
	}
	
	/**
	 * Gets the time of an event.
	 * @return Arrival time or departure time depending on event type.
	 */
	public int getTime() {
		return time;
	}
	
	/**
	 * Retrieves the transaction time of an event. If called by a departure event it will return 0.
	 * @return Events transaction time.
	 */
	public int getTransactionTime() {
		return transactionTime;
	}
	
	/**
	 * Retrieves the flag of an event.
	 * @return 'A' if event is an arrival event or 'D' if it is a departure event.
	 */
	public char getFlag() {
		return flag;
	}
	
	/**
	 * Compare two Events based on their arrival or departure time.
	 * @return Return 1 if this events time is greater than the others, 0 if their times are equal, and -1 if this events time is less than the others.
	 */
	public int compareTo(Event e) {
		if(this.time > e.getTime()) {
			return 1;
		}
		else if(this.time < e.getTime()) {
			return -1;
		}
		else {
			return 0;
		}
	}
	
	/**
	 * Checks to determine whether an event is an arrival event.
	 * @return true if the event is an arrival event, otherwise return false.
	 */
	public boolean isArrival() {
		if(this.flag == 'A') {
			return true;
		}
		else {
			return false;
		}
	}
	
	/**
	 * Checks to determine whether an event is a departure event.
	 * @return true if the event is a departure event, otherwise return false.
	 */
	public boolean isDeparture() {
		if(this.flag == 'D') {
			return true;
		}
		else {
			return false;
		}
	}
	
	/**
	 * Turns the event into a string in the format "('flag', time, transactionTime)". Transaction time is only included if event is an arrival event.
	 * @return Event in string format.
	 */
	public String toString() {
		if(this.flag == 'A') {
			return "('A', " + time + ", " + transactionTime + ")";
		}
		else {
			return "('D', " + time +")";
		}
	}
}
