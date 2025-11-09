import java.util.Scanner;

public class HitungAngka {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        int angka;
        int terbesar = Integer.MIN_VALUE; // nilai awal terkecil
        int terkecil = Integer.MAX_VALUE; // nilai awal terbesar
        int total = 0;
        int count = 0;
        char lagi;

        do {
            System.out.print("Masukkan angka: ");
            angka = input.nextInt();

            // cek angka terbesar dan terkecil
            if (angka > terbesar) {
                terbesar = angka;
            }
            if (angka < terkecil) {
                terkecil = angka;
            }

            total += angka;
            count++;

            System.out.print("Ingin menambah angka lagi? (y/n): ");
            lagi = input.next().charAt(0);

        } while (lagi == 'y' || lagi == 'Y');

        double rataRata = (double) total / count;

        System.out.println("\n=== HASIL PERHITUNGAN ===");
        System.out.println("Angka Terbesar : " + terbesar);
        System.out.println("Angka Terkecil : " + terkecil);
        System.out.println("Jumlah Total   : " + total);
        System.out.println("Rata-rata      : " + rataRata);

        input.close();
    }
}