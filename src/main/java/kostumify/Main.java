/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package kostumify;

import kostumify.model.TransaksiSewa;
import kostumify.model.RentalKostum;
import kostumify.model.Pelanggan;
import kostumify.model.KostumAnime;
import kostumify.model.KostumKarakter;
import kostumify.model.KostumTradisional;
import kostumify.model.Kostum;
import kostumify.model.KostumTidakDitemukanException;
import kostumify.model.dapatDinilai;
import kostumify.model.dapatDisewa;
import java.util.InputMismatchException;
import java.util.Scanner;
import javafx.application.Application;
import javafx.stage.Stage;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.PasswordField;
import javafx.scene.control.TextField;
import javafx.scene.layout.GridPane;
import javafx.scene.layout.VBox;
import javafx.scene.layout.HBox;
import javafx.scene.layout.BorderPane;
import javafx.scene.input.KeyCode;
import kostumify.controller.FormKostumController;

public class Main extends Application{

    static Scanner input = new Scanner(System.in);
    public static RentalKostum rental = new RentalKostum("Kostumify");
    static TransaksiSewa transaksi = new TransaksiSewa();


    public static void jalankanCLI() {
        inisialisasiData();
        
        rental.bukaRental();
        
        int pilihan;

        do {

            tampilkanMenu();

            System.out.print("Pilih menu: ");
            pilihan = input.nextInt();
            input.nextLine();

            switch (pilihan) {

                case 1:
                    tambahKostum();
                    break;

                case 2:
                    rental.lihatSemuaKostum();
                    break;

                case 3:
                    menuPencarian();
                    break;

                case 4:
                    simulasiDynamicBinding();
                    break;

                case 5:
                    sewaKostum();
                    break;
                    
                case 6:
                    rental.lihatSemuaPelanggan();
                    break;
                    
                case 7:
                    prosesTransaksiSewa();
                    break;
                    
                case 8:
                    try {
                        rental.simpanData();
                    } catch (java.io.IOException e) {
                        System.out.println("Gagal menyimpan data: " + e.getMessage());
                    }
                    break;

                case 9:
                    try {
                        rental.muatData();
                    } catch (java.io.IOException | ClassNotFoundException e) {
                        System.out.println("Gagal memuat data: " + e.getMessage());
                    }
                    break;
                    
                case 10:
                    try {
                        rental.lihatLogTransaksi();
                    } catch (java.io.IOException e) {
                        System.out.println("Gagal membaca log transaksi: " + e.getMessage());
                    }
                    break;
                case 11:
                    System.out.println();
                    System.out.println("Terima kasih telah menggunakan Kostumify!");
                    break;

                default:
                    System.out.println();
                    System.out.println("Pilihan menu tidak tersedia.");
            }

        } while (pilihan != 11);

        input.close();
    }
    
    static void inisialisasiData(){
                rental.tambahKostum(new KostumTradisional(
                "TRD001",
                "Kebaya Jawa",
                75000,
                3,
                "Baik",
                "Jawa Tengah",
                "Wanita"
        ));

        rental.tambahKostum(new KostumTradisional(
                "TRD002",
                "Baju Adat Sunda",
                80000,
                2,
                "Baik",
                "Jawa Barat",
                "Pria"
        ));

        rental.tambahKostum(new KostumKarakter(
                "KRT001",
                "Kostum Spiderman",
                120000,
                2,
                "Sangat Baik",
                "Spiderman",
                "M"
        ));

        rental.tambahKostum(new KostumKarakter(
                "KRT002",
                "Kostum Elsa",
                110000,
                3,
                "Baik",
                "Elsa",
                "M"
        ));

        rental.tambahKostum(new KostumAnime(
                "ANM001",
                "Kostum Naruto",
                100000,
                2,
                "Baik",
                "Naruto",
                "Naruto Uzumaki"
        ));
        
        rental.tambahPelanggan(new Pelanggan("PLG001", "Andi"));
        rental.tambahPelanggan(new Pelanggan("PLG002", "Siti"));
        rental.tambahPelanggan(new Pelanggan("PLG003", "Budi"));
    }
    
