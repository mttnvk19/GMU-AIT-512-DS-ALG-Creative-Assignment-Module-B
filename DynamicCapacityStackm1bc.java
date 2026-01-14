/**
 * Module 1 B Creative Assignment
 * Dynamic Capacity Stack
 * @author Matthew Novak
 */
package m1bc;
import java.util.Iterator;
import java.util.NoSuchElementException;

/**
 * A stack with a dynamic capacity. 
 * The capacity is modified based on the current number of elements
 * It may increase or decrease as needed
 * 
 * @author Matthew Novak
 * @version 1
 */
public class DynamicCapacityStackm1bc<Item> implements Stackm1bc<Item> {
	
	/**
     * The array of elements stored in the stack.
     */
    private Item[] elements;
    
    /**
     * The current number of elements stored in the stack.
     * The size of the stack.
     */
    private int numberOfElements;
    
    /**
     * Creates an empty stack with the specified initial capacity
     * 
     * @param initialCapacity - the initial capacity of the stack
     */
    @SuppressWarnings("unchecked")
    public DynamicCapacityStackm1bc (int initialCapacity) {
        elements = (Item[]) new Object[initialCapacity];
        numberOfElements = 0;
    }   
    
    /**
     * Creates an empty stack with a default initial capacity of 10.
     */
    public DynamicCapacityStackm1bc() {
        this(10);
    } 
    
    /**
     * The number of elements in a stack is named the size of the stack. 
     * An empty stack has no elements, size zero.
     * 
     * @return the size of the stack
     */    
    @Override
    public int size() {
        return numberOfElements;
    }
    
    /**
     * Double the capacity of the current stack.
     */
    private void doubleCapacity() {
        @SuppressWarnings("unchecked")
        Item[] newElements = (Item[]) new Object[elements.length * 2];
        for (int i = 0; i < elements.length; i++) {
            newElements[i] = elements[i];
        }
        elements = newElements;
    }
    
    /**
     * Half the capacity of the current stack.
     */
    private void halfCapacity() {
    	if (numberOfElements >= elements.length/2) {
    		throw new RuntimeException("Stack is more than half full");
    	}
    	@SuppressWarnings("unchecked")
    	Item[] newElements = (Item[]) new Object[elements.length / 2];
    	for (int i = 0; i < numberOfElements; i++) {
    		newElements[i] = elements[i];
    	}
    	elements = newElements;
    }  
    
    public void push(Item item) {
        // check if the stack is full
        if (numberOfElements == elements.length) 
            doubleCapacity();
        elements[numberOfElements++] = item;
    }
    
    public Item pop() {
        // check if the stack is empty
        if (numberOfElements==0)
            throw new RuntimeException("Stack is empty");
        numberOfElements--;
        Item top = elements[numberOfElements];
        elements[numberOfElements]=null;
        if (numberOfElements<elements.length/4 && elements.length>10) {
        	halfCapacity();
        }
        return top;
    }     
    
    public Iterator<Item> iterator() {
        return new Iterator<Item>() {
            int index=0;

            @Override
            public boolean hasNext() {
                return index < numberOfElements;
            }

            @Override
            public Item next() {
                if (hasNext())
                    return elements[index++];
                throw new NoSuchElementException("No more elements in the stack.");
            }
        };
    }
    

}