# SIAPKOS v2.0 — Aplikasi Pencarian & Booking Kos

## Identitas visual
- Palet: Ivory, Dusty Rose, Mauve, Charcoal.
- Logo SIAPKOS digunakan pada splash screen dan launcher icon.
- Tema Material 3 disetel dengan warna brand yang konsisten.

## Fitur yang sudah tersedia di source
### Penyewa
- Splash, beranda, daftar kos dan kategori, favorit, detail kos, booking, riwayat pesanan, profil, peta tampilan, dan chat lokal.

### Admin
- Dashboard ringkasan.
- CRUD data kos.
- Verifikasi dan pengelolaan pesanan.
- Daftar pengguna.
- Inbox chat lokal.

## Catatan penting sebelum dipublikasikan
Proyek ini memakai Room/SQLite lokal. Data belum tersinkronisasi antarperangkat atau antar akun. Chat yang tersedia juga belum memakai server real-time. Peta pada source saat ini masih berupa tampilan peta ilustratif, bukan peta GPS/live map. Untuk aplikasi produksi, integrasikan backend autentikasi dan database cloud, penyimpanan foto, layanan peta/geocoding, notifikasi, dan payment gateway.

## Membuka dan membangun APK
1. Ekstrak ZIP.
2. Buka folder `SIAPKOS` melalui Android Studio.
3. Pastikan Android SDK 35 dan JDK 17 tersedia.
4. Tunggu Gradle Sync selesai.
5. Pilih **Build > Build Bundle(s) / APK(s) > Build APK(s)**.
6. APK debug biasanya tersedia di `app/build/outputs/apk/debug/app-debug.apk`.

Catatan: ZIP ini berisi source project, bukan APK yang sudah dikompilasi.
