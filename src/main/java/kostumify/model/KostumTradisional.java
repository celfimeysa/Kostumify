
package kostumify.model;

/**
 * Merepresentasikan kostum tradisional yang dapat disewakan.
 * Menyimpan informasi asal daerah dan jenis kelamin kostum.
 */
public class KostumTradisional extends Kostum implements dapatDisewa {

    private String asalDaerah;
    private String jenisKelamin;

    /**
     * Membuat objek kostum tradisional baru.
     *
     * @param kodeKostum kode unik kostum
     * @param namaKostum nama kostum
     * @param hargaSewa harga sewa kostum
     * @param stok jumlah stok kostum
     * @param kondisi kondisi kostum
     * @param asalDaerah asal daerah kostum
     * @param jenisKelamin jenis kelamin pengguna kostum
     * @throws IllegalArgumentException jika data kostum tidak valid
     */
    public KostumTradisional(String kodeKostum,
                             String namaKostum,
                             double hargaSewa,
                             int stok,
                             String kondisi,
                             String asalDaerah,
                             String jenisKelamin) {

        super(kodeKostum, namaKostum, hargaSewa, stok, kondisi);
        this.setAsalDaerah(asalDaerah);
        this.setJenisKelamin(jenisKelamin);
    }

    /**
     * Mengambil asal daerah kostum.
     *
     * @return asal daerah kostum
     */
    public String getAsalDaerah() {
        return asalDaerah;
    }

    /**
     * Mengatur asal daerah kostum.
     *
     * @param asalDaerah asal daerah kostum
     * @throws IllegalArgumentException jika asal daerah kosong atau null
     */
    public void setAsalDaerah(String asalDaerah) {
        if (asalDaerah == null || asalDaerah.trim().isEmpty()) {
            throw new IllegalArgumentException("Asal daerah tidak boleh kosong.");
        }
        this.asalDaerah = asalDaerah.trim();
    }

    /**
     * Mengambil jenis kelamin pengguna kostum.
     *
     * @return jenis kelamin pengguna kostum
     */
    public String getJenisKelamin() {
        return jenisKelamin;
    }

    /**
     * Mengatur jenis kelamin pengguna kostum.
     *
     * @param jenisKelamin jenis kelamin pengguna kostum
     * @throws IllegalArgumentException jika jenis kelamin kosong atau null
     */
    public void setJenisKelamin(String jenisKelamin) {
        if (jenisKelamin == null || jenisKelamin.trim().isEmpty()) {
            throw new IllegalArgumentException("Jenis kelamin tidak boleh kosong.");
        }
        this.jenisKelamin = jenisKelamin.trim();
    }

    /**
     * Menampilkan informasi lengkap kostum tradisional.
     */
    @Override
    public void tampilkanInfo() {
        super.tampilkanInfo();
        System.out.println("Asal Daerah  : " + asalDaerah);
        System.out.println("Jenis Kelamin: " + jenisKelamin);
    }

    /**
     * Menampilkan jenis kostum sebagai kostum tradisional.
     */
    @Override
    public void tampilkanJenisKostum() {
        System.out.println("Jenis Kostum: Tradisional");
    }

    /**
     * Menampilkan informasi bahwa kostum tradisional siap disewakan.
     */
    @Override
    public void prosesSewa() {
        System.out.println("Kostum Tradisional siap disewa.");
    }
}
