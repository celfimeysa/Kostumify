
package kostumify.model;

/**
 * Merepresentasikan kostum karakter yang dapat disewakan dan dinilai.
 * Menyimpan informasi nama karakter dan ukuran kostum.
 */
public class KostumKarakter extends Kostum implements dapatDisewa, dapatDinilai {

    private String namaKarakter;
    private String ukuranKostum;

    /**
     * Membuat objek kostum karakter baru.
     *
     * @param kodeKostum kode unik kostum
     * @param namaKostum nama kostum
     * @param hargaSewa harga sewa kostum
     * @param stok jumlah stok kostum
     * @param kondisi kondisi kostum
     * @param namaKarakter nama karakter yang diperankan
     * @param ukuranKostum ukuran kostum
     * @throws IllegalArgumentException jika data kostum tidak valid
     */
    public KostumKarakter(String kodeKostum,
                          String namaKostum,
                          double hargaSewa,
                          int stok,
                          String kondisi,
                          String namaKarakter,
                          String ukuranKostum) {

        super(kodeKostum, namaKostum, hargaSewa, stok, kondisi);
        this.setNamaKarakter(namaKarakter);
        this.setUkuranKostum(ukuranKostum);
    }

    /**
     * Mengambil nama karakter.
     *
     * @return nama karakter
     */
    public String getNamaKarakter() {
        return namaKarakter;
    }

    /**
     * Mengatur nama karakter.
     *
     * @param namaKarakter nama karakter yang akan ditetapkan
     * @throws IllegalArgumentException jika nama karakter kosong atau null
     */
    public void setNamaKarakter(String namaKarakter) {
        if (namaKarakter == null || namaKarakter.trim().isEmpty()) {
            throw new IllegalArgumentException("Nama karakter tidak boleh kosong.");
        }
        this.namaKarakter = namaKarakter.trim();
    }

    /**
     * Mengambil ukuran kostum.
     *
     * @return ukuran kostum
     */
    public String getUkuranKostum() {
        return ukuranKostum;
    }

    /**
     * Mengatur ukuran kostum.
     *
     * @param ukuranKostum ukuran kostum yang akan ditetapkan
     * @throws IllegalArgumentException jika ukuran kosong atau null
     */
    public void setUkuranKostum(String ukuranKostum) {
        if (ukuranKostum == null || ukuranKostum.trim().isEmpty()) {
            throw new IllegalArgumentException("Ukuran kostum tidak boleh kosong.");
        }
        this.ukuranKostum = ukuranKostum.trim();
    }

    /**
     * Menampilkan informasi lengkap kostum karakter.
     */
    @Override
    public void tampilkanInfo() {
        super.tampilkanInfo();
        System.out.println("Nama Karakter : " + namaKarakter);
        System.out.println("Ukuran        : " + ukuranKostum);
    }

    /**
     * Menampilkan jenis kostum sebagai kostum karakter.
     */
    @Override
    public void tampilkanJenisKostum() {
        System.out.println("Jenis Kostum: Karakter");
    }

    /**
     * Menampilkan informasi bahwa kostum karakter siap disewakan.
     */
    @Override
    public void prosesSewa() {
        System.out.println("Kostum Karakter siap disewa.");
    }

    /**
     * Menampilkan informasi bahwa penilaian kostum karakter berhasil diproses.
     */
    @Override
    public void beriPenilaian() {
        System.out.println("Penilaian kostum karakter berhasil diproses.");
    }
}
