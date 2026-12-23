# Hasil eksperimen praktikum 6

1. Buku yang ditambahkan tetap ada waktu aplikasi dibuka lagi karena sudah tersimpan di database MySQL. Beda dengan Pertemuan 10 yang cuma disimpan di memori, jadi hilang pas aplikasi ditutup.
2. Gagal dihapus karena buku PBO-001 masih dipakai di riwayat peminjaman (terkena foreign key). Pesan penolakannya berasal dari catch SQLIntegrityConstraintViolationException di BukuDaoJdbc lalu ditampilkan oleh BukuController lengkap dengan detail error dari database.
3. Aplikasi tidak berhenti, tapi muncul pesan "Data buku gagal dibaca." diikuti detail error Communications link failure.
4. Karena setiap klik tombol Cari, aplikasi mengambil ulang data langsung dari MySQL, bukan dari data lama di memori.
5. Masih berjalan normal, karena BukuDaoMemori cuma memakai data di memori dan tidak butuh koneksi ke MySQL sama sekali.

