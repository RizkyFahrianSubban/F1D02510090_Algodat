public class PriorityQueueManual {

    private String[] nama;
    private int[] prioritas;
    private int jumlah;
    private int kapasitas;

    public PriorityQueueManual(int kapasitas) {
        this.kapasitas = kapasitas;
        nama = new String[kapasitas];
        prioritas = new int[kapasitas];
        jumlah = 0;
    }

    public boolean isEmpty() {
        return jumlah == 0;
    }

    public boolean isFull() {
        return jumlah == kapasitas;
    }

    // Masukkan data pada posisi yang sesuai dengan prioritasnya
    public void enqueue(String namaBaru, int prioBaru) {
        if (isFull()) {
            System.out.println("Queue penuh!");
            return;
        }

        // Cari posisi: geser elemen yang prioritasnya lebih besar (lebih rendah)
        int i = jumlah - 1;
        while (i >= 0 && prioritas[i] > prioBaru) {
            nama[i + 1] = nama[i];
            prioritas[i + 1] = prioritas[i];
            i--;
        }
        nama[i + 1] = namaBaru;
        prioritas[i + 1] = prioBaru;
        jumlah++;
        System.out.println(namaBaru + " (prioritas " + prioBaru + ") masuk ke queue");
    }

    // Ambil data dengan prioritas tertinggi (ada di index 0)
    public String dequeue() {
        if (isEmpty()) {
            System.out.println("Queue kosong!");
            return null;
        }
        String hasil = nama[0];
        // Geser semua elemen ke kiri
        for (int i = 0; i < jumlah - 1; i++) {
            nama[i] = nama[i + 1];
            prioritas[i] = prioritas[i + 1];
        }
        jumlah--;
        return hasil;
    }

    public void tampil() {
        if (isEmpty()) {
            System.out.println("Queue kosong!");
            return;
        }
        System.out.println("Isi queue (prioritas tertinggi di depan):");
        for (int i = 0; i < jumlah; i++) {
            System.out.println("  " + nama[i] + " (prioritas " + prioritas[i] + ")");
        }
    }

    public static void main(String[] args) {
        PriorityQueueManual pq = new PriorityQueueManual(10);

        pq.enqueue("Pasien Biasa", 3);
        pq.enqueue("Pasien Darurat", 1);
        pq.enqueue("Pasien Kontrol", 4);
        pq.enqueue("Pasien Sakit Berat", 2);
        pq.tampil();

        System.out.println("Dilayani: " + pq.dequeue());
        System.out.println("Dilayani: " + pq.dequeue());
        pq.tampil();
    }
}