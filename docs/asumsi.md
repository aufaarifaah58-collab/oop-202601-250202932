# Asumsi dan Keputusan Desain

Isi bagian ini sendiri. Satu entri per keputusan. Dinilai dari kejelasan alasan dan konsistensi dengan kode dan tes Anda,
bukan dari jawaban "benar".

Format tiap entri:

```
## A-NN: judul singkat
- Pertanyaan: ...
- Keputusan: ...
- Alasan: ...
- Dampak ke kode: ... (kelas/metode)
- Tes yang membuktikan: ... (nama tes di folder mahasiswa/)
```

## Aturan ambigu dari docs/aturan-bisnis.md

Salin setiap pertanyaan ambigu (nomor 1 sampai 7) ke sini dan jawab. Contoh:

## A-01: batas waktu bentrok
- Pertanyaan: 09:00-11:00 dan 11:00-13:00 pada aset yang sama bentrok atau tidak?
- Keputusan: Tidak bentrok; rentang waktu diperlakukan sebagai interval setengah terbuka `[mulai, selesai)`.
- Alasan: Aset dapat langsung dipinjam peminjam berikutnya ketika jadwal sebelumnya selesai.
- Dampak ke kode: `JadwalPeminjaman.bentrok()` menganggap tumpang tindih hanya jika waktu mulai masing-masing lebih awal dari waktu selesai yang lain.
- Tes yang membuktikan: `selesaiSamaDenganMulai()` di `core/src/test/java/id/ac/upb/asetpinjam/mahasiswa/BatasBentrokTest.java`.

## Asumsi lain

## A-11: pemetaan hierarki aset
- Pertanyaan: Bagaimana hierarki aset dipetakan ke skema database?
- Keputusan: Menggunakan satu tabel `aset` sesuai skema dasar, dengan kolom spesifik jenis seperti `kapasitas`, `spesifikasi`, `nomor_inventaris`, `laboratorium`, dan `tingkat_risiko`.
- Alasan: Skema sudah menyediakan satu tabel dengan kolom untuk setiap jenis, sehingga perubahan tabel tidak diperlukan.
- Dampak ke kode: `JdbcAsetDAO.simpan()`, `cariByKode()`, `semua()`, dan `buatAset()` pada `JdbcAsetDAO.java`.
- Tes yang membuktikan: tes penyimpanan/pembacaan RUANG, LAPTOP, dan daftar aset pada `Minggu11DaoTest.java`.

## A-12: penyimpanan peminjam
- Pertanyaan: Apakah peminjam harus selalu disimpan terlebih dahulu sebelum peminjaman?
- Keputusan: `JdbcPeminjamanDAO.simpan()` menyimpan atau memperbarui peminjam sebelum menyimpan peminjaman.
- Alasan: Tes aplikasi membuat objek peminjam saat menyimpan peminjaman, sementara skema memerlukan relasi ke tabel `peminjam`.
- Dampak ke kode: `JdbcPeminjamanDAO.simpan()` pada `JdbcPeminjamanDAO.java`.
- Tes yang membuktikan: `peminjamanDisimpanDanDibacaKembali()` pada `Minggu11DaoTest.java`.

## A-08: pembatalan pengajuan
- Pertanyaan: Bolehkah status DIAJUKAN langsung berubah menjadi DIBATALKAN?
- Keputusan: Tidak. Pengajuan hanya dapat menjadi DISETUJUI atau DITOLAK.
- Alasan: Pembatalan hanya diperbolehkan setelah pengajuan disetujui, sehingga alur dibuat eksplisit.
- Dampak ke kode: `Peminjaman.ubahStatus(...)` pada `Peminjaman.java`.
- Tes yang membuktikan: `peminjamanTidakBolehDibatalkanLangsungDariDiajukan()` di folder mahasiswa.

## A-10: rumus denda progresif
- Pertanyaan: Bagaimana denda bertambah untuk aset yang terlambat dikembalikan?
- Keputusan: Denda progresif = denda flat ditambah denda flat dikali hari terlambat dibagi 30. Untuk hari 0 hasilnya 0.
- Alasan: Rumus ini sederhana, selalu mencapai atau melebihi denda flat, tidak turun saat hari bertambah, dan pada hari ke-30 bernilai dua kali denda flat.
- Dampak ke kode: `DendaProgresif.hitung(Aset, int)` pada `DendaProgresif.java`.
- Tes yang membuktikan: `dendaProgresifMemenuhiSyaratMinimal` pada `Minggu05AbstraksiTest.java`.

Tambahkan di sini keputusan lain yang Anda ambil: rumus denda progresif, perubahan skema database, format error API, dan seterusnya.