    public static void main(String[] args) {
    launch(args);
    }
      
    @Override
    public void start(Stage primaryStage) {
        inisialisasiData();
        
        Label judul = new Label("KOSTUMIFY");
        Label subjudul = new Label("Sistem Penyewaan Kostum");

        Label labelUsername = new Label("Username");
        TextField inputUsername = new TextField();
        inputUsername.setPromptText("Masukkan username");

        Label labelPassword = new Label("Password");
        PasswordField inputPassword = new PasswordField();
        inputPassword.setPromptText("Masukkan password");

        Button tombolMasuk = new Button("MASUK");
        Button tombolReset = new Button("RESET");
        Label pesan = new Label();

        GridPane form = new GridPane();
        form.setHgap(10);
        form.setVgap(15);
        form.setAlignment(Pos.CENTER);
        form.add(labelUsername, 0, 0);
        form.add(inputUsername, 1, 0);
        form.add(labelPassword, 0, 1);
        form.add(inputPassword, 1, 1);

        HBox bagianTombol = new HBox(10, tombolMasuk, tombolReset);
        bagianTombol.setAlignment(Pos.CENTER);

        VBox root = new VBox(15);
        root.setAlignment(Pos.CENTER);
        root.setPadding(new Insets(30));
        root.setStyle("-fx-background-color: #F4F8FF;");
        root.getChildren().addAll(
                judul, subjudul, form, bagianTombol, pesan,
                new Label("Silakan masuk untuk mengelola penyewaan kostum.")
        );

        judul.setStyle("-fx-font-size: 32px; -fx-font-weight: bold; -fx-text-fill: #1E3A5F;");
        subjudul.setStyle("-fx-font-size: 16px; -fx-text-fill: #64748B;");
        tombolMasuk.setStyle("-fx-background-color: #2563EB; -fx-text-fill: white; -fx-font-weight: bold;");
        tombolReset.setStyle("-fx-background-color: #CBD5E1; -fx-font-weight: bold;");

        tombolMasuk.setOnAction(e -> {
            if (inputUsername.getText().equals("admin")
                    && inputPassword.getText().equals("kostumify")) {
                pesan.setText("Login berhasil!");
                primaryStage.setScene(buatDashboard(primaryStage));
            } else {
                pesan.setText("Username atau password salah!");
            }
        });
        
        inputPassword.setOnKeyPressed(event -> {
            if (event.getCode() == KeyCode.ENTER) {
                tombolMasuk.fire();
            }
        });

        tombolReset.setOnAction(e -> {
            inputUsername.clear();
            inputPassword.clear();
            pesan.setText("");
        });

        Scene loginScene = new Scene(root, 800, 600);

        primaryStage.setTitle("Kostumify - Sistem Penyewaan Kostum");
        primaryStage.setScene(loginScene);
        primaryStage.setMinWidth(800);
        primaryStage.setMinHeight(600);
        primaryStage.centerOnScreen();
        primaryStage.show();
}   
    
