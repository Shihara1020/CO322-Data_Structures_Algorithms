import java.util.NoSuchElementException;

/**
 * Linked-list-based implementation of Stack ADT
 * @param <T> the type of elements in the stack
 */
public class LinkedStack<T> implements Stack<T> {
    
    /**
     * Node class for linked list
     */
    private static class Node<T> {
        T data;
        Node<T> next;
        
        Node(T data) {
            this.data = data;
            this.next = null;
        }
    }
    
    private Node<T> top;
    private int size;
    
    /**
     * Create an empty stack
     */
    public LinkedStack() {
        top = null;
        size = 0;
    }
    
    @Override
    public void push(T item) {
        // TODO: Complete this method
        // 1. Create a new node with the item
        Node<T> newNode = new Node<>(item);
        // 2. Set new node's next to current top
        newNode.next = top;
        // 3. Update top to the new node
        top = newNode;
        // 4. Increment size
        size++;


    }
    
    @Override
    public T pop() {
        // TODO: Complete this method
        // 1. Check if empty - throw NoSuchElementException if empty
        if (isEmpty()) {
            throw new NoSuchElementException("Stack is empty");
        }
        // 2. Save the data from top node
        T data = top.data;
        // 3. Move top to top.next
        top = top.next;
        // 4. Decrement size
        size--;
        // 5. Return the saved data
        return data;
    }
    
    @Override
    public T peek() {
        if (isEmpty()) {
            throw new NoSuchElementException("Stack is empty");
        }
        return top.data;
    }
    
    @Override
    public boolean isEmpty() {
        return top == null;
    }
    
    @Override
    public int size() {
        return size;
    }
}
