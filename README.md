# Belajar Java Exception Handling: Array & Try-Catch-Finally

Repositori ini berisi dua contoh program Java sederhana untuk memahami konsep penanganan galat (*exception handling*), khususnya dalam mengatasi `ArrayIndexOutOfBoundsException` menggunakan blok `try-catch` dan `finally`.

## 📁 Struktur Berkas

*   `CobaArrayError.java` – Program interaktif penanganan batas indeks array berdasarkan jumlah input dari pengguna.
*   `TryFinally.java` – Program simulasi untuk menunjukkan alur eksekusi blok `finally` saat terjadi galat (*error*).

---

## 💻 Penjelasan Kode Program

### 1. CobaArrayError.java
Program ini mencegah aplikasi *crash* ketika pengguna meminta data melebihi kapasitas array yang tersedia.
*   **Data Array:** Memiliki 3 elemen nama (`"Firman"`, `"Adam"`, `"Daniyal"`).
*   **Logika Penanganan:** Jika pengguna memasukkan jumlah data lebih dari 3, blok `catch` akan menangkap `ArrayIndexOutOfBoundsException`.
*   **Hasil:** Program mengeluarkan pesan peringatan kustom dan tidak berhenti secara paksa.

### 2. TryFinally.java
Program ini menunjukkan fungsi blok `finally` yang dijamin akan selalu dieksekusi dalam situasi apa pun.
*   **Pemicu Galat:** Kode sengaja mengakses indeks ke-2 pada array yang hanya berukuran 2 (indeks valid hanya 0 dan 1).
*   **Logika Penanganan:** Setelah pesan galat dari blok `catch` dicetak, blok `finally` langsung berjalan untuk menampilkan data array yang valid.

---

## 🚀 Cara Menjalankan Program

### Prasyarat
*   Java Development Kit (JDK) sudah terinstal pada perangkat Anda.

### Langkah-langkah Eksekusi

1.  Buka terminal atau Command Prompt (CMD).
2.  Kompilasi kedua berkas Java dengan perintah berikut:
    ```bash
    javac CobaArrayError.java TryFinally.java
    ```
3.  Jalankan program pertama:
    ```bash
    java CobaArrayError
    ```
4.  Jalankan program kedua:
    ```bash
    java TryFinally
    ```
