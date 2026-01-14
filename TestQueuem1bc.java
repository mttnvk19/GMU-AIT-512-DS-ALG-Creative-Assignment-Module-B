/**
 * Module 1B - Creative Assignment
 * @author Matthew Novak
 * Test for Queue
 */
package m1bc;
import java.util.Date;

public class TestQueuem1bc {
	
	/**
     * Print a detailed description of the queue.
     */
	private static <T> void printQueue(Queuem1bc<T> queue, String name) {
        System.out.println("Queue: "+name);
        System.out.println("  - elements = "+queue.toString("<< ", " <<", ", "));
        System.out.println("  - size = "+queue.size());
        System.out.println("  - isEmpty = "+queue.isEmpty());
    }
    
    /**
     * Print a detailed description of the enqueue operation.
     * @param <Item> Generic type for the elements in the queue
     * @param queue The tested queue
     * @param item The item added
     */
	private static <T> void testEnqueueItem(Queuem1bc<T> queue, String name, T item, LifetimeTracker<T> tracker) {
    	System.out.println();
        System.out.println("A New Passenger Requested A Ride");
        System.out.println("  - queue = "+name);
        System.out.println("  - item = "+item);
        try {
            queue.enqueue(item);
            System.out.println("  - New Passenger Queued");
            tracker.onEnqueue(item); // updating lifetime tracker
        } catch (Exception e) {
            System.out.println("  - runtime exception: "+e.getMessage());
        }
        printQueue(queue, name);
    }

    /**
     * Print a detailed description of the dequeue operation.
     * @param <Item> Generic type for the elements in the queue
     * @param queue The tested queue
     * @param name The name of the queue
     */
	private static <T> void testDequeueItem(Queuem1bc<T> queue, String name) {
    	System.out.println();
        System.out.println("A passenger is getting dropped off");
        System.out.println("  - queue = "+name);
        try {
            T item = queue.dequeue();
            System.out.println("  - Passenger has been dropped off");
            System.out.println("  - item = "+item.toString());
        } catch (Exception e) {
            System.out.println("  - runtime exception: "+e.getMessage());
        }
        printQueue(queue, name);
    }

	/**
	 * This is for Task 2
	 * @param queue
	 * @param name
	 * @param items1
	 * @param deq1
	 * @param items2
	 * @param deq2
	 */
	private static <T> void testQueue(Queuem1bc<T> queue, String name, T[] items1, int deq1, T[] items2, int deq2, LifetimeTracker<T> tracker) {
    	System.out.println();
        System.out.println("Complex test of the queue "+name);
        for (T item: items1) {
        	testEnqueueItem(queue, name, item, tracker);
        }
        for (int i=0; i<deq1; i++) {
        	testDequeueItem(queue, name);
        }
        
        for (T item: items2) {
        	testEnqueueItem(queue, name, item, tracker);
        }        
        for (int i=0; i<deq2; i++) {
        	testDequeueItem(queue, name);
        }
    }
	
	public static final class LifetimeTracker<T> {
        private final java.util.Map<T,Integer> freq = new java.util.HashMap<>();
        private int total = 0;
        private T mode = null;
        private int modeCount = 0;

        public void onEnqueue(T item) {
            total++;
            int c = freq.merge(item, 1, Integer::sum);
            if (c > modeCount || (c == modeCount && mode == null)) {
                mode = item;
                modeCount = c;
            }
        }
        public void printSummary() {
            System.out.println("=== Passenger Report ===");
            System.out.println("Total Passengers For Today: " + total);
            System.out.println(mode != null
                ? "Most Common Passenger: \"" + mode + "\" (" + modeCount + ")"
                : "Most Frequent: (none)");
            System.out.println("----------------------");
        }
        public void reset() { freq.clear(); total = 0; mode = null; modeCount = 0; }
    }
	
	/**
	 * This is for Task 2 (generic test)
	 * main methods for our tests
	 * @param args
	 */
	public static void main(String[] args) {
		System.out.println("Module 1B - Creative Assignment - by Matthew Novak");
		Date date = new Date();
		System.out.println("Executed on: "+date.toString());
		System.out.println("__________________________________________________________");
        Queuem1bc<String> dcq1 = new DynamicCapacityQueuem1bc<>(1);
        String dcq1Name = "Dynamic capacity queue with 1 initial capacity";
        printQueue(dcq1, dcq1Name);
        String[] strings1 = {"Abby", "Brian", "Chris", "Donald", "Erin", "Fred", "George", "Harry", "Ian", "Jacob"};
        String[] strings2 = {"Kyle","Liam","Matt"};
        LifetimeTracker<String> lifetime = new LifetimeTracker<>();
        testQueue(dcq1, dcq1Name, strings1, 1, strings2, 2, lifetime);
        System.out.println("_________________________________________________________");
        lifetime.printSummary();
    }

}
