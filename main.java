
package mobil;


class Mobil {
    String merk;
    String model;
    int tahunPembuatan;

    // Method untuk menampilkan informasi mobil
    void infoMobil() {
        System.out.println("Merk: " + merk);
        System.out.println("Model: " + model);
        System.out.println("Tahun Pembuatan: " + tahunPembuatan);
    }

}

public class main{
    public static void main(String[] args) {
        // Membuat objek buku1 dari class Buku
        Mobil mobil1 = new Mobil();
        mobil1.merk = "GTR R34";
        mobil1.model = "Avanza";
        mobil1.tahunPembuatan = 2003;
        
        Mobil mobil2 = new Mobil();
        mobil2.merk = "RX7";
        mobil2.model = "suppra MK4";
        mobil2.tahunPembuatan = 2011;
        
        // Menampilkan informasi mobil
        mobil1.infoMobil();
        
        //menampilkan informasi mobil
        mobil2.infoMobil();
    }
}