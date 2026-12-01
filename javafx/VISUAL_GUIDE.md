# 🎯 VISUAL GUIDE & WORKFLOW

## 🗺️ Application Flow

```
START
  ↓
┌─────────────────┐
│   WELCOME       │
│  "Get Started"  │
└────────┬────────┘
         ↓
┌─────────────────┐
│    LOGIN        │
│ Email + Pass    │
└────────┬────────┘
         ↓
    ┌────────────────────────────────────┐
    │          DASHBOARD (2x2)           │
    ├────────────────────────────────────┤
    │ 🔥 Hitung Kalori  │  📋 Riwayat   │
    │───────────────────┼────────────────│
    │ ⚖️ Berat Ideal   │  📊 Cek BMI   │
    │───────────────────┼────────────────│
    │          🚪 Logout               │
    └────────┬───────────┬──────┬───────┘
             │           │      │
      ┌──────▼─┐  ┌──────▼──┐  ┌┴─────────────┐
      │ KALORI │  │RIWAYAT  │  │ LAINNYA     │
      │ HITUNG │  │  VIEW   │  │(Ideal/BMI) │
      └──────┬─┘  └──────┬──┘  └┬─────────────┘
             │           │      │
             ├───────────┼──────┤
             ↓           ↓      ↓
         [CATAT]    [UPDATE]  [DATA]
                    [DELETE]
```

---

## 🔥 Workflow: Hitung & Catat Kalori

```
┌─────────────────────────────────────┐
│  HITUNG & CATAT KALORI              │
├─────────────────────────────────────┤
│ Jenis Olahraga: [Lari           ]   │
│ Berat Badan:    [70             ]   │
│ Durasi:         [30             ]   │
│ Tanggal:        [2024-01-19    ▼]   │
│                                      │
│ ┌─────────────────────────────────┐ │
│ │ HITUNG KALORI │ CATAT RIWAYAT   │ │
│ └─────────────────────────────────┘ │
│                                      │
│ ✅ Kalori: 686 cal                   │
│ (Akan disimpan saat klik "Catat")   │
└─────────────────────────────────────┘
        ↓              ↓
    [ERROR]        [SUCCESS]
     ❌              ✅
```

---

## 📋 Workflow: Lihat & Manage Riwayat

```
┌────────────────────────────────────────┐
│ RIWAYAT OLAHRAGA (TableView)           │
├──────┬──────────┬────┬───────┬─────────┤
│Date  │Olahraga  │BB  │Durasi │Kalori   │
├──────┼──────────┼────┼───────┼─────────┤
│19-01 │Lari      │70  │30     │686.00   │
│18-01 │Renang    │70  │20     │373.33   │
│17-01 │Pushup    │70  │15     │245.00   │
└──────┴──────────┴────┴───────┴─────────┘
│
│ ┌──────────────────────────────────────┐
│ │📅 Kalori Hari Ini: 686 cal          │
│ │📊 Total Riwayat: 3 aktivitas        │
│ └──────────────────────────────────────┘
│
├─ ✏️ UPDATE ─ 🗑️ DELETE ─ ⬅️ KEMBALI
```

---

## ✏️ Workflow: Update Riwayat

```
Pilih Riwayat:
┌──────────────────────────────┐
│ [1 | 2024-01-19 | Lari     ▼]│
└──────────────────────────────┘
         ↓ [Otomatis Terisi]
┌──────────────────────────────┐
│ Jenis:  [Lari              ]  │
│ BB:     [70                ]  │
│ Durasi: [30                ]  │
│ Tanggal:[2024-01-19       ▼]  │
└──────────────────────────────┘
         ↓ [Ubah Data]
┌──────────────────────────────┐
│ Jenis:  [Renang            ]  │ ← Diubah
│ BB:     [70                ]  │
│ Durasi: [40                ]  │ ← Diubah
│ Tanggal:[2024-01-19       ▼]  │
└──────────────────────────────┘
         ↓ [💾 UPDATE]
    ✅ Kalori auto recalculate
       Renang: 8.0 × 70 × 40 / 30 = 746.67 cal
```

---

## 🗑️ Workflow: Delete Riwayat

```
Pilih Riwayat:
┌────────────────────────────────────┐
│ [1 | 2024-01-19 | Lari | 686 cal ▼]│
└────────────────────────────────────┘
              ↓
    ⚠️ WARNING ⚠️
"Riwayat yang dihapus tidak dapat
dikembalikan!"
              ↓
        [🗑️ HAPUS TERPILIH]
              ↓
    ✅ Riwayat berhasil dihapus!
    (Dropdown otomatis update)
```

