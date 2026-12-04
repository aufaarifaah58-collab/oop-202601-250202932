# Catatan Minggu 5: Abstraction

## Yang saya kerjakan
Saya mengubah Aset menjadi kelas abstrak dan menjadikan hitungDenda sebagai metode abstrak. Saya juga menyelesaikan bisaDipinjam() berdasarkan status dan kondisi aset. Selain itu, saya mengimplementasikan strategi denda flat dan denda progresif.

## Keputusan desain
Denda flat langsung memakai aset.hitungDenda(hari). Denda progresif menambahkan komponen berdasarkan lama keterlambatan dengan rumus denda flat + denda flat * hari / 30, sesuai keputusan di docs/asumsi.md.

## Kendala
Tidak ditemukan kendala berarti. Saya memastikan nilai negatif ditolak dan nilai hari nol menghasilkan denda nol.

## Penggunaan AI
- Alat yang dipakai: Copilot SDK in VS Code
- Bagian yang dibantu AI: Implementasi abstraksi Aset, DendaFlat, dan DendaProgresif
- Prompt utama: Bantu mengerjakan abstak ini
- Yang saya ubah atau tolak dari saran AI, dan alasannya: Saya meninjau setiap implementasi dan memilih rumus progresif sendiri agar konsisten dengan syarat tes.
- Satu hal yang saya pahami lebih baik sekarang: Bagaimana abstract class dan pola Strategy dipakai untuk memberikan aturan perilaku yang dapat diganti.
