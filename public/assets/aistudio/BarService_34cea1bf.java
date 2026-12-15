package com.hh1059.hhtool;

import android.R;
import android.app.Notification;
import android.app.NotificationChannel;
import android.app.NotificationManager;
import android.app.Service;
import android.app.usage.UsageEvents;
import android.app.usage.UsageStatsManager;
import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.content.pm.ApplicationInfo;
import android.content.res.Configuration;
import android.os.Build;
import android.os.Handler;
import android.os.IBinder;
import android.os.Looper;
import android.provider.Settings;
import android.util.DisplayMetrics;
import android.view.View;
import android.view.WindowManager;
import defpackage.AbstractC0059Gf;
import defpackage.AbstractC0755lf;
import defpackage.AbstractC1246wA;
import defpackage.AbstractC1379z5;
import defpackage.C0102Ld;
import defpackage.C0363cy;
import defpackage.C0456f;
import defpackage.Cz;
import defpackage.E7;
import defpackage.EnumC0878o9;
import defpackage.I2;
import defpackage.RunnableC0231a2;
import defpackage.RunnableC0283b8;
import defpackage.T6;
import defpackage.U1;
import defpackage.V1;
import defpackage.V6;
import defpackage.W1;
import defpackage.Wt;
import defpackage.X8;
import defpackage.Y1;
import defpackage.Z1;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import org.conscrypt.BuildConfig;

/* JADX INFO: loaded from: classes.dex */
public final class BarService extends Service {
    public static volatile BarService o;
    public WindowManager b;
    public W1 c;
    public volatile boolean e;
    public volatile boolean f;
    public volatile boolean i;
    public volatile boolean j;
    public long k;
    public volatile String l;
    public final Handler a = new Handler(Looper.getMainLooper());
    public final ArrayList d = new ArrayList();
    public final RunnableC0231a2 g = new RunnableC0231a2(this, 0);
    public final Set h = AbstractC0755lf.e("com.google.android.youtube", "app.revanced.android.youtube", "com.vanced.android.youtube", "com.netflix.mediaclient", "tv.twitch.android.app", "com.google.android.apps.youtube.unplugged", "com.disney.disneyplus", "com.amazon.avod.thirdpartyclient", "com.zhiliaoapp.musically", "com.ss.android.ugc.trill", "com.facebook.katana", "com.facebook.lite", "org.videolan.vlc", "com.mxtech.videoplayer.ad", "com.mxtech.videoplayer.pro", "com.xiaomi.mimobile.player", "com.miui.videoplayer", "com.miui.video", "com.android.chrome", "com.vng.zingtv", "com.fptplay.mobile");
    public final HashMap m = new HashMap();
    public final RunnableC0231a2 n = new RunnableC0231a2(this, 1);

    public static final void a(BarService barService, View view, String str) {
        int i = 0;
        SharedPreferences sharedPreferences = barService.getSharedPreferences("granter", 0);
        String strConcat = "g_".concat(str);
        V6 v6 = V6.a;
        String string = sharedPreferences.getString(strConcat, V6.e(str));
        if (string == null) {
            string = "none";
        }
        if (string.equals("none")) {
            return;
        }
        view.performHapticFeedback(0);
        AbstractC1246wA.a(false, null, new Z1(i, barService, string), 31);
    }

