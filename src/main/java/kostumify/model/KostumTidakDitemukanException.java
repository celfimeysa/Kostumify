package kostumify.model;

/**
 * Exception yang digunakan ketika kostum yang dicari tidak ditemukan.
 */
public class KostumTidakDitemukanException extends Exception {

    /**
     * Membuat exception dengan pesan tertentu.
     *
     * @param pesan pesan kesalahan ketika kostum tidak ditemukan
     */
    public KostumTidakDitemukanException(String pesan) {
        super(pesan);
    }
}