package com.hh1059.hhtool;

import android.R;
import android.app.Notification;
import android.app.NotificationChannel;
import android.app.NotificationManager;
import android.app.Service;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.os.Build;
import android.os.Handler;
import android.os.IBinder;
import android.os.Looper;
import defpackage.AbstractC0604i9;
import defpackage.AbstractC1246wA;
import defpackage.AbstractC1379z5;
import defpackage.C0458f1;
import defpackage.C7;
import defpackage.EnumC0878o9;
import defpackage.F6;
import defpackage.RunnableC0595i0;
import defpackage.RunnableC1382z8;
import defpackage.T6;
import defpackage.Uv;
import defpackage.Wv;
import defpackage.X1;
import defpackage.X8;
import java.util.Collection;
import java.util.Iterator;

/* JADX INFO: loaded from: classes.dex */
public final class HH1059WatchService extends Service {
    public static final /* synthetic */ int m = 0;
    public volatile boolean b;
    public volatile boolean c;
    public volatile AbstractC0604i9 d;
    public volatile long e;
    public volatile boolean f;
    public volatile C0458f1 g;
    public volatile long j;
    public final Handler a = new Handler(Looper.getMainLooper());
    public final RunnableC1382z8 h = new RunnableC1382z8(this, 0);
    public final RunnableC1382z8 i = new RunnableC1382z8(this, 1);
    public volatile boolean k = true;
    public volatile String l = "?";

    public static final void a(HH1059WatchService hH1059WatchService) {
        Context applicationContext = hH1059WatchService.getApplicationContext();
        License license = License.a;
        X8.b(applicationContext);
        if (license.j(applicationContext) == EnumC0878o9.a) {
            long jCurrentTimeMillis = System.currentTimeMillis();
            if (jCurrentTimeMillis - hH1059WatchService.j > 5000) {
                hH1059WatchService.k = T6.d(applicationContext);
                hH1059WatchService.j = jCurrentTimeMillis;
            }
            if (hH1059WatchService.k) {
                C7 c7 = C7.a;
                boolean zH = C7.h(applicationContext);
                boolean zC = Wv.c(applicationContext);
                if (!zH && !zC) {
                    hH1059WatchService.e();
                    return;
                }
                F6 f6D = (zC || !C7.g(applicationContext)) ? hH1059WatchService.d() : null;
                String strP = zH ? c7.p(applicationContext, f6D, null) : null;
                if (zH) {
                    hH1059WatchService.b();
                }
                if (zC && f6D != null) {
                    String strD = C7.d(applicationContext, f6D);
                    boolean z = Wv.c(applicationContext) && strD != null && Wv.b(applicationContext).contains(strD);
                    if (z != Wv.d(applicationContext)) {
                        Wv.a(f6D, applicationContext, z);
                    }
                } else if (!zC && Wv.d(applicationContext) && f6D != null) {
                    Wv.e(applicationContext, f6D);
                }
                hH1059WatchService.f(strP);
                return;
            }
        }
        hH1059WatchService.e();
    }

    /* JADX WARN: Code duplicated, block: B:16:0x006b  */
    public final void b() {
        Long l;
        long jLongValue;
        Handler handler = this.a;
        RunnableC1382z8 runnableC1382z8 = this.h;
        handler.removeCallbacks(runnableC1382z8);
        C7 c7 = C7.a;
        long jCurrentTimeMillis = System.currentTimeMillis();
        Collection collectionValues = C7.c.values();
        X8.d(collectionValues, "<get-values>(...)");
        Iterator it = collectionValues.iterator();
        if (it.hasNext()) {
            Long l2 = (Long) it.next();
            X8.b(l2);
            Long lValueOf = Long.valueOf(5000 - (jCurrentTimeMillis - l2.longValue()));
            while (it.hasNext()) {
                Long l3 = (Long) it.next();
                X8.b(l3);
                Long lValueOf2 = Long.valueOf(5000 - (jCurrentTimeMillis - l3.longValue()));
                if (lValueOf.compareTo(lValueOf2) < 0) {
                    lValueOf = lValueOf2;
                }
            }
            l = lValueOf;
        } else {
            l = null;
        }
        if (l != null) {
            jLongValue = l.longValue();
            if (jLongValue < 0) {
                jLongValue = 0;
            }
        } else {
            jLongValue = 0;
        }
        if (jLongValue > 0) {
            handler.postDelayed(runnableC1382z8, jLongValue + 150);
        }
    }

