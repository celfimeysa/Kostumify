
package kostumify.model;

import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Scanner;
import java.util.HashSet;
import java.util.Set;

/**
 * Mengelola data rental kostum, pelanggan, dan penyimpanan data.
 */
public class RentalKostum {

    private static final String FILE_DATA = "data_kostumify.dat";
    private static final String FILE_LOG = "log_transaksi.txt";
    private static final int KAPASITAS_DEFAULT = 100;

    private String namaRental;
    private ArrayList<Kostum> daftarKostum;
    private HashMap<String, Pelanggan> dataPelanggan;
    private RuangPenyimpanan ruangPenyimpanan;

    /**
     * Membuat objek rental kostum baru.
     *
     * @param namaRental nama rental kostum
     * @throws IllegalArgumentException jika nama rental kosong atau null
     */
    public RentalKostum(String namaRental) {
        if (namaRental == null || namaRental.trim().isEmpty()) {
            throw new IllegalArgumentException("Nama rental tidak boleh kosong.");
        }

        this.namaRental = namaRental.trim();
        this.ruangPenyimpanan = new RuangPenyimpanan(
                "Ruang Penyimpanan Kostum", KAPASITAS_DEFAULT);
        this.daftarKostum = new ArrayList<>();
        this.dataPelanggan = new HashMap<>();
    }

    /**
     * Menampilkan informasi pembukaan rental.
     */
    public void bukaRental() {
        System.out.println();
        System.out.println("======================================");
        System.out.println("Selamat datang di " + namaRental);
        System.out.println("======================================");

        ruangPenyimpanan.tampilkanInfoRuangan();
    }

    /**
     * Memeriksa apakah kode kostum sudah digunakan.
     *
     * @param kodeKostum kode kostum yang diperiksa
     * @return true jika kode sudah digunakan, false jika belum
     */
    private boolean kodeKostumSudahDigunakan(String kodeKostum) {
        for (Kostum data : daftarKostum) {
            if (data.getKodeKostum().equalsIgnoreCase(kodeKostum)) {
                return true;
            }
        }
        return false;
    }

    /**
     * Menambahkan kostum baru ke daftar rental.
     *
     * @param kostum kostum yang akan ditambahkan
     * @throws IllegalArgumentException jika kostum null atau kode sudah digunakan
     */
    public void tambahKostum(Kostum kostum) {
        if (kostum == null) {
            throw new IllegalArgumentException("Data kostum tidak boleh null.");
        }

        if (kodeKostumSudahDigunakan(kostum.getKodeKostum())) {
            throw new IllegalArgumentException("Kode kostum sudah digunakan.");
        }

        daftarKostum.add(kostum);
        System.out.println("Kostum berhasil ditambahkan.");
    }

    /**
     * Menambahkan pelanggan baru ke data rental.
     *
     * @param pelanggan pelanggan yang akan ditambahkan
     * @throws IllegalArgumentException jika pelanggan null atau ID sudah digunakan
     */
    public void tambahPelanggan(Pelanggan pelanggan) {
        if (pelanggan == null) {
            throw new IllegalArgumentException("Data pelanggan tidak boleh null.");
        }

        if (dataPelanggan.containsKey(pelanggan.getIdPelanggan())) {
            throw new IllegalArgumentException("ID pelanggan sudah digunakan.");
        }

        dataPelanggan.put(pelanggan.getIdPelanggan(), pelanggan);
        System.out.println("Pelanggan berhasil ditambahkan.");
    }

    /**
     * Menampilkan seluruh data kostum yang tersedia.
     */
    public void lihatSemuaKostum() {
        tampilkanHeader("DAFTAR SELURUH KOSTUM");

        if (daftarKostum.isEmpty()) {
            System.out.println("Belum ada data kostum.");
        } else {
            for (int i = 0; i < daftarKostum.size(); i++) {
                System.out.println();
                System.out.println("Data ke-" + (i + 1));
                daftarKostum.get(i).tampilkanInfo();
            }
        }
    }

    /**
     * Menampilkan seluruh data pelanggan yang terdaftar.
     */
    public void lihatSemuaPelanggan() {
        tampilkanHeader("DAFTAR SELURUH PELANGGAN");

        if (dataPelanggan.isEmpty()) {
            System.out.println("Belum ada data pelanggan.");
        } else {
            for (Pelanggan pelanggan : dataPelanggan.values()) {
                System.out.println("------------------------------");
                System.out.println("ID Pelanggan : " + pelanggan.getIdPelanggan());
                System.out.println("Nama         : " + pelanggan.getNama());
            }
        }
    }

    /**
     * Menampilkan judul bagian pada konsol.
     *
     * @param judul judul yang akan ditampilkan
     */
    private void tampilkanHeader(String judul) {
        System.out.println();
        System.out.println("======= " + judul + " =======");
    }

    /**
     * Mengambil data pelanggan berdasarkan ID.
     *
     * @param idPelanggan ID pelanggan yang dicari
     * @return objek pelanggan atau null jika tidak ditemukan
     */
    public Pelanggan getPelanggan(String idPelanggan) {
        return dataPelanggan.get(idPelanggan);
    }

