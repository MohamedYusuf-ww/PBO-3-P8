import java.util.Scanner;

public class Faktorial {
    private int n;

    Faktorial(int n) {
        this.n = n;
    }

    long hitung() {
        long hasil = 1;
        for (int i = 2; i <= n; i++) {
            hasil *= i;
        }
        return hasil;
    }

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.print("Masukkan bilangan (0-20): ");
        int n = input.nextInt();

        if (n < 0 || n > 20) {
            System.out.println("Bilangan harus antara 0 sampai 20.");
        } else {
            Faktorial f = new Faktorial(n);
            System.out.println(n + "! = " + f.hitung());
        }
        input.close();
    }
}
