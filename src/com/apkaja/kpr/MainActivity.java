package com.apkaja.kpr;

import android.app.Activity;
import android.content.SharedPreferences;
import android.graphics.Typeface;
import android.graphics.drawable.GradientDrawable;
import android.os.Bundle;
import android.text.InputType;
import android.view.Gravity;
import android.view.View;
import android.view.ViewGroup;
import android.widget.EditText;
import android.widget.LinearLayout;
import android.widget.ScrollView;
import android.widget.TextView;

import java.text.DecimalFormat;
import java.text.DecimalFormatSymbols;
import java.util.Locale;

/**
 * Simulasi KPR & Cicilan - APK Aja (com.apkaja.kpr)
 * Membandingkan angsuran anuitas (efektif) dan flat, total bunga, rincian tahunan (anuitas),
 * serta perkiraan minimal penghasilan (cicilan <= 30% penghasilan). Tanpa iklan, tanpa izin.
 */
public class MainActivity extends Activity {

    private static final int BG = 0xFF0A1424;
    private static final int CARD = 0xFF14263C;
    private static final int ACCENT = 0xFF4F8FF7;
    private static final int GOLD = 0xFFF2C14E;
    private static final int TEXT = 0xFFF1F5FB;
    private static final int MUTED = 0xFF93A7C0;
    private static final int DARK = 0xFF06182E;

    private final DecimalFormat f0 = df("#,##0");
    private final DecimalFormat f1 = df("#,##0.0");
    private final DecimalFormat f2 = df("#,##0.##");

    private SharedPreferences prefs;
    private EditText inPrice, inDp, inTenor, inRate;
    private TextView tvBig, tvDetail;

    private static DecimalFormat df(String pattern) {
        DecimalFormatSymbols s = new DecimalFormatSymbols(new Locale("id", "ID"));
        s.setGroupingSeparator('.');
        s.setDecimalSeparator(',');
        return new DecimalFormat(pattern, s);
    }

    private int dp(float v) {
        return Math.round(v * getResources().getDisplayMetrics().density);
    }

    private GradientDrawable round(int fill, int stroke, float r) {
        GradientDrawable g = new GradientDrawable();
        g.setShape(GradientDrawable.RECTANGLE);
        g.setColor(fill);
        g.setCornerRadius(dp(r));
        if (stroke != 0) g.setStroke(dp(1.2f), stroke);
        return g;
    }

    private TextView label(String s, int color, float size, boolean bold) {
        TextView t = new TextView(this);
        t.setText(s);
        t.setTextColor(color);
        t.setTextSize(size);
        if (bold) t.setTypeface(Typeface.DEFAULT_BOLD);
        return t;
    }

    private EditText num(String hint, String value, float weight) {
        EditText e = new EditText(this);
        e.setHint(hint);
        e.setText(value);
        e.setInputType(InputType.TYPE_CLASS_NUMBER | InputType.TYPE_NUMBER_FLAG_DECIMAL);
        e.setTextColor(TEXT);
        e.setHintTextColor(0xFF64809F);
        e.setTextSize(17);
        e.setGravity(Gravity.CENTER);
        e.setSingleLine(true);
        e.setBackground(round(0xFF0C1E33, 0x554F8FF7, 12));
        LinearLayout.LayoutParams lp = new LinearLayout.LayoutParams(0, dp(52), weight);
        lp.leftMargin = dp(4);
        lp.rightMargin = dp(4);
        e.setLayoutParams(lp);
        return e;
    }

    private EditText numFull(String hint, String value) {
        EditText e = new EditText(this);
        e.setHint(hint);
        e.setText(value);
        e.setInputType(InputType.TYPE_CLASS_NUMBER | InputType.TYPE_NUMBER_FLAG_DECIMAL);
        e.setTextColor(TEXT);
        e.setHintTextColor(0xFF64809F);
        e.setTextSize(18);
        e.setGravity(Gravity.CENTER);
        e.setSingleLine(true);
        e.setBackground(round(0xFF0C1E33, 0x554F8FF7, 12));
        e.setLayoutParams(new LinearLayout.LayoutParams(ViewGroup.LayoutParams.MATCH_PARENT, dp(54)));
        return e;
    }

