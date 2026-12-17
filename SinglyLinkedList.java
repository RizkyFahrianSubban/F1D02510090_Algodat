// 1. Implementasi Singly Linked List (tanpa konsep queue)
public class SinglyLinkedList {

    // Node punya 1 penunjuk: next (sesudahnya)
    static class Node {
        int data;
        Node next;

        Node(int data) {
            this.data = data;
            this.next = null;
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
        }
        size--;
        System.out.println(data + " dihapus dari depan");
        return true;
    }

    // Hapus node terakhir (harus menelusuri dari head)
    public boolean hapusBelakang() {
        if (isEmpty()) {
            System.out.println("List kosong!");
            return false;
        }
        int data = tail.data;
        if (head == tail) {
            head = null;
            tail = null;
        } else {
            Node bantu = head;
            while (bantu.next != tail) {
                bantu = bantu.next;
            }
            bantu.next = null;
            tail = bantu;
        }
        size--;
        System.out.println(data + " dihapus dari belakang");
        return true;
    }

    // Hapus node pertama yang berisi nilai tertentu
    public boolean hapusNilai(int data) {
        if (isEmpty()) {
            System.out.println("List kosong!");
            return false;
        }
        if (head.data == data) {
            return hapusDepan();
        }
        Node bantu = head;
        while (bantu.next != null && bantu.next.data != data) {
            bantu = bantu.next;
        }
        if (bantu.next == null) {
            System.out.println(data + " tidak ditemukan");
            return false;
        }
        if (bantu.next == tail) {
            tail = bantu;
        }
        bantu.next = bantu.next.next;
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

    public void tampil() {
        if (isEmpty()) {
            System.out.println("List kosong!");
            return;
        }
        System.out.print("Isi list (awal -> akhir): ");
        Node bantu = head;
        while (bantu != null) {
            System.out.print(bantu.data + " ");
            bantu = bantu.next;
        }
        System.out.println();
    }

    public static void main(String[] args) {
        SinglyLinkedList list = new SinglyLinkedList();

        list.tambahBelakang(10);
        list.tambahBelakang(20);
        list.tambahBelakang(30);
        list.tambahDepan(5);
        list.tampil();

        System.out.println("Cari 20    : " + list.cari(20));
        System.out.println("Cari 99    : " + list.cari(99));

        list.hapusDepan();
        list.hapusBelakang();
        list.hapusNilai(20);
        list.tampil();
        System.out.println("Ukuran     : " + list.size());
    }
}
