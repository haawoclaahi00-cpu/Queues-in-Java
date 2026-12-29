public class LinkedQueue<E> {

    public E isEmpty() {
        return null;
    }

    private class Node {
        E data;
        Node next;

        Node(E data) {
            this.data = data;
            this.next = null;
        }
    }

    private Node front;
    private Node rear;
    private int size;

    public LinkedQueue() {
        front = null;
        rear = null;
        size = 0;
    }

    public void enqueue(E item) {
        Node newNode = new Node(item);

        if (rear == null) {
            front = newNode;
            rear = newNode;
        } else {
            rear.next = newNode;
            rear = newNode;
        }

        size++;
    }

    public E dequeue() {
        if (front == null) {
            return null;
        }

        E removed = front.data;
        front = front.next;

        if (front == null) {
            rear = null;
        }

        size--;
        return removed;
    }

    public E first() {
        if (front == null) {
            return null;
        }

        return front.data;
    }

    public int size() {
        return size;
    }

    public void printQueue() {
        Node current = front;

        while (current != null) {
            System.out.print(current.data + " ");
            current = current.next;
        }

        System.out.println();
    }
}