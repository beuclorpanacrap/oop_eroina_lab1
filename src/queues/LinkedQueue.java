package queues;

public class LinkedQueue<T> implements Queue<T> {

    private static class Node<T>{
        T value;
        Node<T> next;

        Node(T value){
            this.value = value;
        }
    }

    private Node<T> front;
    private Node<T> rear;
    private int count = 0;

    @Override
    public void enqueue(T item){
        Node<T> newNode = new Node<>(item);

        if(isEmpty()){
            front = newNode;
        } else {
            rear.next = newNode;
        }
        rear = newNode;
        count++;
    }
    @Override
    public T dequeue() {
        if (isEmpty()) {
            return null;
        }

        T item = front.value;
        front = front.next;
        count--;

        if (isEmpty()) {
            rear = null;
        }

        return item;
    }

    @Override
    public int size() {
        return count;
    }

    @Override
    public boolean isEmpty() {
        return count == 0;
    }
}
