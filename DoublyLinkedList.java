// 2. Implementasi Doubly Linked List (tanpa konsep queue)
public class DoublyLinkedList {

    // Node punya 2 penunjuk: prev (sebelumnya) dan next (sesudahnya)
    static class Node {
        int data;
        Node prev;
        Node next;

        Node(int data) {
            this.data = data;
        }
    }

    private Node head;
    private Node tail;
    private int size;

    public boolean isEmpty() {
        return head == null;
    }

    public int size() {
        return size;
    }

    // Tambah di awal list
    public void tambahDepan(int data) {
        Node baru = new Node(data);
        if (isEmpty()) {
            head = baru;
            tail = baru;
        } else {
            baru.next = head;
            head.prev = baru;
            head = baru;
        }
        size++;
        System.out.println(data + " ditambah di depan");
    }

    // Tambah di akhir list
    public void tambahBelakang(int data) {
        Node baru = new Node(data);
        if (isEmpty()) {
            head = baru;
            tail = baru;
        } else {
            tail.next = baru;
            baru.prev = tail;
            tail = baru;
        }
        size++;
        System.out.println(data + " ditambah di belakang");
    }

    // Hapus node pertama
    public boolean hapusDepan() {
        if (isEmpty()) {
            System.out.println("List kosong!");
            return false;
        }
        int data = head.data;
        head = head.next;
        if (head == null) {
            tail = null;
        } else {
            head.prev = null;
        }
        size--;
        System.out.println(data + " dihapus dari depan");
        return true;
    }

    // Hapus node terakhir (langsung lewat tail, tanpa menelusuri list)
    public boolean hapusBelakang() {
        if (isEmpty()) {
            System.out.println("List kosong!");
            return false;
        }
        int data = tail.data;
        tail = tail.prev;
        if (tail == null) {
            head = null;
        } else {
            tail.next = null;
        }
        size--;
        System.out.println(data + " dihapus dari belakang");
        return true;
    }

    // Hapus node pertama yang berisi nilai tertentu
    public boolean hapusNilai(int data) {
        Node bantu = head;
        while (bantu != null && bantu.data != data) {
            bantu = bantu.next;
        }
        if (bantu == null) {
            System.out.println(data + " tidak ditemukan");
            return false;
        }
        if (bantu == head) {
            return hapusDepan();
        }
        if (bantu == tail) {
            return hapusBelakang();
        }
        bantu.prev.next = bantu.next;
        bantu.next.prev = bantu.prev;
        size--;
        System.out.println(data + " dihapus dari list");
        return true;
    }

    public boolean cari(int data) {
        Node bantu = head;
        while (bantu != null) {
            if (bantu.data == data) {
                return true;
            }
            bantu = bantu.next;
        }
        return false;
    }

    // Tampil dari awal ke akhir
    public void tampilMaju() {
        System.out.print("Awal -> Akhir: ");
        Node bantu = head;
        while (bantu != null) {
            System.out.print(bantu.data + " ");
            bantu = bantu.next;
        }
        System.out.println();
    }

    // Tampil dari akhir ke awal (keuntungan doubly linked list)
    public void tampilMundur() {
        System.out.print("Akhir -> Awal: ");
        Node bantu = tail;
        while (bantu != null) {
            System.out.print(bantu.data + " ");
            bantu = bantu.prev;
        }
        System.out.println();
    }

    public static void main(String[] args) {
        DoublyLinkedList list = new DoublyLinkedList();

        list.tambahBelakang(5);
        list.tambahBelakang(15);
        list.tambahBelakang(25);
        list.tambahDepan(1);
        list.tampilMaju();
        list.tampilMundur();

        list.hapusNilai(15);
        list.hapusBelakang();
        list.tampilMaju();
        list.tampilMundur();
        System.out.println("Ukuran     : " + list.size());
    }
}
