package com.hh1059.hhtool;

import android.accessibilityservice.AccessibilityServiceInfo;
import android.app.UiAutomation;
import android.content.Context;
import android.graphics.Rect;
import android.os.Build;
import android.os.HandlerThread;
import android.os.Looper;
import android.os.SystemClock;
import android.util.SparseArray;
import android.view.MotionEvent;
import android.view.accessibility.AccessibilityNodeInfo;
import android.view.accessibility.AccessibilityWindowInfo;
import defpackage.AbstractC0023Cf;
import defpackage.C0080Ii;
import defpackage.C1078sh;
import defpackage.C1124th;
import defpackage.C1170uh;
import defpackage.G8;
import defpackage.Z;
import java.io.ByteArrayOutputStream;
import java.io.PrintStream;
import java.lang.reflect.Constructor;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.TimeUnit;
import java.util.regex.Pattern;
import org.conscrypt.BuildConfig;

/* JADX INFO: loaded from: classes.dex */
public final class UiRunner {
    public static int a = 0;
    public static boolean b = false;
    public static boolean c = false;
    public static boolean d = false;
    public static boolean e = false;
    public static boolean f = false;
    public static String g = null;
    public static long h = 75000;
    public static long i = 0;
    public static boolean j = false;
    public static int k;
    public static ArrayList l = new ArrayList();
    public static Method m = null;
    public static volatile boolean n = false;
    public static volatile boolean o = false;
    public static Process p = null;
    public static boolean q = false;
    public static final Pattern r = Pattern.compile("live", 2);
    public static final Pattern s = Pattern.compile("chia s|share|m.{1,3}n h.{1,3}nh|screen", 66);
    public static final Pattern t = Pattern.compile("H.{1,3}i Gemini|Ask Gemini", 66);
    public static final Pattern u = Pattern.compile("mic|listening|nghe", 66);
    public static final Pattern v = Pattern.compile("chia s|share|m.{1,3}n h.{1,3}nh|screen|live|đ.{1,3}ng|close|quay l|back", 66);
    public static String w = "chua-do";

