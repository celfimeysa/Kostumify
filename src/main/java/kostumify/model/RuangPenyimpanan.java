/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package kostumify.model;


/**
 * Mengelola informasi ruang dan kapasitas penyimpanan kostum.
 */
public class RuangPenyimpanan {

    private String namaRuangan;
    private int kapasitasKostum;

    /**
    * Membuat ruang penyimpanan baru.
    *
    * @param namaRuangan nama ruang penyimpanan
    * @param kapasitasKostum kapasitas maksimal kostum
    * @throws IllegalArgumentException jika nama kosong atau kapasitas negatif
    */
   public RuangPenyimpanan(String namaRuangan, int kapasitasKostum) {
       if (namaRuangan == null || namaRuangan.trim().isEmpty()) {
           throw new IllegalArgumentException("Nama ruangan tidak boleh kosong.");
       }

       if (kapasitasKostum < 0) {
           throw new IllegalArgumentException("Kapasitas kostum tidak boleh negatif.");
       }

       this.namaRuangan = namaRuangan.trim();
       this.kapasitasKostum = kapasitasKostum;
   }

   /**
    * Mengambil nama ruang penyimpanan.
    *
    * @return nama ruang penyimpanan
    */
   public String getNamaRuangan() {
       return namaRuangan;
   }
   
   /**
    * Mengambil kapasitas maksimal ruang penyimpanan.
    *
    * @return kapasitas maksimal kostum
    */
   public int getKapasitasKostum() {
       return kapasitasKostum;
   }
   
   /**
    * Menampilkan informasi ruang penyimpanan ke konsol.
    */
    public void tampilkanInfoRuangan() {
        System.out.println();
        System.out.println("======= INFORMASI RUANG PENYIMPANAN =======");
        System.out.println("Nama Ruangan     : " + namaRuangan);
        System.out.println("Kapasitas Kostum : " + kapasitasKostum + " kostum");
    }
}
