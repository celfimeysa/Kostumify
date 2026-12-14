
# KostumifyFX

## Deskripsi Aplikasi
KostumifyFX adalah aplikasi penyewaan kostum berbasis JavaFX yang digunakan untuk mengelola data kostum, pelanggan, dan transaksi penyewaan.

Aplikasi mendukung tiga jenis kostum:
- Kostum Tradisional
- Kostum Karakter
- Kostum Anime

## Arsitektur MVC

Project menggunakan pola Model-View-Controller (MVC).

- `kostumify.model`: Mengelola data, validasi, penyimpanan, dan proses bisnis.
- `kostumify.view`: Menyimpan file FXML untuk tampilan aplikasi.
- `kostumify.controller`: Mengatur interaksi antara tampilan dan Model.
- `kostumify.test`: Menyimpan pengujian Model.

## Teknologi dan Prasyarat
- Java JDK (disarankan JDK 21).
- JavaFX 21.
- Apache Maven.
- NetBeans IDE.

## Cara Menjalankan Aplikasi
1. Buka project KostumifyFX di NetBeans.
2. Pastikan dependensi Maven berhasil dimuat.
3. Jalankan class `kostumify.Main`.
4. Login menggunakan akun berikut:

   - Username: `admin`
   - Password: `kostumify`

## Cara Menjalankan Pengujian
1. Buka class `kostumify.test.ModelTest`.
2. Aktifkan assertions menggunakan VM Options `-ea`.
3. Jalankan `ModelTest`.
4. Pastikan output menunjukkan `VALIDASI MODEL: PASS`.

Pengujian mencakup:
- Validasi positif dan negatif.
- Enkapsulasi koleksi.
- Integrasi penyimpanan dan pemuatan data.

## File Penyimpanan
- `data_kostumify.dat`: Menyimpan data kostum dan pelanggan.
- `log_transaksi.txt`: Menyimpan riwayat transaksi penyewaan.

## Pengembang
Project ini dibuat sebagai tugas Praktikum Pemrograman Berorientasi Objek, Modul 15.

