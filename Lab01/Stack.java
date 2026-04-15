import java.util.NoSuchElementException;

/**
 * Stack ADT Interface
 * A Last-In-First-Out (LIFO) data structure
 */
public interface Stack<T> {
    /**
     * Add an element to the top of the stack
     * @param item the element to push
     * @throws IllegalStateException if stack is full (for bounded stacks)
     */
    void push(T item);
    
    /**
     * Remove and return the top element
     * @return the top element
     * @throws NoSuchElementException if stack is empty
     */
    T pop();
    
    /**
     * Return the top element without removing it
     * @return the top element
     * @throws NoSuchElementException if stack is empty
     */
    T peek();
    
    /**
     * Check if the stack is empty
     * @return true if stack is empty, false otherwise
     */
    boolean isEmpty();
    
    /**
     * Get the number of elements in the stack
     * @return the size of the stack
     */
    int size();
}
