package com.hh1059.hhtool;

import android.app.AppOpsManager;
import android.content.Context;
import android.content.SharedPreferences;
import android.content.pm.Signature;
import android.content.pm.SigningInfo;
import android.os.Build;
import android.os.PowerManager;
import android.os.Process;
import android.os.SystemClock;
import android.provider.Settings;
import android.util.Base64;
import android.util.Log;
import defpackage.AbstractC0023Cf;
import defpackage.AbstractC0059Gf;
import defpackage.AbstractC0122Nf;
import defpackage.AbstractC0131Of;
import defpackage.AbstractC0726kw;
import defpackage.AbstractC0771lv;
import defpackage.AbstractC0818mw;
import defpackage.AbstractC0870o1;
import defpackage.AbstractC0879oA;
import defpackage.AbstractC1192v2;
import defpackage.C0102Ld;
import defpackage.C0300bg;
import defpackage.C0832n9;
import defpackage.C0924p9;
import defpackage.C0970q9;
import defpackage.C1015r9;
import defpackage.EnumC0878o9;
import defpackage.H2;
import defpackage.I2;
import defpackage.J2;
import defpackage.R1;
import defpackage.X8;
import io.github.muntashirakon.adb.PairingConnectionCtx;
import java.io.BufferedReader;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.UnsupportedEncodingException;
import java.net.HttpURLConnection;
import java.net.URL;
import java.net.URLConnection;
import java.net.URLEncoder;
import java.security.KeyFactory;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.security.PublicKey;
import java.security.SecureRandom;
import java.security.spec.X509EncodedKeySpec;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.UUID;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.AtomicReference;
import java.util.regex.Pattern;
import org.conscrypt.BuildConfig;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public final class License {
    public static final License a = new License();
    public static final byte[] b = {124, 17, -99, 68, -90, 8, 63, -110};
    public static final byte[] c = {46, 91, -63, 7, -120, 51, 74, 29};
    public static final C0300bg d = AbstractC0726kw.a(C0832n9.c);
    public static final C0300bg e = AbstractC0726kw.a(C0832n9.b);
    public static final AtomicLong f = new AtomicLong(0);
    public static final AtomicReference g = new AtomicReference(EnumC0878o9.e);
    public static final AtomicBoolean h = new AtomicBoolean(false);
    public static final C0102Ld i;

    static {
        try {
            System.loadLibrary("license");
        } catch (Throwable th) {
            Log.e("License", "Không thể load thư viện native C++", th);
        }
        i = new C0102Ld("^\\s*\\d*\\s*(·|$)");
    }

    public static final String a(String... strArr) {
        byte[] bArrH = AbstractC0870o1.h(b, c);
        byte[] bArrDecode = Base64.decode(AbstractC0870o1.g(strArr, BuildConfig.FLAVOR, null, 62), 2);
        byte[] bArr = new byte[bArrDecode.length];
        int length = bArrDecode.length;
        for (int i2 = 0; i2 < length; i2++) {
            bArr[i2] = (byte) (bArrDecode[i2] ^ bArrH[i2 % bArrH.length]);
        }
        return new String(bArr, AbstractC1192v2.a);
    }

    public static int b(Context context) {
        X8.e(context, "c");
        try {
            Object systemService = context.getSystemService("appops");
            X8.c(systemService, "null cannot be cast to non-null type android.app.AppOpsManager");
            Class cls = Integer.TYPE;
            Object objInvoke = AppOpsManager.class.getMethod("checkOpNoThrow", cls, cls, String.class).invoke((AppOpsManager) systemService, 10008, Integer.valueOf(Process.myUid()), context.getPackageName());
            X8.c(objInvoke, "null cannot be cast to non-null type kotlin.Int");
            return ((Integer) objInvoke).intValue() == 0 ? 1 : 0;
        } catch (Throwable unused) {
            return -1;
        }
    }

    public static boolean c(Context context) {
        X8.e(context, "c");
        try {
            Object systemService = context.getSystemService("power");
            X8.c(systemService, "null cannot be cast to non-null type android.os.PowerManager");
            return ((PowerManager) systemService).isIgnoringBatteryOptimizations(context.getPackageName());
        } catch (Throwable unused) {
            return false;
        }
    }

    /* JADX WARN: Code duplicated, block: B:10:0x0041  */
    public static String d(Context context) {
        boolean z;
        SharedPreferences sharedPreferences;
        X8.e(context, "c");
        String string = Settings.Secure.getString(context.getContentResolver(), "android_id");
        if (string == null) {
            string = BuildConfig.FLAVOR;
        }
        Pattern patternCompile = Pattern.compile("^[0-9a-f]{16}$", 66);
        X8.d(patternCompile, "compile(...)");
        if (patternCompile.matcher(string).matches()) {
            String lowerCase = string.toLowerCase(Locale.ROOT);
            X8.d(lowerCase, "toLowerCase(...)");
            if (lowerCase.equals("0000000000000000")) {
                z = false;
            } else {
                z = true;
            }
        } else {
            z = false;
        }
        if ((!z) && (string = (sharedPreferences = context.getSharedPreferences("lic3", 0)).getString("uid", null)) == null) {
            string = UUID.randomUUID().toString();
            sharedPreferences.edit().putString("uid", string).apply();
            X8.d(string, "also(...)");
        }
        MessageDigest messageDigest = MessageDigest.getInstance("SHA-256");
        byte[] bytes = AbstractC0023Cf.i("hhtool|", string, "|", e()).getBytes(AbstractC1192v2.a);
        X8.d(bytes, "getBytes(...)");
        byte[] bArrDigest = messageDigest.digest(bytes);
        X8.b(bArrDigest);
        String strQ = H2.q(AbstractC0870o1.k(6, bArrDigest), BuildConfig.FLAVOR, null, null, R1.u, 30);
        String strSubstring = strQ.substring(0, 4);
        X8.d(strSubstring, "substring(...)");
        String strSubstring2 = strQ.substring(4, 8);
        X8.d(strSubstring2, "substring(...)");
        String strSubstring3 = strQ.substring(8, 12);
        X8.d(strSubstring3, "substring(...)");
        return "HT-" + strSubstring + "-" + strSubstring2 + "-" + strSubstring3;
    }

    public static String e() throws NoSuchAlgorithmException {
        String str = Build.BRAND;
        String str2 = Build.DEVICE;
        String str3 = Build.MODEL;
        String str4 = Build.HARDWARE;
        StringBuilder sb = new StringBuilder();
        sb.append(str);
        sb.append("|");
        sb.append(str2);
        sb.append("|");
        sb.append(str3);
        String strK = AbstractC0023Cf.k(sb, "|", str4);
        MessageDigest messageDigest = MessageDigest.getInstance("SHA-256");
        byte[] bytes = strK.getBytes(AbstractC1192v2.a);
        X8.d(bytes, "getBytes(...)");
        byte[] bArrDigest = messageDigest.digest(bytes);
        X8.b(bArrDigest);
        return H2.q(AbstractC0870o1.k(8, bArrDigest), BuildConfig.FLAVOR, null, null, R1.v, 30);
    }

    public static String f() {
        Object next;
        List listC = I2.c("ro.product.marketname", "ro.product.odm.marketname", "ro.product.vendor.marketname");
        ArrayList arrayList = new ArrayList(J2.h(listC, 10));
        Iterator it = listC.iterator();
        while (it.hasNext()) {
            arrayList.add(q((String) it.next()));
        }
        Iterator it2 = arrayList.iterator();
        do {
            if (!it2.hasNext()) {
                next = null;
                break;
            }
            next = it2.next();
        } while (((String) next).length() <= 0);
        String str = (String) next;
        if (str == null) {
            return AbstractC0023Cf.h(Build.MANUFACTURER, " ", Build.MODEL);
        }
        return str + " (" + Build.MODEL + ")";
    }

    public static String i(String str) {
        HttpURLConnection httpURLConnection;
        String str2 = null;
        try {
            URLConnection uRLConnectionOpenConnection = new URL(str).openConnection();
            X8.c(uRLConnectionOpenConnection, "null cannot be cast to non-null type java.net.HttpURLConnection");
            httpURLConnection = (HttpURLConnection) uRLConnectionOpenConnection;
            try {
                httpURLConnection.setConnectTimeout(10000);
                httpURLConnection.setReadTimeout(15000);
                httpURLConnection.setInstanceFollowRedirects(true);
                httpURLConnection.setRequestProperty("User-Agent", "Granter/License");
                if (httpURLConnection.getResponseCode() == 200) {
                    InputStream inputStream = httpURLConnection.getInputStream();
                    X8.d(inputStream, "getInputStream(...)");
                    BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(inputStream, AbstractC1192v2.a), PairingConnectionCtx.PeerInfo.MAX_PEER_INFO_SIZE);
                    try {
                        String strB = AbstractC0879oA.b(bufferedReader);
                        AbstractC0771lv.a(bufferedReader, null);
                        str2 = strB;
                    } catch (Throwable th) {
                        try {
                            throw th;
                        } catch (Throwable th2) {
                            AbstractC0771lv.a(bufferedReader, th);
                            throw th2;
                        }
                    }
                }
            } catch (Throwable unused) {
                if (httpURLConnection != null) {
                    httpURLConnection.disconnect();
                }
                return str2;
            }
        } catch (Throwable unused2) {
            httpURLConnection = null;
        }
        try {
            httpURLConnection.disconnect();
        } catch (Throwable unused3) {
        }
        return str2;
    }

    public static boolean l() {
        try {
            String str = Build.HARDWARE;
            String str2 = BuildConfig.FLAVOR;
            if (str == null) {
                str = BuildConfig.FLAVOR;
            }
            Locale locale = Locale.ROOT;
            String lowerCase = str.toLowerCase(locale);
            X8.d(lowerCase, "toLowerCase(...)");
            String str3 = Build.FINGERPRINT;
            if (str3 == null) {
                str3 = BuildConfig.FLAVOR;
            }
            String lowerCase2 = str3.toLowerCase(locale);
            X8.d(lowerCase2, "toLowerCase(...)");
            try {
                String[] strArr = Build.SUPPORTED_ABIS;
                String str4 = null;
                if (strArr != null && strArr.length != 0) {
                    str4 = strArr[0];
                }
                if (str4 != null) {
                    str2 = str4;
                }
            } catch (Throwable unused) {
            }
            String lowerCase3 = str2.toLowerCase(locale);
            X8.d(lowerCase3, "toLowerCase(...)");
            return AbstractC0131Of.l(lowerCase3, "x86") || AbstractC0059Gf.m(lowerCase, "goldfish", false) || AbstractC0059Gf.m(lowerCase, "ranchu", false) || AbstractC0059Gf.m(lowerCase, "vbox", false) || AbstractC0131Of.l(lowerCase2, "generic") || AbstractC0059Gf.m(lowerCase2, "emulator", false) || AbstractC0059Gf.m(lowerCase2, "sdk_gphone", false) || X8.a(q("ro.kernel.qemu"), "1");
        } catch (Throwable unused2) {
            return false;
        }
    }

    public static void m(Context context, String str) {
        SharedPreferences sharedPreferences = context.getSharedPreferences("lic3", 0);
        String str2 = BuildConfig.FLAVOR;
        String string = sharedPreferences.getString("hist", BuildConfig.FLAVOR);
        if (string != null) {
            str2 = string;
        }
        List listF = AbstractC0059Gf.F(new String[]{"\n"}, str2);
        ArrayList arrayList = new ArrayList();
        for (Object obj : listF) {
            if (((String) obj).length() > 0) {
                arrayList.add(obj);
            }
        }
        String str3 = (String) H2.s(arrayList);
        if (X8.a(str3 != null ? AbstractC0059Gf.J(str3, ' ') : null, str)) {
            return;
        }
        sharedPreferences.edit().putString("hist", H2.q(H2.A(8, H2.u(arrayList, AbstractC0023Cf.h(new SimpleDateFormat("dd/MM HH:mm:ss", Locale.US).format(new Date()), " ", str))), "\n", null, null, null, 62)).apply();
    }

    private final native boolean nativeVerify(String str, String str2, String str3);

    public static String p() {
        Object next;
        List listC = I2.c("ro.mi.os.version.incremental", "ro.build.version.incremental");
        ArrayList arrayList = new ArrayList(J2.h(listC, 10));
        Iterator it = listC.iterator();
        while (it.hasNext()) {
            arrayList.add(q((String) it.next()));
        }
        Iterator it2 = arrayList.iterator();
        do {
            if (!it2.hasNext()) {
                next = null;
                break;
            }
            next = it2.next();
        } while (((String) next).length() <= 0);
        String str = (String) next;
        if (str != null) {
            return AbstractC0023Cf.h(str, " · Android ", Build.VERSION.RELEASE);
        }
        String str2 = Build.DISPLAY;
        return str2 == null ? BuildConfig.FLAVOR : str2;
    }

    public static String q(String str) {
        String str2;
        String string = BuildConfig.FLAVOR;
        try {
            Object objInvoke = Class.forName("android.os.SystemProperties").getMethod("get", String.class, String.class).invoke(null, str, BuildConfig.FLAVOR);
            X8.c(objInvoke, "null cannot be cast to non-null type kotlin.String");
            str2 = (String) objInvoke;
        } catch (Throwable unused) {
            str2 = BuildConfig.FLAVOR;
        }
        if (AbstractC0131Of.h(str2)) {
            try {
                InputStream inputStream = Runtime.getRuntime().exec(new String[]{"getprop", str}).getInputStream();
                X8.d(inputStream, "getInputStream(...)");
                string = AbstractC0059Gf.N(AbstractC0879oA.b(new BufferedReader(new InputStreamReader(inputStream, AbstractC1192v2.a), PairingConnectionCtx.PeerInfo.MAX_PEER_INFO_SIZE))).toString();
            } catch (Throwable unused2) {
            }
            str2 = string;
        }
        return AbstractC0059Gf.N(str2).toString();
    }

    public static boolean s(Context context) {
        X8.e(context, "c");
        return context.getSharedPreferences("lic3", 0).getBoolean("ever_active", false);
    }

    public final AbstractC0818mw g(Context context) {
        X8.e(context, "c");
        try {
            return h(context);
        } catch (Throwable th) {
            Log.w("License", "fetchUpdate lỗi: " + th);
            return C1015r9.a;
        }
    }

    public final AbstractC0818mw h(Context context) throws NoSuchAlgorithmException, UnsupportedEncodingException {
        String strD = d(context);
        String strE = e();
        byte[] bArr = new byte[16];
        new SecureRandom().nextBytes(bArr);
        String strF = AbstractC0870o1.f(bArr, R1.w);
        String str = (String) d.a();
        String strEncode = URLEncoder.encode((String) e.a(), "UTF-8");
        String strEncode2 = URLEncoder.encode(strD, "UTF-8");
        String strEncode3 = URLEncoder.encode(strE, "UTF-8");
        String strEncode4 = URLEncoder.encode(strF, "UTF-8");
        String strEncode5 = URLEncoder.encode(f(), "UTF-8");
        String strEncode6 = URLEncoder.encode(p(), "UTF-8");
        int iB = b(context);
        boolean zC = c(context);
        StringBuilder sb = new StringBuilder();
        sb.append(str);
        sb.append("?v=3&upd=1&key=");
        sb.append(strEncode);
        sb.append("&device=");
        sb.append(strEncode2);
        AbstractC0023Cf.s(sb, "&fp=", strEncode3, "&nonce=", strEncode4);
        AbstractC0023Cf.s(sb, "&name=", strEncode5, "&rom=", strEncode6);
        sb.append("&auto=");
        sb.append(iB);
        sb.append("&bat=");
        sb.append(zC ? 1 : 0);
        String strI = i(sb.toString());
        C1015r9 c1015r9 = C1015r9.a;
        if (strI == null) {
            return c1015r9;
        }
        JSONObject jSONObject = new JSONObject(strI);
        if (!jSONObject.optBoolean("ok", false) || !X8.a(jSONObject.optString("nonce"), strF)) {
            return c1015r9;
        }
        String strOptString = jSONObject.optString("usig");
        X8.b(strOptString);
        if (strOptString.length() == 0) {
            return c1015r9;
        }
        boolean zOptBoolean = jSONObject.optBoolean("allowUpdate", false);
        long jOptLong = jSONObject.optLong("latestVersionCode", 0L);
        String strOptString2 = jSONObject.optString("apkUrl", BuildConfig.FLAVOR);
        long jOptLong2 = jSONObject.optLong("apkSize", 0L);
        String strOptString3 = jSONObject.optString("apkSha256", BuildConfig.FLAVOR);
        X8.d(strOptString3, "optString(...)");
        String lowerCase = strOptString3.toLowerCase(Locale.ROOT);
        X8.d(lowerCase, "toLowerCase(...)");
        String strOptString4 = jSONObject.optString("server_time");
        String str2 = zOptBoolean ? "1" : "0";
        String strValueOf = String.valueOf(jOptLong);
        X8.b(strOptString2);
        MessageDigest messageDigest = MessageDigest.getInstance("SHA-256");
        byte[] bytes = strOptString2.getBytes(AbstractC1192v2.a);
        X8.d(bytes, "getBytes(...)");
        byte[] bArrDigest = messageDigest.digest(bytes);
        X8.d(bArrDigest, "digest(...)");
        if (!r(H2.q(I2.c("u1", strF, strD, strE, str2, strValueOf, AbstractC0870o1.f(bArrDigest, R1.x), String.valueOf(jOptLong2), lowerCase.length() == 0 ? "-" : lowerCase, strOptString4), "|", null, null, null, 62), strOptString)) {
            return c1015r9;
        }
        if (!zOptBoolean || jOptLong <= 0 || AbstractC0131Of.h(strOptString2) || !AbstractC0131Of.l(strOptString2, "https://")) {
            return C0970q9.a;
        }
        String strOptString5 = jSONObject.optString("latestVersionName", BuildConfig.FLAVOR);
        X8.d(strOptString5, "optString(...)");
        String strOptString6 = jSONObject.optString("changelog", BuildConfig.FLAVOR);
        X8.d(strOptString6, "optString(...)");
        return new C0924p9(jOptLong, strOptString5, strOptString2, jOptLong2, lowerCase, strOptString6);
    }

    public final EnumC0878o9 j(Context context) {
        Signature[] apkContentsSigners;
        String string;
        String string2;
        String string3;
        long j;
        EnumC0878o9 enumC0878o9 = EnumC0878o9.e;
        X8.e(context, "c");
        try {
            if (Build.VERSION.SDK_INT >= 28) {
                SigningInfo signingInfo = context.getPackageManager().getPackageInfo(context.getPackageName(), 134217728).signingInfo;
                apkContentsSigners = signingInfo != null ? signingInfo.getApkContentsSigners() : null;
            } else {
                apkContentsSigners = context.getPackageManager().getPackageInfo(context.getPackageName(), 64).signatures;
            }
            if (apkContentsSigners != null) {
                for (Signature signature : apkContentsSigners) {
                    byte[] bArrDigest = MessageDigest.getInstance("SHA-256").digest(signature.toByteArray());
                    X8.d(bArrDigest, "digest(...)");
                    if (AbstractC0870o1.f(bArrDigest, R1.t).equals("4FDFDDD59A6F93D397C9A657C988A76F545F0F81FD5400E773EF6BAED4C0C4F8")) {
                        SharedPreferences sharedPreferences = context.getSharedPreferences("lic3", 0);
                        String string4 = sharedPreferences.getString("kid", "k1");
                        String string5 = sharedPreferences.getString("nonce", null);
                        if (string5 == null || (string = sharedPreferences.getString("status", null)) == null) {
                            return enumC0878o9;
                        }
                        String string6 = sharedPreferences.getString("expiry", "0");
                        String str = string6 != null ? string6 : "0";
                        String string7 = sharedPreferences.getString("st", null);
                        if (string7 == null || (string2 = sharedPreferences.getString("sig", null)) == null || (string3 = sharedPreferences.getString("fp", null)) == null || !string3.equals(e())) {
                            return enumC0878o9;
                        }
                        String strD = d(context);
                        StringBuilder sbL = AbstractC0023Cf.l("v3|", string4, "|", string5, "|");
                        AbstractC0023Cf.s(sbL, strD, "|", string3, "|");
                        AbstractC0023Cf.s(sbL, string, "|", str, "|");
                        sbL.append(string7);
                        if (!r(sbL.toString(), string2)) {
                            return enumC0878o9;
                        }
                        int iHashCode = string.hashCode();
                        EnumC0878o9 enumC0878o10 = EnumC0878o9.c;
                        if (iHashCode != -591252731) {
                            if (iHashCode != 1818119806) {
                                if (iHashCode == 1925346054 && string.equals("ACTIVE")) {
                                    Long lF = AbstractC0122Nf.f(string7);
                                    if (lF == null) {
                                        return enumC0878o9;
                                    }
                                    long jLongValue = lF.longValue();
                                    long jElapsedRealtime = SystemClock.elapsedRealtime();
                                    long jCurrentTimeMillis = System.currentTimeMillis();
                                    long j2 = sharedPreferences.getLong("a_el", -1L);
                                    long j3 = sharedPreferences.getLong("a_wall", -1L);
                                    if (j2 >= 0 && jElapsedRealtime >= j2 && Math.abs((jCurrentTimeMillis - jElapsedRealtime) - (j3 - j2)) < 120000) {
                                        j = jElapsedRealtime - j2;
                                    } else {
                                        if (jCurrentTimeMillis < jLongValue - 300000) {
                                            return enumC0878o9;
                                        }
                                        j = jCurrentTimeMillis - jLongValue;
                                    }
                                    if (j > 43200000) {
                                        return enumC0878o9;
                                    }
                                    Long lF2 = AbstractC0122Nf.f(str);
                                    long jLongValue2 = lF2 != null ? lF2.longValue() : 0L;
                                    return (jLongValue2 <= 0 || jLongValue + j <= jLongValue2) ? EnumC0878o9.a : enumC0878o10;
                                }
                            } else if (string.equals("REVOKED")) {
                                return EnumC0878o9.d;
                            }
                        } else if (string.equals("EXPIRED")) {
                            return enumC0878o10;
                        }
                        return EnumC0878o9.b;
                    }
                }
            }
        } catch (Throwable unused) {
        }
        return enumC0878o9;
    }

    public final EnumC0878o9 k(Context context) {
        X8.e(context, "c");
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        AtomicLong atomicLong = f;
        long j = jElapsedRealtime - atomicLong.get();
        AtomicReference atomicReference = g;
        if (0 <= j && j < 8000) {
            Object obj = atomicReference.get();
            X8.b(obj);
            return (EnumC0878o9) obj;
        }
        EnumC0878o9 enumC0878o9J = j(context);
        atomicLong.set(jElapsedRealtime);
        atomicReference.set(enumC0878o9J);
        return enumC0878o9J;
    }

    /* JADX WARN: Code duplicated, block: B:120:0x013e A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:23:0x00b0  */
    /* JADX WARN: Code duplicated, block: B:26:0x00b5  */
    /* JADX WARN: Code duplicated, block: B:27:0x00b6 A[Catch: all -> 0x00c2, TRY_LEAVE, TryCatch #1 {all -> 0x00c2, blocks: (B:24:0x00b2, B:27:0x00b6), top: B:112:0x00b2 }] */
    /* JADX WARN: Code duplicated, block: B:29:0x00ba  */
    /* JADX WARN: Code duplicated, block: B:33:0x00c0  */
    /* JADX WARN: Code duplicated, block: B:43:0x014d  */
    /* JADX WARN: Code duplicated, block: B:46:0x015b A[Catch: all -> 0x0163, TRY_LEAVE, TryCatch #2 {all -> 0x0163, blocks: (B:44:0x014e, B:46:0x015b, B:51:0x0169, B:53:0x0173, B:56:0x017b), top: B:114:0x014e }] */
    /* JADX WARN: Code duplicated, block: B:51:0x0169 A[Catch: all -> 0x0163, TRY_ENTER, TryCatch #2 {all -> 0x0163, blocks: (B:44:0x014e, B:46:0x015b, B:51:0x0169, B:53:0x0173, B:56:0x017b), top: B:114:0x014e }] */
    /* JADX WARN: Code duplicated, block: B:53:0x0173 A[Catch: all -> 0x0163, TRY_LEAVE, TryCatch #2 {all -> 0x0163, blocks: (B:44:0x014e, B:46:0x015b, B:51:0x0169, B:53:0x0173, B:56:0x017b), top: B:114:0x014e }] */
    /* JADX WARN: Code duplicated, block: B:56:0x017b A[Catch: all -> 0x0163, TRY_ENTER, TRY_LEAVE, TryCatch #2 {all -> 0x0163, blocks: (B:44:0x014e, B:46:0x015b, B:51:0x0169, B:53:0x0173, B:56:0x017b), top: B:114:0x014e }] */
    /* JADX WARN: Code duplicated, block: B:60:0x01e0 A[Catch: all -> 0x0165, TRY_LEAVE, TryCatch #3 {all -> 0x0165, blocks: (B:58:0x01da, B:60:0x01e0, B:64:0x01eb, B:68:0x01f7), top: B:115:0x01da }] */
    /* JADX WARN: Code duplicated, block: B:63:0x01e9  */
    /* JADX WARN: Code duplicated, block: B:67:0x01f5  */
    /* JADX WARN: Code duplicated, block: B:70:0x0230  */
    /* JADX WARN: Code duplicated, block: B:73:0x0244  */
    /* JADX WARN: Code duplicated, block: B:74:0x0247  */
    /* JADX WARN: Code duplicated, block: B:78:0x0266 A[Catch: all -> 0x0320, TRY_ENTER, TryCatch #0 {all -> 0x0320, blocks: (B:71:0x0233, B:75:0x0250, B:78:0x0266, B:80:0x026e, B:83:0x0277, B:85:0x0282, B:87:0x028c, B:90:0x02a8, B:92:0x02ae, B:93:0x02bc), top: B:111:0x0233 }] */
    /* JADX WARN: Code duplicated, block: B:92:0x02ae A[Catch: all -> 0x0320, TryCatch #0 {all -> 0x0320, blocks: (B:71:0x0233, B:75:0x0250, B:78:0x0266, B:80:0x026e, B:83:0x0277, B:85:0x0282, B:87:0x028c, B:90:0x02a8, B:92:0x02ae, B:93:0x02bc), top: B:111:0x0233 }] */
    /* JADX WARN: Instruction removed from duplicated block: B:56:0x017b, please report this as an issue */
    public final EnumC0878o9 n(Context context) throws Throwable {
        boolean z;
        String strD;
        String strE;
        String strF;
        String str;
        String str2;
        String strI;
        JSONObject jSONObject;
        String strOptString;
        String strOptString2;
        String strOptString3;
        String strOptString4;
        String strOptString5;
        String str3;
        Context context2;
        String str4;
        String str5;
        String str6;
        SharedPreferences sharedPreferences;
        int i2;
        String strOptString6;
        String str7;
        String strOptString7;
        String[] strArr;
        String str8;
        X8.e(context, "c");
        AtomicBoolean atomicBoolean = h;
        if (!atomicBoolean.compareAndSet(false, true)) {
            return j(context);
        }
        try {
            if (s(context)) {
                strD = d(context);
                strE = e();
                byte[] bArr = new byte[16];
                new SecureRandom().nextBytes(bArr);
                strF = AbstractC0870o1.f(bArr, R1.w);
                String str9 = (String) d.a();
                String strEncode = URLEncoder.encode((String) e.a(), "UTF-8");
                String strEncode2 = URLEncoder.encode(strD, "UTF-8");
                String strEncode3 = URLEncoder.encode(strE, "UTF-8");
                String strEncode4 = URLEncoder.encode(strF, "UTF-8");
                String strEncode5 = URLEncoder.encode(f(), "UTF-8");
                String strEncode6 = URLEncoder.encode(p(), "UTF-8");
                str = BuildConfig.FLAVOR;
                strArr = Build.SUPPORTED_ABIS;
                if (strArr != null) {
                    str2 = "v3|";
                    if (strArr.length == 0) {
                        str8 = strArr[0];
                    }
                    if (str8 != null) {
                        str = str8;
                    }
                    String strEncode7 = URLEncoder.encode(str, "UTF-8");
                    boolean zL = l();
                    strI = i(str9 + "?v=3&key=" + strEncode + "&device=" + strEncode2 + "&fp=" + strEncode3 + "&nonce=" + strEncode4 + "&name=" + strEncode5 + "&rom=" + strEncode6 + "&abi=" + strEncode7 + "&emu=" + (zL ? 1 : 0) + "&auto=" + b(context) + "&bat=" + (c(context) ? 1 : 0));
                    if (strI == null) {
                        EnumC0878o9 enumC0878o9J = j(context);
                        atomicBoolean.set(false);
                        return enumC0878o9J;
                    }
                    jSONObject = new JSONObject(strI);
                    if (!jSONObject.optBoolean("ok", false)) {
                        EnumC0878o9 enumC0878o9J2 = j(context);
                        atomicBoolean.set(false);
                        return enumC0878o9J2;
                    }
                    if (!X8.a(jSONObject.optString("nonce"), strF)) {
                        EnumC0878o9 enumC0878o9J3 = j(context);
                        atomicBoolean.set(false);
                        return enumC0878o9J3;
                    }
                    strOptString = jSONObject.optString("kid", "k1");
                    strOptString2 = jSONObject.optString("status");
                    strOptString3 = jSONObject.optString("expiry", "0");
                    strOptString4 = jSONObject.optString("server_time");
                    strOptString5 = jSONObject.optString("sig3");
                    str3 = str2 + strOptString + "|" + strF + "|" + strD + "|" + strE + "|" + strOptString2 + "|" + strOptString3 + "|" + strOptString4;
                    X8.b(strOptString5);
                    if (!r(str3, strOptString5)) {
                        EnumC0878o9 enumC0878o9J4 = j(context);
                        atomicBoolean.set(false);
                        return enumC0878o9J4;
                    }
                    if (jSONObject.has("cflt")) {
                        str5 = strOptString3;
                        strOptString6 = jSONObject.optString("cflt");
                        str6 = "expiry";
                        str4 = "nonce";
                        str7 = "c1|" + strF + "|" + strD + "|" + strE + "|" + strOptString6;
                        strOptString7 = jSONObject.optString("csig");
                        X8.d(strOptString7, "optString(...)");
                        if (r(str7, strOptString7)) {
                            context2 = context;
                            context2.getSharedPreferences("lic3", 0).edit().putString("cflt", strOptString6).apply();
                        } else {
                            context2 = context;
                        }
                    } else {
                        context2 = context;
                        str4 = "nonce";
                        str5 = strOptString3;
                        str6 = "expiry";
                    }
                    sharedPreferences = context2.getSharedPreferences("lic3", 0);
                    X8.b(strOptString2);
                    m(context2, strOptString2);
                    if (!strOptString2.equals("ACTIVE")) {
                        sharedPreferences.edit().putInt("pend_n", i2).putLong("last_try", System.currentTimeMillis()).apply();
                        EnumC0878o9 enumC0878o9J5 = j(context);
                        atomicBoolean.set(false);
                        return enumC0878o9J5;
                    }
                    if (strOptString2.equals("ACTIVE")) {
                        sharedPreferences.edit().putBoolean("ever_active", true).apply();
                    }
                    context2.getSharedPreferences("lic3", 0).edit().putInt("pend_n", 0).putString("kid", strOptString).putString(str4, strF).putString("status", strOptString2).putString(str6, str5).putString("st", strOptString4).putString("sig", strOptString5).putString("fp", strE).putLong("a_el", SystemClock.elapsedRealtime()).putLong("a_wall", System.currentTimeMillis()).putLong("last_try", System.currentTimeMillis()).apply();
                    EnumC0878o9 enumC0878o9J6 = j(context);
                    atomicBoolean.set(false);
                    return enumC0878o9J6;
                }
                str2 = "v3|";
                str8 = null;
                if (str8 != null) {
                    str = str8;
                }
                String strEncode8 = URLEncoder.encode(str, "UTF-8");
                boolean zL2 = l();
                strI = i(str9 + "?v=3&key=" + strEncode + "&device=" + strEncode2 + "&fp=" + strEncode3 + "&nonce=" + strEncode4 + "&name=" + strEncode5 + "&rom=" + strEncode6 + "&abi=" + strEncode8 + "&emu=" + (zL2 ? 1 : 0) + "&auto=" + b(context) + "&bat=" + (c(context) ? 1 : 0));
                if (strI == null) {
                    EnumC0878o9 enumC0878o9J7 = j(context);
                    atomicBoolean.set(false);
                    return enumC0878o9J7;
                }
                jSONObject = new JSONObject(strI);
                if (!jSONObject.optBoolean("ok", false)) {
                    EnumC0878o9 enumC0878o9J8 = j(context);
                    atomicBoolean.set(false);
                    return enumC0878o9J8;
                }
                if (!X8.a(jSONObject.optString("nonce"), strF)) {
                    EnumC0878o9 enumC0878o9J9 = j(context);
                    atomicBoolean.set(false);
                    return enumC0878o9J9;
                }
                strOptString = jSONObject.optString("kid", "k1");
                strOptString2 = jSONObject.optString("status");
                strOptString3 = jSONObject.optString("expiry", "0");
                strOptString4 = jSONObject.optString("server_time");
                strOptString5 = jSONObject.optString("sig3");
                str3 = str2 + strOptString + "|" + strF + "|" + strD + "|" + strE + "|" + strOptString2 + "|" + strOptString3 + "|" + strOptString4;
                X8.b(strOptString5);
                if (!r(str3, strOptString5)) {
                    EnumC0878o9 enumC0878o9J10 = j(context);
                    atomicBoolean.set(false);
                    return enumC0878o9J10;
                }
                if (jSONObject.has("cflt")) {
                    str5 = strOptString3;
                    strOptString6 = jSONObject.optString("cflt");
                    str6 = "expiry";
                    str4 = "nonce";
                    str7 = "c1|" + strF + "|" + strD + "|" + strE + "|" + strOptString6;
                    strOptString7 = jSONObject.optString("csig");
                    X8.d(strOptString7, "optString(...)");
                    if (r(str7, strOptString7)) {
                        context2 = context;
                        context2.getSharedPreferences("lic3", 0).edit().putString("cflt", strOptString6).apply();
                    } else {
                        context2 = context;
                    }
                } else {
                    context2 = context;
                    str4 = "nonce";
                    str5 = strOptString3;
                    str6 = "expiry";
                }
                sharedPreferences = context2.getSharedPreferences("lic3", 0);
                X8.b(strOptString2);
                m(context2, strOptString2);
                if (!strOptString2.equals("ACTIVE")) {
                    sharedPreferences.edit().putInt("pend_n", i2).putLong("last_try", System.currentTimeMillis()).apply();
                    EnumC0878o9 enumC0878o9J11 = j(context);
                    atomicBoolean.set(false);
                    return enumC0878o9J11;
                }
                if (strOptString2.equals("ACTIVE")) {
                    sharedPreferences.edit().putBoolean("ever_active", true).apply();
                }
                context2.getSharedPreferences("lic3", 0).edit().putInt("pend_n", 0).putString("kid", strOptString).putString(str4, strF).putString("status", strOptString2).putString(str6, str5).putString("st", strOptString4).putString("sig", strOptString5).putString("fp", strE).putLong("a_el", SystemClock.elapsedRealtime()).putLong("a_wall", System.currentTimeMillis()).putLong("last_try", System.currentTimeMillis()).apply();
                EnumC0878o9 enumC0878o9J12 = j(context);
                atomicBoolean.set(false);
                return enumC0878o9J12;
            }
            try {
                if (!i.a(p())) {
                    if (l()) {
                    }
                    strD = d(context);
                    strE = e();
                    byte[] bArr2 = new byte[16];
                    new SecureRandom().nextBytes(bArr2);
                    strF = AbstractC0870o1.f(bArr2, R1.w);
                    String str10 = (String) d.a();
                    String strEncode9 = URLEncoder.encode((String) e.a(), "UTF-8");
                    String strEncode10 = URLEncoder.encode(strD, "UTF-8");
                    String strEncode11 = URLEncoder.encode(strE, "UTF-8");
                    try {
                        String strEncode12 = URLEncoder.encode(strF, "UTF-8");
                        String strEncode13 = URLEncoder.encode(f(), "UTF-8");
                        String strEncode14 = URLEncoder.encode(p(), "UTF-8");
                        str = BuildConfig.FLAVOR;
                        try {
                            strArr = Build.SUPPORTED_ABIS;
                            if (strArr != null) {
                                str2 = "v3|";
                                try {
                                    if (strArr.length == 0) {
                                        str8 = strArr[0];
                                    }
                                    if (str8 != null) {
                                        str = str8;
                                    }
                                } catch (Throwable unused) {
                                }
                                String strEncode15 = URLEncoder.encode(str, "UTF-8");
                                boolean zL3 = l();
                                strI = i(str10 + "?v=3&key=" + strEncode9 + "&device=" + strEncode10 + "&fp=" + strEncode11 + "&nonce=" + strEncode12 + "&name=" + strEncode13 + "&rom=" + strEncode14 + "&abi=" + strEncode15 + "&emu=" + (zL3 ? 1 : 0) + "&auto=" + b(context) + "&bat=" + (c(context) ? 1 : 0));
                                if (strI == null) {
                                    try {
                                        EnumC0878o9 enumC0878o9J13 = j(context);
                                        atomicBoolean.set(false);
                                        return enumC0878o9J13;
                                    } catch (Throwable th) {
                                        th = th;
                                        z = false;
                                    }
                                } else {
                                    try {
                                        try {
                                            jSONObject = new JSONObject(strI);
                                            if (!jSONObject.optBoolean("ok", false)) {
                                                EnumC0878o9 enumC0878o9J14 = j(context);
                                                atomicBoolean.set(false);
                                                return enumC0878o9J14;
                                            }
                                            if (!X8.a(jSONObject.optString("nonce"), strF)) {
                                                EnumC0878o9 enumC0878o9J15 = j(context);
                                                atomicBoolean.set(false);
                                                return enumC0878o9J15;
                                            }
                                            strOptString = jSONObject.optString("kid", "k1");
                                            strOptString2 = jSONObject.optString("status");
                                            strOptString3 = jSONObject.optString("expiry", "0");
                                            strOptString4 = jSONObject.optString("server_time");
                                            strOptString5 = jSONObject.optString("sig3");
                                            str3 = str2 + strOptString + "|" + strF + "|" + strD + "|" + strE + "|" + strOptString2 + "|" + strOptString3 + "|" + strOptString4;
                                            X8.b(strOptString5);
                                            try {
                                                if (!r(str3, strOptString5)) {
                                                    EnumC0878o9 enumC0878o9J16 = j(context);
                                                    atomicBoolean.set(false);
                                                    return enumC0878o9J16;
                                                }
                                                if (jSONObject.has("cflt")) {
                                                    str5 = strOptString3;
                                                    strOptString6 = jSONObject.optString("cflt");
                                                    str6 = "expiry";
                                                    str4 = "nonce";
                                                    str7 = "c1|" + strF + "|" + strD + "|" + strE + "|" + strOptString6;
                                                    strOptString7 = jSONObject.optString("csig");
                                                    X8.d(strOptString7, "optString(...)");
                                                    if (r(str7, strOptString7)) {
                                                        context2 = context;
                                                        try {
                                                            context2.getSharedPreferences("lic3", 0).edit().putString("cflt", strOptString6).apply();
                                                        } catch (Throwable unused2) {
                                                            EnumC0878o9 enumC0878o9J17 = j(context);
                                                            atomicBoolean.set(false);
                                                            return enumC0878o9J17;
                                                        }
                                                    } else {
                                                        context2 = context;
                                                    }
                                                } else {
                                                    context2 = context;
                                                    str4 = "nonce";
                                                    str5 = strOptString3;
                                                    str6 = "expiry";
                                                }
                                                sharedPreferences = context2.getSharedPreferences("lic3", 0);
                                                X8.b(strOptString2);
                                                m(context2, strOptString2);
                                                if (!strOptString2.equals("ACTIVE") && !strOptString2.equals("REVOKED") && !strOptString2.equals("EXPIRED") && X8.a(sharedPreferences.getString("status", null), "ACTIVE") && (i2 = sharedPreferences.getInt("pend_n", 0) + 1) < 3) {
                                                    sharedPreferences.edit().putInt("pend_n", i2).putLong("last_try", System.currentTimeMillis()).apply();
                                                    EnumC0878o9 enumC0878o9J18 = j(context);
                                                    atomicBoolean.set(false);
                                                    return enumC0878o9J18;
                                                }
                                                if (strOptString2.equals("ACTIVE")) {
                                                    sharedPreferences.edit().putBoolean("ever_active", true).apply();
                                                }
                                                context2.getSharedPreferences("lic3", 0).edit().putInt("pend_n", 0).putString("kid", strOptString).putString(str4, strF).putString("status", strOptString2).putString(str6, str5).putString("st", strOptString4).putString("sig", strOptString5).putString("fp", strE).putLong("a_el", SystemClock.elapsedRealtime()).putLong("a_wall", System.currentTimeMillis()).putLong("last_try", System.currentTimeMillis()).apply();
                                                EnumC0878o9 enumC0878o9J19 = j(context);
                                                atomicBoolean.set(false);
                                                return enumC0878o9J19;
                                            } catch (Throwable unused3) {
                                                EnumC0878o9 enumC0878o9J110 = j(context);
                                                atomicBoolean.set(false);
                                                return enumC0878o9J110;
                                            }
                                        } catch (Throwable unused4) {
                                        }
                                    } catch (Throwable th2) {
                                        th = th2;
                                        z = false;
                                        atomicBoolean.set(z);
                                        throw th;
                                    }
                                }
                            } else {
                                str2 = "v3|";
                            }
                            str8 = null;
                            if (str8 != null) {
                                str = str8;
                            }
                        } catch (Throwable unused5) {
                            str2 = "v3|";
                        }
                        String strEncode16 = URLEncoder.encode(str, "UTF-8");
                        boolean zL4 = l();
                        strI = i(str10 + "?v=3&key=" + strEncode9 + "&device=" + strEncode10 + "&fp=" + strEncode11 + "&nonce=" + strEncode12 + "&name=" + strEncode13 + "&rom=" + strEncode14 + "&abi=" + strEncode16 + "&emu=" + (zL4 ? 1 : 0) + "&auto=" + b(context) + "&bat=" + (c(context) ? 1 : 0));
                        if (strI == null) {
                            EnumC0878o9 enumC0878o9J111 = j(context);
                            atomicBoolean.set(false);
                            return enumC0878o9J111;
                        }
                        jSONObject = new JSONObject(strI);
                        if (!jSONObject.optBoolean("ok", false)) {
                            EnumC0878o9 enumC0878o9J112 = j(context);
                            atomicBoolean.set(false);
                            return enumC0878o9J112;
                        }
                        if (!X8.a(jSONObject.optString("nonce"), strF)) {
                            EnumC0878o9 enumC0878o9J113 = j(context);
                            atomicBoolean.set(false);
                            return enumC0878o9J113;
                        }
                        strOptString = jSONObject.optString("kid", "k1");
                        strOptString2 = jSONObject.optString("status");
                        strOptString3 = jSONObject.optString("expiry", "0");
                        strOptString4 = jSONObject.optString("server_time");
                        strOptString5 = jSONObject.optString("sig3");
                        str3 = str2 + strOptString + "|" + strF + "|" + strD + "|" + strE + "|" + strOptString2 + "|" + strOptString3 + "|" + strOptString4;
                        X8.b(strOptString5);
                        if (!r(str3, strOptString5)) {
                            EnumC0878o9 enumC0878o9J114 = j(context);
                            atomicBoolean.set(false);
                            return enumC0878o9J114;
                        }
                        if (jSONObject.has("cflt")) {
                            str5 = strOptString3;
                            strOptString6 = jSONObject.optString("cflt");
                            str6 = "expiry";
                            str4 = "nonce";
                            str7 = "c1|" + strF + "|" + strD + "|" + strE + "|" + strOptString6;
                            strOptString7 = jSONObject.optString("csig");
                            X8.d(strOptString7, "optString(...)");
                            if (r(str7, strOptString7)) {
                                context2 = context;
                                context2.getSharedPreferences("lic3", 0).edit().putString("cflt", strOptString6).apply();
                            } else {
                                context2 = context;
                            }
                        } else {
                            context2 = context;
                            str4 = "nonce";
                            str5 = strOptString3;
                            str6 = "expiry";
                        }
                        sharedPreferences = context2.getSharedPreferences("lic3", 0);
                        X8.b(strOptString2);
                        m(context2, strOptString2);
                        if (!strOptString2.equals("ACTIVE")) {
                            sharedPreferences.edit().putInt("pend_n", i2).putLong("last_try", System.currentTimeMillis()).apply();
                            EnumC0878o9 enumC0878o9J115 = j(context);
                            atomicBoolean.set(false);
                            return enumC0878o9J115;
                        }
                        if (strOptString2.equals("ACTIVE")) {
                            sharedPreferences.edit().putBoolean("ever_active", true).apply();
                        }
                        context2.getSharedPreferences("lic3", 0).edit().putInt("pend_n", 0).putString("kid", strOptString).putString(str4, strF).putString("status", strOptString2).putString(str6, str5).putString("st", strOptString4).putString("sig", strOptString5).putString("fp", strE).putLong("a_el", SystemClock.elapsedRealtime()).putLong("a_wall", System.currentTimeMillis()).putLong("last_try", System.currentTimeMillis()).apply();
                        EnumC0878o9 enumC0878o9J116 = j(context);
                        atomicBoolean.set(false);
                        return enumC0878o9J116;
                    } catch (Throwable th3) {
                        th = th3;
                    }
                }
                EnumC0878o9 enumC0878o9J20 = j(context);
                atomicBoolean.set(false);
                return enumC0878o9J20;
            } catch (Throwable th4) {
                th = th4;
                z = false;
            }
        } catch (Throwable th5) {
            th = th5;
        }
        atomicBoolean.set(z);
        throw th;
    }

    public final EnumC0878o9 o(Context context, long j) {
        X8.e(context, "c");
        long j2 = context.getSharedPreferences("lic3", 0).getLong("last_try", 0L);
        long jCurrentTimeMillis = System.currentTimeMillis() - j2;
        return (j2 != 0 && (jCurrentTimeMillis >= 0 ? jCurrentTimeMillis < j : jCurrentTimeMillis > -180000)) ? k(context) : n(context);
    }

    public final boolean r(String str, String str2) {
        try {
            if (nativeVerify(str, str2, "MIIBIjANBgkqhkiG9w0BAQEFAAOCAQ8AMIIBCgKCAQEArY4q5Gvmyd9wJc/byTaJJaxkYQEmrUFq2Ta/d92voB6Owdm4/nQXYXqOsiqwFftmnOms/JMRuG2fX9WLs5rKW951/1mWjVDgTMCb31e3Yrd07xsEG5Uw9L0W9GFOgf4RZsE8Nw5AikrvuVw0zOa48R6MnXbrMfG/VOa4yH23gJRdeV0/5FuGhFr1ecFdkWYDgxLnixK63pBkj5GTpYCHRhVUmiM+XvWRXX14oK2A9mkT3gpd21zZ0cEY5v4gVZxmmIIUQlz7Wll9TTz9l1KoWXFOpNRMabvPFR5whqJPmS8/2Kd94mN23zv+rYZUvGdUpLO0djM2PmDcWSCbvpx7cQIDAQAB")) {
                return true;
            }
        } catch (Throwable th) {
            Log.e("License", "Native verify exception", th);
        }
        try {
            PublicKey publicKeyGeneratePublic = KeyFactory.getInstance("RSA").generatePublic(new X509EncodedKeySpec(Base64.decode("MIIBIjANBgkqhkiG9w0BAQEFAAOCAQ8AMIIBCgKCAQEArY4q5Gvmyd9wJc/byTaJJaxkYQEmrUFq2Ta/d92voB6Owdm4/nQXYXqOsiqwFftmnOms/JMRuG2fX9WLs5rKW951/1mWjVDgTMCb31e3Yrd07xsEG5Uw9L0W9GFOgf4RZsE8Nw5AikrvuVw0zOa48R6MnXbrMfG/VOa4yH23gJRdeV0/5FuGhFr1ecFdkWYDgxLnixK63pBkj5GTpYCHRhVUmiM+XvWRXX14oK2A9mkT3gpd21zZ0cEY5v4gVZxmmIIUQlz7Wll9TTz9l1KoWXFOpNRMabvPFR5whqJPmS8/2Kd94mN23zv+rYZUvGdUpLO0djM2PmDcWSCbvpx7cQIDAQAB", 0)));
            java.security.Signature signature = java.security.Signature.getInstance("SHA256withRSA");
            signature.initVerify(publicKeyGeneratePublic);
            byte[] bytes = str.getBytes(AbstractC1192v2.a);
            X8.d(bytes, "getBytes(...)");
            signature.update(bytes);
            return signature.verify(Base64.decode(str2, 0));
        } catch (Throwable th2) {
            Log.e("License", "Java verify exception", th2);
            return false;
        }
    }
}
