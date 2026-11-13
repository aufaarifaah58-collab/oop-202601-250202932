# Catatan Minggu 04: Overloading method cari() di KatalogAset

## Yang saya kerjakan
Minggu ini saya mengerjakan dua method cari() di KatalogAset. Yang pertama mencari aset berdasarkan kata di namanya, yang kedua sama tapi ditambah filter jenis aset. Keduanya memakai nama method yang sama dengan parameter berbeda, jadi ini latihan overloading. Pencariannya tidak membedakan huruf besar atau kecil.

## Keputusan desain
Di cari(kata) saya ubah nama aset dan kata yang dicari ke huruf kecil dulu, baru dicek pakai contains(). Di cari(kata, jenis) saya tidak menulis ulang logika pencocokan nama. Saya panggil saja cari(kata), lalu hasilnya saya saring berdasarkan jenis. Jadi kalau aturan pencocokan nama berubah, saya cukup mengubahnya di satu tempat. Untuk kata yang null, saya anggap sama dengan string kosong, jadi semua aset ikut cocok. Aturan di soal tidak menyebut kasus ini, jadi ini asumsi saya sendiri (saya catat di docs/asumsi.md).

## Kendala
Awalnya saya bingung apakah jenis aset cukup dibandingkan dengan ==. Setelah saya cek, JenisAset itu enum, jadi == aman dan tidak perlu equals(). Saya juga sempat ragu nama getter di kelas Aset (getNama() atau nama()), jadi saya lihat langsung kelas Aset-nya dulu sebelum menulis kode.

## Penggunaan AI
- Alat yang dipakai: Claude
- Bagian yang dibantu AI: method cari(String) dan cari(String, JenisAset) di KatalogAset
- Prompt utama: saya menempelkan kerangka KatalogAset beserta TODO-nya, lalu meminta membantu menjelaskan
- Yang saya ubah atau tolak dari saran AI, dan alasannya: (isi sendiri dengan jujur, misalnya: saya tidak memakai versi stream karena belum dipelajari di kelas, atau saya mengganti penanganan kata null karena ...)
- Satu hal yang saya pahami lebih baik sekarang: overloading itu dibedakan dari daftar parameternya, bukan dari tipe kembaliannya. Saya juga jadi paham kenapa satu overload sebaiknya memanggil overload lain, supaya kodenya tidak diulang.