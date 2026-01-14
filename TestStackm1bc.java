/**
 * Module 1 B Creative Assignment
 * @author Matthew Novak
 * Test for Stack
 */
package m1bc;
import java.util.Date;

public class TestStackm1bc {
	
	/**
     * Test to push an item to a stack, printing the operation and the resulting stack.
     * @param stack - the stack in which the item is pushed
     * @param item - the item pushed
     */
    private static <T> void testPushItem(Stackm1bc<T> stack, T item, LifetimeTracker<T> tracker) {
    	System.out.println();
        System.out.println("New Route Information: "+item);
        try {
            stack.push(item);
            tracker.onPush(item); // This is updating the lifetime tracker
        } catch (Exception e) {
            System.out.println("Error pushing an item in the stack: "+e.getMessage());
        }
        System.out.println("Updating Route Information: "+stack.toString("[", ">", ", "));
    }  
    
    /**
     * Test to pop an item from a stack, printing the operation and the resulting stack.
     * 
     * @param stack - the stack in which the item is pushed
     */
    private static  <T>  T testPopItem(Stackm1bc<T> stack) {
    	System.out.println();
        System.out.println("Removing Recent Route Update");  
        T item = null;
        try {
            item = stack.pop();
            System.out.println("Removed Route Update Info: "+item);  
        } catch (Exception e) {
            System.out.println("Error poping an item from the stack: "+e.getMessage());
        }
        System.out.println("Updating Route Information: "+stack.toString("[", ">", ", "));
        return item;
    }
    
    /**
     * the test stack was updated from the in-class assignment version to include
     * the lifetime tracker
     * @param <T>
     * @param s
     * @param items
     * @param numberOfPops
     * @param tracker
     */
    private static <T> void testStack(Stackm1bc<T> s, T[] items, int numberOfPops, LifetimeTracker<T> tracker) {
        System.out.println("No Worries Ahead: "+s.toString("[", ">", ", "));
        for (T item: items) {
        	testPushItem(s, item, tracker);
        }
        for (int i=0; i<numberOfPops; i++) {
        	testPopItem(s);
        }
    }
    
    /**
     * This is a class so that the items in the stack are counted, only counting items that were pushed
     * Items that are popped are not counted
     * Previous attempts resulted in the count only counting items that were in the final output of the stack
     * Meaning if everything was popped the county would be 0 even though there were 10 Road Hazards reported
     * @param <T>
     */
    public static final class LifetimeTracker<T> {
        private final java.util.Map<T,Integer> freq = new java.util.HashMap<>();
        private int total = 0;
        private T mode = null;
        private int modeCount = 0;

        public void onPush(T item) {
            total++;
            int c = freq.merge(item, 1, Integer::sum);
            if (c > modeCount || (c == modeCount && mode == null)) {
                mode = item;
                modeCount = c;
            }
        }
        public void printSummary() {
            System.out.println("=== Road Hazard Report ===");
            System.out.println("Total Road Hazard Reports: " + total);
            System.out.println(mode != null
                ? "Most Frequent Road Hazard: \"" + mode + "\" (" + modeCount + ")"
                : "Most Frequent: (none)");
            System.out.println("----------------------");
        }
        public void reset() { freq.clear(); total = 0; mode = null; modeCount = 0; }
    }
    
    /**
     * From line 103 to line 164 is the first attempt of trying to count the Road Hazards
     * This is to display previous testing effort
     */
    
    /**
     * Class for Road Hazards Count and Frequency
     * @param <T>
     */
    /**
    public static class FrequencyStats<T> {
    	public final int totalCount;
    	public final T mostFrequentItem;
    	public final int mostFrequentCount;
    	
    	public FrequencyStats(int totalCount, T mostFrequentItem, int mostFrequentCount) {
    		this.totalCount = totalCount;
    		this.mostFrequentItem = mostFrequentItem;
    		this.mostFrequentCount = mostFrequentCount;
    	}
    	
    	@Override
    	public String toString() {
    		return "Total=" + totalCount +
    				", MostFrequent=" + mostFrequentItem +
    				" (count=" + mostFrequentCount + ")";
    	}
    }
    */
    /**
    public static <T> FrequencyStats<T> computeStats(Stackm1bc<T> stack) {
    	java.util.Map<T, Integer> freq = new java.util.HashMap<>();
    	int total = 0;
    	
    	for (T x : stack) {
    		total++;
    		freq.merge(x, 1, Integer::sum);
    	}
    	
    	T mode = null;
    	int max = 0;
    	for (var e : freq.entrySet()) {
    		int c = e.getValue();
    		if (c> max || (c== max && mode == null)) {
    			mode = e.getKey();
    			max = c;
    		}
    	}
    	return new FrequencyStats<>(total, mode, max);
    }
    */
    
    /**
     * Nice Display for Road Hazard Report
     */
    /**
    public static <T> void reportStats(Stackm1bc<T> stack) {
    	FrequencyStats<T> s = computeStats(stack);
    	System.out.println("---Road Hazard Report---");
    	System.out.println("Total Road Hazards: " +s.totalCount);
    	if (s.mostFrequentItem != null) {
    		System.out.println("Most Frequent Notification: " + s.mostFrequentItem + " with a count of " + s.mostFrequentCount);
    	} else {
    		System.out.println("Most Frequent: (none)");
    	}
    	System.out.println("___________________________________________________________________");
    }
    */
    
    /**
     * @param args
     * Main Test for Dynamic Capacity Stack for Creative Assignment
     */
    public static void main(String[] args) {
		System.out.println("M1BC - Creative Assignment - by Matthew Novak");
		Date date = new Date();
		System.out.println("Executed on: "+date.toString());
		System.out.println("Test Stack for Road Hazard Updates");
		System.out.println("__________________________________________________________________");
		String[] items = {"Road Hazard Ahead", "Reduced Speed Ahead", "Emergency Vehicle Approaching - Pull Over", "Reduced Speed Ahead", "Road Work Ahead", "Heavy Traffic Ahead", "Rerouting", "Police Check Ahead", "Road Work Ahead", "Reduced Speed Ahead" };
		DynamicCapacityStackm1bc<String> dcs = new DynamicCapacityStackm1bc<>(3);
		LifetimeTracker<String> lifetime = new LifetimeTracker<>();
		testStack(dcs, items, 10, lifetime);
		System.out.println("----------------------------------------------------------------");
		lifetime.printSummary();
    }
    
}
