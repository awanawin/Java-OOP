-- Script untuk membuat database dan tabel absensi karyawan

-- Buat database jika belum ada
CREATE DATABASE IF NOT EXISTS absensi_karyawan;

-- Gunakan database absensi_karyawan
\c absensi_karyawan;

-- Buat tabel karyawan
CREATE TABLE IF NOT EXISTS karyawan (
    nip VARCHAR(20) PRIMARY KEY,
    nama VARCHAR(100) NOT NULL,
    telp VARCHAR(20),
    jabatan VARCHAR(50)
);

-- Buat tabel absensi
CREATE TABLE IF NOT EXISTS absensi (
    id SERIAL PRIMARY KEY,
    nip VARCHAR(20) NOT NULL,
    status VARCHAR(20) NOT NULL, -- MASUK, PULANG, LEMBUR
    waktu TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    FOREIGN KEY (nip) REFERENCES karyawan(nip) ON DELETE CASCADE
);

-- Insert data contoh karyawan
INSERT INTO karyawan (nip, nama, telp, jabatan) VALUES
('001', 'John Doe', '08123456789', 'Manager'),
('002', 'Jane Smith', '08198765432', 'Staff')
ON CONFLICT (nip) DO NOTHING;