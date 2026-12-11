-- ==========================================================
-- DATABASE SIAPKOS v2.0 (User + Admin Lengkap)
-- Kompatibel dengan MySQL / MariaDB / PostgreSQL / SQLite
-- ==========================================================

CREATE DATABASE IF NOT EXISTS siapkos_db;
USE siapkos_db;

-- 1. Tabel Users (Role: USER & ADMIN)
CREATE TABLE IF NOT EXISTS users (
    id INT AUTO_INCREMENT PRIMARY KEY,
    full_name VARCHAR(100) NOT NULL,
    email VARCHAR(120) UNIQUE NOT NULL,
    password_hash VARCHAR(255) NOT NULL,
    phone_number VARCHAR(20),
    role ENUM('USER', 'ADMIN') DEFAULT 'USER',
    is_active BOOLEAN DEFAULT TRUE,
    avatar_url TEXT,
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP
);

-- 2. Tabel Kos (Dikelola Admin)
CREATE TABLE IF NOT EXISTS kos (
    id INT AUTO_INCREMENT PRIMARY KEY,
    name VARCHAR(120) NOT NULL,
    city VARCHAR(100) NOT NULL,
    address TEXT NOT NULL,
    price_per_month INT NOT NULL,
    rating DECIMAL(2,1) DEFAULT 0.0,
    review_count INT DEFAULT 0,
    category ENUM('Putra', 'Putri', 'Campur') NOT NULL,
    available_rooms INT DEFAULT 5,
    distance_km DECIMAL(4,1) DEFAULT 0.0,
    latitude DECIMAL(10,6),
    longitude DECIMAL(10,6),
    image_url TEXT,
    description TEXT,
    facilities TEXT,
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP
);

-- 3. Tabel Favorit
CREATE TABLE IF NOT EXISTS favorites (
    id INT AUTO_INCREMENT PRIMARY KEY,
    user_id INT NOT NULL,
    kos_id INT NOT NULL,
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    FOREIGN KEY (user_id) REFERENCES users(id) ON DELETE CASCADE,
    FOREIGN KEY (kos_id) REFERENCES kos(id) ON DELETE CASCADE
);

-- 4. Tabel Bookings (Pesanan & Verifikasi Pembayaran Admin)
CREATE TABLE IF NOT EXISTS bookings (
    id INT AUTO_INCREMENT PRIMARY KEY,
    user_id INT NOT NULL,
    kos_id INT NOT NULL,
    duration_months INT NOT NULL,
    total_price INT NOT NULL,
    start_date DATE NOT NULL,
    payment_method VARCHAR(50) NOT NULL,
    status ENUM('Menunggu Pembayaran', 'Aktif', 'Selesai', 'Ditolak') DEFAULT 'Menunggu Pembayaran',
    payment_deadline DATETIME NOT NULL,
    verified_by_admin_id INT NULL,
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    FOREIGN KEY (user_id) REFERENCES users(id) ON DELETE CASCADE,
    FOREIGN KEY (kos_id) REFERENCES kos(id) ON DELETE CASCADE,
    FOREIGN KEY (verified_by_admin_id) REFERENCES users(id) ON DELETE SET NULL
);

-- 5. Tabel Chat Messages (Live Chat User <-> Admin)
CREATE TABLE IF NOT EXISTS chat_messages (
    id INT AUTO_INCREMENT PRIMARY KEY,
    user_id INT NOT NULL,
    sender_role ENUM('USER', 'ADMIN') NOT NULL,
    message TEXT NOT NULL,
    is_read BOOLEAN DEFAULT FALSE,
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    FOREIGN KEY (user_id) REFERENCES users(id) ON DELETE CASCADE
);

-- ==========================================================
-- SEED DATA AWAL (USER & ADMIN)
-- ==========================================================

INSERT INTO users (full_name, email, password_hash, phone_number, role, is_active) VALUES
('User', 'user@gmail.com', '$2y$10$examplehasheduser123456', '081234567890', 'USER', TRUE),
('Admin SIAPKOS', 'admin@siapkos.id', '$2y$10$examplehashedadmin123456', '081122334455', 'ADMIN', TRUE),
('Rizky Pratama', 'rizky.p@gmail.com', '$2y$10$examplehasheduser789012', '085712349876', 'USER', TRUE),
('Siti Rahmawati', 'siti.rahma@gmail.com', '$2y$10$examplehasheduser345678', '087845612390', 'USER', TRUE);

INSERT INTO kos (name, city, address, price_per_month, rating, review_count, category, available_rooms, distance_km, latitude, longitude, image_url, description, facilities) VALUES
('Kos White House', 'Sukabumi, Jawa Barat', 'Jl. Surya Kencana No. 45, Sukabumi', 750000, 4.8, 186, 'Campur', 4, 1.2, -6.917500, 106.927100, 'https://images.unsplash.com/photo-1600596542815-ffad4c1539a9?w=800', 'Kos modern minimalis bernuansa putih bersih dengan akses jalan utama yang strategis.', 'WiFi,AC,Kamar Mandi Dalam,Parkir Motor'),
('Kos Serenity', 'Sukabumi, Jawa Barat', 'Jl. Melati No.12, Sukabumi', 800000, 4.7, 214, 'Putri', 3, 0.8, -6.921000, 106.931000, 'https://images.unsplash.com/photo-1600585154340-be6161a56a0c?w=800', 'Kos modern dengan fasilitas lengkap, lingkungan aman dan nyaman, cocok untuk pelajar maupun pekerja.', 'WiFi,AC,Kamar Mandi Dalam,Parkir Motor'),
('Kos Harmony', 'Sukabumi, Jawa Barat', 'Jl. Bhayangkara No. 88, Sukabumi', 700000, 4.6, 142, 'Putra', 6, 1.5, -6.914000, 106.922000, 'https://images.unsplash.com/photo-1512917774080-9991f1c4c750?w=800', 'Hunian kos eksklusif khusus putra dengan sirkulasi udara sejuk, dapur bersama, dan area parkir luas.', 'WiFi,Kamar Mandi Dalam,Parkir Motor,Dapur Bersama'),
('Kos Minimalis', 'Sukabumi, Jawa Barat', 'Jl. R.E. Martadinata No. 19, Sukabumi', 650000, 4.5, 98, 'Campur', 2, 2.1, -6.924500, 106.935500, 'https://images.unsplash.com/photo-1600607687939-ce8a6c25118c?w=800', 'Kos harga terjangkau dengan desain kontemporer modern, kasur springbed baru, dan koneksi internet cepat.', 'WiFi,Parkir Motor,CCTV 24 Jam');

INSERT INTO favorites (user_id, kos_id) VALUES (1, 2);

INSERT INTO bookings (user_id, kos_id, duration_months, total_price, start_date, payment_method, status, payment_deadline) VALUES
(1, 2, 1, 800000, '2026-12-15', 'Transfer Bank (BCA)', 'Menunggu Pembayaran', '2026-12-12 23:59:00'),
(3, 1, 3, 2250000, '2026-12-01', 'Transfer Bank (Mandiri)', 'Aktif', '2026-12-01 23:59:00');

INSERT INTO chat_messages (user_id, sender_role, message) VALUES
(1, 'ADMIN', 'Halo! Selamat datang di SIAPKOS. Ada yang bisa kami bantu seputar kos atau pembayaran?');