    /* JADX WARN: Code duplicated, block: B:362:0x072c A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:366:0x0756  */
    /* JADX WARN: Code duplicated, block: B:370:0x0769 A[Catch: all -> 0x06f0, TRY_ENTER, TryCatch #11 {all -> 0x06f0, blocks: (B:348:0x06c4, B:350:0x06d4, B:352:0x06d8, B:353:0x06dc, B:355:0x06e2, B:357:0x06ec, B:360:0x06f3, B:363:0x072e, B:370:0x0769, B:371:0x0799, B:373:0x07b1, B:381:0x07e6, B:392:0x0835), top: B:435:0x06c4 }] */
    /* JADX WARN: Code duplicated, block: B:401:0x0855  */
    /* JADX WARN: Code duplicated, block: B:478:0x072e A[SYNTHETIC] */
    /* JADX WARN: Instruction removed from duplicated block: B:370:0x0769, please report this as an issue */
    public static void A(String[] strArr) throws Throwable {
        UiAutomation uiAutomation;
        G8 g8;
        G8 g8A;
        long j2;
        boolean z;
        C1170uh c1170uh;
        C1124th c1124thL;
        String str;
        int[] iArrK;
        long jUptimeMillis;
        boolean z2;
        int i2;
        G8 g9;
        int i3;
        int i4;
        ArrayList<C1170uh> arrayList = new ArrayList();
        long j3 = 10000;
        int i5 = 0;
        String str2 = null;
        String str3 = null;
        long j4 = 0;
        String str4 = null;
        String str5 = null;
        while (i5 < strArr.length) {
            String str6 = strArr[i5];
            if (str6.equals("--timeout")) {
                i5++;
                j3 = (long) (Double.parseDouble(strArr[i5]) * 1000.0d);
            } else if (str6.equals("--settle")) {
                i5++;
                j4 = Long.parseLong(strArr[i5]);
            } else if (str6.equals("--exclude-pkg")) {
                i5++;
                str5 = strArr[i5];
            } else if (str6.equals("--only-pkg")) {
                i5++;
                str4 = strArr[i5];
            } else if (str6.equals("--hidden-am")) {
                i5++;
                str2 = strArr[i5];
            } else if (str6.equals("--hidden-am2")) {
                i5++;
                str3 = strArr[i5];
            } else if (str6.equals("--success-log")) {
                i5++;
                g = strArr[i5];
            } else if (str6.equals("--after-timeout")) {
                int i6 = i5 + 1;
                h = (long) (Double.parseDouble(strArr[i6]) * 1000.0d);
                i5 = i6;
            } else if (str6.equals("--first-click")) {
                i5++;
                i = (long) (Double.parseDouble(strArr[i5]) * 1000.0d);
            } else if (str6.equals("--adopt-main")) {
                j = true;
            } else if (str6.equals("--live")) {
                q = true;
            } else if (str6.equals("--dismiss-xa")) {
                e = true;
            } else {
                arrayList.add(x(str6));
            }
            i5++;
        }
        if (arrayList.isEmpty() && !q) {
            throw new IllegalArgumentException("không có luật nào");
        }
        b = str2 != null;
        boolean z3 = false;
        for (C1170uh c1170uh2 : arrayList) {
            if (c1170uh2.h || c1170uh2.i || c1170uh2.j) {
                z3 = true;
            }
        }
        c = z3 && !b;
        d = q;
        C("HIDDEN dbg connect-start sdk=" + Build.VERSION.SDK_INT);
        UiAutomation uiAutomationG = g();
        C("HIDDEN dbg connect-done");
        try {
            G(g);
            if (q) {
                B(uiAutomationG, str4, j3);
                I();
                a = 0;
                try {
                    Method declaredMethod = UiAutomation.class.getDeclaredMethod("disconnect", null);
                    declaredMethod.setAccessible(true);
                    declaredMethod.invoke(uiAutomationG, null);
                    return;
                } catch (Throwable unused) {
                    return;
                }
            }
            if (str2 != null) {
                HandlerThread handlerThread = new HandlerThread("hh-vd");
                handlerThread.start();
                g8A = G8.a(handlerThread.getLooper());
                if (g8A != null) {
                    try {
                        i4 = g8A.a;
                    } catch (Throwable th) {
                        th = th;
                        uiAutomation = uiAutomationG;
                        g8 = g8A;
                        I();
                        if (g8 != null) {
                            g8.e();
                        }
                        a = 0;
                        try {
                            Method declaredMethod2 = UiAutomation.class.getDeclaredMethod("disconnect", null);
                            declaredMethod2.setAccessible(true);
                            declaredMethod2.invoke(uiAutomation, null);
                        } catch (Throwable unused2) {
                        }
                        throw th;
                    }
                } else {
                    i4 = 0;
                }
                a = i4;
                C(g8A != null ? "HIDDEN " + g8A.a + " " + g8A.b : "HIDDEN none " + j(G8.e));
                w(str2, str3, a, arrayList);
            } else {
                g8A = null;
            }
            long jUptimeMillis2 = SystemClock.uptimeMillis();
            long j5 = jUptimeMillis2 + j3;
            if (j4 > 0) {
                SystemClock.sleep(Math.min(j4, j3 / 2));
            }
            long jUptimeMillis3 = j5;
            long jUptimeMillis4 = jUptimeMillis2;
            boolean z4 = false;
            boolean z5 = false;
            boolean z6 = false;
            boolean z7 = false;
            boolean z8 = false;
            int i7 = 0;
            long jUptimeMillis5 = 0;
            long j6 = 0;
            while (true) {
                String str7 = "NOMATCH nomatch";
                if (SystemClock.uptimeMillis() >= jUptimeMillis3) {
                    UiAutomation uiAutomation2 = uiAutomationG;
                    if (z4) {
                        str7 = "NOMATCH nosuccess";
                    } else if (z7) {
                        str7 = "NOCLICK";
                    } else if (!z5) {
                        str7 = "NOUI";
                    }
                    C(str7);
                    I();
                    if (g8A != null) {
                        g8A.e();
                    }
                    a = 0;
                    try {
                        Method declaredMethod3 = UiAutomation.class.getDeclaredMethod("disconnect", null);
                        declaredMethod3.setAccessible(true);
                        declaredMethod3.invoke(uiAutomation2, null);
                        return;
                    } catch (Throwable unused3) {
                        return;
                    }
                }
                if (z4 && (o || SystemClock.uptimeMillis() >= jUptimeMillis5)) {
                    jUptimeMillis5 = SystemClock.uptimeMillis() + 1500;
                    if (u(g)) {
                        C("APPLIED ok");
                        I();
                        if (g8A != null) {
                            g8A.e();
                        }
                        a = 0;
                        try {
                            Method declaredMethod4 = UiAutomation.class.getDeclaredMethod("disconnect", null);
                            declaredMethod4.setAccessible(true);
                            declaredMethod4.invoke(uiAutomationG, null);
                            return;
                        } catch (Throwable unused4) {
                            return;
                        }
                    }
                }
                String str8 = str5;
                ArrayList arrayListE = e(uiAutomationG, str8, str4);
                if (!f) {
                    f = true;
                    C("HIDDEN dbg collect1 roots=" + k + " hits=" + arrayListE.size());
                }
                try {
                    boolean z9 = (!arrayListE.isEmpty() || k > 0) ? true : z5;
                    if (j && a > 0 && !z9 && v(uiAutomationG, str4)) {
                        C("HIDDEN mainscreen");
                        if (g8A != null) {
                            g8A.e();
                            i3 = 0;
                            g8A = null;
                        } else {
                            i3 = 0;
                        }
                        a = i3;
                        z5 = z9;
                        str5 = str8;
                    } else {
                        if (i > 0 && a > 0 && !z6 && SystemClock.uptimeMillis() - jUptimeMillis2 > i) {
                            C("HIDDEN noclick " + j(i(uiAutomationG)));
                            C("NOCLICK hidden");
                            I();
                            if (g8A != null) {
                                g8A.e();
                            }
                            a = 0;
                            try {
                                Method declaredMethod5 = UiAutomation.class.getDeclaredMethod("disconnect", null);
                                declaredMethod5.setAccessible(true);
                                declaredMethod5.invoke(uiAutomationG, null);
                                return;
                            } catch (Throwable unused5) {
                                return;
                            }
                        }
                        if (a <= 0 || z9 || j || SystemClock.uptimeMillis() - jUptimeMillis2 <= 5000) {
                            Iterator it = arrayList.iterator();
                            boolean z10 = false;
                            while (it.hasNext()) {
                                long j7 = j3;
                                C1170uh c1170uh3 = (C1170uh) it.next();
                                if (c1170uh3.q) {
                                    if (l(arrayListE, c1170uh3) == null) {
                                        if (!c1170uh3.o) {
                                            c1170uh3.o = true;
                                            C("HIDDEN need missing " + c1170uh3.a);
                                        }
                                        z10 = true;
                                    } else {
                                        it = it;
                                        if (!c1170uh3.n) {
                                            c1170uh3.n = true;
                                            C("HIDDEN need ok " + c1170uh3.a);
                                        }
                                    }
                                    it = it;
                                }
                                j3 = j7;
                            }
                            j3 = j3;
                            long jUptimeMillis6 = SystemClock.uptimeMillis();
                            Iterator it2 = arrayList.iterator();
                            while (true) {
                                if (it2.hasNext()) {
                                    it2 = it2;
                                    C1170uh c1170uh4 = (C1170uh) it2.next();
                                    str3 = str3;
                                    if (c1170uh4.q || z10) {
                                        j2 = j4;
                                        jUptimeMillis6 = jUptimeMillis6;
                                        j4 = j2;
                                    } else {
                                        if (c1170uh4.c && c1170uh4.e) {
                                            if (!c1170uh4.m || z8) {
                                                j2 = j4;
                                            } else {
                                                j2 = j4;
                                                if (c1170uh4.t < 2 && jUptimeMillis6 - c1170uh4.s > 6000) {
                                                    c1170uh4.e = false;
                                                }
                                            }
                                            jUptimeMillis6 = jUptimeMillis6;
                                            j4 = j2;
                                        } else {
                                            j2 = j4;
                                        }
                                        if (c1170uh4.g || (c1170uh4.m && z8)) {
                                            jUptimeMillis6 = jUptimeMillis6;
                                            j4 = j2;
                                        } else {
                                            if (!c1170uh4.l || H(arrayList)) {
                                                if (!c1170uh4.i && !c1170uh4.j) {
                                                    c1124thL = c1170uh4.f ? m(c1170uh4) : l(arrayListE, c1170uh4);
                                                    if (c1124thL != null) {
                                                        c1170uh = c1170uh4;
                                                        z = false;
                                                        break;
                                                    }
                                                } else {
                                                    c1124thL = l(arrayListE, c1170uh4);
                                                    if (c1124thL != null) {
                                                        c1170uh4.o = true;
                                                        AccessibilityNodeInfo accessibilityNodeInfoY = y(c1124thL.a, c1170uh4.r);
                                                        if (accessibilityNodeInfoY != null) {
                                                            if (accessibilityNodeInfoY.isEnabled() && accessibilityNodeInfoY.isChecked() != c1170uh4.i) {
                                                                c1170uh4.n = false;
                                                                c1170uh = c1170uh4;
                                                                z = false;
                                                                z8 = true;
                                                                break;
                                                            }
                                                            if (!c1170uh4.p) {
                                                                c1170uh4.p = true;
                                                                StringBuilder sb = new StringBuilder();
                                                                sb.append("HIDDEN checkrow ");
                                                                sb.append(accessibilityNodeInfoY.isEnabled() ? "same " : "disabled ");
                                                                sb.append(c1170uh4.a);
                                                                sb.append(" ");
                                                                sb.append(accessibilityNodeInfoY.isChecked() ? "on" : "off");
                                                                C(sb.toString());
                                                            }
                                                            c1170uh4.n = true;
                                                            str3 = str3;
                                                            it2 = it2;
                                                            jUptimeMillis6 = jUptimeMillis6;
                                                            j4 = j2;
                                                            z8 = true;
                                                        } else {
                                                            if (!c1170uh4.k) {
                                                                C("HIDDEN checkrow noctl " + c1170uh4.a + " " + j(h(c1124thL.a)));
                                                                z = true;
                                                                c1124thL = null;
                                                                c1170uh = null;
                                                                z8 = true;
                                                                break;
                                                            }
                                                            c1170uh4.n = true;
                                                            jUptimeMillis6 = jUptimeMillis6;
                                                            str3 = str3;
                                                            it2 = it2;
                                                            jUptimeMillis6 = jUptimeMillis6;
                                                            j4 = j2;
                                                            z8 = true;
                                                        }
                                                    }
                                                }
                                            } else if (l(arrayListE, c1170uh4) != null) {
                                                if (j6 == 0) {
                                                    j6 = jUptimeMillis6;
                                                } else if (jUptimeMillis6 - j6 > 6000) {
                                                    C("HIDDEN checkrow stuck " + L(arrayListE));
                                                    z = true;
                                                }
                                                j4 = j2;
                                            }
                                            jUptimeMillis6 = jUptimeMillis6;
                                            jUptimeMillis6 = jUptimeMillis6;
                                            j4 = j2;
                                        }
                                    }
                                } else {
                                    str3 = str3;
                                    j2 = j4;
                                    z = false;
                                }
                                c1124thL = null;
                                c1170uh = null;
                                break;
                            }
                            if (z) {
                                C("NOMATCH nostate");
                                I();
                                if (g8A != null) {
                                    g8A.e();
                                }
                                a = 0;
                                try {
                                    Method declaredMethod6 = UiAutomation.class.getDeclaredMethod("disconnect", null);
                                    declaredMethod6.setAccessible(true);
                                    declaredMethod6.invoke(uiAutomationG, null);
                                    return;
                                } catch (Throwable unused6) {
                                    return;
                                }
                            }
                            if (c1170uh != null) {
                                boolean z11 = c1170uh.i;
                                if (z11 || c1170uh.j) {
                                    boolean z12 = z9;
                                    String str9 = str2;
                                    UiAutomation uiAutomation3 = uiAutomationG;
                                    String str10 = str3;
                                    long j8 = j2;
                                    C1170uh c1170uh5 = c1170uh;
                                    String str11 = str4;
                                    if (!E(uiAutomation3, c1170uh, c1124thL.a, z11, str8, str11)) {
                                        c1170uh5.g = true;
                                        C("HIDDEN checkrow fail " + c1170uh5.a);
                                        C("NOMATCH nostate");
                                        I();
                                        if (g8A != null) {
                                            g8A.e();
                                        }
                                        a = 0;
                                        try {
                                            Method declaredMethod7 = UiAutomation.class.getDeclaredMethod("disconnect", null);
                                            declaredMethod7.setAccessible(true);
                                            declaredMethod7.invoke(uiAutomation3, null);
                                            return;
                                        } catch (Throwable unused7) {
                                            return;
                                        }
                                    }
                                    c1170uh5.n = true;
                                    C("STEP " + c1170uh5.a + " " + (SystemClock.uptimeMillis() - jUptimeMillis2) + "ms");
                                    SystemClock.sleep(200L);
                                    z4 = z4;
                                    str5 = str8;
                                    str4 = str11;
                                    uiAutomationG = uiAutomation3;
                                    str3 = str10;
                                    z5 = z12;
                                    str2 = str9;
                                    j4 = j8;
                                    z6 = true;
                                } else if (c1170uh.f) {
                                    int[] iArrC = c(uiAutomationG, c1170uh, c1124thL.a, str8, str4);
                                    if (iArrC != null) {
                                        C(c1170uh.a + " ok " + iArrC[0] + " " + iArrC[1]);
                                        I();
                                        if (g8A != null) {
                                            g8A.e();
                                        }
                                        a = 0;
                                        try {
                                            Method declaredMethod8 = UiAutomation.class.getDeclaredMethod("disconnect", null);
                                            declaredMethod8.setAccessible(true);
                                            declaredMethod8.invoke(uiAutomationG, null);
                                            return;
                                        } catch (Throwable unused8) {
                                            return;
                                        }
                                    }
                                    c1170uh.g = true;
                                    C("STEP " + c1170uh.a + " nocheck");
                                    z5 = z9;
                                    str5 = str8;
                                    str3 = str3;
                                    j3 = j3;
                                    j4 = j2;
                                    z7 = true;
                                    i7 = 0;
                                } else {
                                    boolean z13 = z9;
                                    try {
                                        if (c1170uh.b) {
                                            str = str2;
                                            if (c1170uh.a.equals("TAPPED")) {
                                                iArrK = d(uiAutomationG, c1170uh, c1124thL.a, str8, str4);
                                                if (iArrK == null) {
                                                    c1170uh.g = true;
                                                    C("STEP " + c1170uh.a + " nocheck");
                                                    z4 = z4;
                                                    str5 = str8;
                                                    z5 = z13;
                                                    str2 = str;
                                                    str3 = str3;
                                                    j3 = j3;
                                                    j4 = j2;
                                                    z7 = true;
                                                }
                                            }
                                            c1170uh.e = true;
                                            c1170uh.t++;
                                            uiAutomation = uiAutomationG;
                                            c1170uh.s = SystemClock.uptimeMillis();
                                            jUptimeMillis = SystemClock.uptimeMillis() - jUptimeMillis2;
                                            z2 = c1170uh.b;
                                            if (z2 || g == null) {
                                                if (z2) {
                                                    C(c1170uh.a + " ok " + iArrK[0] + " " + iArrK[1]);
                                                    I();
                                                    if (g8A != null) {
                                                        g8A.e();
                                                    }
                                                    a = 0;
                                                    try {
                                                        Method declaredMethod9 = UiAutomation.class.getDeclaredMethod("disconnect", null);
                                                        declaredMethod9.setAccessible(true);
                                                        declaredMethod9.invoke(uiAutomation, null);
                                                        return;
                                                    } catch (Throwable unused9) {
                                                        return;
                                                    }
                                                }
                                                C("STEP " + c1170uh.a + " " + jUptimeMillis + "ms");
                                                SystemClock.sleep(200L);
                                                z4 = z4;
                                                str5 = str8;
                                                uiAutomationG = uiAutomation;
                                                z5 = z13;
                                                str2 = str;
                                                str3 = str3;
                                                j4 = j2;
                                            } else {
                                                for (C1170uh c1170uh6 : arrayList) {
                                                    if (c1170uh6.b) {
                                                        c1170uh6.g = true;
                                                    }
                                                }
                                                jUptimeMillis3 = SystemClock.uptimeMillis() + h;
                                                C("STEP " + c1170uh.a + " " + jUptimeMillis + "ms");
                                                SystemClock.sleep(200L);
                                                str5 = str8;
                                                uiAutomationG = uiAutomation;
                                                z5 = z13;
                                                str2 = str;
                                                str3 = str3;
                                                j4 = j2;
                                                z4 = true;
                                            }
                                            z6 = true;
                                        } else {
                                            str = str2;
                                        }
                                        c1170uh.s = SystemClock.uptimeMillis();
                                        jUptimeMillis = SystemClock.uptimeMillis() - jUptimeMillis2;
                                        z2 = c1170uh.b;
                                        if (z2) {
                                            if (z2) {
                                                C(c1170uh.a + " ok " + iArrK[0] + " " + iArrK[1]);
                                                I();
                                                if (g8A != null) {
                                                    g8A.e();
                                                }
                                                a = 0;
                                                Method declaredMethod10 = UiAutomation.class.getDeclaredMethod("disconnect", null);
                                                declaredMethod10.setAccessible(true);
                                                declaredMethod10.invoke(uiAutomation, null);
                                                return;
                                            }
                                            C("STEP " + c1170uh.a + " " + jUptimeMillis + "ms");
                                            SystemClock.sleep(200L);
                                            z4 = z4;
                                            str5 = str8;
                                            uiAutomationG = uiAutomation;
                                            z5 = z13;
                                            str2 = str;
                                            str3 = str3;
                                            j4 = j2;
                                        } else {
                                            if (z2) {
                                                C(c1170uh.a + " ok " + iArrK[0] + " " + iArrK[1]);
                                                I();
                                                if (g8A != null) {
                                                    g8A.e();
                                                }
                                                a = 0;
                                                Method declaredMethod11 = UiAutomation.class.getDeclaredMethod("disconnect", null);
                                                declaredMethod11.setAccessible(true);
                                                declaredMethod11.invoke(uiAutomation, null);
                                                return;
                                            }
                                            C("STEP " + c1170uh.a + " " + jUptimeMillis + "ms");
                                            SystemClock.sleep(200L);
                                            z4 = z4;
                                            str5 = str8;
                                            uiAutomationG = uiAutomation;
                                            z5 = z13;
                                            str2 = str;
                                            str3 = str3;
                                            j4 = j2;
                                        }
                                        z6 = true;
                                    } catch (Throwable th2) {
                                        th = th2;
                                        g8 = g8A;
                                        I();
                                        if (g8 != null) {
                                            g8.e();
                                        }
                                        a = 0;
                                        Method declaredMethod12 = UiAutomation.class.getDeclaredMethod("disconnect", null);
                                        declaredMethod12.setAccessible(true);
                                        declaredMethod12.invoke(uiAutomation, null);
                                        throw th;
                                    }
                                    iArrK = K(uiAutomationG, c1124thL.a);
                                    c1170uh.e = true;
                                    c1170uh.t++;
                                    uiAutomation = uiAutomationG;
                                }
                                i7 = 0;
                            } else {
                                if (g == null && str2 != null && z9 && !z7 && SystemClock.uptimeMillis() - jUptimeMillis4 > 4500) {
                                    C("HIDDEN no-options");
                                    C("NOMATCH nomatch");
                                    I();
                                    if (g8A != null) {
                                        g8A.e();
                                    }
                                    a = 0;
                                    try {
                                        Method declaredMethod13 = UiAutomation.class.getDeclaredMethod("disconnect", null);
                                        declaredMethod13.setAccessible(true);
                                        declaredMethod13.invoke(uiAutomationG, null);
                                        return;
                                    } catch (Throwable unused10) {
                                        return;
                                    }
                                }
                                int i8 = i7 + 1;
                                if (i8 >= 4) {
                                    for (C1170uh c1170uh7 : arrayList) {
                                        if (!c1170uh7.m) {
                                            c1170uh7.e = false;
                                        }
                                    }
                                    i7 = 0;
                                } else {
                                    i7 = i8;
                                }
                                SystemClock.sleep(200L);
                                z5 = z9;
                                str5 = str8;
                                str3 = str3;
                                j3 = j3;
                                j4 = j2;
                            }
                        } else {
                            C("HIDDEN fallback " + j(i(uiAutomationG)));
                            if (g8A != null) {
                                g8A.e();
                                i2 = 0;
                                g8A = null;
                            } else {
                                i2 = 0;
                            }
                            try {
                                a = i2;
                                w(str2, str3, i2, arrayList);
                                g9 = g8A;
                                try {
                                    SystemClock.sleep(Math.max(j4, 800L));
                                    jUptimeMillis4 = SystemClock.uptimeMillis();
                                    jUptimeMillis3 = jUptimeMillis4 + j3;
                                    g8A = g9;
                                    str5 = str8;
                                    z5 = false;
                                } catch (Throwable th3) {
                                    th = th3;
                                    uiAutomation = uiAutomationG;
                                    g8 = g9;
                                    I();
                                    if (g8 != null) {
                                        g8.e();
                                    }
                                    a = 0;
                                    Method declaredMethod14 = UiAutomation.class.getDeclaredMethod("disconnect", null);
                                    declaredMethod14.setAccessible(true);
                                    declaredMethod14.invoke(uiAutomation, null);
                                    throw th;
                                }
                            } catch (Throwable th4) {
                                th = th4;
                                g9 = g8A;
                            }
                        }
                    }
                    z4 = z4;
                } catch (Throwable th5) {
                    th = th5;
                    uiAutomation = uiAutomationG;
                    g8 = g8A;
                    I();
                    if (g8 != null) {
                        g8.e();
                    }
                    a = 0;
                    Method declaredMethod15 = UiAutomation.class.getDeclaredMethod("disconnect", null);
                    declaredMethod15.setAccessible(true);
                    declaredMethod15.invoke(uiAutomation, null);
                    throw th;
                }
            }
        } catch (Throwable th6) {
            th = th6;
            uiAutomation = uiAutomationG;
            g8 = null;
        }
    }

