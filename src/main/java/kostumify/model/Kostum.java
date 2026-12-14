/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package kostumify.model;
import java.io.Serializable;

/**
 * Merepresentasikan kostum yang tersedia untuk disewakan.
 * Menyimpan informasi kode, nama, harga sewa, stok, dan kondisi kostum.
 */
public abstract class Kostum implements Serializable {

    private static final long serialVersionUID = 1L;
    private String kodeKostum;
    private String namaKostum;
    private double hargaSewa;
    private int stok;
    private String kondisi;

    private static int jumlahKostum = 0;

    
    /**
    * Membuat objek kostum baru dengan data yang diberikan.
    *
    * @param kodeKostum kode unik kostum
    * @param namaKostum nama kostum
    * @param hargaSewa harga sewa kostum
    * @param stok jumlah stok kostum
    * @param kondisi kondisi kostum
    * @throws IllegalArgumentException jika data tidak memenuhi validasi
    */
    public Kostum(String kodeKostum, String namaKostum,
                  double hargaSewa, int stok, String kondisi) {

        // MODUL 4 - penggunaan this
        this.setKodeKostum(kodeKostum);
        this.setNamaKostum(namaKostum);
        this.setHargaSewa(hargaSewa);
        this.setStok(stok);
        this.setKondisi(kondisi);

        jumlahKostum++;
    }

    // MODUL 4 - GETTER DAN SETTER
/**
 * Mengambil kode unik kostum.
 *
 * @return kode kostum
 */
    public String getKodeKostum() {
        return kodeKostum;
    }

    /**
    * Mengatur kode unik kostum.
    *
    * @param kodeKostum kode kostum yang akan ditetapkan
    * @throws IllegalArgumentException jika kode kosong atau null
    */
    public void setKodeKostum(String kodeKostum) {
        if (kodeKostum == null || kodeKostum.trim().isEmpty()) {
            throw new IllegalArgumentException("Kode kostum tidak boleh kosong.");
        }
        this.kodeKostum = kodeKostum.trim();
    }

    /**
    * Mengatur nama kostum.
    *
    * @param namaKostum nama kostum yang akan ditetapkan
    * @throws IllegalArgumentException jika nama kosong atau null
    */
    public void setNamaKostum(String namaKostum) {
        if (namaKostum == null || namaKostum.trim().isEmpty()) {
            throw new IllegalArgumentException("Nama kostum tidak boleh kosong.");
        }
        this.namaKostum = namaKostum.trim();
    }

    /**
    * Mengatur harga sewa kostum.
    *
    * @param hargaSewa harga sewa yang akan ditetapkan
    * @throws IllegalArgumentException jika harga tidak valid atau kurang dari/sama dengan nol
    */
    public void setHargaSewa(double hargaSewa) {
        if (!Double.isFinite(hargaSewa) || hargaSewa <= 0) {
            throw new IllegalArgumentException("Harga sewa harus lebih dari 0.");
        }
        this.hargaSewa = hargaSewa;
    }

    /**
    * Mengatur jumlah stok kostum.
    *
    * @param stok jumlah stok yang akan ditetapkan
    * @throws IllegalArgumentException jika stok bernilai negatif
    */
    public void setStok(int stok) {
        if (stok < 0) {
            throw new IllegalArgumentException("Stok tidak boleh negatif.");
        }
        this.stok = stok;
    }

    
    /**
    * Mengatur kondisi kostum.
    *
    * @param kondisi kondisi kostum yang akan ditetapkan
    * @throws IllegalArgumentException jika kondisi kosong atau null
    */
    public void setKondisi(String kondisi) {
        if (kondisi == null || kondisi.trim().isEmpty()) {
            throw new IllegalArgumentException("Kondisi kostum tidak boleh kosong.");
        }
        this.kondisi = kondisi.trim();
    }
    /**
     * Mengambil nama kostum.
     *
     * @return nama kostum
     */  
    public String getNamaKostum() {
        return namaKostum;
    }

    /**
    * Mengambil harga sewa kostum.
    *
    * @return harga sewa kostum
    */
    public double getHargaSewa() {
        return hargaSewa;
    }

    /**
    * Mengambil jumlah stok kostum.
    *
    * @return jumlah stok kostum
    */
    public int getStok() {
        return stok;
    }

    
    /**
    * Mengambil kondisi kostum.
    *
    * @return kondisi kostum
    */
    public String getKondisi() {
        return kondisi;
    }



    /**
     * Mengambil jumlah seluruh objek kostum yang telah dibuat.
     *
     * @return jumlah kostum
     */
    public static int getJumlahKostum() {
        return jumlahKostum;
    }

    /**
    * Menampilkan informasi kostum.
    */
    public void tampilkanInfo() {

        System.out.println("Kode       : " + kodeKostum);
        System.out.println("Nama       : " + namaKostum);
        System.out.println("Harga Sewa : Rp" + String.format("%.0f", hargaSewa) + "/hari");
        System.out.println("Stok       : " + stok);
        System.out.println("Kondisi    : " + kondisi);
    }
    
    
    /**
    * Menampilkan jenis kostum sesuai subclass.
    */
    public abstract void tampilkanJenisKostum();

    /**
    * Menghitung biaya sewa berdasarkan jumlah hari.
    *
    * @param hari lama penyewaan dalam hari
    * @return total biaya sewa
    */
    public double hitungSewa(int hari) {
        return hargaSewa * hari;
    }

    /**
    * Menghitung biaya sewa berdasarkan lama penyewaan dan jumlah kostum.
    *
    * @param hari lama penyewaan dalam hari
    * @param jumlah jumlah kostum yang disewa
    * @return total biaya sewa
    */
    public double hitungSewa(int hari, int jumlah) {
        return hargaSewa * hari * jumlah;
    }
}
    

