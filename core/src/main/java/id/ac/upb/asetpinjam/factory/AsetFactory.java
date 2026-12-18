package id.ac.upb.asetpinjam.factory;

import id.ac.upb.asetpinjam.model.Aset;
import id.ac.upb.asetpinjam.model.AlatLab;
import id.ac.upb.asetpinjam.model.JenisAset;
import id.ac.upb.asetpinjam.model.Laptop;
import id.ac.upb.asetpinjam.model.Ruang;
import id.ac.upb.asetpinjam.model.TingkatRisiko;

/** Minggu 10: pola Factory. Satu pintu untuk membuat aset dari jenisnya. */
public final class AsetFactory {

    private AsetFactory() {
    }

    /**
     * TODO minggu 10: buat aset sesuai jenis. Urutan atribut:
     * RUANG    : [kapasitas]
     * LAPTOP   : [spesifikasi, nomorInventaris]
     * ALAT_LAB : [laboratorium, tingkatRisiko (nama enum TingkatRisiko)]
     * Jumlah atribut salah, angka tidak valid, atau jenis null: IllegalArgumentException.
     */
    public static Aset buat(JenisAset jenis, String kode, String nama, String... atribut) {
        if (jenis == null) {
            throw new IllegalArgumentException("Jenis aset tidak boleh null");
        }
        if (atribut == null) {
            throw new IllegalArgumentException("Atribut aset tidak boleh null");
        }

        switch (jenis) {
            case RUANG -> {
                if (atribut.length != 1) {
                    throw new IllegalArgumentException("Ruang membutuhkan tepat satu atribut: kapasitas");
                }
                try {
                    if (atribut[0] == null) {
                        throw new NumberFormatException("Kapasitas tidak boleh null");
                    }
                    int kapasitas = Integer.parseInt(atribut[0].trim());
                    return new Ruang(kode, nama, kapasitas);
                } catch (NumberFormatException e) {
                    throw new IllegalArgumentException("Kapasitas harus berupa angka", e);
                }
            }
            case LAPTOP -> {
                if (atribut.length != 2) {
                    throw new IllegalArgumentException(
                            "Laptop membutuhkan tepat dua atribut: spesifikasi dan nomor inventaris");
                }
                return new Laptop(kode, nama, atribut[0], atribut[1]);
            }
            case ALAT_LAB -> {
                if (atribut.length != 2) {
                    throw new IllegalArgumentException(
                            "Alat lab membutuhkan tepat dua atribut: laboratorium dan tingkat risiko");
                }
                try {
                    if (atribut[1] == null) {
                        throw new IllegalArgumentException("Tingkat risiko tidak boleh null");
                    }
                    TingkatRisiko tingkatRisiko = TingkatRisiko.valueOf(
                            atribut[1].trim().toUpperCase(java.util.Locale.ROOT));
                    return new AlatLab(kode, nama, atribut[0], tingkatRisiko);
                } catch (IllegalArgumentException e) {
                    throw new IllegalArgumentException("Tingkat risiko tidak valid", e);
                }
            }
            default -> throw new IllegalArgumentException("Jenis aset tidak dikenali");
        }
    }
}
