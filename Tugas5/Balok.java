// Balok.java
public class Balok extends BangunRuang {
    private double panjang;
    private double lebar;
    private double tinggi;

    // Constructor untuk membuat objek Balok
    public Balok(double panjang, double lebar, double tinggi) {
        this.panjang = panjang;
        this.lebar = lebar;
        this.tinggi = tinggi;
    }

    // Override dan implementasi method dari BangunRuang
    @Override
    public double hitungVolume() {
        return panjang * lebar * tinggi;
    }

    // Override dan implementasi method dari BangunRuang
    @Override
    public double hitungLuasPermukaan() {
        return 2 * ((panjang * lebar) + (panjang * tinggi) + (lebar * tinggi));
    }
}