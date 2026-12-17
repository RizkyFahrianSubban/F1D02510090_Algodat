public class QueueCircularArray {

    private int[] data;
    private int front;     // index elemen depan
    private int rear;      // index elemen belakang
    private int jumlah;    // banyak elemen saat ini
    private int kapasitas;

    public QueueCircularArray(int kapasitas) {
        this.kapasitas = kapasitas;
        data = new int[kapasitas];
        front = 0;
        rear = -1;
        jumlah = 0;
    }

    public boolean isEmpty() {
        return jumlah == 0;
    }

    public boolean isFull() {
        return jumlah == kapasitas;
    }

    public void enqueue(int nilai) {
        if (isFull()) {
            System.out.println("Queue penuh! " + nilai + " tidak bisa masuk");
            return;
        }
        rear = (rear + 1) % kapasitas; // berputar ke 0 jika sudah di ujung
        data[rear] = nilai;
        jumlah++;
        System.out.println(nilai + " masuk ke queue");
    }

    public int dequeue() {
        if (isEmpty()) {
            System.out.println("Queue kosong!");
            return -1;
        }
        int nilai = data[front];
        front = (front + 1) % kapasitas;
        jumlah--;
        return nilai;
    }

    public int peek() {
        if (isEmpty()) {
            System.out.println("Queue kosong!");
            return -1;
        }
        return data[front];
    }

    public void tampil() {
        if (isEmpty()) {
            System.out.println("Queue kosong!");
            return;
        }
        System.out.print("Isi queue: ");
        for (int i = 0; i < jumlah; i++) {
            int index = (front + i) % kapasitas;
            System.out.print(data[index] + " ");
        }
        System.out.println();
    }

    public static void main(String[] args) {
        QueueCircularArray q = new QueueCircularArray(5);

        q.enqueue(1);
        q.enqueue(2);
        q.enqueue(3);
        q.enqueue(4);
        q.enqueue(5);
        q.enqueue(6);   // penuh, ditolak
        q.tampil();

        System.out.println("Dequeue: " + q.dequeue());
        System.out.println("Dequeue: " + q.dequeue());
        q.tampil();

        // Sekarang ada ruang kosong di depan array -> rear berputar ke index 0
        q.enqueue(7);
        q.enqueue(8);
        q.tampil();
    }
}
