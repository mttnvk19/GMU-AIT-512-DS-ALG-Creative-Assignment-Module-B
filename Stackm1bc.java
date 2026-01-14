/**
 * Module 1B Stack for Creative Assignment
 * @author Matthew Novak
 * Interface for Stack
 */

package m1bc;

public interface Stackm1bc<Item> extends Iterable<Item> {
	/**
     * Add the element item to the stack.
     * @param item the added element
     */
    public void push(Item item);
    
    /**
     * Remove and return the last element added to the stack (top element).
     * @return the top element, an Item
     */
    public Item pop();
    
    /**
     * The number of elements (items) in the stack is named the size of the stack.
     * @return the size of the stack (an int)
     */
    public int size();
    
    /**
     * Check if the stack is empty.
     * @return true if the stack is empty.
     */
    default public boolean isEmpty() {
        return size()==0;
    }
    
    /**
     * Creates a string representation of the stack, starting with the start string,
     * ending with the end string and separating the items with the separator.
     * The method will display the elements starting with the base of the stack.
     * 
     * @param start     - included at the beginning
     * @param end       - included at the end
     * @param separator - included between elements
     * @return the generated String
     */
    default public String toString(String start, String end, String separator) {
        String result = start;
        boolean needSeparator = false;
        for (Item item : this) {
            if (needSeparator) {
                result += separator;
            } else {
                needSeparator = true;
            }
            result += item.toString();
        }
        result += end;
        return result;
    }

}