    private Scene buatDashboard(Stage primaryStage) {
        Label judul = new Label("DASHBOARD KOSTUMIFY");
        Label sambutan = new Label("Selamat datang di sistem penyewaan kostum!");

        judul.setStyle("-fx-font-size: 24px; -fx-font-weight: bold; -fx-text-fill: white;");

        HBox header = new HBox(judul);
        header.setAlignment(Pos.CENTER);
        header.setPadding(new Insets(20));
        header.setStyle("-fx-background-color: #1E3A5F;");
        
        header.setOnMouseEntered(e -> {
            header.setOpacity(0.85);
        });

        header.setOnMouseExited(e -> {
            header.setOpacity(1.0);
        });

        VBox daftarKostum = new VBox(14);
        daftarKostum.setPadding(new Insets(25));
        daftarKostum.setAlignment(Pos.TOP_CENTER);

        sambutan.setStyle("-fx-font-size: 16px; -fx-font-weight: bold;");

        Label judulDaftar = new Label("DAFTAR KOSTUM");
        judulDaftar.setStyle("-fx-font-size: 18px; -fx-font-weight: bold;");

        Label jumlahKostum = new Label(
            "Total jenis kostum: " + rental.getJumlahKostum()
        );

        GridPane tabel = new GridPane();
        tabel.setHgap(35);
        tabel.setVgap(12);
        tabel.setAlignment(Pos.CENTER);

        String[] headerKolom = {"Kode", "Nama Kostum", "Harga Sewa", "Stok"};

        for (int i = 0; i < headerKolom.length; i++) {
        Label kolom = new Label(headerKolom[i]);
            kolom.setStyle("-fx-font-weight: bold; -fx-text-fill: #1E3A5F;");
            tabel.add(kolom, i, 0);
        }

        for (int i = 0; i < rental.getJumlahKostum(); i++) {
            Kostum kostum = rental.getKostum(i);

            tabel.add(new Label(kostum.getKodeKostum()), 0, i + 1);
            tabel.add(new Label(kostum.getNamaKostum()), 1, i + 1);
            tabel.add(new Label(
                String.format("Rp %.0f", kostum.getHargaSewa())
            ), 2, i + 1);
            tabel.add(new Label(String.valueOf(kostum.getStok())), 3, i + 1);
        }

        daftarKostum.getChildren().addAll(
            sambutan, judulDaftar, jumlahKostum, tabel
        );

        Button tombolTambah = new Button("TAMBAH KOSTUM");
        Button tombolKeluar = new Button("KELUAR");

        tombolTambah.setOnAction(e -> bukaFormKostum(primaryStage));

        tombolKeluar.setOnAction(e -> primaryStage.close());

        HBox bagianBawah = new HBox(10, tombolTambah, tombolKeluar);
        bagianBawah.setAlignment(Pos.CENTER);
        bagianBawah.setPadding(new Insets(20));

        BorderPane root = new BorderPane();
        root.setTop(header);
        root.setCenter(daftarKostum);
        root.setBottom(bagianBawah);
        root.setStyle("-fx-background-color: #F4F8FF;");

        return new Scene(root, 800, 600);
    }

    static void tampilkanMenu() {

        System.out.println();
        System.out.println("==================================================");
        System.out.println("                    KOSTUMIFY");
        System.out.println("           Your Costume, Your Character");
        System.out.println("==================================================");
        System.out.println("1. Tambah Data Kostum");
        System.out.println("2. Tampilkan Seluruh Kostum");
        System.out.println("3. Cari Kostum");
        System.out.println("4. Simulasi Dynamic Binding");
        System.out.println("5. Sewa Kostum");
        System.out.println("6. Kelola Data Pelanggan");
        System.out.println("7. Transaksi Sewa");
        System.out.println("8. Simpan Data");
        System.out.println("9. Muat Data");
        System.out.println("10. Lihat Log Transaksi");
        System.out.println("11. Keluar");
        System.out.println("--------------------------------------------------");
        System.out.println(
                "Total kostum terdaftar : "
                + Kostum.getJumlahKostum()
        );
        System.out.println("==================================================");
    }

