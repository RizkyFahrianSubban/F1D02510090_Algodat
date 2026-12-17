public class SequentialSearch {

    // Mencari posisi indeks target secara berurutan
    // Mengembalikan indeks (0..n-1) jika ditemukan, atau -1 jika tidak ada
    public static int search(int[] data, int target) {
        for (int i = 0; i < data.length; i++) {
            if (data[i] == target) {
                return i; // Langsung berhenti begitu target ditemukan
            }
        }
        return -1; // Seluruh elemen sudah dicek dan tidak ditemukan
    }

    public static void printArray(int[] data) {
        System.out.print("Isi Array: [");
        for (int i = 0; i < data.length; i++) {
            System.out.print(data[i]);
            if (i < data.length - 1) {
                System.out.print(", ");
            }
        }
        System.out.println("]");
    }

    public static void main(String[] args) {
        int[] angka = {45, 12, 78, 34, 90, 23};
        printArray(angka);

        // Skenario 1: Data ditemukan
        int target1 = 34;
        int indeks1 = search(angka, target1);
        if (indeks1 != -1) {
            System.out.println("Data " + target1 + " ditemukan pada indeks ke-" + indeks1);
        } else {
            System.out.println("Data " + target1 + " tidak ditemukan.");
        }

        // Skenario 2: Data tidak ditemukan
        int target2 = 50;
        int indeks2 = search(angka, target2);
        if (indeks2 != -1) {
            System.out.println("Data " + target2 + " ditemukan pada indeks ke-" + indeks2);
        } else {
            System.out.println("Data " + target2 + " tidak ditemukan.");
        }
    }
}