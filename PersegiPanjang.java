/**
 * Kelas PersegiPanjang digunakan untuk menghitung luas dan keliling persegi panjang.
 * Contoh penggunaan:
 *     PersegiPanjang p = new PersegiPanjang(5, 3);
 *     System.out.println(p.hitungLuas());
 * javadoc -d docs PersegiPanjang.java
 * @author Ghina
 * @version 1.0
 */
public class PersegiPanjang {
    private double panjang;
    private double lebar;

    /**
     * Konstruktor untuk membuat objek PersegiPanjang.
     * @param panjang nilai panjang sisi persegi panjang
     * @param lebar nilai lebar sisi persegi panjang
     */
    public PersegiPanjang(double panjang, double lebar) {
        this.panjang = panjang;
        this.lebar = lebar;
    }

    /**
     * Menghitung luas persegi panjang.
     * @return hasil luas persegi panjang
     */
    public double hitungLuas() {
        return panjang * lebar;
    }

    /**
     * Menghitung keliling persegi panjang.
     * @return hasil keliling persegi panjang
     */
    public double hitungKeliling() {
        return 2 * (panjang + lebar);
    }

    /**
     * Method utama untuk menjalankan program.
     * @param args argumen baris perintah
     */
    public static void main(String[] args) {
        PersegiPanjang p = new PersegiPanjang(5, 3);
        System.out.println("Luas: " + p.hitungLuas());
        System.out.println("Keliling: " + p.hitungKeliling());
    }
}
