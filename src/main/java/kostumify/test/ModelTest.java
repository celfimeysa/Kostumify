package kostumify.test;

import kostumify.model.*;

public class ModelTest {

    public static void main(String[] args) throws Exception {
        testValidasiPositif();
        testValidasiNegatif();
        testEnkapsulasi();
        testFileIO();

        System.out.println("VALIDASI MODEL: PASS");
    }

    private static void testValidasiPositif() {
        KostumTradisional kostum = new KostumTradisional(
            "TRD001", "Kebaya Bali", 85000, 3,
            "Baik", "Bali", "Wanita"
        );

        Pelanggan pelanggan = new Pelanggan("PLG001", "Ani");

        assert kostum.getNamaKostum().equals("Kebaya Bali");
        assert pelanggan.getNama().equals("Ani");
    }

    private static void testValidasiNegatif() {
        boolean ditolak = false;

        try {
            new KostumTradisional(
                "", "Kebaya", 85000, 3,
                "Baik", "Bali", "Wanita"
            );
        } catch (IllegalArgumentException e) {
            ditolak = true;
        }

        assert ditolak : "Kode kosong seharusnya ditolak";
    }
    
    private static void testEnkapsulasi() {
    RentalKostum rental = new RentalKostum("Kostumify");

    rental.tambahKostum(new KostumAnime(
        "ANM001", "Naruto", 75000, 2,
        "Baik", "Naruto", "Naruto"
    ));

    boolean ditolak = false;

    try {
        rental.getDaftarKostum().clear();
    } catch (UnsupportedOperationException e) {
        ditolak = true;
    }

    assert ditolak : "Daftar kostum tidak boleh dimodifikasi langsung";
}
    
    private static void testFileIO() throws Exception {
    java.nio.file.Path file = java.nio.file.Paths.get("data_kostumify.dat");
    java.nio.file.Path backup = java.nio.file.Paths.get("data_kostumify.test-backup");

    boolean fileAda = java.nio.file.Files.exists(file);

    if (fileAda) {
        java.nio.file.Files.copy(file, backup,
            java.nio.file.StandardCopyOption.REPLACE_EXISTING);
    }

    try {
        RentalKostum sumber = new RentalKostum("Kostumify");
        sumber.tambahKostum(new KostumAnime(
            "TEST001", "Naruto", 75000, 2,
            "Baik", "Naruto", "Naruto"
        ));
        sumber.tambahPelanggan(new Pelanggan("TESTPLG", "Ani"));
        sumber.simpanData();

        RentalKostum hasil = new RentalKostum("Kostumify");
        hasil.muatData();

        assert hasil.getJumlahKostum() == 1;
        assert hasil.getPelanggan("TESTPLG") != null;

    } finally {
        if (fileAda) {
            java.nio.file.Files.move(backup, file,
                java.nio.file.StandardCopyOption.REPLACE_EXISTING);
        } else {
            java.nio.file.Files.deleteIfExists(file);
        }
    }
}
    
}

