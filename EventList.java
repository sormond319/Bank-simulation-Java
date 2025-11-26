/**
 * @author Simon Ormond
 */
package assg8_ormonds24;
import java.util.*;

public class EventList {
	ArrayList<Event> eventList;
	
	/**
	 * Default constructor that initialize the eventList to an empty ArrayList.
	 */
	public EventList() {
		eventList = new ArrayList<Event>();
	}
	
	/**
	 * Checks if the EventList is empty.
	 * @return True if EventList is empty, otherwise return false.
	 */
	boolean isEmpty() {
		if(eventList.isEmpty()) {
			return true;
		}
		else {
			return false;
		}
	}
	
	/**
	 * Removes the first element of EventList.
	 */
	void remove() {
		eventList.removeFirst();
	}
	
	/**
	 * Adds the given element to the back of the EventList and then sorts the Eventist based on time.
	 * @param e Event to be added to EventList.
	 */
	void insert(Event e) {
		eventList.add(e);
		int size = eventList.size();
		for(int i = size - 1; i > 0; i--) {
			if(i - 1 >= 0 && eventList.get(i).compareTo(eventList.get(i - 1)) == -1) {
				Event temp = eventList.get(i - 1);
				eventList.remove(i-1);
				eventList.add(i, temp);
			}
			else if(i - 1 >= 0 && eventList.get(i).compareTo(eventList.get(i - 1)) == 0) {
					Event temp = eventList.get(i - 1);
					eventList.remove(i-1);
					eventList.add(i, temp);
			}
		}
	}
	
	/**
	 * Retrieves the first element of the EventList.
	 * @return First element of EventList.
	 */
	Event retrieve() {
		return eventList.getFirst();
	}
}
