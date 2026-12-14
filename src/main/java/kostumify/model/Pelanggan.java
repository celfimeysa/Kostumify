/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package kostumify.model;
import java.io.Serializable;

/**
 * Merepresentasikan data pelanggan yang terdaftar pada rental kostum.
 */
public class Pelanggan implements Serializable {

    private static final long serialVersionUID = 1L;
    private String idPelanggan;
    private String nama;

    /**
    * Membuat objek pelanggan baru.
    *
    * @param idPelanggan ID unik pelanggan
    * @param nama nama pelanggan
    * @throws IllegalArgumentException jika ID atau nama kosong maupun null
    */
    public Pelanggan(String idPelanggan, String nama) {
        if (idPelanggan == null || idPelanggan.trim().isEmpty()) {
            throw new IllegalArgumentException("ID pelanggan tidak boleh kosong.");
        }

        if (nama == null || nama.trim().isEmpty()) {
            throw new IllegalArgumentException("Nama pelanggan tidak boleh kosong.");
        }

        this.idPelanggan = idPelanggan.trim();
        this.nama = nama.trim();
    }
    
    /**
    * Mengambil ID pelanggan.
    *
    * @return ID pelanggan
    */
    public String getIdPelanggan() {
        return idPelanggan;
    }

    /**
    * Mengambil nama pelanggan.
    *
    * @return nama pelanggan
    */
    public String getNama() {
        return nama;
    }
}