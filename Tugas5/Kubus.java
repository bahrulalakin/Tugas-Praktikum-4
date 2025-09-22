// Kubus.java
public class Kubus extends BangunRuang {
    private double sisi;

    // Constructor untuk membuat objek Kubus
    public Kubus(double sisi) {
        this.sisi = sisi;
    }

    // Override dan implementasi method dari BangunRuang
    @Override
    public double hitungVolume() {
        return sisi * sisi * sisi; // atau Math.pow(sisi, 3)
    }

    // Override dan implementasi method dari BangunRuang
    @Override
    public double hitungLuasPermukaan() {
        return 6 * (sisi * sisi); // atau 6 * Math.pow(sisi, 2)
    }
}