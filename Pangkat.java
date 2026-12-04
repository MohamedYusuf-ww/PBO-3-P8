import java.util.Scanner;

public class Pangkat {
    private int basis;
    private int eksponen;

    Pangkat(int basis, int eksponen) {
        this.basis = basis;
        this.eksponen = eksponen;
    }

    long hitung() {
        long hasil = 1;
        for (int i = 1; i <= eksponen; i++) {
            hasil *= basis;
        }
        return hasil;
    }

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.print("Masukkan bilangan dasar : ");
        int basis = input.nextInt();
        System.out.print("Masukkan pangkat (>= 0) : ");
        int eksponen = input.nextInt();

        if (eksponen < 0) {
            System.out.println("Pangkat tidak boleh negatif.");
        } else {
            Pangkat p = new Pangkat(basis, eksponen);
            System.out.println(basis + " ^ " + eksponen + " = " + p.hitung());
        }
        input.close();
    }
}
