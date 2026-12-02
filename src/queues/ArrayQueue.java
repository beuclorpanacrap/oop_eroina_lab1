package queues;

public class ArrayQueue<T> implements Queue<T> {

    private Object[] items = new Object[4];
    private int count = 0;

    @Override
    public void enqueue(T item) {
        if (count == items.length) {
            Object[] bigger = new Object[items.length * 2];

            for (int i = 0; i < count; i++) {
                bigger[i] = items[i];
            }

            items = bigger;
        }

        items[count] = item;
        count++;
    }

    @Override
    public T dequeue() {
        if (isEmpty()) {
            return null;
        }

        T item = (T) items[0];

        for (int i = 1; i < count; i++) {
            items[i - 1] = items[i];
        }

        count--;
        items[count] = null;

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
