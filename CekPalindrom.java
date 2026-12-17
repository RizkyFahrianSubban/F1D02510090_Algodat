import java.util.LinkedList;
import java.util.Queue;
import java.util.Scanner;
import java.util.Stack;

// 3. Mengecek Palindrom menggunakan Queue dan Stack
// Ide: Queue mengeluarkan huruf dari DEPAN, Stack mengeluarkan huruf dari BELAKANG.
// Jika semua huruf yang keluar selalu sama, berarti kata tersebut palindrom.
public class CekPalindrom {

    public static boolean isPalindrom(String teks) {
        Queue<Character> queue = new LinkedList<>();
        Stack<Character> stack = new Stack<>();

        // Hanya ambil huruf/angka, abaikan spasi & tanda baca, abaikan besar-kecil huruf
        for (int i = 0; i < teks.length(); i++) {
            char c = Character.toLowerCase(teks.charAt(i));
            if (Character.isLetterOrDigit(c)) {
                queue.add(c);   // masuk queue
                stack.push(c);  // masuk stack
            }
        }

        // Bandingkan huruf depan (queue) dengan huruf belakang (stack)
        while (!queue.isEmpty()) {
            char depan = queue.remove();
            char belakang = stack.pop();
            if (depan != belakang) {
                return false;
            }
        }
        return true;
    }

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.print("Masukkan kata/kalimat: ");
        String teks = input.nextLine();

        if (isPalindrom(teks)) {
            System.out.println("\"" + teks + "\" adalah PALINDROM");
        } else {
            System.out.println("\"" + teks + "\" BUKAN palindrom");
        }
        input.close();
    }
}
