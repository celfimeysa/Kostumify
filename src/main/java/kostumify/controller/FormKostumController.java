package kostumify.controller;

import kostumify.model.KostumAnime;
import kostumify.model.KostumKarakter;
import kostumify.model.KostumTradisional;
import javafx.fxml.FXML;
import javafx.scene.control.*;
import kostumify.model.RentalKostum;


/**
 * Controller untuk mengelola form penambahan kostum.
 */
public class FormKostumController {
    private static final String POLA_KODE_KOSTUM = "[A-Za-z0-9]+";

    private RentalKostum rental;

    
    /**
    * Mengatur model rental melalui dependency injection.
    *
    * @param rental objek model rental kostum
    */
    public void setRental(RentalKostum rental) {
        this.rental = rental;
    }

    @FXML private TextField tfKode;
    @FXML private TextField tfNama;
    @FXML private TextField tfHarga;
    @FXML private TextField tfStok;
    @FXML private ComboBox<String> cbJenis;
    @FXML private DatePicker dpTanggal;
    @FXML private TextArea taDeskripsi;
    @FXML private CheckBox chkTersedia;
    @FXML private Label lblStatus;

    
    /**
    * Menginisialisasi komponen form dan event handler.
    */
    @FXML
    public void initialize() {
        cbJenis.getItems().addAll(
            "Tradisional",
            "Karakter",
            "Anime"
        );

        chkTersedia.setSelected(true);
        
        tfKode.setOnKeyPressed(event -> {
            if (event.getCode() == javafx.scene.input.KeyCode.ENTER) {
                tfNama.requestFocus();
                event.consume();
            }
        });
        
        lblStatus.setOnMouseClicked(event -> {
            if (event.getClickCount() == 2) {
                lblStatus.setText("Status direset melalui klik dua kali.");
            }
        });
    }

    @FXML
    private void handleSimpan(javafx.event.ActionEvent event) {
        System.out.println("Tombol yang diklik: " + event.getSource());
        try {
            String kode = tfKode.getText().trim();
            String nama = tfNama.getText().trim();
            String jenis = cbJenis.getValue();

            if (kode.isEmpty() || nama.isEmpty()
                    || tfHarga.getText().trim().isEmpty()
                    || tfStok.getText().trim().isEmpty()
                    || jenis == null || dpTanggal.getValue() == null) {

                tampilkanAlert(
                    Alert.AlertType.WARNING,
                    "Validasi",
                    "Semua kolom wajib diisi!"
                );
                return;
            }

            double harga = Double.parseDouble(tfHarga.getText());
            int stok = Integer.parseInt(tfStok.getText());

            if (!validasiHargaDanStok(harga, stok)) {
                return;
            }

            if (!kode.matches(POLA_KODE_KOSTUM)) {
                tampilkanAlert(
                    Alert.AlertType.WARNING,
                    "Validasi",
                    "Kode hanya boleh berisi huruf dan angka!"
                );
                return;
            }
        

            if (!chkTersedia.isSelected()) {
                tampilkanAlert(
                    Alert.AlertType.WARNING,
                    "Validasi",
                    "Kostum harus dalam keadaan tersedia!"
                );
                return;
            }
            
            TextInputDialog dialogPetugas = new TextInputDialog();
            dialogPetugas.setTitle("Identitas Petugas");
            dialogPetugas.setHeaderText("Konfirmasi Petugas");
            dialogPetugas.setContentText("Masukkan nama petugas:");

            java.util.Optional<String> namaPetugas = dialogPetugas.showAndWait();

            if (!namaPetugas.isPresent() || namaPetugas.get().trim().isEmpty()) {
                tampilkanAlert(
                    Alert.AlertType.WARNING,
                    "Peringatan",
                    "Nama petugas wajib diisi!"
                );
                return;
            }

            Alert konfirmasi = new Alert(Alert.AlertType.CONFIRMATION);
            konfirmasi.setTitle("Konfirmasi");
            konfirmasi.setHeaderText("Simpan data kostum?");
            konfirmasi.setContentText("Nama kostum: " + nama);

            java.util.Optional<ButtonType> hasil =
                    konfirmasi.showAndWait();

            if (hasil.isPresent()
                    && hasil.get() == ButtonType.OK) {

                String kondisi = "Baik";
                String deskripsi = taDeskripsi.getText();

                switch (jenis) {
                    case "Tradisional":
                        rental.tambahKostum(
                            new KostumTradisional(
                                kode, nama, harga, stok,
                                kondisi, "Belum ditentukan", "Umum"
                            )
                        );
                        break;

                    case "Karakter":
                        rental.tambahKostum(
                            new KostumKarakter(
                                kode, nama, harga, stok,
                                kondisi, nama, "M"
                            )
                        );
                        break;

                    case "Anime":
                        rental.tambahKostum(
                            new KostumAnime(
                                kode, nama, harga, stok,
                                kondisi, nama, nama
                            )
                        );
                        break;
                }

                tampilkanAlert(
                    Alert.AlertType.INFORMATION,
                    "Berhasil",
                    "Kostum berhasil ditambahkan!\n"
                    + "Tanggal masuk: " + dpTanggal.getValue()
                    + "\nDeskripsi: " + deskripsi
                );

                handleReset();
                lblStatus.setText("Data kostum berhasil disimpan.");
                
            }

        } catch (NumberFormatException e) {
            tampilkanAlert(
                Alert.AlertType.ERROR,
                "Kesalahan Input",
                "Harga dan stok harus berupa angka!"
            );
        } catch (Exception e) {
            tampilkanAlert(
                Alert.AlertType.ERROR,
                "Kesalahan",
                "Terjadi kesalahan: " + e.getMessage()
            );
        }
    }
    
    private boolean validasiHargaDanStok(double harga, int stok) {
        if (harga <= 0 || stok < 0) {
            tampilkanAlert(
                Alert.AlertType.WARNING,
                "Validasi",
                "Harga harus lebih dari 0 dan stok tidak boleh negatif!"
            );
            return false;
        }
        return true;
    }

    @FXML
    private void handleReset() {
        tfKode.clear();
        tfNama.clear();
        tfHarga.clear();
        tfStok.clear();
        cbJenis.setValue(null);
        dpTanggal.setValue(null);
        taDeskripsi.clear();
        chkTersedia.setSelected(true);
        lblStatus.setText("");
    }

    private void tampilkanAlert(
            Alert.AlertType tipe,
            String judul,
            String pesan) {

        Alert alert = new Alert(tipe);
        alert.setTitle(judul);
        alert.setHeaderText(null);
        alert.setContentText(pesan);
        alert.showAndWait();
    }
}