    static void tambahKostum() {

        System.out.println();
        System.out.println("----------- TAMBAH DATA KOSTUM -----------");
        System.out.println("1. Kostum Tradisional");
        System.out.println("2. Kostum Karakter");
        System.out.println("3. Kostum Anime");

        System.out.print("Pilih jenis kostum: ");
        int jenis = input.nextInt();
        input.nextLine();

        if (jenis < 1 || jenis > 3) {

            System.out.println("Jenis kostum tidak tersedia.");
            return;
        }

        System.out.print("Kode kostum       : ");
        String kode = input.nextLine();

        System.out.print("Nama kostum       : ");
        String nama = input.nextLine();

        System.out.print("Harga sewa/hari   : ");
        double harga = input.nextDouble();

        System.out.print("Stok              : ");
        int stok = input.nextInt();

        input.nextLine();

        System.out.print("Kondisi           : ");
        String kondisi = input.nextLine();

        if (jenis == 1) {

            System.out.print("Asal daerah       : ");
            String asalDaerah = input.nextLine();

            System.out.print("Jenis kelamin     : ");
            String jenisKelamin = input.nextLine();

            rental.tambahKostum(new KostumTradisional(
                            kode,
                            nama,
                            harga,
                            stok,
                            kondisi,
                            asalDaerah,
                            jenisKelamin
            ));

            System.out.println();
            System.out.println("Kostum tradisional berhasil ditambahkan.");

        } else if (jenis == 2) {

            System.out.print("Nama karakter     : ");
            String namaKarakter = input.nextLine();

            System.out.print("Ukuran kostum     : ");
            String ukuran = input.nextLine();

            rental.tambahKostum(new KostumKarakter(
                            kode,
                            nama,
                            harga,
                            stok,
                            kondisi,
                            namaKarakter,
                            ukuran
            ));

            System.out.println();
            System.out.println("Kostum karakter berhasil ditambahkan.");

        } else {

            System.out.print("Nama anime        : ");
            String namaAnime = input.nextLine();

            System.out.print("Nama tokoh        : ");
            String namaTokoh = input.nextLine();

            rental.tambahKostum(new KostumAnime(
                            kode,
                            nama,
                            harga,
                            stok,
                            kondisi,
                            namaAnime,
                            namaTokoh
            ));

            System.out.println();
            System.out.println("Kostum anime berhasil ditambahkan.");
        }
    }

    static void tampilkanSemuaKostum() {
        rental.lihatSemuaKostum();
}

    static void menuPencarian() {

        System.out.println();
        System.out.println("--------------- CARI KOSTUM ----------------");
        System.out.println("1. Cari berdasarkan nama");
        System.out.println("2. Cari berdasarkan nomor data");
        try {
            System.out.print("Pilih: ");
            int pilihan = input.nextInt();
            input.nextLine();

            if (pilihan == 1) {
            System.out.print("Masukkan nama kostum: ");
            String nama = input.nextLine();

            cariData(nama);
            } else if (pilihan == 2) {

            System.out.print("Masukkan nomor data: ");
            int nomor = input.nextInt();

            cariData(nomor);
            } else {
            System.out.println("Pilihan tidak tersedia.");
            }   

            } catch (KostumTidakDitemukanException e) {

            System.out.println("Terjadi kesalahan: " + e.getMessage());

            } catch (InputMismatchException e) {

            System.out.println("Error: Input harus berupa angka.");
            input.nextLine();
    
            } finally {

            System.out.println("Proses pencarian selesai.");
            }

            }
    

static void cariData(String nama) throws KostumTidakDitemukanException {
    Kostum kostum = rental.cariKostum(nama);

    if (kostum == null) {
        throw new KostumTidakDitemukanException(
            "Kostum dengan nama '" + nama + "' tidak ditemukan."
        );
    }

    tampilkanKostum(kostum);
}

static void cariData(int nomorData) throws KostumTidakDitemukanException {
    Kostum kostum = rental.cariKostum(nomorData);

    if (kostum == null) {
        throw new KostumTidakDitemukanException(
            "Nomor data " + nomorData + " tidak tersedia."
        );
    }

    tampilkanKostum(kostum);
}

private static void tampilkanKostum(Kostum kostum) {
    System.out.println();
    System.out.println("Kostum ditemukan:");
    System.out.println("--------------------------------------------------");
    kostum.tampilkanInfo();
}


