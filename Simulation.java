/**
 * @author Simon Ormond
 */
package assg8_ormonds24;
import java.io.*;
import java.util.*;

public class Simulation {
	static int currentTime = 0;

	public static void main(String[] args) {
		Scanner inputFile = null;
		ArrayDeque<Event> bankQueue = new ArrayDeque<Event>();
		EventList eventList = new EventList();
		
		int totalCustomers = 0;
		Vector<Integer> arrivalTimes = new Vector<>();
		Vector<Integer> transactionTimes = new Vector<>();
		double timeSpentWaiting = 0.0;
		
		try {
			inputFile = new Scanner(new File("assg8_input.txt"));
		} 
		catch(FileNotFoundException e) {
			System.out.println("Error: cannot find file");
			System.exit(0);
		}
		
		//Reads inital arrival event into eventList
		if(inputFile.hasNextLine()) {
			eventList.insert(new Event(inputFile.nextInt(), inputFile.nextInt()));
		}
		
		while(!eventList.isEmpty()) {
			//Pull the next event from eventList and set the currentTime to the events time
			Event newEvent = eventList.retrieve();
			currentTime = newEvent.getTime();
			
			if(newEvent.isArrival()) {
				processArrival(newEvent, eventList, bankQueue, inputFile);
				totalCustomers++;
				arrivalTimes.add(currentTime);
				transactionTimes.add(newEvent.getTransactionTime());
			}
			else {
				processDeparture(newEvent, eventList, bankQueue);
				timeSpentWaiting += newEvent.getTime() - transactionTimes.getFirst() - arrivalTimes.getFirst();
				arrivalTimes.removeFirst();
				transactionTimes.removeFirst();
			}
		}
		
		double averageWait = timeSpentWaiting / totalCustomers;
		System.out.println("Final Statistics:");
		System.out.println("Total number of people processed: " + totalCustomers);
		System.out.println("Average of time spent waiting: " + averageWait);
		inputFile.close();

	}
	
	/**
	 * Adds the given Event to the bankQueue and removes the Event from the EventList.
	 *  If the bankQueue is not empty it creates a new departure Event and adds it to the EventList and reads the next Event from the file into the EventList if possible.
	 *  Prints arrival time.
	 * @param e The arrival Event to be added to bankQueue.
	 * @param eList EventList holding Events to be processed.
	 * @param bankQueue ArrayDeque that holds the Event currently being processed.
	 * @param inputFile Scanner that reads from input file.
	 */
	static void processArrival(Event e, EventList eList, ArrayDeque<Event> bankQueue, Scanner inputFile) {
		boolean atFront = bankQueue.isEmpty();
		
		bankQueue.add(e);
		eList.remove();
		System.out.println("Processing arrival at time: " + e.getTime());
		
		if(atFront) {
			
			eList.insert(new Event(currentTime + e.getTransactionTime()));
		}
		if(inputFile.hasNextLine()) {
			eList.insert(new Event(inputFile.nextInt(), inputFile.nextInt()));
		}
	}
	
	/**
	 * Removes the current Event from the bankQueue and the given departure Event from the EventList.
	 * Adds a departure Event to the corresponds to the next Event in bankQueue and prints the departure time.
	 * @param e The given departure Event.
	 * @param eList EventList holding Events to be processed.
	 * @param bankQueue ArrayDeque that holds the Event currently being processed.
	 */
	static void processDeparture(Event e, EventList eList, ArrayDeque<Event> bankQueue) {
		bankQueue.remove();
		eList.remove();
		System.out.println("Processing departure at time: " + e.getTime());

		
		if(!bankQueue.isEmpty()) {
			eList.insert(new Event(currentTime + bankQueue.peek().getTransactionTime()));
		}
	}

}
