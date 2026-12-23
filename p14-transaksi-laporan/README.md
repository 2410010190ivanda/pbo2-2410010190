# Eksperimen Praktikum 6
1. Saat IS NULL diganti menjadi = NULL, tabel peminjaman aktif di halaman Peminjaman menjadi kosong dan tidak menampilkan data apa pun. Ini karena di SQL, perbandingan = NULL tidak pernah bernilai benar, jadi untuk mengecek data yang kosong harus memakai IS NULL.
2. Saat meminjam buku keempat untuk anggota yang sama, muncul pesan peringatan berisi nama anggota diikuti "sudah meminjam 3 buku. Kembalikan salah satu buku terlebih dahulu." Pesan tersebut berasal dari kelas PeminjamanService di method pinjam yang melempar AturanPeminjamanException, lalu ditampilkan ke layar oleh PeminjamanController.
3. Stok buku langsung berubah tanpa menekan tombol apa pun karena setiap kali pindah tab, event stateChanged pada halamanTab di JendelaUtama otomatis menjalankan fungsi segarkan milik BukuController. Jadi data buku selalu dimuat ulang dari database saat tab Buku dibuka.

# Eksperimen Tugas 2
1. Hasilnya bisa berbeda di hari lain karena status Terlambat dicek berdasarkan tanggal hari ini (LocalDate.now()) yang dibandingkan dengan jatuh tempo. Jika dicoba di tanggal yang lebih baru, transaksi yang tadinya masih berstatus Dipinjam bisa ikut berubah menjadi Terlambat.
2. Ya, kolom Denda bisa langsung dijumlahkan dengan rumus SUM di Excel. Soalnya di dalam TableModel dan file CSV, nilainya disimpan sebagai angka biasa seperti 3000 atau 0, bukan teks Rp3.000. Tulisan Rp hanya dipakai saat ditampilkan di aplikasi lewat RupiahRenderer.
3. Pada file PDF hasil cetak, bagian atas halaman menampilkan judul sesuai tab yang sedang aktif lengkap dengan rentang tanggalnya, misalnya SiPerpus, Daftar Peminjaman 01/09/2026 sampai 30/09/2026. Di bagian bawah muncul nomor halaman seperti Halaman 1, dengan ukuran tabel otomatis menyesuaikan lebar kertas.

<img width="960" height="600" alt="Cuplikan layar 2026-12-24 003348" src="https://github.com/user-attachments/assets/47570f13-7507-4748-ae49-d3bde99073d1" />
