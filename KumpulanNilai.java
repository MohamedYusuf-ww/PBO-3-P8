import java.util.Scanner;

class HasilRataRata {
    int banyakData;
    double jumlah;
    double rataRata;

    HasilRataRata(int banyakData, double jumlah, double rataRata) {
        this.banyakData = banyakData;
        this.jumlah = jumlah;
        this.rataRata = rataRata;
    }
}

public class KumpulanNilai {
    private double[] nilai;

    KumpulanNilai(double[] nilai) {
        this.nilai = nilai;
    }

    HasilRataRata hitungRataRata() {
        double jumlah = 0;
        for (int i = 0; i < nilai.length; i++) {
            jumlah += nilai[i];
        }
        double rata = jumlah / nilai.length;
        return new HasilRataRata(nilai.length, jumlah, rata);
    }

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.print("Berapa banyak nilai? ");
        int n = input.nextInt();

        double[] data = new double[n];
        for (int i = 0; i < n; i++) {
            System.out.print("Nilai ke-" + (i + 1) + ": ");
            data[i] = input.nextDouble();
        }

        KumpulanNilai kn = new KumpulanNilai(data);
        HasilRataRata hasil = kn.hitungRataRata();

        System.out.println("Banyak data : " + hasil.banyakData);
        System.out.println("Jumlah      : " + hasil.jumlah);
        System.out.println("Rata-rata   : " + hasil.rataRata);
        input.close();
    }
}
