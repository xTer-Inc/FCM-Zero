package com.hh1059.hhtool;

import android.R;
import android.app.Notification;
import android.app.NotificationChannel;
import android.app.NotificationManager;
import android.app.Service;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.content.SharedPreferences;
import android.os.Build;
import android.os.Handler;
import android.os.IBinder;
import android.os.Looper;
import defpackage.AbstractC0023Cf;
import defpackage.AbstractC1379z5;
import defpackage.C0102Ld;
import defpackage.C0363cy;
import defpackage.C0458f1;
import defpackage.C0504g1;
import defpackage.C0828n5;
import defpackage.E7;
import defpackage.EnumC0878o9;
import defpackage.Ot;
import defpackage.RunnableC0367d1;
import defpackage.RunnableC0412e1;
import defpackage.RunnableC0503g0;
import defpackage.T6;
import defpackage.X8;
import java.util.List;
import java.util.Set;

/* JADX INFO: loaded from: classes.dex */
public final class AppHideWatchService extends Service {
    public static final /* synthetic */ int j = 0;
    public String b;
    public volatile boolean c;
    public volatile boolean d;
    public volatile boolean e;
    public volatile C0458f1 f;
    public final Handler a = new Handler(Looper.getMainLooper());
    public final Object g = new Object();
    public final RunnableC0412e1 h = new RunnableC0412e1(this, 0);
    public final RunnableC0412e1 i = new RunnableC0412e1(this, 1);

    public static final void a(AppHideWatchService appHideWatchService) {
        if (appHideWatchService.d) {
            return;
        }
        appHideWatchService.d = true;
        new Thread(new RunnableC0367d1(appHideWatchService, 1)).start();
    }

    public final Notification b(String str) {
        String strE;
        if (str != null) {
            strE = "Đang ẩn gỡ lỗi cho ".concat(str);
        } else {
            SharedPreferences sharedPreferences = getSharedPreferences("granter", 0);
            Set<String> set = C0828n5.a;
            Set<String> stringSet = sharedPreferences.getStringSet("apphide_apps", set);
            if (stringSet != null) {
                set = stringSet;
            }
            strE = AbstractC0023Cf.e("Theo dõi ", set.size(), " app đã chọn");
        }
        Notification notificationBuild = new Notification.Builder(this, "apphide").setSmallIcon(R.drawable.ic_lock_idle_lock).setContentTitle("HH Tool Pro: App khó tánh").setContentText(strE).setOngoing(true).build();
        X8.d(notificationBuild, "build(...)");
        return notificationBuild;
    }

    public final void c(String str) {
        String strI;
        Context applicationContext = getApplicationContext();
        synchronized (this.g) {
            if (this.c) {
                try {
                    X8.b(applicationContext);
                    strI = Ot.i(applicationContext, str);
                } catch (Throwable unused) {
                    strI = null;
                }
                this.a.post(new RunnableC0503g0(2, this, strI));
                X8.b(applicationContext);
                if (applicationContext.getSharedPreferences("granter", 0).getBoolean("apphide_on", false)) {
                    return;
                }
                this.a.post(new RunnableC0367d1(this, 0));
            }
        }
    }

    @Override // android.app.Service
    public final IBinder onBind(Intent intent) {
        return null;
    }

    @Override // android.app.Service
    public final void onDestroy() {
        this.c = false;
        this.a.removeCallbacks(this.i);
        this.a.removeCallbacks(this.h);
        try {
            C0458f1 c0458f1 = this.f;
            if (c0458f1 != null) {
                unregisterReceiver(c0458f1);
            }
        } catch (Throwable unused) {
        }
        this.f = null;
        AbstractC1379z5.d("apphide");
        this.e = false;
        super.onDestroy();
    }

    @Override // android.app.Service
    public final int onStartCommand(Intent intent, int i, int i2) {
        int i3 = 0;
        Object systemService = getSystemService("notification");
        X8.c(systemService, "null cannot be cast to non-null type android.app.NotificationManager");
        int i4 = Build.VERSION.SDK_INT;
        ((NotificationManager) systemService).createNotificationChannel(new NotificationChannel("apphide", "App khó tánh", 1));
        Notification notificationB = b(null);
        if (i4 >= 34) {
            startForeground(2077, notificationB, 1073741824);
        } else {
            startForeground(2077, notificationB);
        }
        if (License.a.j(this) != EnumC0878o9.a || !T6.d(this) || !Ot.b(this)) {
            stopSelf();
            return 2;
        }
        if (!this.c) {
            this.c = true;
            if (this.f == null) {
                C0458f1 c0458f1 = new C0458f1(this, i3);
                try {
                    IntentFilter intentFilter = new IntentFilter();
                    intentFilter.addAction("android.intent.action.SCREEN_ON");
                    intentFilter.addAction("android.intent.action.SCREEN_OFF");
                    if (i4 >= 33) {
                        registerReceiver(c0458f1, intentFilter, 4);
                    } else {
                        registerReceiver(c0458f1, intentFilter);
                    }
                    this.f = c0458f1;
                } catch (Throwable unused) {
                }
            }
        }
        if (!this.e) {
            List list = E7.a;
            Context applicationContext = getApplicationContext();
            X8.d(applicationContext, "getApplicationContext(...)");
            if (E7.b(applicationContext)) {
                this.e = true;
                Context applicationContext2 = getApplicationContext();
                C0102Ld c0102Ld = AbstractC1379z5.a;
                AbstractC1379z5.c("apphide", E7.a, new C0504g1(0, this, applicationContext2), null);
            }
        }
        this.a.removeCallbacks(this.i);
        this.a.post(this.i);
        return 1;
    }

    @Override // android.app.Service
    public final void onTaskRemoved(Intent intent) {
        super.onTaskRemoved(intent);
        try {
            Context applicationContext = getApplicationContext();
            X8.d(applicationContext, "getApplicationContext(...)");
            Ot.j(applicationContext);
        } catch (Throwable unused) {
        }
        if (getSharedPreferences("granter", 0).getBoolean("apphide_on", false)) {
            Set set = RestartReceiver.a;
            C0363cy.n(this, "apphide");
        }
    }
}
