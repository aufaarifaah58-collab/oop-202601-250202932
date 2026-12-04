# Catatan Minggu 06: UML dan SOLID

## Yang saya kerjakan
Saya membuat class diagram PlantUML untuk kelas-kelas inti pada modul core, termasuk atribut, method, visibility, tipe, paket, dan relasinya. Saya juga membuat sequence diagram pengajuan peminjaman dengan fragmen alt untuk skenario sukses dan bentrok, lalu menulis catatan SRP dan DIP yang merujuk ke kelas di kode.

## Keputusan desain
Diagram mencakup kode yang ada saat ini, bukan rancangan ideal: method bentrok() dan ajukan() masih TODO minggu 7 dan 9. Karena itu, cabang sequence diagram menunjukkan alur kontrak yang diminta tugas dan diberi catatan bahwa alur tersebut belum dapat dijalankan. Untuk SOLID, saya memilih SRP pada pemisahan KatalogAset dan Aset serta DIP pada dependensi JdbcPeminjamanDAO terhadap AsetDAO dan Supplier.

## Kendala
Alur pengajuan belum diimplementasikan pada minggu aktif ini, sehingga saya tidak menggambarkan cabang diagram seolah-olah sudah berjalan. Saya menandai keterbatasan tersebut di diagram dan tidak mengubah implementasi minggu 7, 9, 10, atau 11.

## Penggunaan AI
- Alat yang dipakai: Copilot SDK di VS Code
- Bagian yang dibantu AI: penyusunan docs/uml/class-asetpinjam.puml, docs/uml/sequence-pengajuan.puml, dan docs/uml/solid.md berdasarkan kode Java yang sudah ada
- Prompt utama: bantu memahami tugas minggu 6 ini 
- Yang saya ubah atau tolak dari saran AI, dan alasannya: implementasi ajukan() tidak ditambahkan karena itu TODO minggu 9; diagram diberi penanda bahwa sequence adalah alur kontrak yang belum berjalan saat ini
- Satu hal yang saya pahami lebih baik sekarang: class diagram dapat menunjukkan dependensi pada abstraksi, seperti JdbcPeminjamanDAO yang menerima AsetDAO, dan sequence diagram perlu dibedakan dari perilaku yang benar-benar sudah diimplementasikan
