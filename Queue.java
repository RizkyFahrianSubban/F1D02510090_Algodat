import java.util.NoSuchElementException;

public class Queue {
    private static class Node {
        int data;
        Node next;

        Node(int data, Node next) {
            this.data = data;
            this.next = next;
        }
    }

    private Node front;
    private Node rear;

    public boolean isEmpty() {
        return front == null;
    }

    public void enqueue(int data) {
        Node newNode = new Node(data, null);
        if (isEmpty()) {
            front = newNode;
            rear = newNode;
        } else {
            rear.next = newNode;
            rear = newNode;
        }
    }

    public int dequeue() {
        if (isEmpty()) {
            throw new NoSuchElementException("Queue kosong.");
        }
        int dequeuedData = front.data;
        front = front.next;
        if (front == null) {
            rear = null;
        }
        return dequeuedData;
    }

    public int peek() {
        if (isEmpty()) {
            throw new NoSuchElementException("Queue kosong.");
        }
        return front.data;
    }

    public void printQueue() {
        if (isEmpty()) {
            System.out.println("Queue kosong.");
            return;
        }

        System.out.print("Queue (Front ke Rear): ");
        for (Node current = front; current != null; current = current.next) {
            System.out.print(current.data + " -> ");
        }
        System.out.println("null");
    }

    public static void main(String[] args) {
        Queue queue = new Queue();

        queue.enqueue(10);
        queue.enqueue(20);
        queue.enqueue(30);
        queue.printQueue(); // Output: Queue (Front ke Rear): 10 -> 20 -> 30 -> null

        System.out.println("Elemen terdepan (peek): " + queue.peek());

        int dihapus = queue.dequeue();
        System.out.println("Elemen dihapus (dequeue) : " + dihapus);
        queue.printQueue(); // Output: Queue (Front ke Rear): 20 -> 30 -> null
    }
}