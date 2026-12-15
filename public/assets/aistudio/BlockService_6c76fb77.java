package com.hh1059.hhtool;

import android.R;
import android.app.AlarmManager;
import android.app.Notification;
import android.app.NotificationChannel;
import android.app.NotificationManager;
import android.app.Service;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.os.Build;
import android.os.IBinder;
import defpackage.AbstractC0023Cf;
import defpackage.AbstractC0482fg;
import defpackage.C0026Ci;
import defpackage.C0213Yb;
import defpackage.C0363cy;
import defpackage.C0434ee;
import defpackage.C0458f1;
import defpackage.DI;
import defpackage.F2;
import defpackage.I2;
import defpackage.X8;
import java.util.Iterator;
import java.util.List;
import java.util.Set;

/* JADX INFO: loaded from: classes.dex */
public final class BlockService extends Service {
    public static final List b;
    public static final List c;
    public static volatile long d;
    public static volatile long e;
    public static volatile long f;
    public static volatile long g;
    public static volatile long h;
    public static volatile long i;
    public static volatile long j;
    public C0458f1 a;

    static {
        String str = AbstractC0482fg.a;
        b = I2.c("miui.intent.action.CLEAR_THEME_RUNTIME_DATA", AbstractC0023Cf.g(AbstractC0482fg.a, ".action.TRIAL_START_ACTIVITY"), "miui.intent.action.CHECK_THEME_UPDATE", "miui.intent.action.CHECK_TIME_UP");
        c = I2.c("android.intent.action.SCREEN_ON", "android.intent.action.SCREEN_OFF", "android.intent.action.TIME_TICK", "android.intent.action.USER_PRESENT");
    }

    @Override // android.app.Service
    public final IBinder onBind(Intent intent) {
        return null;
    }

    @Override // android.app.Service
    public final void onDestroy() {
        try {
            C0458f1 c0458f1 = this.a;
            if (c0458f1 != null) {
                unregisterReceiver(c0458f1);
            }
        } catch (Throwable unused) {
        }
        this.a = null;
        synchronized (C0434ee.a) {
            C0434ee.f = false;
            try {
                Process process = C0434ee.g;
                if (process != null) {
                    process.destroy();
                }
            } catch (Throwable unused2) {
            }
            C0434ee.g = null;
        }
        Context applicationContext = getApplicationContext();
        X8.b(applicationContext);
        if (DI.h(applicationContext)) {
            DI.n(applicationContext, "Dịch vụ bị dừng, đang hẹn khởi động lại");
            DI.q(applicationContext, "stopped");
            Set set = RestartReceiver.a;
            C0363cy.n(applicationContext, "block");
        } else {
            DI.q(applicationContext, "off");
            Set set2 = RestartReceiver.a;
            try {
                Object systemService = applicationContext.getSystemService("alarm");
                X8.c(systemService, "null cannot be cast to non-null type android.app.AlarmManager");
                ((AlarmManager) systemService).cancel(C0363cy.d(9, applicationContext, "block"));
            } catch (Throwable unused3) {
                F2.a.g("RestartReceiver", "cancelBlockKeepAlive #1");
            }
            DI.l(12, applicationContext, "restore", null);
        }
        super.onDestroy();
    }

    @Override // android.app.Service
    public final int onStartCommand(Intent intent, int i2, int i3) {
        int i4 = 1;
        Object systemService = getSystemService("notification");
        X8.c(systemService, "null cannot be cast to non-null type android.app.NotificationManager");
        int i5 = Build.VERSION.SDK_INT;
        ((NotificationManager) systemService).createNotificationChannel(new NotificationChannel("block", "Chống reset theme", 1));
        Notification notificationBuild = new Notification.Builder(this, "block").setSmallIcon(R.drawable.ic_dialog_info).setContentTitle("HH Tool Pro: đang bảo vệ theme").build();
        X8.d(notificationBuild, "build(...)");
        if (i5 >= 34) {
            startForeground(9, notificationBuild, 1073741824);
        } else {
            startForeground(9, notificationBuild);
        }
        if (!DI.h(this)) {
            stopSelf();
            return 2;
        }
        if (X8.a(intent != null ? intent.getAction() : null, "com.hh1059.hhtool.action.RESTART_BLOCK")) {
            DI.n(this, "Khởi động lại dịch vụ");
        }
        if (X8.a(intent != null ? intent.getStringExtra("why") : null, "shell")) {
            DI.n(this, "Máy chủ shell vừa dựng lại: khởi động lại dịch vụ 1 lần cho chắc");
        }
        if (X8.a(intent != null ? intent.getStringExtra("why") : null, "hb")) {
            DI.n(this, "Nhịp tim ngừng ~3 phút (bộ canh shell phát hiện): dựng lại dịch vụ");
        }
        Context applicationContext = getApplicationContext();
        Set set = RestartReceiver.a;
        X8.b(applicationContext);
        C0363cy.c(applicationContext);
        try {
            Object systemService2 = applicationContext.getSystemService("notification");
            X8.c(systemService2, "null cannot be cast to non-null type android.app.NotificationManager");
            ((NotificationManager) systemService2).cancel(4211);
            C0213Yb.o(applicationContext, "stopped_noti_at", 0L);
        } catch (Throwable unused) {
        }
        DI.q(applicationContext, "running");
        Set set2 = RestartReceiver.a;
        C0363cy.m(applicationContext);
        try {
            BroadcastReceiver broadcastReceiver = this.a;
            if (broadcastReceiver != null) {
                unregisterReceiver(broadcastReceiver);
            }
        } catch (Throwable unused2) {
        }
        this.a = null;
        C0458f1 c0458f1 = new C0458f1(this, i4);
        IntentFilter intentFilter = new IntentFilter();
        Iterator it = b.iterator();
        while (it.hasNext()) {
            intentFilter.addAction((String) it.next());
        }
        Iterator it2 = c.iterator();
        while (it2.hasNext()) {
            intentFilter.addAction((String) it2.next());
        }
        intentFilter.addAction("android.intent.action.CONFIGURATION_CHANGED");
        intentFilter.setPriority(1000);
        try {
            if (Build.VERSION.SDK_INT >= 33) {
                registerReceiver(c0458f1, intentFilter, 2);
            } else {
                registerReceiver(c0458f1, intentFilter);
            }
            this.a = c0458f1;
        } catch (Throwable th) {
            DI.n(this, "Không đăng ký được receiver: " + th.getMessage());
        }
        DI.t(applicationContext, 0L, true, 2);
        C0434ee.a.c(applicationContext);
        if (C0213Yb.q(applicationContext)) {
            DI.l(12, applicationContext, "verify", null);
            DI.k(applicationContext, "run", "bật bảo vệ", true);
            if (C0213Yb.i(applicationContext, "bar_on")) {
                Set set3 = RestartReceiver.a;
                C0363cy.h(applicationContext);
            }
            C0026Ci c0026Ci = C0026Ci.a;
            if (C0026Ci.d(applicationContext)) {
                Set set4 = RestartReceiver.a;
                C0363cy.i(applicationContext);
            }
        } else {
            DI.n(applicationContext, "Bật sớm khi máy chưa mở khoá");
        }
        return 1;
    }

    @Override // android.app.Service
    public final void onTaskRemoved(Intent intent) {
        super.onTaskRemoved(intent);
        if (DI.h(this)) {
            Set set = RestartReceiver.a;
            C0363cy.n(this, "block");
        }
    }
}
