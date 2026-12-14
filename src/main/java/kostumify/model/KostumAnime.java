
package kostumify.model;

/**
 * Merepresentasikan kostum anime yang dapat dinilai.
 * Menyimpan informasi nama anime dan nama tokoh.
 */
public class KostumAnime extends Kostum implements dapatDinilai {

    private String namaAnime;
    private String namaTokoh;

    /**
     * Membuat objek kostum anime baru.
     *
     * @param kodeKostum kode unik kostum
     * @param namaKostum nama kostum
     * @param hargaSewa harga sewa kostum
     * @param stok jumlah stok kostum
     * @param kondisi kondisi kostum
     * @param namaAnime nama anime
     * @param namaTokoh nama tokoh dalam anime
     * @throws IllegalArgumentException jika data kostum tidak valid
     */
    public KostumAnime(String kodeKostum,
                       String namaKostum,
                       double hargaSewa,
                       int stok,
                       String kondisi,
                       String namaAnime,
                       String namaTokoh) {

        super(kodeKostum, namaKostum, hargaSewa, stok, kondisi);
        this.setNamaAnime(namaAnime);
        this.setNamaTokoh(namaTokoh);
    }

    /**
     * Mengambil nama anime.
     *
     * @return nama anime
     */
    public String getNamaAnime() {
        return namaAnime;
    }

    /**
     * Mengatur nama anime.
     *
     * @param namaAnime nama anime yang akan ditetapkan
     * @throws IllegalArgumentException jika nama anime kosong atau null
     */
    public void setNamaAnime(String namaAnime) {
        if (namaAnime == null || namaAnime.trim().isEmpty()) {
            throw new IllegalArgumentException("Nama anime tidak boleh kosong.");
        }
        this.namaAnime = namaAnime.trim();
    }

    /**
     * Mengambil nama tokoh dalam anime.
     *
     * @return nama tokoh
     */
    public String getNamaTokoh() {
        return namaTokoh;
    }

    /**
     * Mengatur nama tokoh dalam anime.
     *
     * @param namaTokoh nama tokoh yang akan ditetapkan
     * @throws IllegalArgumentException jika nama tokoh kosong atau null
     */
    public void setNamaTokoh(String namaTokoh) {
        if (namaTokoh == null || namaTokoh.trim().isEmpty()) {
            throw new IllegalArgumentException("Nama tokoh tidak boleh kosong.");
        }
        this.namaTokoh = namaTokoh.trim();
    }

    /**
     * Menampilkan informasi lengkap kostum anime.
     */
    @Override
    public void tampilkanInfo() {
        super.tampilkanInfo();
        System.out.println("Nama Anime    : " + namaAnime);
        System.out.println("Nama Tokoh    : " + namaTokoh);
    }

    /**
     * Menampilkan jenis kostum sebagai kostum anime.
     */
    @Override
    public void tampilkanJenisKostum() {
        System.out.println("Jenis Kostum: Anime");
    }

    /**
     * Menampilkan informasi bahwa penilaian kostum anime berhasil diproses.
     */
    @Override
    public void beriPenilaian() {
        System.out.println("Penilaian kostum Anime berhasil diproses.");
    }
}
