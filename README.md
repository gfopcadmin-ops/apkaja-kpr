# Simulasi KPR & Cicilan — APK Aja

Aplikasi Android offline buatan [APK Aja](https://apkaja.com/apk/kalkulator-kpr/). Simulasi memakai bunga tetap (fixed) sepanjang tenor; bunga floating, biaya provisi, asuransi, dan notaris tidak dimasukkan. Tanpa iklan, tanpa pelacakan.

## Fitur

- Menghitung **angsuran per bulan** KPR atau kredit dari harga rumah, DP, tenor (tahun), dan bunga per tahun.
- Dua metode dalam satu layar: **anuitas** (angsuran tetap, komposisi bunga mengecil) dan **flat** (bunga dihitung dari pokok awal).
- Menampilkan **total bunga**, **total pembayaran**, persentase DP, dan perkiraan **penghasilan minimal** (cicilan ≤ 30% penghasilan).
- Untuk anuitas, tersedia **rincian per tahun**: porsi bunga, porsi pokok, dan sisa pokok pinjaman.
- Isian tersimpan otomatis; **tanpa iklan, tanpa izin, tanpa internet**.

## Patokan perhitungan

| Bagian | Patokan |
|---|---|
| Pokok pinjaman | harga − DP |
| Anuitas | A = P × r ÷ (1 − (1 + r)^−n), r = bunga tahunan ÷ 12, n = tenor × 12 |
| Flat | A = (P + P × bunga × tahun) ÷ (tenor × 12) |
| Bunga 0% | angsuran = pokok ÷ jumlah bulan |
| Penghasilan minimal | angsuran bulanan ÷ 30% |



## Unduh

APK resmi hanya dirilis lewat **GitHub Releases** repositori ini:

- [Rilis terbaru](../../releases/latest) — `apkaja-kpr-1.0.0.apk` + `.sha256`
- Halaman informasi & tautan: https://apkaja.com/apk/kalkulator-kpr/

Verifikasi file setelah diunduh:

```bash
sha256sum apkaja-kpr-1.0.0.apk
```

Bandingkan dengan isi `apkaja-kpr-1.0.0.apk.sha256` di halaman rilis.

## Kompatibilitas

| | |
|---|---|
| Paket | `com.apkaja.kpr` |
| Versi | 1.0.0 (versionCode 1) |
| Android minimal | 7.0 (API 24) |
| Target SDK | 35 (Android 15) |
| Lisensi | MIT |
| Izin | tidak ada |
| Ukuran APK | lihat aset rilis |

## Privasi

Semua isian disimpan lokal memakai `SharedPreferences`. Aplikasi tidak punya izin apa pun (termasuk internet) dan tidak mengirim data ke mana pun.

## Struktur proyek

```
AndroidManifest.xml          manifest
app.json                     metadata build (versionCode/versionName/minSdk/targetSdk)
res/values/strings.xml       nama aplikasi
res/mipmap-*/ic_launcher.png ikon peluncur
src/com/apkaja/kpr/MainActivity.java
```

Aplikasi ini ditulis dengan **Java 8 murni + Android framework** (tanpa AndroidX, tanpa Gradle) agar mudah diaudit dan APK-nya kecil. UI disusun programatik di `MainActivity.java`.

## Cara build

Prasyarat: JDK 17, Android SDK build-tools 35.0.0 + platform `android-35`. Skrip yang dipakai APK Aja ada di `tools/build_apk.py` (aapt2 → javac → d8 → zipalign → apksigner):

```bash
python build_apk.py path/ke/proyek-ini
# hasil: dist/kpr-1.0.0.apk + dist/kpr-1.0.0.apk.sha256
```

APK publik ditandatangani dengan kunci rilis APK Aja (bukan kunci debug). Jika kamu build sendiri, tanda tangan akan berbeda sehingga harus uninstall dulu sebelum memasang build lain.

## English

**Mortgage & Installment Simulator** — offline Android app for annuity and flat-rate loan installments, total interest, yearly amortization breakdown and minimum income estimate. No ads, no permissions, no internet. MIT.

## Lisensi

[MIT](LICENSE) © 2026 APK Aja (apkaja.com)
