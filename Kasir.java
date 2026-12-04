import java.util.Scanner;

public class Kasir {
    private double harga;
    private int jumlah;
    private double diskon;
    private double total;

    Kasir(double harga) {
        this.harga = harga;
        this.jumlah = 1;
        this.diskon = 0;
        hitungTotal();
    }

    Kasir(double harga, int jumlah) {
        this.harga = harga;
        this.jumlah = jumlah;
        this.diskon = 0;
        hitungTotal();
    }

    Kasir(double harga, int jumlah, double diskon) {
        this.harga = harga;
        this.jumlah = jumlah;
        this.diskon = diskon;
        hitungTotal();
    }

    private void hitungTotal() {
        double subtotal = harga * jumlah;
        total = subtotal - (subtotal * diskon / 100);
    }

    void tampilkan() {
        System.out.println("----- STRUK -----");
        System.out.println("Harga barang  : " + harga);
        System.out.println("Jumlah barang : " + jumlah);
        System.out.println("Diskon        : " + diskon + "%");
        System.out.println("Total harga   : " + total);
    }

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.println("Data apa yang diisi?");
        System.out.println("1. Harga barang saja");
        System.out.println("2. Harga barang dan jumlah barang");
        System.out.println("3. Data lengkap (harga, jumlah, diskon)");
        System.out.print("Pilihan (1/2/3): ");
        int pilihan = input.nextInt();

        System.out.print("Harga barang : ");
        double harga = input.nextDouble();

        Kasir kasir;
        if (pilihan == 1) {
            kasir = new Kasir(harga);
        } else if (pilihan == 2) {
            System.out.print("Jumlah barang: ");
            int jumlah = input.nextInt();
            kasir = new Kasir(harga, jumlah);
        } else {
            System.out.print("Jumlah barang: ");
            int jumlah = input.nextInt();
            System.out.print("Diskon (%)   : ");
            double diskon = input.nextDouble();
            kasir = new Kasir(harga, jumlah, diskon);
        }

        kasir.tampilkan();
        input.close();
    }
}
