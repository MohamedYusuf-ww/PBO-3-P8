public class Barisan {
    static void isiBarisan(int[] angka) {
        angka[0] = 6;
        for (int i = 1; i < angka.length; i++) {
            angka[i] = angka[i - 1] * 2;
        }
    }

    static void tampilkan(int[] angka) {
        System.out.print("{");
        for (int i = 0; i < angka.length; i++) {
            System.out.print(angka[i]);
            if (i < angka.length - 1) {
                System.out.print(", ");
            }
        }
        System.out.println("}");
    }

    public static void main(String[] args) {
        int[] deret = new int[5];

        System.out.print("Sebelum diisi : ");
        tampilkan(deret);

        isiBarisan(deret); 

        System.out.print("Sesudah diisi : ");
        tampilkan(deret);
    }
}