    public final Notification c(String str) {
        Notification notificationBuild = new Notification.Builder(this, "hh_watch").setSmallIcon(R.drawable.ic_dialog_info).setContentTitle("HH Tool Pro").setContentText(str).build();
        X8.d(notificationBuild, "build(...)");
        return notificationBuild;
    }

    /* JADX WARN: Type inference failed for: r0v1, types: [F6, i9] */
    public final F6 d() {
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (this.d == null || jCurrentTimeMillis - this.e > 20000) {
            Context applicationContext = getApplicationContext();
            X8.d(applicationContext, "getApplicationContext(...)");
            this.d = (AbstractC0604i9) Uv.b(applicationContext);
            this.e = jCurrentTimeMillis;
        }
        return this.d;
    }

    public final void e() {
        this.b = false;
        try {
            C0458f1 c0458f1 = this.g;
            if (c0458f1 != null) {
                unregisterReceiver(c0458f1);
            }
        } catch (Throwable unused) {
        }
        this.g = null;
        AbstractC1379z5.d("hhwatch");
        this.f = false;
        Context applicationContext = getApplicationContext();
        try {
            C7 c7 = C7.a;
            X8.b(applicationContext);
            c7.s(applicationContext);
        } catch (Throwable unused2) {
        }
        try {
            F6 f6D = d();
            if (f6D != null) {
                X8.b(applicationContext);
                Wv.e(applicationContext, f6D);
            }
        } catch (Throwable unused3) {
        }
        this.a.post(new RunnableC0595i0(3, this));
    }

    public final void f(String str) {
        if (X8.a(str, this.l)) {
            return;
        }
        this.l = str;
        Context applicationContext = getApplicationContext();
        String strConcat = str != null ? "Đang ẩn cài đặt cho ".concat(str) : "Đang theo dõi app phía trước";
        try {
            Object systemService = applicationContext.getSystemService("notification");
            X8.c(systemService, "null cannot be cast to non-null type android.app.NotificationManager");
            ((NotificationManager) systemService).notify(10, c(strConcat));
        } catch (Throwable unused) {
        }
    }

    @Override // android.app.Service
    public final IBinder onBind(Intent intent) {
        return null;
    }

    @Override // android.app.Service
    public final void onDestroy() {
        this.b = false;
        this.a.removeCallbacks(this.i);
        this.a.removeCallbacks(this.h);
        try {
            C0458f1 c0458f1 = this.g;
            if (c0458f1 != null) {
                unregisterReceiver(c0458f1);
            }
        } catch (Throwable unused) {
        }
        this.g = null;
        AbstractC1379z5.d("hhwatch");
        this.f = false;
        AbstractC1246wA.a(false, null, new X1(getApplicationContext(), 5), 31);
        super.onDestroy();
    }

    @Override // android.app.Service
    public final int onStartCommand(Intent intent, int i, int i2) {
        Object systemService = getSystemService("notification");
        X8.c(systemService, "null cannot be cast to non-null type android.app.NotificationManager");
        ((NotificationManager) systemService).createNotificationChannel(new NotificationChannel("hh_watch", "Ẩn cài đặt / ép giao diện tối", 1));
        Notification notificationC = c("Đang theo dõi app phía trước");
        int i3 = Build.VERSION.SDK_INT;
        if (i3 >= 34) {
            startForeground(10, notificationC, 1073741824);
        } else {
            startForeground(10, notificationC);
        }
        if (License.a.j(this) != EnumC0878o9.a || !T6.d(this)) {
            stopSelf();
            return 2;
        }
        if (!this.b) {
            this.b = true;
            if (this.g == null) {
                C0458f1 c0458f1 = new C0458f1(this, 2);
                try {
                    IntentFilter intentFilter = new IntentFilter();
                    intentFilter.addAction("android.intent.action.SCREEN_ON");
                    intentFilter.addAction("android.intent.action.SCREEN_OFF");
                    if (i3 >= 33) {
                        registerReceiver(c0458f1, intentFilter, 4);
                    } else {
                        registerReceiver(c0458f1, intentFilter);
                    }
                    this.g = c0458f1;
                } catch (Throwable unused) {
                }
            }
            this.a.post(this.i);
        }
        return 1;
    }
}
