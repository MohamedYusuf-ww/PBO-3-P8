public class Persegi {
    private double panjang;
    private double lebar;

    Persegi(double panjang, double lebar) {
        this.panjang = panjang;
        this.lebar = lebar;
    }

    double hitungLuas() {
        return panjang * lebar;
    }

    double luasSelisih(Persegi dalam) {
        return this.hitungLuas() - dalam.hitungLuas();
    }

    public static void main(String[] args) {
        Persegi luar = new Persegi(10, 5);
        Persegi dalam = new Persegi(8, 4);

        double luasHitam = luar.luasSelisih(dalam);

        System.out.println("Luas bidang luar  : " + luar.hitungLuas());
        System.out.println("Luas bidang putih : " + dalam.hitungLuas());
        System.out.println("Luas bidang hitam : " + luasHitam);
    }
}