    /* JADX WARN: Code duplicated, block: B:114:0x01fd  */
    /* JADX WARN: Code duplicated, block: B:115:0x0200  */
    /* JADX WARN: Code duplicated, block: B:122:0x021d A[Catch: all -> 0x023d, TRY_LEAVE, TryCatch #7 {all -> 0x023d, blocks: (B:120:0x0212, B:122:0x021d), top: B:366:0x0212 }] */
    /* JADX WARN: Code duplicated, block: B:126:0x0229 A[Catch: all -> 0x023f, TryCatch #9 {all -> 0x023f, blocks: (B:124:0x0223, B:126:0x0229, B:129:0x0237), top: B:370:0x0223 }] */
    /* JADX WARN: Code duplicated, block: B:128:0x0236  */
    /* JADX WARN: Code duplicated, block: B:132:0x023d  */
    /* JADX WARN: Code duplicated, block: B:135:0x0242  */
    /* JADX WARN: Code duplicated, block: B:138:0x0247  */
    /* JADX WARN: Code duplicated, block: B:142:0x0262  */
    /* JADX WARN: Code duplicated, block: B:144:0x026e  */
    /* JADX WARN: Code duplicated, block: B:145:0x0272  */
    /* JADX WARN: Code duplicated, block: B:147:0x027c  */
    /* JADX WARN: Code duplicated, block: B:177:0x0324  */
    /* JADX WARN: Code duplicated, block: B:180:0x032e  */
    /* JADX WARN: Code duplicated, block: B:182:0x033e A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:189:0x0355  */
    /* JADX WARN: Code duplicated, block: B:194:0x036d  */
    /* JADX WARN: Code duplicated, block: B:197:0x0383  */
    /* JADX WARN: Code duplicated, block: B:223:0x0423  */
    /* JADX WARN: Code duplicated, block: B:226:0x042b A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:228:0x042f  */
    /* JADX WARN: Code duplicated, block: B:235:0x0461  */
    /* JADX WARN: Code duplicated, block: B:240:0x0486 A[LOOP:11: B:238:0x0480->B:240:0x0486, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:245:0x04e1  */
    /* JADX WARN: Code duplicated, block: B:247:0x04e8  */
    /* JADX WARN: Code duplicated, block: B:248:0x04f0  */
    /* JADX WARN: Code duplicated, block: B:250:0x04f3  */
    /* JADX WARN: Code duplicated, block: B:252:0x04fe  */
    /* JADX WARN: Code duplicated, block: B:254:0x0504  */
    /* JADX WARN: Code duplicated, block: B:257:0x0514  */
    /* JADX WARN: Code duplicated, block: B:260:0x0525  */
    /* JADX WARN: Code duplicated, block: B:263:0x0532  */
    /* JADX WARN: Code duplicated, block: B:265:0x053c  */
    /* JADX WARN: Code duplicated, block: B:286:0x058c  */
    /* JADX WARN: Code duplicated, block: B:289:0x059b  */
    /* JADX WARN: Code duplicated, block: B:30:0x0083  */
    /* JADX WARN: Code duplicated, block: B:317:0x0619  */
    /* JADX WARN: Code duplicated, block: B:320:0x0621 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:322:0x0625  */
    /* JADX WARN: Code duplicated, block: B:329:0x0657  */
    /* JADX WARN: Code duplicated, block: B:335:0x0681  */
    /* JADX WARN: Code duplicated, block: B:339:0x06c4  */
    /* JADX WARN: Code duplicated, block: B:366:0x0212 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:375:0x008f A[ADDED_TO_REGION, REMOVE, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:386:0x02fa A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:387:0x04ab A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:388:0x020a A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:398:0x023b A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:401:0x0223 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:410:0x034b A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:411:0x036b A[ADDED_TO_REGION, EDGE_INSN: B:411:0x036b->B:193:0x036b BREAK  A[LOOP:7: B:178:0x0328->B:414:0x0328], REMOVE, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:418:0x038f A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:427:0x037d A[ADDED_TO_REGION, REMOVE, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:436:0x046a A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:440:0x045c A[ADDED_TO_REGION, REMOVE, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:444:0x0588 A[EDGE_INSN: B:444:0x0588->B:284:0x0588 BREAK  A[LOOP:12: B:258:0x051d->B:283:0x0583], SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:446:0x0583 A[ADDED_TO_REGION, REMOVE, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:451:0x0583 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:456:0x05a7 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:462:0x0595 A[ADDED_TO_REGION, REMOVE, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:469:0x067b A[ADDED_TO_REGION, REMOVE, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:474:0x0652 A[ADDED_TO_REGION, REMOVE, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:477:0x036a A[SYNTHETIC] */
    public static void B(UiAutomation uiAutomation, String str, long j2) {
        int i2;
        int i3;
        int i4;
        int[] iArr;
        Iterator it;
        AccessibilityNodeInfo accessibilityNodeInfo;
        Iterator it2;
        Iterator it3;
        AccessibilityNodeInfo accessibilityNodeInfo2;
        Pattern pattern;
        String str2;
        AccessibilityNodeInfo accessibilityNodeInfo3;
        long j3;
        Iterator it4;
        AccessibilityNodeInfo accessibilityNodeInfo4;
        boolean zHasNext;
        Pattern pattern2;
        ArrayList arrayList;
        int i5;
        int i6;
        boolean z;
        Pattern pattern3;
        AccessibilityNodeInfo accessibilityNodeInfo5;
        String strR;
        AccessibilityNodeInfo accessibilityNodeInfoP;
        ArrayList arrayList2;
        ArrayList arrayList3;
        int i7;
        ArrayList arrayList4;
        Iterator it5;
        String str3;
        boolean z2;
        int i8;
        AccessibilityNodeInfo accessibilityNodeInfo6;
        String strR2;
        AccessibilityNodeInfo accessibilityNodeInfoP2;
        Iterator it6;
        Rect rect;
        List<AccessibilityWindowInfo> windows;
        Iterator<AccessibilityWindowInfo> it7;
        int i9;
        int i10;
        String string;
        Iterator it8;
        Pattern pattern4 = t;
        String str4 = "EditText";
        long jUptimeMillis = SystemClock.uptimeMillis() + j2;
        if (e) {
            long jUptimeMillis2 = SystemClock.uptimeMillis();
            boolean z3 = false;
            while (SystemClock.uptimeMillis() - jUptimeMillis2 < 3000) {
                try {
                    List<AccessibilityWindowInfo> windows2 = uiAutomation.getWindows();
                    if (windows2 != null) {
                        Iterator<AccessibilityWindowInfo> it9 = windows2.iterator();
                        while (true) {
                            if (!it9.hasNext()) {
                                break;
                            }
                            AccessibilityWindowInfo next = it9.next();
                            AccessibilityNodeInfo root = next.getRoot();
                            CharSequence packageName = root == null ? null : root.getPackageName();
                            if (packageName != null && "com.miui.voiceassist".equals(packageName.toString())) {
                                try {
                                    if (!next.isFocused() && !next.isActive()) {
                                        z3 = true;
                                    }
                                    C("STEP xa-back " + uiAutomation.performGlobalAction(1));
                                    SystemClock.sleep(300L);
                                    break;
                                } catch (Throwable unused) {
                                    z3 = true;
                                    if (z3) {
                                    }
                                    SystemClock.sleep(60L);
                                }
                            }
                        }
                        if (z3 && SystemClock.uptimeMillis() - jUptimeMillis2 >= 1500) {
                            break;
                        } else {
                            SystemClock.sleep(60L);
                        }
                    } else {
                        if (z3) {
                        }
                        SystemClock.sleep(60L);
                    }
                } catch (Throwable unused2) {
                }
            }
        }
        String str5 = BuildConfig.FLAVOR;
        boolean z4 = false;
        boolean z5 = false;
        while (true) {
            long jUptimeMillis3 = 0;
            while (true) {
                if (SystemClock.uptimeMillis() >= jUptimeMillis) {
                    if (!z4) {
                        C("HIDDEN live-win" + w.replace("ERR", "err").replace("NOUI", "noui").replace('\n', ' '));
                    }
                    C(z4 ? AbstractC0023Cf.w("NOMATCH live ", str5) : "NOUI");
                    return;
                }
                ArrayList<AccessibilityNodeInfo> arrayList5 = new ArrayList();
                int[] iArr2 = {4000};
                StringBuilder sb = new StringBuilder();
                ArrayList arrayList6 = new ArrayList();
                int i11 = 2;
                try {
                    List<AccessibilityWindowInfo> windows3 = uiAutomation.getWindows();
                    if (windows3 == null) {
                        try {
                            w = "getWindows=null";
                            jUptimeMillis = jUptimeMillis;
                            i2 = 0;
                        } catch (Throwable th) {
                            th = th;
                            jUptimeMillis = jUptimeMillis;
                            i2 = 0;
                            sb.append(" loi:");
                            sb.append(th.getClass().getSimpleName());
                            if (sb.length() == 0) {
                                string = "khong-co-cua-so";
                            } else {
                                string = sb.toString();
                            }
                            w = string;
                        }
                        if (i2 == 0) {
                            SystemClock.sleep(150L);
                        } else {
                            try {
                                rect = new Rect();
                                windows = uiAutomation.getWindows();
                                if (windows != null) {
                                    it7 = windows.iterator();
                                    i3 = 0;
                                    i4 = 0;
                                    while (it7.hasNext()) {
                                        try {
                                            it7.next().getBoundsInScreen(rect);
                                            i9 = rect.right;
                                            if (i9 > i3) {
                                                i3 = i9;
                                            }
                                            i10 = rect.bottom;
                                            if (i10 > i4) {
                                                i4 = i10;
                                            }
                                        } catch (Throwable unused3) {
                                        }
                                    }
                                } else {
                                    i3 = 0;
                                    i4 = 0;
                                }
                            } catch (Throwable unused4) {
                            }
                            if (i3 <= 0) {
                                i3 = 1080;
                            }
                            if (i4 <= 0) {
                                i4 = 2400;
                            }
                            iArr = new int[]{i3, i4};
                            int i12 = iArr[0];
                            int i13 = iArr[1];
                            it = arrayList5.iterator();
                            accessibilityNodeInfo = null;
                            Rect rect2 = null;
                            while (it.hasNext()) {
                                accessibilityNodeInfo6 = (AccessibilityNodeInfo) it.next();
                                if (accessibilityNodeInfo6.isVisibleToUser()) {
                                    strR2 = r(accessibilityNodeInfo6);
                                    if (!strR2.isEmpty() || !r.matcher(strR2).find() || s.matcher(strR2).find() || (accessibilityNodeInfoP2 = p(accessibilityNodeInfo6)) == null) {
                                        it6 = it;
                                    } else {
                                        Rect rectT = t(accessibilityNodeInfoP2);
                                        if (rectT.width() <= 0 || rectT.height() <= 0) {
                                            it6 = it;
                                        } else {
                                            it6 = it;
                                            if (rectT.width() <= i12 * 0.35f && rectT.centerY() > i13 * 0.4f && (accessibilityNodeInfo == null || rectT.centerY() > rect2.centerY() || (rectT.centerY() == rect2.centerY() && rectT.centerX() > rect2.centerX()))) {
                                                accessibilityNodeInfo = accessibilityNodeInfoP2;
                                                rect2 = rectT;
                                            }
                                        }
                                    }
                                } else {
                                    it6 = it;
                                }
                                it = it6;
                            }
                            if (accessibilityNodeInfo != null) {
                                s(uiAutomation, accessibilityNodeInfo);
                                Rect rectT2 = t(accessibilityNodeInfo);
                                C("LIVE ok " + rectT2.centerX() + " " + rectT2.centerY() + " label");
                                return;
                            }
                            it2 = arrayList5.iterator();
                            while (true) {
                                if (it2.hasNext()) {
                                    accessibilityNodeInfo2 = (AccessibilityNodeInfo) it2.next();
                                    CharSequence className = accessibilityNodeInfo2.getClassName();
                                    if (!accessibilityNodeInfo2.isEditable() || (className != null && className.toString().contains(str4))) {
                                        break;
                                    }
                                } else {
                                    it3 = arrayList5.iterator();
                                    do {
                                        if (!it3.hasNext()) {
                                            accessibilityNodeInfo2 = null;
                                            break;
                                        }
                                        accessibilityNodeInfo2 = (AccessibilityNodeInfo) it3.next();
                                    } while (!pattern4.matcher(r(accessibilityNodeInfo2)).find());
                                }
                            }
                            if (accessibilityNodeInfo2 != null) {
                                Rect rectT3 = t(accessibilityNodeInfo2);
                                int i14 = iArr[0];
                                arrayList2 = new ArrayList();
                                for (AccessibilityNodeInfo accessibilityNodeInfo7 : arrayList5) {
                                    if (!accessibilityNodeInfo7.isClickable() && accessibilityNodeInfo7.isEnabled() && accessibilityNodeInfo7.isVisibleToUser()) {
                                        Rect rectT4 = t(accessibilityNodeInfo7);
                                        if (rectT4.width() > 0 && rectT4.height() > 0) {
                                            Pattern pattern5 = pattern4;
                                            String str6 = str4;
                                            if (rectT4.width() <= i14 * 0.35f && !rectT4.contains(rectT3.centerX(), rectT3.centerY())) {
                                                int i15 = i14;
                                                if (Math.abs(rectT4.centerY() - rectT3.centerY()) <= Math.max(rectT3.height(), rectT4.height()) * 0.7f && rectT4.centerX() > rectT3.centerX()) {
                                                    C1078sh c1078sh = new C1078sh();
                                                    c1078sh.a = accessibilityNodeInfo7;
                                                    c1078sh.b = rectT4;
                                                    arrayList2.add(c1078sh);
                                                }
                                                pattern4 = pattern5;
                                                str4 = str6;
                                                i14 = i15;
                                            } else {
                                                pattern4 = pattern5;
                                                str4 = str6;
                                            }
                                        }
                                    }
                                }
                                pattern = pattern4;
                                str2 = str4;
                                arrayList3 = new ArrayList();
                                for (i7 = 0; i7 < arrayList2.size(); i7++) {
                                    z2 = false;
                                    for (i8 = 0; i8 < arrayList2.size() && !z2; i8++) {
                                        if (i8 == i7 && ((C1078sh) arrayList2.get(i7)).b.contains(((C1078sh) arrayList2.get(i8)).b) && !((C1078sh) arrayList2.get(i7)).b.equals(((C1078sh) arrayList2.get(i8)).b)) {
                                            z2 = true;
                                        }
                                    }
                                    if (!z2) {
                                        arrayList3.add((C1078sh) arrayList2.get(i7));
                                    }
                                }
                                Collections.sort(arrayList3, new C0080Ii(12));
                                arrayList4 = new ArrayList();
                                it5 = arrayList3.iterator();
                                while (it5.hasNext()) {
                                    arrayList4.add(((C1078sh) it5.next()).a);
                                }
                                str3 = "nut=" + arrayList4.size();
                                if (arrayList4.size() >= 2) {
                                    AccessibilityNodeInfo accessibilityNodeInfo8 = (AccessibilityNodeInfo) arrayList4.get(arrayList4.size() - 1);
                                    s(uiAutomation, accessibilityNodeInfo8);
                                    Rect rectT5 = t(accessibilityNodeInfo8);
                                    C("LIVE ok " + rectT5.centerX() + " " + rectT5.centerY() + " layout");
                                    return;
                                }
                                if (arrayList4.size() == 1) {
                                    accessibilityNodeInfo3 = (AccessibilityNodeInfo) arrayList4.get(0);
                                } else {
                                    accessibilityNodeInfo3 = null;
                                }
                                str5 = str3;
                            } else {
                                pattern = pattern4;
                                str2 = str4;
                                str5 = "no-input";
                                accessibilityNodeInfo3 = null;
                            }
                            if (z5) {
                                j3 = 150;
                                jUptimeMillis3 = 0;
                            } else {
                                if (jUptimeMillis3 == 0) {
                                    jUptimeMillis3 = SystemClock.uptimeMillis();
                                }
                                if (SystemClock.uptimeMillis() - jUptimeMillis3 >= 500) {
                                    int i16 = iArr[0];
                                    it4 = arrayList5.iterator();
                                    int iCenterX = -1;
                                    accessibilityNodeInfo4 = null;
                                    while (true) {
                                        zHasNext = it4.hasNext();
                                        pattern2 = v;
                                        if (!zHasNext) {
                                            break;
                                        }
                                        accessibilityNodeInfo5 = (AccessibilityNodeInfo) it4.next();
                                        if (accessibilityNodeInfo5.isVisibleToUser()) {
                                            strR = r(accessibilityNodeInfo5);
                                            if (strR.isEmpty() && u.matcher(strR).find() && !pattern2.matcher(strR).find() && (accessibilityNodeInfoP = p(accessibilityNodeInfo5)) != null) {
                                                Rect rectT6 = t(accessibilityNodeInfoP);
                                                if (rectT6.width() > 0 && rectT6.height() > 0 && rectT6.width() <= i16 * 0.35f && rectT6.centerX() > iCenterX) {
                                                    accessibilityNodeInfo4 = accessibilityNodeInfoP;
                                                    iCenterX = rectT6.centerX();
                                                }
                                            }
                                        }
                                    }
                                    if (accessibilityNodeInfo4 == null) {
                                        arrayList = new ArrayList();
                                        for (AccessibilityNodeInfo accessibilityNodeInfo9 : arrayList5) {
                                            if (!accessibilityNodeInfo9.isClickable() && accessibilityNodeInfo9.isEnabled() && accessibilityNodeInfo9.isVisibleToUser()) {
                                                String strR3 = r(accessibilityNodeInfo9);
                                                if (strR3.isEmpty() || !pattern2.matcher(strR3).find()) {
                                                    Rect rectT7 = t(accessibilityNodeInfo9);
                                                    if (rectT7.width() <= 0 || rectT7.height() <= 0) {
                                                        pattern3 = pattern2;
                                                    } else {
                                                        pattern3 = pattern2;
                                                        float f2 = i16;
                                                        float f3 = 0.25f * f2;
                                                        if (rectT7.width() <= f3 && rectT7.height() <= f3 && rectT7.centerX() > f2 * 0.6f) {
                                                            C1078sh c1078sh2 = new C1078sh();
                                                            c1078sh2.a = accessibilityNodeInfo9;
                                                            c1078sh2.b = rectT7;
                                                            arrayList.add(c1078sh2);
                                                        }
                                                    }
                                                    pattern2 = pattern3;
                                                }
                                            }
                                        }
                                        for (i5 = 0; i5 < arrayList.size(); i5++) {
                                            z = false;
                                            for (i6 = 0; i6 < arrayList.size() && !z; i6++) {
                                                if (i6 == i5 && ((C1078sh) arrayList.get(i5)).b.contains(((C1078sh) arrayList.get(i6)).b) && !((C1078sh) arrayList.get(i5)).b.equals(((C1078sh) arrayList.get(i6)).b)) {
                                                    z = true;
                                                }
                                            }
                                            if (z && ((C1078sh) arrayList.get(i5)).b.centerX() > iCenterX) {
                                                accessibilityNodeInfo4 = ((C1078sh) arrayList.get(i5)).a;
                                                iCenterX = ((C1078sh) arrayList.get(i5)).b.centerX();
                                            }
                                        }
                                    }
                                    if (accessibilityNodeInfo4 != null) {
                                        accessibilityNodeInfo3 = accessibilityNodeInfo4;
                                    }
                                    if (accessibilityNodeInfo3 != null) {
                                        break;
                                    }
                                }
                                j3 = 150;
                            }
                            SystemClock.sleep(j3);
                            pattern4 = pattern;
                            str4 = str2;
                            z4 = true;
                        }
                    } else {
                        i2 = 0;
                        for (AccessibilityWindowInfo accessibilityWindowInfo : windows3) {
                            try {
                                if (accessibilityWindowInfo.getType() == i11) {
                                    jUptimeMillis = jUptimeMillis;
                                } else {
                                    AccessibilityNodeInfo root2 = accessibilityWindowInfo.getRoot();
                                    jUptimeMillis = jUptimeMillis;
                                    String string2 = root2 == null ? "root-null" : root2.getPackageName() == null ? "?" : root2.getPackageName().toString();
                                    try {
                                        sb.append(" t");
                                        sb.append(accessibilityWindowInfo.getType());
                                        sb.append(':');
                                        sb.append(string2);
                                        if (root2 != null) {
                                            try {
                                                if (string2.equals(str) || string2.equals("com.google.android.apps.bard")) {
                                                    i2++;
                                                    q(root2, arrayList5, iArr2);
                                                } else if (!string2.equals("com.android.systemui")) {
                                                    arrayList6.add(root2);
                                                }
                                            } catch (Throwable th2) {
                                                th = th2;
                                            }
                                        }
                                        jUptimeMillis = jUptimeMillis;
                                        i11 = 2;
                                    } catch (Throwable th3) {
                                        th = th3;
                                    }
                                }
                                jUptimeMillis = jUptimeMillis;
                                i11 = 2;
                            } catch (Throwable th4) {
                                th = th4;
                                jUptimeMillis = jUptimeMillis;
                            }
                        }
                        jUptimeMillis = jUptimeMillis;
                        if (i2 == 0) {
                            Iterator it10 = arrayList6.iterator();
                            while (it10.hasNext()) {
                                AccessibilityNodeInfo accessibilityNodeInfo10 = (AccessibilityNodeInfo) it10.next();
                                ArrayList arrayList7 = new ArrayList();
                                q(accessibilityNodeInfo10, arrayList7, new int[]{1500});
                                Iterator it11 = arrayList7.iterator();
                                while (true) {
                                    if (it11.hasNext()) {
                                        AccessibilityNodeInfo accessibilityNodeInfo11 = (AccessibilityNodeInfo) it11.next();
                                        CharSequence className2 = accessibilityNodeInfo11.getClassName();
                                        if (accessibilityNodeInfo11.isEditable()) {
                                            it8 = it10;
                                        } else {
                                            if (className2 != null) {
                                                it8 = it10;
                                                if (!className2.toString().contains(str4)) {
                                                }
                                            } else {
                                                it8 = it10;
                                            }
                                            it10 = it8;
                                        }
                                        if (!pattern4.matcher(r(accessibilityNodeInfo11)).find()) {
                                            try {
                                                CharSequence hintText = accessibilityNodeInfo11.getHintText();
                                                if (hintText == null || !pattern4.matcher(hintText).find()) {
                                                    it10 = it8;
                                                }
                                            } catch (Throwable unused5) {
                                                continue;
                                            }
                                        }
                                        i2++;
                                        arrayList5.addAll(arrayList7);
                                        sb.append(" +nhan:");
                                        sb.append(accessibilityNodeInfo10.getPackageName());
                                        it10 = it8;
                                    }
                                }
                            }
                        }
                        if (sb.length() == 0) {
                            string = "khong-co-cua-so";
                        } else {
                            string = sb.toString();
                        }
                        w = string;
                        if (i2 == 0) {
                            SystemClock.sleep(150L);
                        } else {
                            rect = new Rect();
                            windows = uiAutomation.getWindows();
                            if (windows != null) {
                                it7 = windows.iterator();
                                i3 = 0;
                                i4 = 0;
                                while (it7.hasNext()) {
                                    it7.next().getBoundsInScreen(rect);
                                    i9 = rect.right;
                                    if (i9 > i3) {
                                        i3 = i9;
                                    }
                                    i10 = rect.bottom;
                                    if (i10 > i4) {
                                        i4 = i10;
                                    }
                                }
                            } else {
                                i3 = 0;
                                i4 = 0;
                            }
                            if (i3 <= 0) {
                                i3 = 1080;
                            }
                            if (i4 <= 0) {
                                i4 = 2400;
                            }
                            iArr = new int[]{i3, i4};
                            int i17 = iArr[0];
                            int i18 = iArr[1];
                            it = arrayList5.iterator();
                            accessibilityNodeInfo = null;
                            Rect rect3 = null;
                            while (it.hasNext()) {
                                accessibilityNodeInfo6 = (AccessibilityNodeInfo) it.next();
                                if (accessibilityNodeInfo6.isVisibleToUser()) {
                                    it6 = it;
                                } else {
                                    strR2 = r(accessibilityNodeInfo6);
                                    if (strR2.isEmpty()) {
                                        it6 = it;
                                    } else {
                                        it6 = it;
                                    }
                                }
                                it = it6;
                            }
                            if (accessibilityNodeInfo != null) {
                                s(uiAutomation, accessibilityNodeInfo);
                                Rect rectT8 = t(accessibilityNodeInfo);
                                C("LIVE ok " + rectT8.centerX() + " " + rectT8.centerY() + " label");
                                return;
                            }
                            it2 = arrayList5.iterator();
                            while (true) {
                                if (it2.hasNext()) {
                                    accessibilityNodeInfo2 = (AccessibilityNodeInfo) it2.next();
                                    CharSequence className3 = accessibilityNodeInfo2.getClassName();
                                    if (!accessibilityNodeInfo2.isEditable()) {
                                        break;
                                        break;
                                    }
                                    break;
                                }
                                it3 = arrayList5.iterator();
                                do {
                                    if (!it3.hasNext()) {
                                        accessibilityNodeInfo2 = null;
                                        break;
                                    }
                                    accessibilityNodeInfo2 = (AccessibilityNodeInfo) it3.next();
                                } while (!pattern4.matcher(r(accessibilityNodeInfo2)).find());
                            }
                            if (accessibilityNodeInfo2 != null) {
                                Rect rectT9 = t(accessibilityNodeInfo2);
                                int i19 = iArr[0];
                                arrayList2 = new ArrayList();
                                while (r10.hasNext()) {
                                    if (!accessibilityNodeInfo7.isClickable()) {
                                    }
                                }
                                pattern = pattern4;
                                str2 = str4;
                                arrayList3 = new ArrayList();
                                while (i7 < arrayList2.size()) {
                                    z2 = false;
                                    while (i8 < arrayList2.size()) {
                                        if (i8 == i7) {
                                        }
                                    }
                                    if (!z2) {
                                        arrayList3.add((C1078sh) arrayList2.get(i7));
                                    }
                                }
                                Collections.sort(arrayList3, new C0080Ii(12));
                                arrayList4 = new ArrayList();
                                it5 = arrayList3.iterator();
                                while (it5.hasNext()) {
                                    arrayList4.add(((C1078sh) it5.next()).a);
                                }
                                str3 = "nut=" + arrayList4.size();
                                if (arrayList4.size() >= 2) {
                                    AccessibilityNodeInfo accessibilityNodeInfo12 = (AccessibilityNodeInfo) arrayList4.get(arrayList4.size() - 1);
                                    s(uiAutomation, accessibilityNodeInfo12);
                                    Rect rectT10 = t(accessibilityNodeInfo12);
                                    C("LIVE ok " + rectT10.centerX() + " " + rectT10.centerY() + " layout");
                                    return;
                                }
                                if (arrayList4.size() == 1) {
                                    accessibilityNodeInfo3 = (AccessibilityNodeInfo) arrayList4.get(0);
                                } else {
                                    accessibilityNodeInfo3 = null;
                                }
                                str5 = str3;
                            } else {
                                pattern = pattern4;
                                str2 = str4;
                                str5 = "no-input";
                                accessibilityNodeInfo3 = null;
                            }
                            if (z5) {
                                if (jUptimeMillis3 == 0) {
                                    jUptimeMillis3 = SystemClock.uptimeMillis();
                                }
                                if (SystemClock.uptimeMillis() - jUptimeMillis3 >= 500) {
                                    int i110 = iArr[0];
                                    it4 = arrayList5.iterator();
                                    int iCenterX2 = -1;
                                    accessibilityNodeInfo4 = null;
                                    while (true) {
                                        zHasNext = it4.hasNext();
                                        pattern2 = v;
                                        if (!zHasNext) {
                                            break;
                                            break;
                                        }
                                        accessibilityNodeInfo5 = (AccessibilityNodeInfo) it4.next();
                                        if (accessibilityNodeInfo5.isVisibleToUser()) {
                                            strR = r(accessibilityNodeInfo5);
                                            if (strR.isEmpty()) {
                                            }
                                        }
                                    }
                                    if (accessibilityNodeInfo4 == null) {
                                        arrayList = new ArrayList();
                                        while (r6.hasNext()) {
                                            if (!accessibilityNodeInfo9.isClickable()) {
                                            }
                                        }
                                        while (i5 < arrayList.size()) {
                                            z = false;
                                            while (i6 < arrayList.size()) {
                                                if (i6 == i5) {
                                                }
                                            }
                                            if (z) {
                                            }
                                        }
                                    }
                                    if (accessibilityNodeInfo4 != null) {
                                        accessibilityNodeInfo3 = accessibilityNodeInfo4;
                                    }
                                    if (accessibilityNodeInfo3 != null) {
                                        break;
                                    }
                                }
                                j3 = 150;
                            } else {
                                j3 = 150;
                                jUptimeMillis3 = 0;
                            }
                            SystemClock.sleep(j3);
                            pattern4 = pattern;
                            str4 = str2;
                            z4 = true;
                        }
                    }
                } catch (Throwable th5) {
                    th = th5;
                    jUptimeMillis = jUptimeMillis;
                    i2 = 0;
                }
                sb.append(" loi:");
                sb.append(th.getClass().getSimpleName());
                if (sb.length() == 0) {
                    string = "khong-co-cua-so";
                } else {
                    string = sb.toString();
                }
                w = string;
                if (i2 == 0) {
                    SystemClock.sleep(150L);
                } else {
                    rect = new Rect();
                    windows = uiAutomation.getWindows();
                    if (windows != null) {
                        it7 = windows.iterator();
                        i3 = 0;
                        i4 = 0;
                        while (it7.hasNext()) {
                            it7.next().getBoundsInScreen(rect);
                            i9 = rect.right;
                            if (i9 > i3) {
                                i3 = i9;
                            }
                            i10 = rect.bottom;
                            if (i10 > i4) {
                                i4 = i10;
                            }
                        }
                    } else {
                        i3 = 0;
                        i4 = 0;
                    }
                    if (i3 <= 0) {
                        i3 = 1080;
                    }
                    if (i4 <= 0) {
                        i4 = 2400;
                    }
                    iArr = new int[]{i3, i4};
                    int i111 = iArr[0];
                    int i112 = iArr[1];
                    it = arrayList5.iterator();
                    accessibilityNodeInfo = null;
                    Rect rect4 = null;
                    while (it.hasNext()) {
                        accessibilityNodeInfo6 = (AccessibilityNodeInfo) it.next();
                        if (accessibilityNodeInfo6.isVisibleToUser()) {
                            it6 = it;
                        } else {
                            strR2 = r(accessibilityNodeInfo6);
                            if (strR2.isEmpty()) {
                                it6 = it;
                            } else {
                                it6 = it;
                            }
                        }
                        it = it6;
                    }
                    if (accessibilityNodeInfo != null) {
                        s(uiAutomation, accessibilityNodeInfo);
                        Rect rectT11 = t(accessibilityNodeInfo);
                        C("LIVE ok " + rectT11.centerX() + " " + rectT11.centerY() + " label");
                        return;
                    }
                    it2 = arrayList5.iterator();
                    while (true) {
                        if (it2.hasNext()) {
                            accessibilityNodeInfo2 = (AccessibilityNodeInfo) it2.next();
                            CharSequence className4 = accessibilityNodeInfo2.getClassName();
                            if (!accessibilityNodeInfo2.isEditable()) {
                                break;
                                break;
                            } else {
                                break;
                                break;
                            }
                        }
                        it3 = arrayList5.iterator();
                        do {
                            if (!it3.hasNext()) {
                                accessibilityNodeInfo2 = null;
                                break;
                            }
                            accessibilityNodeInfo2 = (AccessibilityNodeInfo) it3.next();
                        } while (!pattern4.matcher(r(accessibilityNodeInfo2)).find());
                    }
                    if (accessibilityNodeInfo2 != null) {
                        Rect rectT12 = t(accessibilityNodeInfo2);
                        int i113 = iArr[0];
                        arrayList2 = new ArrayList();
                        while (r10.hasNext()) {
                            if (!accessibilityNodeInfo7.isClickable()) {
                            }
                        }
                        pattern = pattern4;
                        str2 = str4;
                        arrayList3 = new ArrayList();
                        while (i7 < arrayList2.size()) {
                            z2 = false;
                            while (i8 < arrayList2.size()) {
                                if (i8 == i7) {
                                }
                            }
                            if (!z2) {
                                arrayList3.add((C1078sh) arrayList2.get(i7));
                            }
                        }
                        Collections.sort(arrayList3, new C0080Ii(12));
                        arrayList4 = new ArrayList();
                        it5 = arrayList3.iterator();
                        while (it5.hasNext()) {
                            arrayList4.add(((C1078sh) it5.next()).a);
                        }
                        str3 = "nut=" + arrayList4.size();
                        if (arrayList4.size() >= 2) {
                            AccessibilityNodeInfo accessibilityNodeInfo13 = (AccessibilityNodeInfo) arrayList4.get(arrayList4.size() - 1);
                            s(uiAutomation, accessibilityNodeInfo13);
                            Rect rectT13 = t(accessibilityNodeInfo13);
                            C("LIVE ok " + rectT13.centerX() + " " + rectT13.centerY() + " layout");
                            return;
                        }
                        if (arrayList4.size() == 1) {
                            accessibilityNodeInfo3 = (AccessibilityNodeInfo) arrayList4.get(0);
                        } else {
                            accessibilityNodeInfo3 = null;
                        }
                        str5 = str3;
                    } else {
                        pattern = pattern4;
                        str2 = str4;
                        str5 = "no-input";
                        accessibilityNodeInfo3 = null;
                    }
                    if (z5) {
                        if (jUptimeMillis3 == 0) {
                            jUptimeMillis3 = SystemClock.uptimeMillis();
                        }
                        if (SystemClock.uptimeMillis() - jUptimeMillis3 >= 500) {
                            int i114 = iArr[0];
                            it4 = arrayList5.iterator();
                            int iCenterX3 = -1;
                            accessibilityNodeInfo4 = null;
                            while (true) {
                                zHasNext = it4.hasNext();
                                pattern2 = v;
                                if (!zHasNext) {
                                    break;
                                    break;
                                }
                                accessibilityNodeInfo5 = (AccessibilityNodeInfo) it4.next();
                                if (accessibilityNodeInfo5.isVisibleToUser()) {
                                    strR = r(accessibilityNodeInfo5);
                                    if (strR.isEmpty()) {
                                    }
                                }
                            }
                            if (accessibilityNodeInfo4 == null) {
                                arrayList = new ArrayList();
                                while (r6.hasNext()) {
                                    if (!accessibilityNodeInfo9.isClickable()) {
                                    }
                                }
                                while (i5 < arrayList.size()) {
                                    z = false;
                                    while (i6 < arrayList.size()) {
                                        if (i6 == i5) {
                                        }
                                    }
                                    if (z) {
                                    }
                                }
                            }
                            if (accessibilityNodeInfo4 != null) {
                                accessibilityNodeInfo3 = accessibilityNodeInfo4;
                            }
                            if (accessibilityNodeInfo3 != null) {
                                break;
                            }
                        }
                        j3 = 150;
                    } else {
                        j3 = 150;
                        jUptimeMillis3 = 0;
                    }
                    SystemClock.sleep(j3);
                    pattern4 = pattern;
                    str4 = str2;
                    z4 = true;
                }
            }
            boolean zS = s(uiAutomation, accessibilityNodeInfo3);
            Rect rectT14 = t(accessibilityNodeInfo3);
            C("STEP live mic-off " + zS + " " + rectT14.centerX() + " " + rectT14.centerY());
            SystemClock.sleep(600L);
            pattern4 = pattern;
            str4 = str2;
            jUptimeMillis = jUptimeMillis;
            z4 = true;
            z5 = true;
        }
    }

