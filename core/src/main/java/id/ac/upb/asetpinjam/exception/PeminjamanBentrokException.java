package id.ac.upb.asetpinjam.exception;

/** Minggu 9: jadwal peminjaman bentrok. Pesan harus menyebut aset yang bentrok (ubah konstruktornya). */
public class PeminjamanBentrokException extends AsetPinjamException {

    private final String kodeAset;

    public PeminjamanBentrokException(String kodeAset) {
        super("Jadwal peminjaman bentrok: aset '" + kodeAset
                + "' sudah dipinjam pada rentang waktu yang diminta.");
        this.kodeAset = kodeAset;
    }

    public String getKodeAset() {
        return kodeAset;
    }
}