    private void rowLabel(LinearLayout parent, String s, int top) {
        TextView t = label(s, TEXT, 14, true);
        LinearLayout.LayoutParams lp = new LinearLayout.LayoutParams(ViewGroup.LayoutParams.MATCH_PARENT, ViewGroup.LayoutParams.WRAP_CONTENT);
        lp.topMargin = dp(top);
        parent.addView(t, lp);
    }

    @Override
    protected void onCreate(Bundle b) {
        super.onCreate(b);
        prefs = getSharedPreferences("kpr", MODE_PRIVATE);

        ScrollView sv = new ScrollView(this);
        sv.setBackgroundColor(BG);
        sv.setFillViewport(true);
        LinearLayout root = new LinearLayout(this);
        root.setOrientation(LinearLayout.VERTICAL);
        root.setPadding(dp(20), dp(28), dp(20), dp(24));
        sv.addView(root);

        root.addView(label("Simulasi KPR & Cicilan", GOLD, 23, true));
        root.addView(label("Bandingkan anuitas vs flat \u2022 rincian tahunan \u2022 syarat penghasilan", MUTED, 12, false));

        LinearLayout card = new LinearLayout(this);
        card.setOrientation(LinearLayout.VERTICAL);
        card.setBackground(round(CARD, 0, 22));
        card.setPadding(dp(16), dp(16), dp(16), dp(18));
        LinearLayout.LayoutParams clp = new LinearLayout.LayoutParams(ViewGroup.LayoutParams.MATCH_PARENT, ViewGroup.LayoutParams.WRAP_CONTENT);
        clp.topMargin = dp(18);
        root.addView(card, clp);

        rowLabel(card, "Harga rumah (Rp)", 0);
        inPrice = numFull("Contoh: 750000000", prefs.getString("price", ""));
        LinearLayout.LayoutParams plp = new LinearLayout.LayoutParams(ViewGroup.LayoutParams.MATCH_PARENT, ViewGroup.LayoutParams.WRAP_CONTENT);
        plp.topMargin = dp(8);
        card.addView(inPrice, plp);

        rowLabel(card, "Uang muka / DP (Rp) dan tenor (tahun)", 16);
        LinearLayout row2 = new LinearLayout(this);
        row2.setOrientation(LinearLayout.HORIZONTAL);
        LinearLayout.LayoutParams r2lp = new LinearLayout.LayoutParams(ViewGroup.LayoutParams.MATCH_PARENT, ViewGroup.LayoutParams.WRAP_CONTENT);
        r2lp.topMargin = dp(8);
        card.addView(row2, r2lp);
        inDp = num("DP, mis. 150000000", prefs.getString("dp", ""), 1.6f);
        inTenor = num("Tenor, mis. 20", prefs.getString("tenor", ""), 1f);
        row2.addView(inDp);
        row2.addView(inTenor);

        rowLabel(card, "Bunga tetap per tahun (%)", 14);
        inRate = numFull("Contoh: 7.5", prefs.getString("rate", ""));
        LinearLayout.LayoutParams rlp = new LinearLayout.LayoutParams(ViewGroup.LayoutParams.MATCH_PARENT, ViewGroup.LayoutParams.WRAP_CONTENT);
        rlp.topMargin = dp(8);
        card.addView(inRate, rlp);

        TextView btn = label("Hitung Simulasi", DARK, 17, true);
        btn.setGravity(Gravity.CENTER);
        btn.setBackground(round(ACCENT, 0, 16));
        LinearLayout.LayoutParams blp = new LinearLayout.LayoutParams(ViewGroup.LayoutParams.MATCH_PARENT, dp(54));
        blp.topMargin = dp(18);
        card.addView(btn, blp);
        btn.setOnClickListener(new View.OnClickListener() {
            public void onClick(View v) { hitung(); }
        });

        LinearLayout res = new LinearLayout(this);
        res.setOrientation(LinearLayout.VERTICAL);
        res.setBackground(round(0xFF0C1E33, 0x554F8FF7, 22));
        res.setPadding(dp(16), dp(16), dp(16), dp(16));
        LinearLayout.LayoutParams rlp2 = new LinearLayout.LayoutParams(ViewGroup.LayoutParams.MATCH_PARENT, ViewGroup.LayoutParams.WRAP_CONTENT);
        rlp2.topMargin = dp(16);
        root.addView(res, rlp2);
        res.addView(label("Hasil simulasi", GOLD, 12, true));
        tvBig = label("\u2014", TEXT, 19, true);
        LinearLayout.LayoutParams tlp = new LinearLayout.LayoutParams(ViewGroup.LayoutParams.MATCH_PARENT, ViewGroup.LayoutParams.WRAP_CONTENT);
        tlp.topMargin = dp(4);
        res.addView(tvBig, tlp);
        tvDetail = label("Isi harga rumah, DP, tenor, dan bunga lalu tekan Hitung Simulasi.", MUTED, 14, false);
        tvDetail.setLineSpacing(dp(3), 1f);
        LinearLayout.LayoutParams tdlp = new LinearLayout.LayoutParams(ViewGroup.LayoutParams.MATCH_PARENT, ViewGroup.LayoutParams.WRAP_CONTENT);
        tdlp.topMargin = dp(10);
        res.addView(tvDetail, tdlp);

        LinearLayout note = new LinearLayout(this);
        note.setOrientation(LinearLayout.VERTICAL);
        note.setBackground(round(CARD, 0, 18));
        note.setPadding(dp(16), dp(14), dp(16), dp(14));
        LinearLayout.LayoutParams nlp = new LinearLayout.LayoutParams(ViewGroup.LayoutParams.MATCH_PARENT, ViewGroup.LayoutParams.WRAP_CONTENT);
        nlp.topMargin = dp(14);
        root.addView(note, nlp);
        note.addView(label("Rumus yang dipakai", TEXT, 14, true));
        TextView n1 = label("\u2022 Anuitas (bunga efektif): A = P \u00d7 i \u00f7 (1 \u2212 (1 + i)^\u2212n). P = pokok pinjaman, i = bunga tahunan \u00f7 12, n = tenor dalam bulan.\n"
                + "\u2022 Flat: A = (P + P \u00d7 bunga \u00d7 tahun) \u00f7 n. Angsuran flat tetap, tetapi bunga dihitung dari pokok awal.\n"
                + "\u2022 Estimasi penghasilan minimal = angsuran anuitas \u00f7 30% (rasio cicilan yang lazim direkomendasikan bank).\n"
                + "\u2022 Bunga mengambang (floating) di bank bisa berubah tiap tahun; hasil ini untuk bunga tetap.", MUTED, 13, false);
        n1.setLineSpacing(dp(3), 1f);
        LinearLayout.LayoutParams n1lp = new LinearLayout.LayoutParams(ViewGroup.LayoutParams.MATCH_PARENT, ViewGroup.LayoutParams.WRAP_CONTENT);
        n1lp.topMargin = dp(6);
        note.addView(n1, n1lp);
        TextView dis = label("Simulasi untuk perkiraan, bukan penawaran resmi bank. Angka pembulatan bisa berbeda dengan tabel bank.", 0xFFB7C6D8, 12, false);
        LinearLayout.LayoutParams dislp = new LinearLayout.LayoutParams(ViewGroup.LayoutParams.MATCH_PARENT, ViewGroup.LayoutParams.WRAP_CONTENT);
        dislp.topMargin = dp(8);
        note.addView(dis, dislp);

        TextView footer = label("APK Aja \u2022 apkaja.com \u2022 v1.0.0", 0xFF56708C, 11, false);
        footer.setGravity(Gravity.CENTER);
        LinearLayout.LayoutParams flp = new LinearLayout.LayoutParams(ViewGroup.LayoutParams.MATCH_PARENT, ViewGroup.LayoutParams.WRAP_CONTENT);
        flp.topMargin = dp(18);
        root.addView(footer, flp);

        setContentView(sv);

        if (prefs.getString("price", "").length() > 0 && prefs.getString("tenor", "").length() > 0) hitung();
    }