    public static void C(String str) {
        PrintStream printStream = System.out;
        printStream.println(str);
        printStream.flush();
    }

    public static void D(AccessibilityNodeInfo accessibilityNodeInfo, int[] iArr, int[] iArr2) {
        if (accessibilityNodeInfo != null) {
            int i2 = iArr2[0];
            if (i2 <= 0) {
                return;
            }
            iArr2[0] = i2 - 1;
            CharSequence className = accessibilityNodeInfo.getClassName();
            String string = className == null ? BuildConfig.FLAVOR : className.toString();
            if (accessibilityNodeInfo.isCheckable() || o(accessibilityNodeInfo) || string.endsWith("CheckBox") || string.endsWith("Switch")) {
                if (accessibilityNodeInfo.isChecked()) {
                    iArr[0] = 1;
                } else if (iArr[0] != 1) {
                    iArr[0] = 0;
                }
            } else if (accessibilityNodeInfo.isSelected()) {
                iArr[0] = 1;
            }
            int childCount = accessibilityNodeInfo.getChildCount();
            for (int i3 = 0; i3 < childCount; i3++) {
                D(accessibilityNodeInfo.getChild(i3), iArr, iArr2);
            }
        }
    }

    public static boolean E(UiAutomation uiAutomation, C1170uh c1170uh, AccessibilityNodeInfo accessibilityNodeInfo, boolean z, String str, String str2) {
        AccessibilityNodeInfo accessibilityNodeInfoY = y(accessibilityNodeInfo, c1170uh.r);
        if (accessibilityNodeInfoY == null) {
            return false;
        }
        if (accessibilityNodeInfoY.isChecked() == z) {
            return true;
        }
        for (int i2 = 0; i2 < 3; i2++) {
            if (i2 != 0 || !b(accessibilityNodeInfoY)) {
                Rect rect = new Rect();
                accessibilityNodeInfoY.getBoundsInScreen(rect);
                if (rect.isEmpty()) {
                    accessibilityNodeInfo.getBoundsInScreen(rect);
                }
                n(uiAutomation, rect.centerX(), rect.centerY());
            }
            SystemClock.sleep(900L);
            C1124th c1124thL = l(e(uiAutomation, str, str2), c1170uh);
            if (c1124thL == null || (accessibilityNodeInfoY = y(c1124thL.a, c1170uh.r)) == null) {
                return false;
            }
            C("HIDDEN check " + c1170uh.a + " " + (accessibilityNodeInfoY.isChecked() ? 1 : 0) + " want " + (z ? 1 : 0) + " r" + i2);
            if (accessibilityNodeInfoY.isChecked() == z) {
                return true;
            }
            accessibilityNodeInfo = c1124thL.a;
        }
        return false;
    }

