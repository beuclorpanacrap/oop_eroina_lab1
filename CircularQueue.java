public class CircularQueue<T> implements Queue<T> {
    private final Object[] items;
    private int front = 0;
    private int rear = 0;
    private int count = 0;

    public CircularQueue(int capacity){
        if (capacity <=0){
            throw new IllegalArgumentException("Capacity must be positive");
        }
        items = new Object[capacity];
    }
    @Override
    public void enqueue(T item){
        if (isFull()) {
            throw new QueueFullException("Queue is full");
        }
        items[rear]  = item;
        rear = (rear + 1) % items.length;
        count++;
    }

    @Override
    @SuppressWarnings("unchecked")
    public T dequeue(){
        if (isEmpty()) {
            return null;
        }
        T item = (T) items[front];
        items[front] = null;
        front = (front + 1) % items.length;
        count--;
        return item;
    }
    @Override
    public int size() {
        return count;
    }
    @Override
    public boolean isEmpty(){
        return count == 0;
    }
    @Override
    public boolean isFull() {
        return count == items.length;
    }
}