   static void simulasiDynamicBinding() {

        System.out.println();
        System.out.println("--------- SIMULASI DYNAMIC BINDING ---------");
        System.out.println("Pilih nomor data kostum:");

        for (int i = 0; i < rental.getJumlahKostum(); i++) {
            System.out.println((i + 1) + ". " + rental.getKostum(i).getNamaKostum());
        }

        System.out.print("Pilihan: ");
        int nomor = input.nextInt();
        input.nextLine();

        if (nomor >= 1 && nomor <= rental.getJumlahKostum()) {

        Kostum kostumDipilih = rental.getKostum(nomor - 1);

        prosesKostum(kostumDipilih);

    } else {

        System.out.println("Nomor data tidak tersedia.");
    }
}

    static void prosesKostum(Kostum kostum) {

        System.out.println();
        System.out.println("Objek diterima oleh method prosesKostum().");
        System.out.println("Tipe referensi: Kostum");
        System.out.println();
        System.out.println("Method tampilkanInfo() dipanggil:");
        System.out.println("--------------------------------------------------");
        kostum.tampilkanInfo();
        System.out.println("--------------------------------------------------");
        
        kostum.tampilkanJenisKostum();
        if (kostum instanceof dapatDisewa){
            ((dapatDisewa) kostum).prosesSewa();
        }
        if (kostum instanceof dapatDinilai){
            ((dapatDinilai)kostum).beriPenilaian();
        }
        System.out.println("Java memanggil method sesuai objek aslinya.");
    
    }

    static void sewaKostum() {

        System.out.println();
        System.out.println("--------------- SEWA KOSTUM ----------------");
        System.out.print("Masukkan kode kostum : ");
        String kode = input.nextLine();
        Kostum kostum = cariDenganKode(kode);

        if (kostum == null) {
            System.out.println("Kode kostum tidak ditemukan.");
            return;
        }

        System.out.println();
        System.out.println("Kostum yang dipilih:");
        System.out.println("--------------------------------------------------");
        kostum.tampilkanInfo();
        System.out.println("--------------------------------------------------");
        System.out.print("Jumlah hari sewa     : ");
        int hari = input.nextInt();

        System.out.print("Jumlah kostum        : ");
        int jumlah = input.nextInt();

        input.nextLine();

        if (hari <= 0 || jumlah <= 0) {
            System.out.println("Jumlah hari dan jumlah kostum " + "harus lebih dari 0.");
            return;
        }

        if (jumlah > kostum.getStok()) {
            System.out.println();
            System.out.println("Stok tidak mencukupi.");
            System.out.println("Stok tersedia : " + kostum.getStok());
            return;
        }

        double total = kostum.hitungSewa(hari,jumlah);

        kostum.setStok(kostum.getStok() - jumlah);

        System.out.println();
        System.out.println("==================================================");
        System.out.println("                 DETAIL SEWA");
        System.out.println("==================================================");
        System.out.println("Nama Kostum   : " + kostum.getNamaKostum());
        System.out.printf("Harga/Hari    : Rp%.0f%n", kostum.getHargaSewa());
        System.out.println("Jumlah Hari   : " + hari);
        System.out.println("Jumlah Kostum : " + jumlah);
        System.out.println("Stok Sisa     : " + kostum.getStok());
        System.out.println("--------------------------------------------------");
        System.out.printf("TOTAL BIAYA   : Rp%.0f%n", total);
        System.out.println("==================================================");
        System.out.println("Penyewaan berhasil!");
    }

    static Kostum cariDenganKode(String kode) {

        for (int i = 0; i < rental.getJumlahKostum(); i++) {

            Kostum kostum = rental.getKostum(i);

            if (kostum.getKodeKostum().equalsIgnoreCase(kode)) {
                return kostum;
            }
        }

        return null;
    }
    
