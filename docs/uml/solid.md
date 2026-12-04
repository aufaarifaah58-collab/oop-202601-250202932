# Prinsip SOLID pada kode Aset-Pinjam

## Single Responsibility Principle (SRP)

`KatalogAset` bertanggung jawab mengelola kumpulan aset di memori dan menyediakan operasi tambah, lihat, serta cari. Kelas ini tidak mengurus jadwal peminjaman atau akses database. Sementara itu, `Aset` menyimpan data dan perilaku satu aset, seperti status, kondisi, kelayakan dipinjam, serta perhitungan denda dasar. Pemisahan tanggung jawab ini membuat perubahan cara pencarian katalog tidak perlu mengubah aturan status aset.

## Dependency Inversion Principle (DIP)

`JdbcPeminjamanDAO` menerima `AsetDAO` melalui konstruktor, bukan membuat atau bergantung langsung pada `JdbcAsetDAO`. Ia juga menerima `Supplier<Connection>`, bukan membuka koneksi sendiri. Dengan begitu, kode peminjaman bergantung pada kontrak akses aset dan abstraksi pemasok koneksi. Implementasi konkret atau pemasok koneksi lain dapat diberikan tanpa mengubah deklarasi `JdbcPeminjamanDAO`, sehingga pengujian dengan pengganti (test double) lebih mudah. Operasi JDBC-nya sendiri masih TODO minggu 11; prinsip yang terlihat di sini adalah arah dependensinya.
