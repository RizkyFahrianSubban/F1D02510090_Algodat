public class Sorting {

    // ===== 1. BUBBLE SORT =====
    // Membandingkan dua elemen bersebelahan, tukar jika urutannya salah
    static void bubbleSort(int[] a) {
        int n = a.length;
        for (int i = 0; i < n - 1; i++) {
            for (int j = 0; j < n - 1 - i; j++) {
                if (a[j] > a[j + 1]) {
                    int temp = a[j];
                    a[j] = a[j + 1];
                    a[j + 1] = temp;
                }
            }
        }
    }

    // ===== 2. QUICK SORT =====
    // Pilih pivot, bagi array menjadi bagian kecil dan besar, lalu urutkan rekursif
    static void quickSort(int[] a, int low, int high) {
        if (low < high) {
            int p = partisi(a, low, high);
            quickSort(a, low, p - 1);
            quickSort(a, p + 1, high);
        }
    }

    static int partisi(int[] a, int low, int high) {
        int pivot = a[high];       // pivot = elemen paling kanan
        int i = low - 1;
        for (int j = low; j < high; j++) {
            if (a[j] < pivot) {
                i++;
                int temp = a[i];
                a[i] = a[j];
                a[j] = temp;
            }
        }
        int temp = a[i + 1];
        a[i + 1] = a[high];
        a[high] = temp;
        return i + 1;
    }

    // ===== 3. SELECTION SORT =====
    // Cari nilai terkecil, letakkan di posisi paling depan yang belum terurut
    static void selectionSort(int[] a) {
        int n = a.length;
        for (int i = 0; i < n - 1; i++) {
            int min = i;
            for (int j = i + 1; j < n; j++) {
                if (a[j] < a[min]) {
                    min = j;
                }
            }
            int temp = a[min];
            a[min] = a[i];
            a[i] = temp;
        }
    }

    // ===== 4. INSERTION SORT =====
    // Ambil satu elemen, sisipkan ke posisi yang tepat di bagian kiri yang sudah terurut
    static void insertionSort(int[] a) {
        int n = a.length;
        for (int i = 1; i < n; i++) {
            int kunci = a[i];
            int j = i - 1;
            while (j >= 0 && a[j] > kunci) {
                a[j + 1] = a[j];
                j--;
            }
            a[j + 1] = kunci;
        }
    }

    // ===== 5. SHELL SORT =====
    // Insertion sort dengan jarak (gap) yang semakin mengecil
    static void shellSort(int[] a) {
        int n = a.length;
        for (int gap = n / 2; gap > 0; gap = gap / 2) {
            for (int i = gap; i < n; i++) {
                int temp = a[i];
                int j = i;
                while (j >= gap && a[j - gap] > temp) {
                    a[j] = a[j - gap];
                    j = j - gap;
                }
                a[j] = temp;
            }
        }
    }

    // ===== 6. MERGE SORT =====
    // Bagi array jadi dua, urutkan masing-masing, lalu gabungkan
    static void mergeSort(int[] a, int kiri, int kanan) {
        if (kiri < kanan) {
            int tengah = (kiri + kanan) / 2;
            mergeSort(a, kiri, tengah);
            mergeSort(a, tengah + 1, kanan);
            gabung(a, kiri, tengah, kanan);
        }
    }

    static void gabung(int[] a, int kiri, int tengah, int kanan) {
        int[] temp = new int[kanan - kiri + 1];
        int i = kiri;
        int j = tengah + 1;
        int k = 0;

        while (i <= tengah && j <= kanan) {
            if (a[i] <= a[j]) {
                temp[k++] = a[i++];
            } else {
                temp[k++] = a[j++];
            }
        }
        while (i <= tengah) {
            temp[k++] = a[i++];
        }
        while (j <= kanan) {
            temp[k++] = a[j++];
        }
        for (int x = 0; x < temp.length; x++) {
            a[kiri + x] = temp[x];
        }
    }

    // ===== Fungsi bantu =====
    static void cetak(String judul, int[] a) {
        System.out.print(judul + ": ");
        for (int i = 0; i < a.length; i++) {
            System.out.print(a[i] + " ");
        }
        System.out.println();
    }

    static int[] salin(int[] a) {
        int[] b = new int[a.length];
        for (int i = 0; i < a.length; i++) {
            b[i] = a[i];
        }
        return b;
    }

    // ===== PROGRAM UTAMA =====
    public static void main(String[] args) {
        int[] data = {64, 25, 12, 22, 11, 90, 5, 38};

        cetak("Data awal      ", data);
        System.out.println();

        int[] a = salin(data);
        bubbleSort(a);
        cetak("Bubble Sort   ", a);

        a = salin(data);
        quickSort(a, 0, a.length - 1);
        cetak("Quick Sort    ", a);

        a = salin(data);
        selectionSort(a);
        cetak("Selection Sort", a);

        a = salin(data);
        insertionSort(a);
        cetak("Insertion Sort", a);

        a = salin(data);
        shellSort(a);
        cetak("Shell Sort    ", a);

        a = salin(data);
        mergeSort(a, 0, a.length - 1);
        cetak("Merge Sort    ", a);
    }
}