package com.hh1059.hhtool;

import android.R;
import android.app.Notification;
import android.app.NotificationChannel;
import android.app.NotificationManager;
import android.app.Service;
import android.content.Intent;
import android.os.Build;
import android.os.IBinder;
import defpackage.X8;

/* JADX INFO: loaded from: classes.dex */
public final class HH1059ServerService extends Service {
    public static final /* synthetic */ int a = 0;

    public final void a() {
        Object systemService = getSystemService("notification");
        X8.c(systemService, "null cannot be cast to non-null type android.app.NotificationManager");
        int i = Build.VERSION.SDK_INT;
        ((NotificationManager) systemService).createNotificationChannel(new NotificationChannel("srv", "Bật máy chủ shell", 1));
        Notification notificationBuild = new Notification.Builder(this, "srv").setSmallIcon(R.drawable.ic_dialog_info).setContentTitle("HH Tool Pro: đang bật lại máy chủ shell").build();
        X8.d(notificationBuild, "build(...)");
        if (i >= 34) {
            startForeground(7120, notificationBuild, 1073741824);
        } else {
            startForeground(7120, notificationBuild);
        }
    }

    @Override // android.app.Service
    public final IBinder onBind(Intent intent) {
        return null;
    }

    @Override // android.app.Service
    public final void onCreate() {
        super.onCreate();
        a();
    }

    @Override // android.app.Service
    public final int onStartCommand(Intent intent, int i, int i2) {
        a();
        return 2;
    }
}
