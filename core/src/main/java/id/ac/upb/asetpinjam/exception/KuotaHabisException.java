package id.ac.upb.asetpinjam.exception;

/** Minggu 9: kuota peminjaman peminjam sudah habis. Pesan harus menyebut peminjam dan kuotanya. */
public class KuotaHabisException extends AsetPinjamException {

    private final String peminjam;
    private final int kuota;

    public KuotaHabisException(String peminjam, int kuota) {
        super("Kuota peminjaman habis: '" + peminjam
                + "' sudah mencapai batas maksimal " + kuota + " peminjaman aktif.");
        this.peminjam = peminjam;
        this.kuota = kuota;
    }

    public String getPeminjam() {
        return peminjam;
    }

    public int getKuota() {
        return kuota;
    }
}
