**Eksperimen praktikum 6** 
1. Ubah DENDA_PER_HARI menjadi 2000.
2. Pada hitungDenda, ganti Math.max(0, hariTerlambat) * DENDA_PER_HARI menjadi hariTerlambat
* DENDA_PER_HARI.
3. Pada kembalikan, jadikan pemeriksaan sudahKembali() sebagai komentar.
4. Hapus anotasi @BeforeEach pada PeminjamanServiceTest.

**hasil Eksperimen praktikum 6**
1. Saat DENDA_PER_HARI diubah jadi 2000, ada 3 test di PeminjamanServiceTest yang gagal, yaitu kembaliTerlambatDikenaiDenda karena hasilnya 6000 padahal yang diharapkan 3000, serta hitungDendaSesuaiHariTerlambat untuk telat 1 hari (hasil 2000, harapan 1000) dan 5 hari (hasil 10000, harapan 5000). Ini terjadi karena denda jadi dua kali lebih besar dari aturan awal, sedangkan kasus tidak telat (selisih 0 dan -2 hari) tetap aman karena dendanya 0.
2. Saat Math.max(0, ...) dihapus dari hitungDenda, yang gagal cuma 1 test, yaitu hitungDendaSesuaiHariTerlambat untuk selisih -2 hari. Hasilnya jadi -2000 padahal seharusnya 0, karena tanpa batas minimal nol, buku yang dikembalikan lebih cepat malah dianggap punya denda negatif.
3. Saat pengecekan sudahKembali() di method kembalikan dijadikan komentar, test kembalikanDuaKaliDitolak gagal dengan AssertionFailedError. Penyebabnya, aplikasi tidak lagi menolak pengembalian kedua dengan AturanPeminjamanException, jadi satu peminjaman bisa dikembalikan berkali-kali dan stok buku bisa ikut bertambah dua kali.
4. Saat anotasi @BeforeEach dihapus di PeminjamanServiceTest, 8 dari 12 test jadi gagal atau error. Method siapkanData() tidak pernah dijalankan sebelum test, jadi semua data awal masih null. Tujuh test kena error NullPointerException, dan satu test (pinjamDitolakJikaAnggotaTidakAda) gagal karena assertThrows malah menangkap NullPointerException, bukan AturanPeminjamanException. Empat kasus hitungDendaSesuaiHariTerlambat tetap lulus karena cuma memanggil method static tanpa memakai data dari siapkanData().

<img width="960" height="600" alt="Cuplikan layar 2026-12-23 043923" src="https://github.com/user-attachments/assets/cf080b8f-8aaf-4b7a-a4b8-afe17e488027" />