    /**
     * Mengambil kostum berdasarkan indeks daftar.
     * Indeks dimulai dari nol.
     *
     * @param index indeks kostum
     * @return objek kostum pada indeks tersebut
     * @throws IndexOutOfBoundsException jika indeks tidak valid
     */
    public Kostum getKostum(int index) {
        return daftarKostum.get(index);
    }

    /**
     * Mengambil jumlah kostum yang terdaftar.
     *
     * @return jumlah kostum
     */
    public int getJumlahKostum() {
        return daftarKostum.size();
    }

    /**
     * Mengambil daftar kostum yang tidak dapat dimodifikasi langsung.
     *
     * @return daftar kostum dalam bentuk unmodifiable list
     */
    public List<Kostum> getDaftarKostum() {
        return Collections.unmodifiableList(daftarKostum);
    }

    /**
     * Mencari kostum berdasarkan nama.
     *
     * @param nama nama kostum yang dicari
     * @return objek kostum atau null jika tidak ditemukan
     * @throws IllegalArgumentException jika nama kosong atau null
     */
    public Kostum cariKostum(String nama) {
        if (nama == null || nama.trim().isEmpty()) {
            throw new IllegalArgumentException("Nama kostum harus diisi.");
        }

        for (Kostum kostum : daftarKostum) {
            if (kostum.getNamaKostum().equalsIgnoreCase(nama.trim())) {
                return kostum;
            }
        }

        return null;
    }

    /**
     * Mencari kostum berdasarkan nomor urut data.
     * Nomor data dimulai dari satu.
     *
     * @param nomorData nomor urut kostum
     * @return objek kostum atau null jika nomor tidak valid
     */
    public Kostum cariKostum(int nomorData) {
        if (nomorData >= 1 && nomorData <= daftarKostum.size()) {
            return daftarKostum.get(nomorData - 1);
        }

        return null;
    }

    /**
     * Menyimpan daftar kostum dan pelanggan ke file.
     *
     * @throws IOException jika terjadi kesalahan saat menyimpan data
     */
    public void simpanData() throws IOException {
        try (ObjectOutputStream output = new ObjectOutputStream(
                new FileOutputStream(FILE_DATA))) {

            output.writeObject(daftarKostum);
            output.writeObject(dataPelanggan);
        }

        System.out.println("Data berhasil disimpan.");
    }

    /**
     * Memuat daftar kostum dan pelanggan dari file.
     *
     * @throws IOException jika terjadi kesalahan saat membaca atau memvalidasi file
     * @throws ClassNotFoundException jika kelas objek tidak ditemukan
     */
    public void muatData() throws IOException, ClassNotFoundException {

        ArrayList<Kostum> daftarBaru = new ArrayList<>();
        HashMap<String, Pelanggan> pelangganBaru = new HashMap<>();

        try (ObjectInputStream input = new ObjectInputStream(
                new FileInputStream(FILE_DATA))) {

            Object objekKostum = input.readObject();
            Object objekPelanggan = input.readObject();

            if (!(objekKostum instanceof ArrayList<?>)
                    || !(objekPelanggan instanceof HashMap<?, ?>)) {
                throw new IOException("Format file data tidak sesuai.");
            }

            Set<String> kodeTersimpan = new HashSet<>();

            for (Object objek : (ArrayList<?>) objekKostum) {
                if (!(objek instanceof Kostum)) {
                    throw new IOException("Data kostum dalam file tidak valid.");
                }

                Kostum kostum = (Kostum) objek;
                String kode = kostum.getKodeKostum();

                if (kode == null
                        || kode.trim().isEmpty()
                        || !kodeTersimpan.add(kode.toUpperCase(Locale.ROOT))) {
                    throw new IOException("Ditemukan kode kostum kosong atau duplikat.");
                }

                daftarBaru.add(kostum);
            }

            for (Map.Entry<?, ?> entri :
                    ((HashMap<?, ?>) objekPelanggan).entrySet()) {

                if (!(entri.getKey() instanceof String)
                        || !(entri.getValue() instanceof Pelanggan)) {
                    throw new IOException("Data pelanggan dalam file tidak valid.");
                }

                String id = (String) entri.getKey();
                Pelanggan pelanggan = (Pelanggan) entri.getValue();

                if (!id.equals(pelanggan.getIdPelanggan())) {
                    throw new IOException("ID pelanggan dalam file tidak sesuai.");
                }

                pelangganBaru.put(id, pelanggan);
            }
        }

        daftarKostum = daftarBaru;
        dataPelanggan = pelangganBaru;

        System.out.println("Data berhasil dimuat.");
    }

    /**
     * Membaca dan menampilkan riwayat transaksi dari file log.
     *
     * @throws IOException jika terjadi kesalahan saat membaca file log
     */
    public void lihatLogTransaksi() throws IOException {
        File fileLog = new File(FILE_LOG);

        try (Scanner pembaca = new Scanner(fileLog)) {
            tampilkanHeader("RIWAYAT TRANSAKSI");

            while (pembaca.hasNextLine()) {
                System.out.println(pembaca.nextLine());
            }
        }
    }
}
