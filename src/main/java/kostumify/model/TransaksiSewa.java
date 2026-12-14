
package kostumify.model;

import java.io.FileWriter;
import java.io.IOException;

/**
 * Mengelola proses penyewaan kostum dan pencatatan riwayat transaksi.
 */
public class TransaksiSewa {

    /**
     * Memproses penyewaan kostum dan menyimpan detail transaksi ke file log.
     *
     * @param pelanggan pelanggan yang melakukan penyewaan
     * @param kostum kostum yang disewa
     * @throws IllegalArgumentException jika pelanggan atau kostum bernilai null
     * @throws IOException jika terjadi kesalahan saat menyimpan log transaksi
     */
    public void prosesSewa(Pelanggan pelanggan, Kostum kostum) throws IOException {
        if (pelanggan == null || kostum == null) {
            throw new IllegalArgumentException("Pelanggan dan kostum wajib diisi.");
        }

        System.out.println();
        System.out.println("======= DETAIL TRANSAKSI SEWA =======");
        System.out.println("ID Pelanggan : " + pelanggan.getIdPelanggan());
        System.out.println("Nama         : " + pelanggan.getNama());
        System.out.println("Kostum       : " + kostum.getNamaKostum());
        System.out.println("Transaksi sewa berhasil diproses.");

        try (FileWriter penulis = new FileWriter("log_transaksi.txt", true)) {
            penulis.write("ID Pelanggan : " + pelanggan.getIdPelanggan() + "\n");
            penulis.write("Nama         : " + pelanggan.getNama() + "\n");
            penulis.write("Kostum       : " + kostum.getNamaKostum() + "\n");
            penulis.write("Status       : Berhasil\n");
            penulis.write("------------------------------\n");
        }

        System.out.println("Log transaksi berhasil disimpan.");
    }
}
