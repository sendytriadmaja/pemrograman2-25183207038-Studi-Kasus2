# pemrograman2-25183207038-Studi-Kasus2

- Nama: Sendy Tri Admaja
- NIM: 25183207038
- Kelas: (isi kelas)

Cara Menjalankan

javac *.java

java Main

Screenshot Output

<img width="959" height="539" alt="Screenshot 2026-12-19 192233" src="https://github.com/user-attachments/assets/3a5e46c9-f64f-4a57-9ac2-63d097a7da6d" />


Jawaban Pertanyaan Analisis

1. Apa fungsi interface Pembayaran pada program ini?**

Sebagai kontrak bahwa setiap metode pembayaran harus punya method `bayar(int jumlah)`. Tunai dan EWallet bisa diperlakukan sama sebagai tipe Pembayaran, dan metode baru mudah ditambahkan.

2. Apa yang terjadi jika class Tunai tidak membuat method bayar?**

Program gagal dikompilasi (error: Tunai is not abstract and does not override abstract method bayar(int) in Pembayaran), kecuali Tunai dijadikan abstract class.