    public static void F(MotionEvent motionEvent, int i2) {
        if (i2 <= 0) {
            return;
        }
        try {
            MotionEvent.class.getMethod("setDisplayId", Integer.TYPE).invoke(motionEvent, Integer.valueOf(i2));
        } catch (Throwable unused) {
        }
    }

    public static void G(String str) {
        if (str == null) {
            return;
        }
        try {
            Pattern patternCompile = Pattern.compile(str);
            Process processStart = new ProcessBuilder("logcat", "-v", "threadtime", "-T", "1").redirectErrorStream(true).start();
            p = processStart;
            o = true;
            Thread thread = new Thread(new Z(processStart, patternCompile, 7, false), "hh-logwatch");
            thread.setDaemon(true);
            thread.start();
        } catch (Throwable unused) {
            o = false;
        }
    }

    public static boolean H(ArrayList arrayList) {
        Iterator it = arrayList.iterator();
        boolean z = false;
        while (it.hasNext()) {
            C1170uh c1170uh = (C1170uh) it.next();
            if (c1170uh.i || c1170uh.j) {
                if (!c1170uh.k || c1170uh.o) {
                    if (!c1170uh.n) {
                        return false;
                    }
                    z = true;
                }
            }
        }
        return z;
    }

    public static void I() {
        o = false;
        try {
            Process process = p;
            if (process != null) {
                process.destroy();
            }
        } catch (Throwable unused) {
        }
        p = null;
    }

