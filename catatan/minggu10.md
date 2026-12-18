# Catatan Minggu 10: Design Pattern dan Testing

## Yang saya kerjakan
Saya mengimplementasikan `AsetFactory.buat` untuk membuat `Ruang`, `Laptop, dan `AlatLab` beserta validasi jumlah serta jenis atribut. Saya juga menyelesaikan pola Strategy pada `LayananDenda` dengan menyuntikkan `AturanDenda` melalui konstruktor. Selain itu, saya menambah tes mandiri pada folder mahasiswa.

## Keputusan desain
Factory membungkus konversi dan validasi atribut agar pemanggil menerima objek aset yang sudah sah atau IllegalArgumentException. Strategi denda disimpan sebagai field final dan dipanggil langsung oleh hitung, sementara nilai aset dan hari terlambat divalidasi terlebih dahulu. Keputusan batas waktu dan pembatalan langsung dicatat di docs/asumsi.md.

## Kendala
Validasi enum risiko perlu memastikan nama enum tidak sensitif terhadap kapitalisasi input, tetapi tetap menolak nilai yang tidak didefinisikan. Saya menangani ini dengan normalisasi ke huruf besar sebelum valueOf. Tes juga membantu memastikan variabel dan ekspresi lambda memiliki tipe yang tepat.

## Penggunaan AI
- Alat yang dipakai: GitHub Copilot melalui VS Code dan Copilot SDK
- Bagian yang dibantu AI: implementasi `AsetFactory, LayananDenda, tes mahasiswa, dan catatan minggu
- Prompt utama: bantu saya memahami dan mengerjakan minggu 10, "implementasikan Factory dan Strategy", "tambah minimal 8 tes"
- Yang saya ubah atau tolak dari saran AI, dan alasannya:
  Saya tetap memeriksa hasil terhadap kontruksi model dan aturan validasi agar tidak mengubah perilaku kelas lain di luar lingkup minggu 10.
- Satu hal yang saya pahami lebih baik sekarang:
  Factory memusatkan pemilihan kelas dari jenis aset, sedangkan Strategy memungkinkan perhitungan denda diganti tanpa mengubah konteks layanan.
