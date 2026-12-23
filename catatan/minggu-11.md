# Catatan Minggu 11: Persistensi Data dengan DAO dan JDBC

## Yang saya kerjakan
Saya mengimplementasikan `JdbcAsetDAO` dan `JdbcPeminjamanDAO` untuk operasi CRUD aset serta penyimpanan dan pembacaan peminjaman.
Seluruh input SQL menggunakan `PreparedStatement`, koneksi dan statement ditutup lewat try-with-resources, dan `SQLException` dibungkus menjadi `DataAksesException`.
Pembuatan objek aset dari data database dilakukan melalui `AsetFactory`.

## Keputusan desain
Skema satu tabel aset dipertahankan, dengan kolom spesifik jenis diisi sesuai tipe aset dan kolom lain bernilai `NULL`.
Peminjam dibuat atau diperbarui saat peminjaman disimpan agar test dan alur aplikasi tetap dapat menyimpan peminjaman tanpa langkah terpisah.

## Kendala
Pemetaan hierarki aset membutuhkan percabangan antara RUANG, LAPTOP, dan ALAT_LAB sekaligus penanganan kolom yang berbeda.
Kendala tersebut diselesaikan dengan satu method pemetaan baris database yang memakai `AsetFactory` dan method setter yang disediakan model.

## Penggunaan AI
- Alat yang dipakai: GitHub Copilot melalui VS Code
- Bagian yang dibantu AI: implementasi kedua DAO, pemetaan baris database, dan catatan minggu
- Prompt utama: "Kerjakan tugas Minggu 11 pada gambar; implementasikan DAO JDBC dengan aturan PreparedStatement, try-with-resources, dan DataAksesException"
- Yang saya ubah atau tolak dari saran AI, dan alasannya:
  Saya menyesuaikan kode dengan kontrak dan skema yang benar-benar ada dalam proyek, serta memastikan peminjaman memuat aset lewat `AsetDAO`.
- Satu hal yang saya pahami lebih baik sekarang:
  Pemisahan akses data lewat DAO membuat logika pemetaan database terisolasi dan tetap memakai factory untuk membangun kembali objek model.
