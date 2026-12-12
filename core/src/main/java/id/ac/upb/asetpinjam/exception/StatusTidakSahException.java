package id.ac.upb.asetpinjam.exception;

/** Minggu 9: perpindahan status peminjaman tidak sah. Pesan harus menyebut status asal dan tujuan. */
public class StatusTidakSahException extends AsetPinjamException {

    private final String statusAsal;
    private final String statusTujuan;

    public StatusTidakSahException(String statusAsal, String statusTujuan) {
        super("Perpindahan status tidak sah: dari '" + statusAsal
                + "' ke '" + statusTujuan + "' tidak diperbolehkan.");
        this.statusAsal = statusAsal;
        this.statusTujuan = statusTujuan;
    }

    public String getStatusAsal() {
        return statusAsal;
    }

    public String getStatusTujuan() {
        return statusTujuan;
    }
}
