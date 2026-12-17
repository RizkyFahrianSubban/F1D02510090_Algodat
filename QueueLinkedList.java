public class QueueLinkedList {

    static class Node {
        int data;
        Node next;

        Node(int data) {
            this.data = data;
            this.next = null;
        }
    }

    private Node front; 
    private Node rear;  
    private int size;

    public boolean isEmpty() {
        return front == null;
    }

    public void enqueue(int data) {
        Node baru = new Node(data);
        if (isEmpty()) {
            front = baru;
            rear = baru;
        } else {
            rear.next = baru;
            rear = baru;
        }
        size++;
        System.out.println(data + " masuk ke queue");
    }

    public int dequeue() {
        if (isEmpty()) {
            System.out.println("Queue kosong!");
            return -1;
        }
        int data = front.data;
        front = front.next;
        if (front == null) {
            rear = null; 
        }
        size--;
        return data;
    }

    public int peek() {
        if (isEmpty()) {
            System.out.println("Queue kosong!");
            return -1;
        }
        return front.data;
    }

    public int size() {
        return size;
    }

    public void tampil() {
        if (isEmpty()) {
            System.out.println("Queue kosong!");
            return;
        }
        System.out.print("Isi queue (depan -> belakang): ");
        Node bantu = front;
        while (bantu != null) {
            System.out.print(bantu.data + " ");
            bantu = bantu.next;
        }
        System.out.println();
    }

    public static void main(String[] args) {
        QueueLinkedList q = new QueueLinkedList();

        q.enqueue(10);
        q.enqueue(20);
        q.enqueue(30);
        q.tampil();

        System.out.println("Data depan : " + q.peek());
        System.out.println("Dequeue    : " + q.dequeue());
        q.tampil();
        System.out.println("Ukuran     : " + q.size());
    }
}