---

## ⚖️ Workflow: Berat Ideal

```
┌────────────────────────────┐
│ CEK BERAT BADAN IDEAL      │
├────────────────────────────┤
│ Jenis Kelamin: [Pria    ]  │
│ Tinggi Badan:  [170 cm  ]  │
│ Berat Badan:   [80 kg   ]  │
│                            │
│    [CEK BERAT IDEAL]       │
└────────────────────────────┘
         ↓
    ✅ Berat Ideal: 63.50 kg
    ℹ️ Anda 16.50 kg lebih berat
      dari ideal
```

---

## 📊 Workflow: Cek BMI

```
┌────────────────────────────┐
│ CEK BMI                    │
├────────────────────────────┤
│ Tinggi Badan: [170 cm   ]  │
│ Berat Badan:  [80 kg    ]  │
│                            │
│      [HITUNG BMI]          │
└────────────────────────────┘
         ↓
    ✅ BMI: 27.70
    📊 Kategori: Berat Berlebih
    🟠 (Color-coded warning)
```

---

## 📊 BMI Categories

```
BMI < 18.5
🔵 Berat Badan Kurang
   (Warna Biru)

18.5 ≤ BMI < 25
🟢 Normal
   (Warna Hijau)

25 ≤ BMI < 30
🟠 Berat Berlebih
   (Warna Orange)

BMI ≥ 30
🔴 Obesitas
   (Warna Merah)
```

---

## 🎨 UI Components

### Buttons:
```
┌──────────────────────┐
│  PRIMARY BUTTON      │  Blue
└──────────────────────┘

┌──────────────────────┐
│  SUCCESS BUTTON      │  Green
└──────────────────────┘

┌──────────────────────┐
│  DANGER BUTTON       │  Red
└──────────────────────┘
```

### Messages:
```
✅ Green  = Success/Valid
❌ Red    = Error/Failed
ℹ️ Blue   = Info
⚠️ Orange = Warning
```

### Layout:
```
Top:     Title + Header
Center:  Form/Table/Content
Bottom:  Buttons + Messages
```

---

## 🔄 Data Flow

```
User Input
    ↓
Validation
    ├─ ❌ Invalid → Show Error
    │
    └─ ✅ Valid
        ↓
    Process Data
        ├─ Calculate (if needed)
        ├─ Format
        └─ Prepare
        ↓
    Database Operation
        ├─ INSERT (add)
        ├─ SELECT (read)
        ├─ UPDATE (edit)
        └─ DELETE (remove)
        ↓
    ✅ Success Message
    or
    ❌ Error Message
```

---

## 🗄️ Database Relations

```
┌──────────────┐
│  users       │
├──────────────┤
│ email (PK)   │
│ password_h   │
│ ...          │
└────────┬─────┘
         │ FK
         │
┌────────▼──────────────┐
│ history_olahraga      │
├───────────────────────┤
│ id (PK)               │
│ user_email (FK)  ────→
│ jenis_olahraga        │
│ berat_badan           │
│ durasi                │
│ kalori_terbakar       │
│ tanggal               │
│ created_at            │
└───────────────────────┘
```

---

## 🎯 User Journey

```
Day 1:
  Login → Dashboard → Hitung Kalori (Lari 30min)
       → Catat → Lihat Riwayat (1 aktivitas)

Day 2:
  Login → Hitung Kalori (Renang 20min)
       → Catat → Lihat Riwayat (2 aktivitas)
       → Update Day 1 (ubah durasi)
       → Kalori terupdate ✅

Week 1:
  Login → Lihat Riwayat
       → Lihat statistik (Total kalori minggu)
       → Delete aktivitas salah input
       → Cek BMI & Berat Ideal
```

---

## ✨ Feature Highlights

```
✅ One-Click Kalori Tracking
   Input → Hitung → Catat semuanya di satu halaman

✅ Professional TableView
   Riwayat ditampilkan dengan format tabel rapi

✅ Auto Calculations
   BMI, Berat Ideal, Kalori semuanya auto-hitung

✅ Real-time Statistics
   Kalori hari ini langsung tampil di riwayat

✅ Data Integrity
   Foreign key & user-scoped data

✅ Modern UI
   GridPane, TableView, ScrollPane, Icons
```

---

**Dibuat untuk kemudahan visualisasi & referensi cepat!**