    public static void J(AccessibilityNodeInfo accessibilityNodeInfo, ArrayList arrayList, int[] iArr, int[] iArr2) {
        if (accessibilityNodeInfo != null) {
            int i2 = iArr2[0];
            if (i2 <= 0) {
                return;
            }
            iArr2[0] = i2 - 1;
            if (o(accessibilityNodeInfo)) {
                iArr[0] = iArr[0] + 1;
            }
            CharSequence text = accessibilityNodeInfo.getText();
            CharSequence contentDescription = accessibilityNodeInfo.getContentDescription();
            if (text != null && text.length() > 0) {
                arrayList.add(text.toString());
            }
            if (contentDescription != null && contentDescription.length() > 0) {
                arrayList.add(contentDescription.toString());
            }
            int childCount = accessibilityNodeInfo.getChildCount();
            for (int i3 = 0; i3 < childCount; i3++) {
                J(accessibilityNodeInfo.getChild(i3), arrayList, iArr, iArr2);
            }
        }
    }

    public static int[] K(UiAutomation uiAutomation, AccessibilityNodeInfo accessibilityNodeInfo) {
        boolean zPerformAction;
        Rect rect = new Rect();
        accessibilityNodeInfo.getBoundsInScreen(rect);
        int iCenterX = rect.centerX();
        int iCenterY = rect.centerY();
        int i2 = 0;
        if (a > 0) {
            AccessibilityNodeInfo parent = accessibilityNodeInfo;
            int i3 = 0;
            while (parent != null) {
                int i4 = i3 + 1;
                if (i3 >= 8) {
                    break;
                }
                if (parent.isClickable()) {
                    try {
                        zPerformAction = parent.performAction(16);
                    } catch (Throwable unused) {
                        zPerformAction = false;
                    }
                    C("HIDDEN click " + zPerformAction + " @" + iCenterX + "," + iCenterY);
                    if (!zPerformAction) {
                        break;
                    }
                    return new int[]{iCenterX, iCenterY};
                }
                parent = parent.getParent();
                i3 = i4;
            }
        }
        if (!n(uiAutomation, iCenterX, iCenterY)) {
            while (accessibilityNodeInfo != null) {
                int i5 = i2 + 1;
                if (i2 >= 8) {
                    break;
                }
                if (accessibilityNodeInfo.isClickable()) {
                    accessibilityNodeInfo.performAction(16);
                    break;
                }
                accessibilityNodeInfo = accessibilityNodeInfo.getParent();
                i2 = i5;
            }
        }
        return new int[]{iCenterX, iCenterY};
    }

    public static String L(ArrayList arrayList) {
        String str;
        StringBuilder sb = new StringBuilder();
        Iterator it = arrayList.iterator();
        int i2 = 0;
        while (it.hasNext()) {
            C1124th c1124th = (C1124th) it.next();
            if (!c1124th.d && (str = c1124th.b) != null) {
                String strTrim = str.trim();
                if (strTrim.isEmpty()) {
                    continue;
                } else {
                    if (strTrim.length() > 22) {
                        strTrim = strTrim.substring(0, 22);
                    }
                    sb.append(strTrim);
                    sb.append('|');
                    i2++;
                    if (i2 >= 24) {
                        break;
                    }
                }
            }
        }
        return sb.toString().replace('\n', ' ').replace("ERR", "err").replace("TAPPED", "tapped").replace("NOUI", "noui");
    }

    public static void M(AccessibilityNodeInfo accessibilityNodeInfo, ArrayList arrayList, int[] iArr) {
        if (accessibilityNodeInfo != null) {
            int i2 = iArr[0];
            if (i2 <= 0) {
                return;
            }
            iArr[0] = i2 - 1;
            if (o(accessibilityNodeInfo) && accessibilityNodeInfo.isVisibleToUser()) {
                l.add(accessibilityNodeInfo);
            }
            CharSequence text = accessibilityNodeInfo.getText();
            CharSequence contentDescription = accessibilityNodeInfo.getContentDescription();
            String viewIdResourceName = accessibilityNodeInfo.getViewIdResourceName();
            if (viewIdResourceName != null && accessibilityNodeInfo.isVisibleToUser() && ((text == null || text.length() <= 0) && (contentDescription == null || contentDescription.length() <= 0))) {
                C1124th c1124th = new C1124th();
                c1124th.a = accessibilityNodeInfo;
                c1124th.b = BuildConfig.FLAVOR;
                c1124th.c = viewIdResourceName;
                c1124th.d = true;
                arrayList.add(c1124th);
            }
            if (((text != null && text.length() > 0) || (contentDescription != null && contentDescription.length() > 0)) && accessibilityNodeInfo.isVisibleToUser()) {
                C1124th c1124th2 = new C1124th();
                c1124th2.a = accessibilityNodeInfo;
                if (viewIdResourceName == null) {
                    viewIdResourceName = BuildConfig.FLAVOR;
                }
                c1124th2.c = viewIdResourceName;
                c1124th2.b = (text == null || text.length() <= 0) ? contentDescription.toString() : text.toString();
                arrayList.add(c1124th2);
                if (text != null && text.length() > 0 && contentDescription != null && contentDescription.length() > 0) {
                    C1124th c1124th3 = new C1124th();
                    c1124th3.a = accessibilityNodeInfo;
                    c1124th3.b = contentDescription.toString();
                    arrayList.add(c1124th3);
                }
            }
            int childCount = accessibilityNodeInfo.getChildCount();
            for (int i3 = 0; i3 < childCount; i3++) {
                M(accessibilityNodeInfo.getChild(i3), arrayList, iArr);
            }
        }
    }

    public static boolean a(int i2, String str) {
        String str2;
        try {
            StringBuilder sb = new StringBuilder("am start ");
            if (i2 > 0) {
                str2 = "--display " + i2 + " ";
            } else {
                str2 = BuildConfig.FLAVOR;
            }
            sb.append(str2);
            sb.append(str);
            sb.append(" 2>&1");
            Process processStart = new ProcessBuilder("sh", "-c", sb.toString()).redirectErrorStream(true).start();
            if (!processStart.waitFor(6L, TimeUnit.SECONDS)) {
                processStart.destroyForcibly();
                return false;
            }
            ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
            byte[] bArr = new byte[1024];
            while (true) {
                int i3 = processStart.getInputStream().read(bArr);
                if (i3 <= 0 || byteArrayOutputStream.size() >= 8192) {
                    break;
                }
                byteArrayOutputStream.write(bArr, 0, i3);
            }
            String string = byteArrayOutputStream.toString("UTF-8");
            return (string.contains("Error") || string.contains("Exception") || string.contains("does not exist") || string.contains("Permission Denial") || string.contains("not found")) ? false : true;
        } catch (Throwable unused) {
            return false;
        }
    }

    public static boolean b(AccessibilityNodeInfo accessibilityNodeInfo) {
        ArrayList arrayList = new ArrayList();
        for (int i2 = 0; accessibilityNodeInfo != null && i2 <= 4 && arrayList.size() < 3; i2++) {
            List<AccessibilityNodeInfo.AccessibilityAction> actionList = accessibilityNodeInfo.getActionList();
            if (actionList != null) {
                Iterator<AccessibilityNodeInfo.AccessibilityAction> it = actionList.iterator();
                while (it.hasNext()) {
                    if (it.next().getId() == 16) {
                        if (!accessibilityNodeInfo.isEnabled() || !accessibilityNodeInfo.isVisibleToUser()) {
                            break;
                        }
                        arrayList.add(accessibilityNodeInfo);
                        break;
                    }
                }
            }
            accessibilityNodeInfo = accessibilityNodeInfo.getParent();
        }
        Iterator it2 = arrayList.iterator();
        while (it2.hasNext()) {
            try {
                if (((AccessibilityNodeInfo) it2.next()).performAction(16)) {
                    return true;
                }
            } catch (Throwable unused) {
            }
        }
        return false;
    }