    private static long parseLong(String s) {
        try {
            return Long.parseLong(s.trim());
        } catch (Exception e) {
            return -1;
        }
    }

    private void hitung() {
        String sp = inPrice.getText().toString().trim();
        String sd = inDp.getText().toString().trim();
        String st = inTenor.getText().toString().trim();
        String sr = inRate.getText().toString().trim();

        long price = parseLong(sp);
        long dpRp = sd.isEmpty() ? 0 : parseLong(sd);
        long years = parseLong(st);
        double rate;
        try {
            rate = sr.isEmpty() ? -1 : Double.parseDouble(sr.replace(',', '.'));
        } catch (NumberFormatException e) {
            rate = -1;
        }

        if (price <= 0) {
            error("Masukkan harga rumah berupa angka rupiah tanpa titik atau koma. Contoh: 750000000");
            return;
        }
        if (price < 10_000_000L || price > 100_000_000_000L) {
            error("Harga rumah sebaiknya antara Rp 10 juta dan Rp 100 miliar.");
            return;
        }
        if (dpRp < 0 || dpRp >= price) {
            error("DP harus >= 0 dan lebih kecil dari harga rumah. Contoh DP 20% dari 750000000 = 150000000.");
            return;
        }
        if (years < 1 || years > 30) {
            error("Tenor sebaiknya 1\u201330 tahun. Contoh: 20");
            return;
        }
        if (rate < 0 || rate > 30) {
            error("Masukkan bunga per tahun dalam persen, 0\u201330. Contoh: 7.5 atau 7,5");
            return;
        }

        prefs.edit().putString("price", sp).putString("dp", sd).putString("tenor", st).putString("rate", sr).apply();

        double principal = (double) (price - dpRp);
        int n = (int) (years * 12);
        double i = rate / 100.0 / 12.0;
        double a;
        if (i == 0) a = principal / n;
        else a = principal * i / (1.0 - Math.pow(1.0 + i, -n));
        double totalAnuitas = a * n;
        double bungaAnuitas = totalAnuitas - principal;

        double flatPerMonth = (principal + principal * rate / 100.0 * years) / n;
        double totalFlat = flatPerMonth * n;
        double bungaFlat = totalFlat - principal;

        double dpPct = dpRp * 100.0 / price;
        double minIncome = a / 0.30;

        tvBig.setText("Angsuran anuitas " + f0.format(a) + " / bulan");
        StringBuilder sb = new StringBuilder();
        sb.append("Pokok pinjaman: Rp ").append(f0.format(principal)).append(" (DP ").append(f2.format(dpPct)).append("%)\n");
        sb.append("Tenor ").append(years).append(" tahun (").append(n).append(" bulan), bunga ").append(f2.format(rate)).append("%/tahun\n\n");
        sb.append("ANUITAS (efektif)\n");
        sb.append("\u2022 Angsuran per bulan: Rp ").append(f0.format(a)).append("\n");
        sb.append("\u2022 Total bayar: Rp ").append(f0.format(totalAnuitas)).append("\n");
        sb.append("\u2022 Total bunga: Rp ").append(f0.format(bungaAnuitas)).append("\n\n");
        sb.append("FLAT\n");
        sb.append("\u2022 Angsuran per bulan: Rp ").append(f0.format(flatPerMonth)).append("\n");
        sb.append("\u2022 Total bayar: Rp ").append(f0.format(totalFlat)).append("\n");
        sb.append("\u2022 Total bunga: Rp ").append(f0.format(bungaFlat)).append("\n");
        sb.append("\u2022 Selisih bunga flat vs anuitas: Rp ").append(f0.format(bungaFlat - bungaAnuitas)).append("\n\n");
        sb.append("Syarat penghasilan (cicilan \u2264 30%): minimal Rp ").append(f0.format(minIncome)).append("/bulan\n");

        // Rincian tahunan anuitas
        sb.append("\nRincian per tahun (anuitas):\n");
        double bal = principal;
        for (int y = 1; y <= years; y++) {
            double bayarTahun = 0, bungaTahun = 0, pokokTahun = 0;
            for (int m = 0; m < 12; m++) {
                double bunga = bal * i;
                double pokok = a - bunga;
                if (i == 0) { bunga = 0; pokok = a; }
                if (pokok > bal) pokok = bal;
                bal -= pokok;
                if (bal < 0.5) bal = 0;
                bayarTahun += pokok + bunga;
                bungaTahun += bunga;
                pokokTahun += pokok;
            }
            sb.append("Th ").append(y).append(": angsuran Rp ").append(f0.format(bayarTahun))
                    .append(" | bunga Rp ").append(f0.format(bungaTahun))
                    .append(" | pokok Rp ").append(f0.format(pokokTahun))
                    .append(" | sisa Rp ").append(f0.format(bal)).append("\n");
        }
        tvDetail.setText(sb.toString().trim());
    }

    private void error(String msg) {
        tvBig.setText("Periksa isian");
        tvDetail.setText(msg);
    }
}