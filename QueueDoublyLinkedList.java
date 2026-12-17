// 2. Implementasi Queue menggunakan Doubly Linked List
public class QueueDoublyLinkedList {

    // Node punya 2 penunjuk: prev (sebelumnya) dan next (sesudahnya)
    static class Node {
        int data;
        Node prev;
        Node next;

        Node(int data) {
            this.data = data;
        }
    }

    private Node front;
    private Node rear;
    private int size;

    public boolean isEmpty() {
        return front == null;
    }

    // Tambah di belakang
    public void enqueue(int data) {
        Node baru = new Node(data);
        if (isEmpty()) {
            front = baru;
            rear = baru;
        } else {
            rear.next = baru;
            baru.prev = rear;
            rear = baru;
        }
        size++;
        System.out.println(data + " masuk ke queue");
    }

    // Ambil dari depan
    public int dequeue() {
        if (isEmpty()) {
            System.out.println("Queue kosong!");
            return -1;
        }
        int data = front.data;
        front = front.next;
        if (front == null) {
            rear = null;
        } else {
            front.prev = null;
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

    // Tampil dari depan ke belakang
    public void tampilMaju() {
        System.out.print("Depan -> Belakang: ");
        Node bantu = front;
        while (bantu != null) {
            System.out.print(bantu.data + " ");
            bantu = bantu.next;
        }
        System.out.println();
    }

    // Tampil dari belakang ke depan (keuntungan doubly linked list)
    public void tampilMundur() {
        System.out.print("Belakang -> Depan: ");
        Node bantu = rear;
        while (bantu != null) {
            System.out.print(bantu.data + " ");
            bantu = bantu.prev;
        }
        System.out.println();
    }

    public static void main(String[] args) {
        QueueDoublyLinkedList q = new QueueDoublyLinkedList();

        q.enqueue(5);
        q.enqueue(15);
        q.enqueue(25);
        q.enqueue(35);
        q.tampilMaju();
        q.tampilMundur();

        System.out.println("Dequeue: " + q.dequeue());
        q.tampilMaju();
        q.tampilMundur();
    }
}
