# Java Payroll System

Aplikasi desktop penggajian karyawan berbasis Java Swing. Project ini dibuat sebagai aplikasi NetBeans/Ant dengan database MySQL dan laporan menggunakan JasperReports.

## Fitur

- Login dan manajemen user.
- Dashboard utama dengan navigasi modul.
- Manajemen data jabatan.
- Manajemen data karyawan.
- Pencatatan cuti karyawan.
- Pencatatan lembur karyawan.
- Pencatatan keterlambatan karyawan.
- Proses penggajian bulanan.
- Laporan Jasper untuk data jabatan, karyawan, lembur, keterlambatan, dan penggajian.

## Teknologi

- Java Swing
- NetBeans Ant Project
- MySQL
- JDBC MySQL Connector
- JasperReports / iReport
- JCalendar
- SwingX

## Struktur Project

```text
.
├── db/                         # Dump database MySQL
├── library/                    # Library JAR pendukung
├── nbproject/                  # Konfigurasi project NetBeans
├── src/
│   ├── authentiocation/        # Login, session, dan manajemen user
│   ├── assets/                 # Icon dan logo aplikasi
│   ├── cuti/                   # Modul cuti
│   ├── database/               # Koneksi database
│   ├── home/                   # Halaman utama/dashboard
│   ├── jabatan/                # Modul jabatan
│   ├── karyawan/               # Modul karyawan
│   ├── keterlamabatan/         # Modul keterlambatan
│   ├── laporan/                # File laporan JasperReports
│   ├── lembur/                 # Modul lembur
│   ├── penggajian/             # Modul penggajian
│   ├── penggajian_app/         # Main class aplikasi
│   └── utils/                  # Utility dan splash screen
├── build.xml                   # Build script Ant
└── manifest.mf
```

> Catatan: beberapa nama package mengikuti nama asli di source, termasuk `authentiocation` dan `keterlamabatan`.

## Requirement

- JDK 8 atau lebih baru.
- NetBeans IDE yang mendukung Ant project.
- MySQL Server.
- Library JAR yang sudah disediakan di folder `library/`.

## Setup Database

1. Jalankan MySQL Server.
2. Buat database bernama `payroll_system`.
3. Import file SQL:

```bash
mysql -u root -p payroll_system < db/payroll_system-202607151149.sql
```

Konfigurasi koneksi database ada di `src/database/Koneksi.java`:

```java
jdbc:mysql://localhost:3306/payroll_system
username: root
password: ""
```

Jika username, password, host, atau port MySQL berbeda, ubah konfigurasi tersebut di file `Koneksi.java`.

## Cara Menjalankan

### Menggunakan NetBeans

1. Buka NetBeans.
2. Pilih `File > Open Project`.
3. Pilih folder project ini.
4. Pastikan library pada folder `library/` sudah terpasang di project properties.
5. Pastikan database `payroll_system` sudah di-import.
6. Jalankan project.

Main class:

```text
penggajian_app.Penggajian_app
```

### Menggunakan Ant

Jika Ant tersedia, project dapat dibuild dari terminal:

```bash
ant clean
ant jar
```

Hasil build akan dibuat di folder `dist/`.

## Akun Default

Database dump menyertakan data user awal. Salah satu akun yang tersedia:

```text
username: admin
password: admin
```

## Modul Database

Database `payroll_system` berisi tabel utama:

- `user`
- `session`
- `jabatan`
- `karyawan`
- `cuti`
- `lembur`
- `keterlambatan`
- `penggajian`
- `laporan_penggajian`

## Laporan

Template dan hasil compile JasperReports berada di `src/laporan/`, antara lain:

- `laporan_jabatan`
- `laporan_karyawan`
- `laporan_lembur`
- `laporan_keterlambatan`
- `laporan_penggajian`

Jika laporan tidak tampil, pastikan dependency JasperReports dan iReport JAR di folder `library/` sudah masuk ke classpath project.

## Catatan Pengembangan

- Controller database mewarisi `Database.Koneksi`.
- Query SQL masih banyak ditulis langsung di controller.
- Aplikasi menggunakan Java Swing Form (`.form`) bawaan NetBeans.
- Beberapa path library di `nbproject/project.properties` masih mengarah ke path lokal Windows lama. Jika build gagal, perbaiki referensi library melalui `Project Properties > Libraries` di NetBeans agar mengarah ke folder `library/` pada project ini.

