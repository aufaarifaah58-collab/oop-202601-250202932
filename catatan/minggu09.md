# Catatan Minggu NN: (topik)

## Yang saya kerjakan
Minggu ini saya mengerjakan metode `ajukan` di kelas `JadwalPeminjaman`. Sebelum sebuah peminjaman masuk ke daftar, metode ini mengecek dua hal. Yang pertama, apakah jadwalnya bertabrakan dengan peminjaman lain untuk aset yang sama. Kalau iya, dilempar `PeminjamanBentrokException`. Yang kedua, apakah
peminjam sudah memegang laptop sebanyak batas kuota. Kalau sudah penuh, dilempar `KuotaHabisException`. Kalau lolos keduanya, peminjaman baru ditambahkan.


## Keputusan desain
Saya mengecek bentrok dulu baru kuota, karena urutan itu yang tertulis di komentar TODO. Untuk mengecek bentrok, saya pakai lagi metode `bentrok()` yang sudah ada supaya aturan tumpang tindihnya tidak ditulis dua kali. Kuota hanya berlaku untuk laptop, dan yang dihitung hanya peminjaman berstatus DISETUJUI atau DIPINJAM. Peminjaman yang sudah selesai atau ditolak tidak saya hitung, karena laptopnya sudah tidak dipegang peminjam. Peminjam saya bandingkan lewat `id`-nya, bukan lewat objeknya.
Saya menambahkan data langsung dengan `daftar.add`, bukan lewat `tambah()`, karena `tambah()` memang sengaja dibuat tanpa pemeriksaan.

## Kendala
Saya sempat bingung menentukan tipe parameter (String atau objek), terutama untuk peminjam. Saya putuskan memakai record Peminjam yang sudah disediakan karena datanya lengkap dan tidak perlu dibuat ulang.

## Penggunaan AI
- Alat yang dipakai: Claude
- Bagian yang dibantu AI:  konstruktor, field, dan getter pada
  PeminjamanBentrokException, KuotaHabisException, dan StatusTidakSahException
- Prompt utama: bantu saya pada memahami kode ini 
- Yang saya ubah atau tolak dari saran AI, dan alasannya: Saran awal KuotaHabisException memakai String untuk peminjam. Setelah melihat record Peminjam, saya ganti ke tipe Peminjam karena lebih sesuai dengan model yang sudah ada. 
- Satu hal yang saya pahami lebih baik sekarang:Exception yang baik membawa konteks penyebabnya (data, bukan hanya teks),sehingga pesan error bisa dipahami langsung dan kode penangkapnya bisa memakai datanya lewat getter.
