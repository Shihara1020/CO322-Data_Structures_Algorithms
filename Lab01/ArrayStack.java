import java.util.NoSuchElementException;

/**
 * Array-based implementation of Stack ADT
 * @param <T> the type of elements in the stack
 */
public class ArrayStack<T> implements Stack<T> {
    private T[] data;
    private int top;           // Index of top element (-1 when empty)
    private static final int DEFAULT_CAPACITY = 10;
    
    /**
     * Create a stack with specified capacity
     * @param capacity the maximum capacity of the stack
     */
    @SuppressWarnings("unchecked")
    public ArrayStack(int capacity) {
        data = (T[]) new Object[capacity];
        top = -1;  // Empty stack
    }
    
    /**
     * Create a stack with default capacity
     */
    public ArrayStack() {
        this(DEFAULT_CAPACITY);
    }
    
    @Override
    public void push(T item) {
        // TODO: Complete this method
        // 1. Check if stack is full using isFull() - throw IllegalStateException if full
        if(isFull()){
            throw new IllegalStateException("Stack is full");
        }
        // 2. Increment top
        top++;
        // 3. Store item at data[top]
        data[top]=item;
    }
    
    @Override
    public T pop() {
        // TODO: Complete this method
        // 1. Check if stack is empty - throw NoSuchElementException if empty
        if(isEmpty()){
            throw new NoSuchElementException("Stack is empty");
        }
        // 2. Get the item at data[top]
        T item= data[top];
        // 3. Set data[top] to null (for garbage collection)
        data[top]=null;
        // 4. Decrement top
        top--;
        // 5. Return the item
        return item;
    }
    
    @Override
    public T peek() {
        if (isEmpty()) {
            throw new NoSuchElementException("Stack is empty");
        }
        return data[top];
    }
    
    @Override
    public boolean isEmpty() {
        return top == -1;
    }
    
    @Override
    public int size() {
        return top + 1;
    }
    
    /**
     * Check if the stack is full
     * @return true if stack is full, false otherwise
     */
    public boolean isFull() {
        // TODO: Complete this method
        // Check if top has reached the last valid index
        return false;
    }
}
