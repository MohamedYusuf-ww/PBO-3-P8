import java.util.Scanner;

public class Biner {
    private int angka;

    Biner(int angka) {
        this.angka = angka;
    }

    String keBiner() {
        if (angka == 0) {
            return "0";
        }
        String hasil = "";
        int sisa = angka;
        while (sisa > 0) {
            hasil = (sisa % 2) + hasil;
            sisa = sisa / 2;
        }
        return hasil;
    }

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.print("Masukkan bilangan bulat (>= 0): ");
        int angka = input.nextInt();

        if (angka < 0) {
            System.out.println("Bilangan tidak boleh negatif.");
        } else {
            Biner b = new Biner(angka);
            System.out.println(angka + " dalam biner = " + b.keBiner());
        }
        input.close();
    }
}