    public static int[] c(UiAutomation uiAutomation, C1170uh c1170uh, AccessibilityNodeInfo accessibilityNodeInfo, String str, String str2) {
        Rect rect = new Rect();
        accessibilityNodeInfo.getBoundsInScreen(rect);
        int[] iArr = {rect.centerX(), rect.centerY()};
        if (accessibilityNodeInfo.isChecked()) {
            return iArr;
        }
        int i2 = 0;
        while (i2 < 2) {
            if (i2 != 0 || !b(accessibilityNodeInfo)) {
                n(uiAutomation, iArr[0], iArr[1]);
            }
            SystemClock.sleep(i2 == 0 ? 1200L : 1500L);
            e(uiAutomation, str, str2);
            C1124th c1124thM = m(c1170uh);
            accessibilityNodeInfo = c1124thM == null ? null : c1124thM.a;
            if (accessibilityNodeInfo == null) {
                if (k == 0) {
                    return null;
                }
                return iArr;
            }
            if (accessibilityNodeInfo.isChecked()) {
                return iArr;
            }
            accessibilityNodeInfo.getBoundsInScreen(rect);
            iArr[0] = rect.centerX();
            iArr[1] = rect.centerY();
            i2++;
        }
        return null;
    }

    public static int[] d(UiAutomation uiAutomation, C1170uh c1170uh, AccessibilityNodeInfo accessibilityNodeInfo, String str, String str2) {
        Rect rect = new Rect();
        accessibilityNodeInfo.getBoundsInScreen(rect);
        int[] iArr = {rect.centerX(), rect.centerY()};
        int iZ = z(accessibilityNodeInfo);
        if (iZ == 1) {
            C("HIDDEN row already");
            return iArr;
        }
        for (int i2 = 0; i2 < 3; i2++) {
            boolean zB = b(accessibilityNodeInfo);
            if (!zB || i2 > 0) {
                n(uiAutomation, iArr[0], iArr[1]);
            }
            SystemClock.sleep(1000L);
            C1124th c1124thL = l(e(uiAutomation, str, str2), c1170uh);
            if (c1124thL == null) {
                if (k == 0) {
                    return null;
                }
                return iArr;
            }
            int iZ2 = z(c1124thL.a);
            StringBuilder sb = new StringBuilder("HIDDEN row ");
            sb.append(iZ);
            sb.append(">");
            sb.append(iZ2);
            sb.append(" r");
            sb.append(i2);
            sb.append(zB ? " a" : " t");
            C(sb.toString());
            if (iZ2 == 1) {
                return iArr;
            }
            if (iZ2 == -1) {
                if (zB && i2 == 0) {
                    n(uiAutomation, iArr[0], iArr[1]);
                    SystemClock.sleep(600L);
                }
                return iArr;
            }
            accessibilityNodeInfo = c1124thL.a;
            accessibilityNodeInfo.getBoundsInScreen(rect);
            iArr[0] = rect.centerX();
            iArr[1] = rect.centerY();
        }
        return null;
    }

    public static ArrayList e(UiAutomation uiAutomation, String str, String str2) {
        List<AccessibilityWindowInfo> windows;
        AccessibilityNodeInfo root;
        ArrayList arrayList = new ArrayList();
        k = 0;
        l = new ArrayList();
        ArrayList<AccessibilityNodeInfo> arrayList2 = new ArrayList();
        try {
            int i2 = a;
            if (i2 > 0) {
                windows = null;
                try {
                    if (m == null) {
                        m = UiAutomation.class.getMethod("getWindowsOnAllDisplays", null);
                    }
                    SparseArray sparseArray = (SparseArray) m.invoke(uiAutomation, null);
                    if (sparseArray != null) {
                        windows = (List) sparseArray.get(i2);
                    }
                } catch (Throwable unused) {
                }
            } else {
                windows = uiAutomation.getWindows();
            }
            if (windows != null) {
                for (AccessibilityWindowInfo accessibilityWindowInfo : windows) {
                    if (accessibilityWindowInfo.getType() != 2 && (root = accessibilityWindowInfo.getRoot()) != null) {
                        arrayList2.add(root);
                    }
                }
            }
        } catch (Throwable unused2) {
        }
        if (arrayList2.isEmpty() && a == 0) {
            try {
                AccessibilityNodeInfo rootInActiveWindow = uiAutomation.getRootInActiveWindow();
                if (rootInActiveWindow != null) {
                    arrayList2.add(rootInActiveWindow);
                }
            } catch (Throwable unused3) {
            }
        }
        int[] iArr = {4000};
        for (AccessibilityNodeInfo accessibilityNodeInfo : arrayList2) {
            String string = accessibilityNodeInfo.getPackageName() == null ? BuildConfig.FLAVOR : accessibilityNodeInfo.getPackageName().toString();
            if (str == null || !string.equals(str)) {
                if (!string.equals("com.android.systemui") && (str2 == null || string.equals(str2))) {
                    k++;
                    M(accessibilityNodeInfo, arrayList, iArr);
                }
            }
        }
        return arrayList;
    }

    public static void f(AccessibilityNodeInfo accessibilityNodeInfo, ArrayList arrayList, int[] iArr) {
        if (accessibilityNodeInfo != null) {
            int i2 = iArr[0];
            if (i2 <= 0) {
                return;
            }
            iArr[0] = i2 - 1;
            CharSequence className = accessibilityNodeInfo.getClassName();
            String string = className == null ? BuildConfig.FLAVOR : className.toString();
            if (accessibilityNodeInfo.isCheckable() || string.endsWith("CheckBox") || string.endsWith("Switch") || string.endsWith("RadioButton") || string.endsWith("CompoundButton")) {
                arrayList.add(accessibilityNodeInfo);
            }
            int childCount = accessibilityNodeInfo.getChildCount();
            for (int i3 = 0; i3 < childCount; i3++) {
                f(accessibilityNodeInfo.getChild(i3), arrayList, iArr);
            }
        }
    }

    public static UiAutomation g() throws IllegalAccessException, NoSuchMethodException, InstantiationException, ClassNotFoundException, InvocationTargetException {
        Object obj;
        UiAutomation uiAutomation;
        HandlerThread handlerThread = new HandlerThread("hh-ui");
        handlerThread.start();
        Looper looper = handlerThread.getLooper();
        Class<?> cls = Class.forName("android.app.UiAutomationConnection");
        Class<?> cls2 = Class.forName("android.app.IUiAutomationConnection");
        Object objNewInstance = cls.getDeclaredConstructor(null).newInstance(null);
        try {
            Constructor declaredConstructor = UiAutomation.class.getDeclaredConstructor(Looper.class, cls2);
            declaredConstructor.setAccessible(true);
            uiAutomation = (UiAutomation) declaredConstructor.newInstance(looper, objNewInstance);
            obj = null;
        } catch (Throwable th) {
            obj = th;
            uiAutomation = null;
        }
        if (uiAutomation == null) {
            try {
                Class<?> cls3 = Class.forName("android.app.ActivityThread");
                Context context = (Context) cls3.getMethod("getSystemContext", null).invoke(cls3.getMethod("systemMain", null).invoke(null, null), null);
                Constructor declaredConstructor2 = UiAutomation.class.getDeclaredConstructor(Context.class, cls2);
                declaredConstructor2.setAccessible(true);
                uiAutomation = (UiAutomation) declaredConstructor2.newInstance(context, objNewInstance);
            } catch (Throwable th2) {
                if (obj == null) {
                    obj = th2;
                }
            }
        }
        if (uiAutomation == null) {
            throw new IllegalStateException("không dựng được UiAutomation: " + obj);
        }
        C("HIDDEN dbg ctor-ok");
        Method declaredMethod = UiAutomation.class.getDeclaredMethod("connect", null);
        declaredMethod.setAccessible(true);
        declaredMethod.invoke(uiAutomation, null);
        C("HIDDEN dbg connected");
        AccessibilityServiceInfo serviceInfo = (b || c || d) ? uiAutomation.getServiceInfo() : null;
        if (serviceInfo != null) {
            boolean z = b;
            if (z) {
                serviceInfo.eventTypes = -1;
            }
            int i2 = serviceInfo.flags;
            serviceInfo.flags = i2 | 18;
            if (z || d) {
                serviceInfo.flags = i2 | 82;
            }
            uiAutomation.setServiceInfo(serviceInfo);
            C("HIDDEN dbg info-set");
        }
        return uiAutomation;
    }

    public static String h(AccessibilityNodeInfo accessibilityNodeInfo) {
        for (int i2 = 0; i2 < 2 && accessibilityNodeInfo.getParent() != null; i2++) {
            accessibilityNodeInfo = accessibilityNodeInfo.getParent();
        }
        StringBuilder sb = new StringBuilder();
        k(accessibilityNodeInfo, sb, new int[]{14});
        return sb.toString().trim();
    }

    public static String i(UiAutomation uiAutomation) {
        try {
            if (m == null) {
                m = UiAutomation.class.getMethod("getWindowsOnAllDisplays", null);
            }
            SparseArray sparseArray = (SparseArray) m.invoke(uiAutomation, null);
            if (sparseArray == null) {
                return "wins=null";
            }
            StringBuilder sb = new StringBuilder("wins");
            for (int i2 = 0; i2 < sparseArray.size(); i2++) {
                List list = (List) sparseArray.valueAt(i2);
                sb.append(' ');
                sb.append(sparseArray.keyAt(i2));
                sb.append(':');
                sb.append(list == null ? 0 : list.size());
            }
            return sb.toString();
        } catch (Throwable th) {
            return "wins? ".concat(th.getClass().getSimpleName());
        }
    }

    public static String j(String str) {
        String strReplace = String.valueOf(str).replace('\n', ' ').replace("ERR", "err").replace("TAPPED", "tapped").replace("NOUI", "noui");
        return strReplace.length() > 400 ? strReplace.substring(0, 400) : strReplace;
    }

    public static void k(AccessibilityNodeInfo accessibilityNodeInfo, StringBuilder sb, int[] iArr) {
        if (accessibilityNodeInfo != null) {
            int i2 = iArr[0];
            if (i2 <= 0) {
                return;
            }
            iArr[0] = i2 - 1;
            CharSequence className = accessibilityNodeInfo.getClassName();
            String string = className == null ? "?" : className.toString();
            sb.append(string.substring(string.lastIndexOf(46) + 1));
            if (accessibilityNodeInfo.isCheckable()) {
                sb.append(accessibilityNodeInfo.isChecked() ? "[chk=1]" : "[chk=0]");
            }
            if (accessibilityNodeInfo.isClickable()) {
                sb.append("[clk]");
            }
            if (!accessibilityNodeInfo.isEnabled()) {
                sb.append("[dis]");
            }
            sb.append(' ');
            int childCount = accessibilityNodeInfo.getChildCount();
            for (int i3 = 0; i3 < childCount; i3++) {
                k(accessibilityNodeInfo.getChild(i3), sb, iArr);
            }
        }
    }

