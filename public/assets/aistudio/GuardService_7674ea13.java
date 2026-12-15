package com.hh1059.hhtool;

import android.R;
import android.app.Notification;
import android.app.NotificationChannel;
import android.app.NotificationManager;
import android.app.Service;
import android.content.Intent;
import android.os.Build;
import android.os.Handler;
import android.os.IBinder;
import android.os.Looper;
import android.provider.Settings;
import defpackage.C0784m7;
import defpackage.C1055s3;
import defpackage.EnumC0878o9;
import defpackage.RunnableC0876o7;
import defpackage.RunnableC1006r0;
import defpackage.T6;
import defpackage.X8;

/* JADX INFO: loaded from: classes.dex */
public final class GuardService extends Service {
    public static final /* synthetic */ int f = 0;
    public volatile boolean b;
    public C1055s3 e;
    public final Handler a = new Handler(Looper.getMainLooper());
    public final RunnableC0876o7 c = new RunnableC0876o7(this, 0);
    public final RunnableC1006r0 d = new RunnableC1006r0(7, this);

    @Override // android.app.Service
    public final IBinder onBind(Intent intent) {
        return null;
    }

    @Override // android.app.Service
    public final void onCreate() {
        super.onCreate();
        C1055s3 c1055s3 = new C1055s3(this, this.a);
        this.e = c1055s3;
        try {
            getContentResolver().registerContentObserver(Settings.System.getUriFor(C0784m7.a), false, c1055s3);
            getContentResolver().registerContentObserver(Settings.System.getUriFor("system_locales"), false, c1055s3);
        } catch (Throwable unused) {
        }
    }

    @Override // android.app.Service
    public final void onDestroy() {
        Handler handler = this.a;
        handler.removeCallbacks(this.c);
        handler.removeCallbacks(this.d);
        try {
            C1055s3 c1055s3 = this.e;
            if (c1055s3 != null) {
                getContentResolver().unregisterContentObserver(c1055s3);
            }
        } catch (Throwable unused) {
        }
        super.onDestroy();
    }

    @Override // android.app.Service
    public final int onStartCommand(Intent intent, int i, int i2) {
        Object systemService = getSystemService("notification");
        X8.c(systemService, "null cannot be cast to non-null type android.app.NotificationManager");
        ((NotificationManager) systemService).createNotificationChannel(new NotificationChannel("guard", "Giữ Millet + FCM", 1));
        Notification notificationBuild = new Notification.Builder(this, "guard").setSmallIcon(R.drawable.ic_dialog_info).setContentTitle("HH Tool Pro: đang giữ Millet + FCM").build();
        X8.d(notificationBuild, "build(...)");
        if (Build.VERSION.SDK_INT >= 34) {
            startForeground(7, notificationBuild, 1073741824);
        } else {
            startForeground(7, notificationBuild);
        }
        if (License.a.j(this) != EnumC0878o9.a) {
            stopSelf();
            return 2;
        }
        if (!T6.d(this)) {
            stopSelf();
            return 2;
        }
        Handler handler = this.a;
        RunnableC1006r0 runnableC1006r0 = this.d;
        handler.removeCallbacks(runnableC1006r0);
        handler.post(runnableC1006r0);
        RunnableC0876o7 runnableC0876o7 = this.c;
        handler.removeCallbacks(runnableC0876o7);
        handler.postDelayed(runnableC0876o7, 500L);
        return 1;
    }
}
