**EKSPERIMEN PRAKTIKUM 6**

1. Di AplikasiBuku, ganti BukuDaoMemori.denganContoh() menjadi new BukuDaoMemori(). Apa yang tampil saat aplikasi dibuka, dan kelas mana saja yang perlu diubah? 
2. Tambahkan buku berkode PBO-001. Perhatikan isi dialog yang muncul kembali setelah pesan kesalahan. 
3. Coba pindahkan pemanggilan dao.hapus ke dalam PanelBuku. Kelas apa yang sekarang harus diimpor oleh 
PanelBuku, dan mengapa hal ini melanggar pola MVC? 
4. Tambahkan method List<Buku> stokHabis(); pada interface BukuDao. Kelas mana yang langsung gagal 
dikompilasi, dan mengapa? 
5. Di tab Design PanelBuku, tambahkan tombol Cetak ke tombolPanel tanpa membuat event. Kelas mana yang 
perlu diubah agar tombol itu melakukan sesuatu, dan mengapa bukan PanelBuku? 

Jawab :

1. saat aplikasi dibuka, tabel buku kosong karena data contoh dari denganContoh() tidak lagi dimasukkan. Kelas yang diubah hanya AplikasiBuku.java
2. setelah pesan "Kode PBO-001 sudah dipakai buku lain" lalu kembali ke dialog, aplikasi langsung otomatis menyeleksi bagian kode buku karena kode buku nya terduplikasi dan isi lainnya tetap dipertahankan seperti sebelumnya.
3.  Ketika dao.hapus dipindahkan ke PanelBuku, View yang harus mengakses class BukuDao. Hal ini melanggar karena tugas tersebut seharusnya dilakukan oleh controller.
4.  Kelas BukuDaoMemori akan langsung gagal dikompilasi karena kelas tersebut menerapkan interface BukuDao, tetapi belum memiliki implementasi method baru stokHabis.
5.  BukuController.java, karena controller mengatur segala proses dan aksi ketika tombol diklik. Alasan kenapa bukan PanelBuku karena form tersebut hanya sebagai penampil antarmuka


Tidak menggunakan AI
