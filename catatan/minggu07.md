# Catatan Minggu 07: Koleksi

## Yang saya kerjakan
Saya mengimplementasikan pemeriksaan bentrok jadwal, pengurutan peminjaman berdasarkan waktu mulai, pengelompokan berdasarkan kode aset, dan penghapusan berdasarkan id. Saya juga menambahkan tes untuk keputusan ketika satu peminjaman selesai tepat saat peminjaman lain dimulai.

## Keputusan desain
Rentang peminjaman menggunakan interval setengah terbuka (mulai, selesai), sehingga dua jadwal pada aset yang sama yang bersentuhan di batas waktu tidak bentrok. Implementasi memakai List sebagai satu-satunya sumber data; hasil pengurutan dan pengelompokan dibuat sebagai salinan baru agar pemanggil tidak mengubah daftar internal.

## Kendala
Tes yang disediakan tidak menetapkan perilaku pada batas waktu. Saya memilih aturan yang memungkinkan aset dipinjam kembali saat peminjaman sebelumnya selesai, lalu mendokumentasikan dan menguji keputusan tersebut.

## Penggunaan AI
- Alat yang dipakai: Copilot SDK di VS Code
- Bagian yang dibantu AI: implementasi JadwalPeminjaman dan penyusunan tes batas waktu serta catatan minggu 7
- Prompt utama: Bantu mengerjakan kode 
- Yang saya ubah atau tolak dari saran AI, dan alasannya: tidak ada
- Satu hal yang saya pahami lebih baik sekarang: interval setengah terbuka membuat jadwal yang bersentuhan tepat pada batas waktu tidak dianggap tumpang tindih
