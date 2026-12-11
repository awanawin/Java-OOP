# Catatan Fungsi Kode — Tracking Olahraga (Struktur 2 File)

Proyek dipecah menjadi 2 file ringkas yang tetap mencakup seluruh konsep **PBO Pertemuan 2 s.d. 10**:

1. **[Olahraga.java](./Olahraga.java)** — Khusus **model / enkapsulasi**, inheritance, dan method overriding.
2. **[TrackingOlahraga.java](./TrackingOlahraga.java)** — Khusus **menjalankan program (`main`)**, menu interaktif, array polimorfik, dan statistik.

---

## 1. Pemetaan Materi Pertemuan 2 – 10

| Pertemuan | Konsep PBO | Lokasi Penerapan |
| :--- | :--- | :--- |
| **P2** | Tipe data, `Scanner`, `Math`, `printf`, pembagian desimal | `durasi / 60.0` & `printf` di `Olahraga.java`; `Scanner`, `Math.max()`, `printf` di `TrackingOlahraga.java` |
| **P3** | `if / else if`, `switch-case` | `statusTarget()` & `switch` menu/olahraga di `TrackingOlahraga.java` |
| **P4–P5** | Method `void`, returning value, parameter, **rekursi** | `cetakHeader()` (`void`), `hitungKaloriDasar()` & `statusTarget()` (return), `totalKaloriRekursif()` (rekursi) |
| **P6** | Class, Object, Constructor, Encapsulation, Array of Objects, `while` | `Olahraga` (`private`, constructor, getter/setter); `Olahraga[] riwayat` & loop `while` di `TrackingOlahraga.java` |
| **P7** | `static` variable/method, *Call Frames* (Simple vs Reference) | `MAX_DATA`, `targetKalori`; Simple (`hitungKaloriDasar`); Reference (`catatOlahraga`, `tampilkanRingkasan`) |
| **P8** | Inheritance (`extends`, `super(...)`) | `Olahraga.Kardio extends Olahraga` & `Olahraga.Kekuatan extends Olahraga` di `Olahraga.java` |
| **P9** | `@Override`, `super.method()`, `java.time.LocalDate` | `@Override hitungKalori()` & `tampilkanDetail()`, `LocalDate.now()` di `Olahraga.java` |
| **P10** | Runtime Polymorphism (`Olahraga[]` + `for-each`), `protected`, validasi `static` | `protected getMet()` & `getBeratBadan()`; `for (Olahraga o : riwayat)` & `inputPositif()` di `TrackingOlahraga.java` |

---

## 2. Fungsi Singkat Tiap File

### File 1: `Olahraga.java` (Enkapsulasi & Hierarki Kelas)
- **`Olahraga`** (Superclass): menyimpan atribut `private` (`nama`, `met`, `beratBadan`, `durasiMenit`, `tanggal`), constructor, getter/setter (`public` & `protected`), method static `hitungKaloriDasar()`, serta method dasar `hitungKalori()` & `tampilkanDetail()`.
- **`Olahraga.Kardio`**: subclass untuk Lari/Bersepeda, menambah `jarakKm` dan meng-override `hitungKalori()` + `tampilkanDetail()`.
- **`Olahraga.Kekuatan`**: subclass untuk Angkat Beban/Push-Up, menambah `jumlahSet` dan meng-override `hitungKalori()` + `tampilkanDetail()`.

### File 2: `TrackingOlahraga.java` (Khusus Menjalankan Program)
- **`cetakHeader()`**: menampilkan profil nama, berat badan, dan target kalori.
- **`statusTarget()`**: mengecek status pencapaian target (`TERCAPAI` / `SETENGAH JALAN` / `BELUM TERCAPAI`).
- **`totalKaloriRekursif()`**: menjumlahkan total kalori seluruh sesi secara rekursif.
- **`inputPositif()`**: validasi input angka `> 0` sekaligus membersihkan buffer `Scanner`.
- **`catatOlahraga()`**: memilih jenis olahraga (1–4) dan menyimpannya ke array `riwayat[]`.
- **`tampilkanRingkasan()`**: mencetak semua sesi secara polimorfik (`for-each`), total kalori, kalori tertinggi (`Math.max`), dan status target.
- **`main()`**: menjalankan loop menu utama (1. Catat Olahraga, 2. Lihat Riwayat & Kalori, 3. Ubah Berat Badan, 4. Keluar).

---

## 3. Cara Menjalankan

```bash
cd src/project
javac TrackingOlahraga.java
java TrackingOlahraga
```