    /* JADX WARN: Code duplicated, block: B:13:0x002a  */
    /* JADX WARN: Code duplicated, block: B:31:0x008f  */
    /* JADX WARN: Code duplicated, block: B:32:0x0091  */
    /* JADX WARN: Code duplicated, block: B:34:0x0094  */
    /* JADX WARN: Code duplicated, block: B:37:0x009d  */
    /* JADX WARN: Code duplicated, block: B:41:0x00b9 A[Catch: all -> 0x00bf, TRY_LEAVE, TryCatch #1 {all -> 0x00bf, blocks: (B:39:0x00a5, B:41:0x00b9), top: B:60:0x00a5 }] */
    /* JADX WARN: Code duplicated, block: B:49:0x00d0 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:58:0x0070 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:60:0x00a5 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    public static final void b(BarService barService) {
        boolean z;
        HashMap map;
        Object objValueOf;
        boolean z2;
        DisplayMetrics displayMetrics;
        boolean z3 = true;
        if (barService.i) {
            SharedPreferences sharedPreferences = barService.getSharedPreferences("granter", 0);
            if (sharedPreferences.getBoolean("bar_smart_hide", true)) {
                String str = barService.l;
                if (str == null) {
                    z3 = barService.f;
                } else if (str.equals(barService.getPackageName())) {
                    z3 = false;
                } else {
                    String str2 = BuildConfig.FLAVOR;
                    String string = sharedPreferences.getString("bar_hide_apps", BuildConfig.FLAVOR);
                    if (string != null) {
                        str2 = string;
                    }
                    if (str2.length() > 0) {
                        List listE = AbstractC0059Gf.E(str2, new char[]{','});
                        if (listE.isEmpty()) {
                            try {
                                displayMetrics = new DisplayMetrics();
                                Object systemService = barService.getSystemService("window");
                                X8.c(systemService, "null cannot be cast to non-null type android.view.WindowManager");
                                ((WindowManager) systemService).getDefaultDisplay().getRealMetrics(displayMetrics);
                                if (displayMetrics.widthPixels > displayMetrics.heightPixels) {
                                    z = true;
                                } else {
                                    z = false;
                                }
                            } catch (Throwable unused) {
                            }
                            if (z || !sharedPreferences.getBoolean("bar_hide_landscape", false)) {
                                map = barService.m;
                                objValueOf = map.get(str);
                                if (objValueOf == null) {
                                    try {
                                        ApplicationInfo applicationInfo = barService.getPackageManager().getApplicationInfo(str, 0);
                                        X8.d(applicationInfo, "getApplicationInfo(...)");
                                        z2 = (applicationInfo.flags & 33554432) == 0 || applicationInfo.category == 0;
                                    } catch (Throwable unused2) {
                                    }
                                    objValueOf = Boolean.valueOf(z2);
                                    map.put(str, objValueOf);
                                }
                                if (!((Boolean) objValueOf).booleanValue() && (!z || !barService.h.contains(str))) {
                                    z3 = false;
                                }
                            }
                        } else {
                            Iterator it = listE.iterator();
                            while (true) {
                                if (!it.hasNext()) {
                                    displayMetrics = new DisplayMetrics();
                                    Object systemService2 = barService.getSystemService("window");
                                    X8.c(systemService2, "null cannot be cast to non-null type android.view.WindowManager");
                                    ((WindowManager) systemService2).getDefaultDisplay().getRealMetrics(displayMetrics);
                                    if (displayMetrics.widthPixels > displayMetrics.heightPixels) {
                                        z = true;
                                    } else {
                                        z = false;
                                    }
                                    if (z) {
                                        map = barService.m;
                                        objValueOf = map.get(str);
                                        if (objValueOf == null) {
                                            ApplicationInfo applicationInfo2 = barService.getPackageManager().getApplicationInfo(str, 0);
                                            X8.d(applicationInfo2, "getApplicationInfo(...)");
                                            if ((applicationInfo2.flags & 33554432) == 0) {
                                            }
                                            objValueOf = Boolean.valueOf(z2);
                                            map.put(str, objValueOf);
                                        }
                                        if (!((Boolean) objValueOf).booleanValue()) {
                                            z3 = false;
                                        }
                                    } else {
                                        map = barService.m;
                                        objValueOf = map.get(str);
                                        if (objValueOf == null) {
                                            ApplicationInfo applicationInfo3 = barService.getPackageManager().getApplicationInfo(str, 0);
                                            X8.d(applicationInfo3, "getApplicationInfo(...)");
                                            if ((applicationInfo3.flags & 33554432) == 0) {
                                            }
                                            objValueOf = Boolean.valueOf(z2);
                                            map.put(str, objValueOf);
                                        }
                                        if (!((Boolean) objValueOf).booleanValue()) {
                                            z3 = false;
                                        }
                                    }
                                } else if (X8.a(AbstractC0059Gf.N((String) it.next()).toString(), str)) {
                                }
                            }
                        }
                    } else {
                        displayMetrics = new DisplayMetrics();
                        Object systemService3 = barService.getSystemService("window");
                        X8.c(systemService3, "null cannot be cast to non-null type android.view.WindowManager");
                        ((WindowManager) systemService3).getDefaultDisplay().getRealMetrics(displayMetrics);
                        if (displayMetrics.widthPixels > displayMetrics.heightPixels) {
                            z = true;
                        } else {
                            z = false;
                        }
                        if (z) {
                            map = barService.m;
                            objValueOf = map.get(str);
                            if (objValueOf == null) {
                                ApplicationInfo applicationInfo4 = barService.getPackageManager().getApplicationInfo(str, 0);
                                X8.d(applicationInfo4, "getApplicationInfo(...)");
                                if ((applicationInfo4.flags & 33554432) == 0) {
                                }
                                objValueOf = Boolean.valueOf(z2);
                                map.put(str, objValueOf);
                            }
                            if (!((Boolean) objValueOf).booleanValue()) {
                                z3 = false;
                            }
                        } else {
                            map = barService.m;
                            objValueOf = map.get(str);
                            if (objValueOf == null) {
                                ApplicationInfo applicationInfo5 = barService.getPackageManager().getApplicationInfo(str, 0);
                                X8.d(applicationInfo5, "getApplicationInfo(...)");
                                if ((applicationInfo5.flags & 33554432) == 0) {
                                }
                                objValueOf = Boolean.valueOf(z2);
                                map.put(str, objValueOf);
                            }
                            if (!((Boolean) objValueOf).booleanValue()) {
                                z3 = false;
                            }
                        }
                    }
                }
                if (z3 != barService.f) {
                    barService.a.post(new RunnableC0283b8(barService, z3, 6));
                }
            }
        }
    }

    public static final void c(BarService barService, View view) {
        barService.getClass();
        view.performHapticFeedback(0);
        AbstractC1246wA.a(false, null, new V1(barService, 2), 31);
    }

    public static final void d(BarService barService) {
        UsageStatsManager usageStatsManager = (UsageStatsManager) barService.getSystemService(UsageStatsManager.class);
        if (usageStatsManager == null) {
            return;
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        long j = barService.k;
        try {
            UsageEvents usageEventsQueryEvents = usageStatsManager.queryEvents(j == 0 ? jCurrentTimeMillis - 600000 : j - 3000, jCurrentTimeMillis);
            UsageEvents.Event event = new UsageEvents.Event();
            String packageName = barService.l;
            while (usageEventsQueryEvents.hasNextEvent()) {
                usageEventsQueryEvents.getNextEvent(event);
                int eventType = event.getEventType();
                if (eventType == 1) {
                    packageName = event.getPackageName();
                } else if (eventType == 2 && X8.a(packageName, event.getPackageName())) {
                    packageName = null;
                }
            }
            barService.k = jCurrentTimeMillis;
            barService.l = packageName;
        } catch (Throwable unused) {
        }
    }

    public final void e() {
        int i = (this.e || this.f) ? 4 : 0;
        W1 w1 = this.c;
        if (w1 != null) {
            w1.setVisibility(i);
        }
        Iterator it = this.d.iterator();
        while (it.hasNext()) {
            ((View) it.next()).setVisibility(i);
        }
    }

    public final int f(int i) {
        return (int) (i * getResources().getDisplayMetrics().density);
    }

    public final void g() {
        WindowManager windowManager;
        try {
            W1 w1 = this.c;
            if (w1 != null && (windowManager = this.b) != null) {
                windowManager.removeView(w1);
            }
        } catch (Throwable unused) {
        }
        this.c = null;
        ArrayList<View> arrayList = this.d;
        for (View view : arrayList) {
            try {
                WindowManager windowManager2 = this.b;
                if (windowManager2 != null) {
                    windowManager2.removeView(view);
                }
            } catch (Throwable unused2) {
            }
        }
        arrayList.clear();
    }

    public final void h() {
        int i = 1;
        int i2 = 0;
        int i3 = (this.e || this.f) ? 4 : 0;
        g();
        SharedPreferences sharedPreferences = getSharedPreferences("granter", 0);
        boolean z = sharedPreferences.getBoolean("cts_on", false);
        ArrayList arrayList = this.d;
        if (z) {
            SharedPreferences sharedPreferences2 = getSharedPreferences("granter", 0);
            int iB = Cz.b(sharedPreferences2.getInt("cts_w", 60), 24, 160);
            int iB2 = Cz.b(sharedPreferences2.getInt("cts_h", 24), 24, 240);
            int iB3 = Cz.b(sharedPreferences2.getInt("cts_y", 0), -40, 400);
            int i4 = sharedPreferences2.getInt("cts_side", 0);
            Object systemService = getSystemService("window");
            X8.c(systemService, "null cannot be cast to non-null type android.view.WindowManager");
            WindowManager windowManager = (WindowManager) systemService;
            this.b = windowManager;
            boolean[] zArr = {true, false};
            for (int i5 = 2; i2 < i5; i5 = 2) {
                boolean z2 = zArr[i2];
                if ((i4 != i || z2) && (i4 != i5 || !z2)) {
                    WindowManager.LayoutParams layoutParams = new WindowManager.LayoutParams(f(iB), f(iB2), 2038, 808, -3);
                    layoutParams.gravity = (z2 ? 3 : 5) | 80;
                    if (Build.VERSION.SDK_INT >= 30) {
                        layoutParams.setFitInsetsTypes(0);
                    }
                    layoutParams.y = f(iB3);
                    Y1 y1 = new Y1(this, this);
                    y1.setVisibility(i3);
                    try {
                        windowManager.addView(y1, layoutParams);
                        arrayList.add(y1);
                    } catch (Throwable unused) {
                    }
                    i = 1;
                }
                i2 += i;
            }
        }
        if (!sharedPreferences.getBoolean("bar_on", false)) {
            if (arrayList.isEmpty()) {
                stopSelf();
                return;
            }
            return;
        }
        int i6 = sharedPreferences.getInt("bar_w", 50);
        int i7 = sharedPreferences.getInt("bar_y", -2);
        int iMax = Math.max(24, Cz.b(sharedPreferences.getInt("bar_h", 5), 2, 24) + 16);
        int i8 = Build.VERSION.SDK_INT;
        WindowManager.LayoutParams layoutParams2 = new WindowManager.LayoutParams(f(i6), f(iMax), 2038, 40, -3);
        layoutParams2.gravity = 81;
        layoutParams2.flags |= 768;
        if (i8 >= 30) {
            layoutParams2.setFitInsetsTypes(0);
        }
        layoutParams2.y = f(i7);
        Object systemService2 = getSystemService("window");
        X8.c(systemService2, "null cannot be cast to non-null type android.view.WindowManager");
        WindowManager windowManager2 = (WindowManager) systemService2;
        W1 w1 = new W1(this, this);
        w1.setVisibility(i3);
        try {
            windowManager2.addView(w1, layoutParams2);
            this.b = windowManager2;
            this.c = w1;
        } catch (Throwable unused2) {
            stopSelf();
        }
    }

    @Override // android.app.Service
    public final IBinder onBind(Intent intent) {
        return null;
    }

    @Override // android.app.Service, android.content.ComponentCallbacks
    public final void onConfigurationChanged(Configuration configuration) {
        X8.e(configuration, "newConfig");
        super.onConfigurationChanged(configuration);
        if (this.i) {
            this.a.postDelayed(new U1(this, 0), 300L);
        }
    }

    @Override // android.app.Service
    public final void onCreate() {
        super.onCreate();
        o = this;
    }

    @Override // android.app.Service
    public final void onDestroy() {
        this.a.removeCallbacks(this.g);
        this.i = false;
        this.a.removeCallbacks(this.n);
        try {
            AbstractC1379z5.d("barsmart");
        } catch (Throwable unused) {
        }
        g();
        if (o == this) {
            o = null;
        }
        super.onDestroy();
    }

    @Override // android.app.Service
    public final int onStartCommand(Intent intent, int i, int i2) {
        int i3 = 2;
        Object systemService = getSystemService("notification");
        X8.c(systemService, "null cannot be cast to non-null type android.app.NotificationManager");
        int i4 = Build.VERSION.SDK_INT;
        ((NotificationManager) systemService).createNotificationChannel(new NotificationChannel("bar", "Thanh Gemini", 1));
        Notification notificationBuild = new Notification.Builder(this, "bar").setSmallIcon(R.drawable.ic_dialog_info).setContentTitle("HH Tool Pro: thanh cử chỉ đang bật").build();
        X8.d(notificationBuild, "build(...)");
        if (i4 >= 34) {
            startForeground(8, notificationBuild, 1073741824);
        } else {
            startForeground(8, notificationBuild);
        }
        if (License.a.j(this) != EnumC0878o9.a || !T6.d(this) || !Settings.canDrawOverlays(this)) {
            AbstractC1246wA.a(false, null, new V1(this, 5), 31);
            stopSelf();
            return 2;
        }
        SharedPreferences sharedPreferences = getSharedPreferences("granter", 0);
        X8.d(sharedPreferences, "getSharedPreferences(...)");
        if (!Wt.e(sharedPreferences)) {
            AbstractC1246wA.a(false, null, new V1(this, 6), 31);
            stopSelf();
            return 2;
        }
        if (this.c == null && this.d.isEmpty()) {
            h();
        }
        AbstractC1246wA.a(false, null, new V1(this, 7), 31);
        if (!this.i) {
            this.i = true;
            List list = E7.a;
            Context applicationContext = getApplicationContext();
            X8.d(applicationContext, "getApplicationContext(...)");
            if (E7.b(applicationContext)) {
                C0102Ld c0102Ld = AbstractC1379z5.a;
                AbstractC1379z5.c("barsmart", I2.b("am_focused_activity_changed"), new C0456f(i3, this), null);
            }
            this.a.post(this.n);
        }
        Set set = RestartReceiver.a;
        C0363cy.l(this);
        this.a.removeCallbacks(this.g);
        this.a.postDelayed(this.g, 300000L);
        return 1;
    }

    @Override // android.app.Service
    public final void onTaskRemoved(Intent intent) {
        super.onTaskRemoved(intent);
        SharedPreferences sharedPreferences = getSharedPreferences("granter", 0);
        X8.d(sharedPreferences, "getSharedPreferences(...)");
        if (Wt.e(sharedPreferences)) {
            Set set = RestartReceiver.a;
            C0363cy.n(this, "bar");
        }
    }
}
