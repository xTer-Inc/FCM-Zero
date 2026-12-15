package com.hh1059.hhtool;

import android.R;
import android.app.Notification;
import android.app.NotificationChannel;
import android.app.NotificationManager;
import android.app.Service;
import android.content.Context;
import android.content.Intent;
import android.os.Build;
import android.os.IBinder;
import defpackage.AbstractC0059Gf;
import defpackage.AbstractC0131Of;
import defpackage.AbstractC1379z5;
import defpackage.C0026Ci;
import defpackage.C0102Ld;
import defpackage.C0363cy;
import defpackage.C0504g1;
import defpackage.C1289x7;
import defpackage.H2;
import defpackage.X8;
import java.util.ArrayList;
import java.util.List;
import java.util.Set;

/* JADX INFO: loaded from: classes.dex */
public final class XaLogService extends Service {
    public static volatile boolean a;

    @Override // android.app.Service
    public final IBinder onBind(Intent intent) {
        return null;
    }

    @Override // android.app.Service
    public final void onCreate() {
        super.onCreate();
        a = true;
    }

    @Override // android.app.Service
    public final void onDestroy() {
        a = false;
        AbstractC1379z5.d("xa");
        try {
            C0026Ci c0026Ci = C0026Ci.a;
            if (C0026Ci.g(this) && C0026Ci.f(this)) {
                Set set = RestartReceiver.a;
                C0363cy.n(this, "xa");
            }
        } catch (Throwable unused) {
        }
        super.onDestroy();
    }

    @Override // android.app.Service
    public final int onStartCommand(Intent intent, int i, int i2) {
        Object systemService = getSystemService("notification");
        X8.c(systemService, "null cannot be cast to non-null type android.app.NotificationManager");
        int i3 = Build.VERSION.SDK_INT;
        ((NotificationManager) systemService).createNotificationChannel(new NotificationChannel("hh_xa_log", "Tiểu Ái → Gemini", 1));
        Notification notificationBuild = new Notification.Builder(this, "hh_xa_log").setContentTitle("Tiểu Ái → Gemini").setContentText("Đang theo dõi log để chuyển Tiểu Ái sang Gemini").setSmallIcon(R.drawable.ic_btn_speak_now).setOngoing(true).build();
        X8.d(notificationBuild, "build(...)");
        try {
            if (i3 >= 34) {
                startForeground(7311, notificationBuild, 1073741824);
            } else {
                startForeground(7311, notificationBuild);
            }
        } catch (Throwable unused) {
        }
        C0026Ci c0026Ci = C0026Ci.a;
        if (!C0026Ci.g(this) || !C0026Ci.f(this)) {
            stopSelf();
            return 2;
        }
        Context applicationContext = getApplicationContext();
        C0102Ld c0102Ld = AbstractC1379z5.a;
        X8.b(applicationContext);
        String strK = C0026Ci.k(C0026Ci.o(applicationContext));
        if (AbstractC0131Of.h(strK)) {
            strK = "am_wtf notification_enqueue notification_canceled";
        }
        List listE = AbstractC0059Gf.E(strK, new char[]{' '});
        ArrayList arrayList = new ArrayList();
        for (Object obj : listE) {
            if (((String) obj).length() > 0) {
                arrayList.add(obj);
            }
        }
        AbstractC1379z5.c("xa", H2.k(H2.u(arrayList, "notification_canceled")), new C1289x7(applicationContext, 16), new C0504g1(applicationContext, this));
        Set set = RestartReceiver.a;
        C0363cy.o(this);
        return 1;
    }

    @Override // android.app.Service
    public final void onTaskRemoved(Intent intent) {
        super.onTaskRemoved(intent);
        C0026Ci c0026Ci = C0026Ci.a;
        if (C0026Ci.g(this)) {
            Set set = RestartReceiver.a;
            C0363cy.n(this, "xa");
        }
    }
}
