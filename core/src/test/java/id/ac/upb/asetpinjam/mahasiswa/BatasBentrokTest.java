package id.ac.upb.asetpinjam.mahasiswa;

import static id.ac.upb.asetpinjam.TestSupport.pinjam;
import static id.ac.upb.asetpinjam.TestSupport.peminjam;
import static id.ac.upb.asetpinjam.TestSupport.ruang;
import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

import id.ac.upb.asetpinjam.denda.DendaFlat;
import id.ac.upb.asetpinjam.denda.DendaProgresif;
import id.ac.upb.asetpinjam.denda.LayananDenda;
import id.ac.upb.asetpinjam.factory.AsetFactory;
import id.ac.upb.asetpinjam.jadwal.JadwalPeminjaman;
import id.ac.upb.asetpinjam.model.AlatLab;
import id.ac.upb.asetpinjam.model.Aset;
import id.ac.upb.asetpinjam.model.JenisAset;
import id.ac.upb.asetpinjam.model.Laptop;
import id.ac.upb.asetpinjam.model.Peminjaman;
import id.ac.upb.asetpinjam.model.Ruang;
import id.ac.upb.asetpinjam.model.StatusPeminjaman;
import id.ac.upb.asetpinjam.model.TingkatRisiko;
import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.Test;

/**
 * FOLDER INI MILIK ANDA. Tulis tes Anda sendiri di sini (minggu 7 dan seterusnya).
 *
 * <p>Peminjaman yang bersentuhan tepat di batas waktu tidak dianggap bentrok.
 *
 * <p>Syarat minggu 10: folder ini memuat minimal 8 tes (tidak termasuk contoh bawaan ini).
 */
@Tag("week10")
class BatasBentrokTest {

    @Test
    void selesaiSamaDenganMulai() {
        JadwalPeminjaman jadwal = new JadwalPeminjaman(1);
        jadwal.tambah(pinjam("1", peminjam("P1"), ruang("R-1"), 9, 11));
        Peminjaman berikutnya = pinjam("2", peminjam("P2"), ruang("R-1"), 11, 13);

        assertThat(jadwal.bentrok(berikutnya)).isFalse();
    }

    @Test
    void factoryRuangMenolakJumlahAtributBerlebih() {
        assertThatThrownBy(() -> AsetFactory.buat(
                JenisAset.RUANG, "R-1", "Aula", "40", "berlebih"))
                .isInstanceOf(IllegalArgumentException.class);
    }

    @Test
    void factoryLaptopMembuatObjekDenganAtributLengkap() {
        Aset aset = AsetFactory.buat(
                JenisAset.LAPTOP, "L-1", "Laptop Praktikum", "i7/32GB", "INV-1");

        assertThat(aset).isInstanceOf(Laptop.class);
        assertThat(((Laptop) aset).getSpesifikasi()).isEqualTo("i7/32GB");
        assertThat(((Laptop) aset).getNomorInventaris()).isEqualTo("INV-1");
    }

    @Test
    void factoryAlatLabMemakaiNamaEnumRisiko() {
        Aset aset = AsetFactory.buat(
                JenisAset.ALAT_LAB, "T-1", "Spektrometer", "Lab Fisika", "sedang");

        assertThat(aset).isInstanceOf(AlatLab.class);
        assertThat(((AlatLab) aset).getTingkatRisiko()).isEqualTo(TingkatRisiko.SEDANG);
    }

    @Test
    void factoryMenolakRisikoYangTidakAda() {
        assertThatThrownBy(() -> AsetFactory.buat(
                JenisAset.ALAT_LAB, "T-1", "Alat", "Lab", "EKSTREM"))
                .isInstanceOf(IllegalArgumentException.class);
    }

    @Test
    void layananDendaMeneruskanKeStrategiInjeksi() {
        Ruang ruang = new Ruang("R-1", "Aula", 10);

        assertThat(new LayananDenda((aset, hari) -> hari * 123L).hitung(ruang, 4))
                .isEqualTo(492L);
    }

    @Test
    void layananDendaFlatSamaDenganPerhitunganAset() {
        Ruang ruang = new Ruang("R-1", "Aula", 10);

        assertThat(new LayananDenda(new DendaFlat()).hitung(ruang, 5))
                .isEqualTo(ruang.hitungDenda(5));
    }

    @Test
    void layananDendaProgresifTidakLebihRendahDariFlat() {
        Ruang ruang = new Ruang("R-1", "Aula", 10);
        LayananDenda flat = new LayananDenda(new DendaFlat());
        LayananDenda progresif = new LayananDenda(new DendaProgresif());

        assertThat(progresif.hitung(ruang, 30)).isGreaterThanOrEqualTo(flat.hitung(ruang, 30));
    }

    @Test
    void peminjamanTidakBolehDibatalkanLangsungDariDiajukan() {
        Peminjaman peminjaman = pinjam("1", peminjam("P1"), ruang("R-1"), 9, 11);

        assertThat(peminjaman.getStatus()).isEqualTo(StatusPeminjaman.DIAJUKAN);
        assertThatThrownBy(() -> peminjaman.ubahStatus(StatusPeminjaman.DIBATALKAN))
                .isInstanceOf(id.ac.upb.asetpinjam.exception.StatusTidakSahException.class);
    }
}
