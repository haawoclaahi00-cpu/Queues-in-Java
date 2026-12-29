public class CircularArrayQueue<E> {

    private E[] data;
    private int front;
    private int size;
    private int capacity;

    public CircularArrayQueue(int capacity) {
        this.capacity = capacity;
        data = (E[]) new Object[capacity];
        front = 0;
        size = 0;
    }

    public void enqueue(E element) {

        if (size == capacity) {
            expandCapacity();
        }

        int rear = (front + size) % capacity;
        data[rear] = element;
        size++;
    }

    public E dequeue() {

        if (size == 0) {
            return null;
        }

        E removed = data[front];
        data[front] = null;
        front = (front + 1) % capacity;
        size--;

        return removed;
    }

    public E first() {
        if (size == 0) {
            return null;
        }

        return data[front];
    }

    public int size() {
        return size;
    }

    public void printQueue() {

        for (int i = 0; i < size; i++) {
            System.out.print(data[(front + i) % capacity] + " ");
        }

        System.out.println();
    }

    private void expandCapacity() {

        E[] larger = (E[]) new Object[capacity * 2];

        for (int i = 0; i < size; i++) {
            larger[i] = data[(front + i) % capacity];
        }

        data = larger;
        front = 0;
        capacity = capacity * 2;
    }
}