    public static C1124th l(ArrayList arrayList, C1170uh c1170uh) {
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            C1124th c1124th = (C1124th) it.next();
            if (c1170uh.h) {
                if (!c1124th.c.isEmpty() && c1170uh.u.matcher(c1124th.c).find()) {
                    return c1124th;
                }
            } else if (c1124th.d) {
                continue;
            } else {
                String strTrim = c1124th.b.trim();
                if (c1170uh.d ? c1170uh.u.matcher(strTrim).find() : c1170uh.u.matcher(strTrim).matches()) {
                    return c1124th;
                }
            }
        }
        return null;
    }

    public static C1124th m(C1170uh c1170uh) {
        for (AccessibilityNodeInfo accessibilityNodeInfo : l) {
            Pattern pattern = c1170uh.u;
            CharSequence text = accessibilityNodeInfo.getText();
            CharSequence contentDescription = accessibilityNodeInfo.getContentDescription();
            if ((text == null || !pattern.matcher(text).find()) && (contentDescription == null || !pattern.matcher(contentDescription).find())) {
                AccessibilityNodeInfo parent = accessibilityNodeInfo.getParent();
                for (int i2 = 0; parent != null && i2 < 3; i2++) {
                    ArrayList arrayList = new ArrayList();
                    int[] iArr = {0};
                    J(parent, arrayList, iArr, new int[]{60});
                    int i3 = iArr[0];
                    if (i3 > 1) {
                        break;
                    }
                    if (i3 == 1) {
                        Iterator it = arrayList.iterator();
                        while (it.hasNext()) {
                            if (pattern.matcher((String) it.next()).find()) {
                            }
                        }
                    }
                    parent = parent.getParent();
                }
            }
            C1124th c1124th = new C1124th();
            c1124th.a = accessibilityNodeInfo;
            c1124th.b = BuildConfig.FLAVOR;
            return c1124th;
        }
        return null;
    }

    public static void main(String[] strArr) {
        String str;
        if (Looper.getMainLooper() == null) {
            try {
                Looper.prepareMainLooper();
            } catch (Throwable unused) {
            }
        }
        int i2 = 0;
        try {
            A(strArr);
        } catch (Throwable th) {
            Throwable cause = th;
            while (i2 < 6 && cause.getCause() != null && cause.getCause() != cause) {
                cause = cause.getCause();
                i2++;
            }
            if (cause == th) {
                str = BuildConfig.FLAVOR;
            } else {
                str = " <- " + cause.getClass().getSimpleName() + ": " + String.valueOf(cause.getMessage()).replace('\n', ' ');
            }
            C("ERR " + th.getClass().getSimpleName() + ": " + String.valueOf(th.getMessage()).replace('\n', ' ') + str);
            i2 = 1;
        }
        System.out.flush();
        System.exit(i2);
    }

    public static boolean n(UiAutomation uiAutomation, int i2, int i3) {
        boolean z = false;
        try {
            long jUptimeMillis = SystemClock.uptimeMillis();
            float f2 = i2;
            float f3 = i3;
            MotionEvent motionEventObtain = MotionEvent.obtain(jUptimeMillis, jUptimeMillis, 0, f2, f3, 0);
            motionEventObtain.setSource(4098);
            F(motionEventObtain, a);
            boolean zInjectInputEvent = uiAutomation.injectInputEvent(motionEventObtain, true);
            motionEventObtain.recycle();
            SystemClock.sleep(70L);
            MotionEvent motionEventObtain2 = MotionEvent.obtain(jUptimeMillis, SystemClock.uptimeMillis(), 1, f2, f3, 0);
            motionEventObtain2.setSource(4098);
            F(motionEventObtain2, a);
            boolean zInjectInputEvent2 = uiAutomation.injectInputEvent(motionEventObtain2, true);
            motionEventObtain2.recycle();
            if (zInjectInputEvent && zInjectInputEvent2) {
                z = true;
            }
            if (a > 0) {
                C("HIDDEN tap " + zInjectInputEvent + " " + zInjectInputEvent2 + " @" + i2 + "," + i3);
            }
        } catch (Throwable unused) {
        }
        return z;
    }

    public static boolean o(AccessibilityNodeInfo accessibilityNodeInfo) {
        CharSequence className = accessibilityNodeInfo.getClassName();
        return className != null && className.toString().endsWith("RadioButton");
    }

    public static AccessibilityNodeInfo p(AccessibilityNodeInfo accessibilityNodeInfo) {
        for (int i2 = 0; accessibilityNodeInfo != null && i2 < 4 && (!accessibilityNodeInfo.isClickable() || !accessibilityNodeInfo.isEnabled()); i2++) {
            accessibilityNodeInfo = accessibilityNodeInfo.getParent();
        }
        if (accessibilityNodeInfo != null && accessibilityNodeInfo.isClickable() && accessibilityNodeInfo.isEnabled()) {
            return accessibilityNodeInfo;
        }
        return null;
    }

    public static void q(AccessibilityNodeInfo accessibilityNodeInfo, ArrayList arrayList, int[] iArr) {
        if (accessibilityNodeInfo != null) {
            int i2 = iArr[0];
            if (i2 <= 0) {
                return;
            }
            iArr[0] = i2 - 1;
            arrayList.add(accessibilityNodeInfo);
            int childCount = accessibilityNodeInfo.getChildCount();
            for (int i3 = 0; i3 < childCount; i3++) {
                q(accessibilityNodeInfo.getChild(i3), arrayList, iArr);
            }
        }
    }

    public static String r(AccessibilityNodeInfo accessibilityNodeInfo) {
        CharSequence text = accessibilityNodeInfo.getText();
        if (text == null || text.length() == 0) {
            text = accessibilityNodeInfo.getContentDescription();
        }
        return text == null ? BuildConfig.FLAVOR : text.toString().trim();
    }

    public static boolean s(UiAutomation uiAutomation, AccessibilityNodeInfo accessibilityNodeInfo) {
        boolean zPerformAction;
        try {
            zPerformAction = accessibilityNodeInfo.performAction(16);
        } catch (Throwable unused) {
            zPerformAction = false;
        }
        if (zPerformAction) {
            return true;
        }
        Rect rectT = t(accessibilityNodeInfo);
        return n(uiAutomation, rectT.centerX(), rectT.centerY());
    }

    public static Rect t(AccessibilityNodeInfo accessibilityNodeInfo) {
        Rect rect = new Rect();
        accessibilityNodeInfo.getBoundsInScreen(rect);
        return rect;
    }

    public static boolean u(String str) {
        if (str == null) {
            return false;
        }
        if (o) {
            return n;
        }
        try {
            Process processStart = new ProcessBuilder("sh", "-c", "logcat -d 2>/dev/null | grep -c -E '" + str.replace("'", BuildConfig.FLAVOR) + "'").redirectErrorStream(true).start();
            if (!processStart.waitFor(5L, TimeUnit.SECONDS)) {
                processStart.destroyForcibly();
                return false;
            }
            byte[] bArr = new byte[64];
            int i2 = processStart.getInputStream().read(bArr);
            return i2 > 0 && Integer.parseInt(new String(bArr, 0, i2).trim()) > 0;
        } catch (Throwable unused) {
            return false;
        }
    }

    public static boolean v(UiAutomation uiAutomation, String str) {
        if (str == null) {
            return false;
        }
        try {
            List<AccessibilityWindowInfo> windows = uiAutomation.getWindows();
            if (windows != null) {
                Iterator<AccessibilityWindowInfo> it = windows.iterator();
                while (it.hasNext()) {
                    AccessibilityNodeInfo root = it.next().getRoot();
                    if (root != null && root.getPackageName() != null && str.equals(root.getPackageName().toString())) {
                        return true;
                    }
                }
            }
        } catch (Throwable unused) {
        }
        return false;
    }

    public static void w(String str, String str2, int i2, ArrayList arrayList) {
        if (a(i2, str) || str2 == null) {
            return;
        }
        C("HIDDEN direct-open-failed via-app-info");
        if (a(i2, str2)) {
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                if (((C1170uh) it.next()).a.equals("BATROW")) {
                    return;
                }
            }
            arrayList.add(x("BATROW::once::Battery|Battery usage|Pin|M.{1,3}c s.{1,3} d.{1,3}ng pin|电池|耗电"));
        }
    }

    public static C1170uh x(String str) {
        String[] strArrSplit = str.split("::", 3);
        if (strArrSplit.length != 3) {
            throw new IllegalArgumentException("luật sai dạng: ".concat(str));
        }
        C1170uh c1170uh = new C1170uh();
        c1170uh.a = strArrSplit[0];
        for (String str2 : strArrSplit[1].split(",")) {
            String strTrim = str2.trim();
            if (strTrim.equals("done")) {
                c1170uh.b = true;
            } else if (strTrim.equals("once")) {
                c1170uh.c = true;
            } else if (strTrim.equals("find")) {
                c1170uh.d = true;
            } else if (strTrim.equals("radio")) {
                c1170uh.f = true;
            } else if (strTrim.equals("id")) {
                c1170uh.h = true;
            } else if (strTrim.equals("on")) {
                c1170uh.i = true;
            } else if (strTrim.equals("off")) {
                c1170uh.j = true;
            } else if (strTrim.equals("opt")) {
                c1170uh.k = true;
            } else if (strTrim.equals("gate")) {
                c1170uh.l = true;
            } else if (strTrim.equals("need")) {
                c1170uh.q = true;
            } else if (strTrim.equals("geo")) {
                c1170uh.r = true;
            } else if (strTrim.equals("sticky")) {
                c1170uh.m = true;
                c1170uh.c = true;
            }
        }
        c1170uh.u = Pattern.compile(strArrSplit[2], 66);
        return c1170uh;
    }

    /* JADX WARN: Code duplicated, block: B:50:0x00f1  */
    public static AccessibilityNodeInfo y(AccessibilityNodeInfo accessibilityNodeInfo, boolean z) {
        int i2 = 0;
        AccessibilityNodeInfo parent = accessibilityNodeInfo;
        for (int i3 = 0; parent != null && i3 <= 4; i3++) {
            ArrayList<AccessibilityNodeInfo> arrayList = new ArrayList();
            f(parent, arrayList, new int[]{60});
            if (arrayList.size() == 1) {
                return (AccessibilityNodeInfo) arrayList.get(0);
            }
            if (arrayList.size() > 1) {
                if (!z) {
                    return null;
                }
                Rect rect = new Rect();
                accessibilityNodeInfo.getBoundsInScreen(rect);
                if (rect.isEmpty()) {
                    return null;
                }
                ArrayList arrayList2 = new ArrayList();
                ArrayList arrayList3 = new ArrayList();
                for (AccessibilityNodeInfo accessibilityNodeInfo2 : arrayList) {
                    Rect rect2 = new Rect();
                    accessibilityNodeInfo2.getBoundsInScreen(rect2);
                    if (!rect2.isEmpty()) {
                        if (Math.abs(rect2.centerY() - rect.centerY()) <= Math.max(rect.height(), rect2.height())) {
                            arrayList2.add(accessibilityNodeInfo2);
                            arrayList3.add(rect2);
                        }
                    }
                }
                if (arrayList2.size() == 1) {
                    return (AccessibilityNodeInfo) arrayList2.get(0);
                }
                if (arrayList2.size() > 1) {
                    int i4 = -1;
                    for (int i5 = 0; i5 < arrayList3.size(); i5++) {
                        Rect rect3 = (Rect) arrayList3.get(i5);
                        int i6 = 0;
                        while (true) {
                            if (i6 >= arrayList3.size()) {
                                if (i4 < 0) {
                                    i4 = i5;
                                    break;
                                    break;
                                }
                                int iHeight = rect3.height() * rect3.width();
                                Rect rect4 = (Rect) arrayList3.get(i4);
                                if (iHeight >= rect4.height() * rect4.width()) {
                                    break;
                                }
                                i4 = i5;
                                break;
                            }
                            if (i6 != i5) {
                                Rect rect5 = (Rect) arrayList3.get(i6);
                                if (rect5.left > rect3.left || rect5.top > rect3.top || rect5.right < rect3.right || rect5.bottom < rect3.bottom) {
                                    break;
                                }
                            }
                            i6++;
                        }
                    }
                    if (i4 >= 0) {
                        return (AccessibilityNodeInfo) arrayList2.get(i4);
                    }
                }
                int i7 = Integer.MAX_VALUE;
                AccessibilityNodeInfo accessibilityNodeInfo3 = null;
                for (AccessibilityNodeInfo accessibilityNodeInfo4 : arrayList) {
                    Rect rect6 = new Rect();
                    accessibilityNodeInfo4.getBoundsInScreen(rect6);
                    if (!rect6.isEmpty()) {
                        int iAbs = Math.abs(rect6.centerY() - rect.centerY());
                        if (iAbs < i7) {
                            i2 = 1;
                            accessibilityNodeInfo3 = accessibilityNodeInfo4;
                            i7 = iAbs;
                        } else if (iAbs == i7) {
                            i2++;
                        }
                    }
                }
                if (accessibilityNodeInfo3 != null && i2 == 1 && i7 <= Math.max(rect.height(), 1) * 3) {
                    return accessibilityNodeInfo3;
                }
                StringBuilder sb = new StringBuilder();
                for (AccessibilityNodeInfo accessibilityNodeInfo5 : arrayList) {
                    Rect rect7 = new Rect();
                    accessibilityNodeInfo5.getBoundsInScreen(rect7);
                    sb.append(rect7.toShortString());
                    sb.append(' ');
                }
                C("HIDDEN geo-pick fail n=" + arrayList2.size() + " label=" + rect.toShortString() + " ctl=" + sb.toString().trim());
                return null;
            }
            parent = parent.getParent();
        }
        return null;
    }

    public static int z(AccessibilityNodeInfo accessibilityNodeInfo) {
        AccessibilityNodeInfo parent = accessibilityNodeInfo;
        loop0: for (int i2 = 0; parent != null && i2 <= 4; i2++) {
            List<AccessibilityNodeInfo.AccessibilityAction> actionList = parent.getActionList();
            if (actionList != null) {
                Iterator<AccessibilityNodeInfo.AccessibilityAction> it = actionList.iterator();
                while (it.hasNext()) {
                    if (it.next().getId() == 16) {
                        accessibilityNodeInfo = parent;
                        break loop0;
                    }
                }
            }
            parent = parent.getParent();
        }
        int[] iArr = {-1};
        D(accessibilityNodeInfo, iArr, new int[]{80});
        return iArr[0];
    }
}
