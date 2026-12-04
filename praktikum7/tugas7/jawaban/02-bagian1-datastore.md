# Bagian 1 Q2 - DataStore

DataStore Preferences cocok untuk lima data kecil seperti tema gelap, nama
pelapor, gedung favorit, dan penghitung jumlah buka aplikasi. Nilai disimpan
berdasarkan key dan dibaca sebagai `Flow`, sehingga perubahan dapat diamati UI.

DataStore bukan pilihan untuk daftar laporan karena tidak menyediakan query,
filter, urutan, dan perubahan sebagian seperti database. Data besar seperti foto
bukti disimpan sebagai berkas, bukan dimasukkan ke DataStore.