    static void menuPelanggan() {

    int pilihan;

    do {
        System.out.println();
        System.out.println("========== KELOLA DATA PELANGGAN ==========");
        System.out.println("1. Tambah Data Pelanggan");
        System.out.println("2. Cari Data Pelanggan");
        System.out.println("3. Tampilkan Semua Pelanggan");
        System.out.println("4. Kembali ke Menu Utama");
        System.out.print("Pilih: ");

        pilihan = input.nextInt();
        input.nextLine();

        switch (pilihan) {

            case 1:
                tambahPelanggan();
                break;

            case 2:
                cariPelanggan();
                break;

            case 3:
                tampilkanPelanggan();
                break;

            case 4:
                System.out.println("Kembali ke menu utama.");
                break;

            default:
                System.out.println("Pilihan tidak tersedia.");
        }

    } while (pilihan != 4);
}
    static void tambahPelanggan() {

        System.out.println();
        System.out.println("======= TAMBAH DATA PELANGGAN =======");

        System.out.print("Masukkan ID pelanggan: ");
        String id = input.nextLine();

        if (rental.getPelanggan(id) != null) {
            System.out.println("ID pelanggan sudah terdaftar.");
            return;
        }

        System.out.print("Masukkan nama pelanggan: ");
        String nama = input.nextLine();

        Pelanggan pelanggan = new Pelanggan(id, nama);
        rental.tambahPelanggan(pelanggan);

        System.out.println("Data pelanggan berhasil ditambahkan.");
}
    static void cariPelanggan() {

        System.out.println();
        System.out.println("======= CARI DATA PELANGGAN =======");

        System.out.print("Masukkan ID pelanggan: ");
        String id = input.nextLine();

        Pelanggan pelanggan = rental.getPelanggan(id);

        if (pelanggan != null) {

            System.out.println();
            System.out.println("Pelanggan ditemukan:");
            System.out.println("ID Pelanggan : " + pelanggan.getIdPelanggan());
            System.out.println("Nama         : " + pelanggan.getNama());

        } else {

            System.out.println("Pelanggan dengan ID tersebut tidak ditemukan.");
        }
    }
    
    static void tampilkanPelanggan() {
        rental.lihatSemuaPelanggan();
}
    
    static void prosesTransaksiSewa() {

        System.out.println();
        System.out.println("======= PROSES TRANSAKSI SEWA =======");
        System.out.print("Masukkan ID pelanggan: ");
        String idPelanggan = input.nextLine();

        Pelanggan pelanggan = rental.getPelanggan(idPelanggan);

        if (pelanggan == null) {
            System.out.println("Pelanggan tidak ditemukan.");
            return;
        }

        System.out.print("Masukkan kode kostum: ");
        String kodeKostum = input.nextLine();

        Kostum kostum = cariDenganKode(kodeKostum);

        if (kostum == null) {
            System.out.println("Kostum tidak ditemukan.");
            return;
        }

        try {
            transaksi.prosesSewa(pelanggan, kostum);
        } catch (java.io.IOException e) {
            System.out.println("Gagal menyimpan transaksi: " + e.getMessage());
        }
}
    
    private void bukaFormKostum(Stage primaryStage) {
        try {
            javafx.fxml.FXMLLoader loader = new javafx.fxml.FXMLLoader(
                        getClass().getResource("/kostumify/view/FormKostum.fxml")
                    );

            javafx.scene.Parent root = loader.load();
            
            kostumify.controller.FormKostumController controller = loader.getController();
            controller.setRental(rental);

            Stage formStage = new Stage();
            formStage.setTitle("Form Tambah Kostum");
            formStage.setScene(new Scene(root, 750, 650));
            formStage.initOwner(primaryStage);
            formStage.setOnCloseRequest(event -> {
                System.out.println("Jendela form kostum ditutup.");
            });
            formStage.showAndWait();
            
            primaryStage.setScene(buatDashboard(primaryStage));

        } catch (java.io.IOException e) {
            e.printStackTrace();

            javafx.scene.control.Alert alert =
                    new javafx.scene.control.Alert(
                        javafx.scene.control.Alert.AlertType.ERROR
                    );

            alert.setTitle("Kesalahan");
            alert.setHeaderText("Form gagal dibuka");
            alert.setContentText(e.getMessage());
            alert.showAndWait();
        }
    }
    
}