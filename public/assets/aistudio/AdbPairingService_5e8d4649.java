package com.hh1059.hhtool;

import android.R;
import android.app.Notification;
import android.app.NotificationChannel;
import android.app.NotificationManager;
import android.app.PendingIntent;
import android.app.RemoteInput;
import android.app.Service;
import android.content.Context;
import android.content.Intent;
import android.graphics.drawable.Icon;
import android.net.nsd.NsdManager;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.os.IBinder;
import android.os.Looper;
import android.os.SystemClock;
import android.provider.Settings;
import defpackage.AbstractC0023Cf;
import defpackage.AbstractC0059Gf;
import defpackage.AbstractC1246wA;
import defpackage.C0549h0;
import defpackage.C0777m0;
import defpackage.C0961q0;
import defpackage.Nw;
import defpackage.RunnableC1006r0;
import defpackage.X8;
import org.conscrypt.BuildConfig;

/* JADX INFO: loaded from: classes.dex */
public final class AdbPairingService extends Service {
    public static volatile boolean l;
    public NsdManager b;
    public C0961q0 c;
    public String d;
    public volatile String e;
    public volatile int f;
    public volatile boolean g;
    public long h;
    public boolean i;
    public final Handler a = new Handler(Looper.getMainLooper());
    public String j = BuildConfig.FLAVOR;
    public final RunnableC1006r0 k = new RunnableC1006r0(0, this);

    public static final void a(AdbPairingService adbPairingService) {
        if (adbPairingService.g) {
            return;
        }
        Notification notificationC = adbPairingService.c();
        CharSequence charSequence = notificationC.extras.getCharSequence("android.title");
        CharSequence charSequence2 = BuildConfig.FLAVOR;
        if (charSequence == null) {
            charSequence = BuildConfig.FLAVOR;
        }
        CharSequence charSequence3 = notificationC.extras.getCharSequence("android.text");
        if (charSequence3 != null) {
            charSequence2 = charSequence3;
        }
        StringBuilder sb = new StringBuilder();
        sb.append((Object) charSequence);
        sb.append((Object) charSequence2);
        String string = sb.toString();
        if (X8.a(string, adbPairingService.j)) {
            return;
        }
        adbPairingService.j = string;
        adbPairingService.e().notify(4107, notificationC);
    }

    public final Notification b(String str, boolean z, String str2) {
        Notification.Builder onlyAlertOnce = new Notification.Builder(this, "adb_pairing").setSmallIcon(R.drawable.ic_dialog_info).setContentTitle(str).setContentText(str2).setStyle(new Notification.BigTextStyle().bigText(str2)).setOngoing(true).setOnlyAlertOnce(true);
        X8.d(onlyAlertOnce, "setOnlyAlertOnce(...)");
        Intent intentAddFlags = new Intent(this, (Class<?>) PairOpenActivity.class).addFlags(268435456);
        X8.d(intentAddFlags, "addFlags(...)");
        PendingIntent activity = PendingIntent.getActivity(this, 1, intentAddFlags, 201326592);
        if (activity != null) {
            onlyAlertOnce.setContentIntent(activity);
        }
        if (z) {
            RemoteInput remoteInputBuild = new RemoteInput.Builder("six_digit_code").setLabel("Mã ghép nối 6 số").build();
            X8.d(remoteInputBuild, "build(...)");
            Intent action = new Intent(this, (Class<?>) AdbPairingService.class).setAction("com.hh1059.hhtool.PAIR_REPLY");
            X8.d(action, "setAction(...)");
            onlyAlertOnce.addAction(new Notification.Action.Builder(Icon.createWithResource(this, R.drawable.ic_menu_edit), "Nhập mã ghép nối", PendingIntent.getService(this, 900, action, (Build.VERSION.SDK_INT >= 31 ? 33554432 : 0) | 134217728)).addRemoteInput(remoteInputBuild).build());
        }
        Intent action2 = new Intent(this, (Class<?>) AdbPairingService.class).setAction("com.hh1059.hhtool.PAIR_STOP");
        X8.d(action2, "setAction(...)");
        onlyAlertOnce.addAction(new Notification.Action.Builder(Icon.createWithResource(this, R.drawable.ic_menu_close_clear_cancel), "Dừng", PendingIntent.getService(this, 901, action2, 201326592)).build());
        Notification notificationBuild = onlyAlertOnce.build();
        X8.d(notificationBuild, "build(...)");
        return notificationBuild;
    }

    public final Notification c() {
        int i = this.f;
        if (i > 0) {
            return b("HH Tool Pro • Ghép nối ADB", true, AbstractC0023Cf.e("Đã thấy cổng ", i, ". Bấm \"Nhập mã ghép nối\" rồi gõ mã 6 số đang hiện trong Cài đặt."));
        }
        try {
            if (Settings.Global.getInt(getContentResolver(), "adb_wifi_enabled", 0) != 1) {
                return b("HH Tool Pro • Ghép nối ADB", true, "Bật \"Gỡ lỗi không dây\" trong Tùy chọn nhà phát triển, rồi chọn \"Ghép nối thiết bị bằng mã ghép nối\".");
            }
        } catch (Throwable unused) {
        }
        return b("HH Tool Pro • Ghép nối ADB", true, "Chọn \"Ghép nối thiết bị bằng mã ghép nối\" trong Gỡ lỗi không dây, app sẽ tự thấy cổng.");
    }

    public final boolean d(Notification notification) {
        try {
            if (Build.VERSION.SDK_INT >= 29) {
                startForeground(4107, notification, 16);
            } else {
                startForeground(4107, notification);
            }
            return true;
        } catch (Throwable th) {
            Context applicationContext = getApplicationContext();
            X8.d(applicationContext, "getApplicationContext(...)");
            String message = th.getMessage();
            Nw.a(applicationContext, "Không bật được dịch vụ ghép nối nền: " + (message != null ? AbstractC0059Gf.M(80, message) : null));
            stopSelf();
            return false;
        }
    }

    public final NotificationManager e() {
        Object systemService = getSystemService("notification");
        X8.c(systemService, "null cannot be cast to non-null type android.app.NotificationManager");
        return (NotificationManager) systemService;
    }

    public final void f(String str, boolean z, String str2) {
        this.j = AbstractC0023Cf.g(str, str2);
        e().notify(4107, b(str, z, str2));
    }

    public final void g() {
        try {
            e().cancel(4107);
        } catch (Throwable unused) {
        }
        stopForeground(true);
        stopSelf();
    }

    public final void h() {
        if (this.c != null) {
            return;
        }
        Object systemService = getSystemService("servicediscovery");
        X8.c(systemService, "null cannot be cast to non-null type android.net.nsd.NsdManager");
        NsdManager nsdManager = (NsdManager) systemService;
        this.b = nsdManager;
        C0961q0 c0961q0 = new C0961q0(this);
        this.c = c0961q0;
        try {
            nsdManager.discoverServices("_adb-tls-pairing._tcp", 1, c0961q0);
        } catch (Throwable unused) {
            this.c = null;
        }
    }

    @Override // android.app.Service
    public final IBinder onBind(Intent intent) {
        return null;
    }

    @Override // android.app.Service
    public final void onCreate() {
        boolean zE;
        super.onCreate();
        l = true;
        this.h = SystemClock.elapsedRealtime();
        e().createNotificationChannel(new NotificationChannel("adb_pairing", "Ghép nối ADB", 4));
        try {
            C0549h0 c0549h0 = C0549h0.a;
            Context applicationContext = getApplicationContext();
            X8.d(applicationContext, "getApplicationContext(...)");
            zE = c0549h0.e(applicationContext);
        } catch (Throwable unused) {
            zE = false;
        }
        this.i = zE;
    }

    @Override // android.app.Service
    public final void onDestroy() {
        l = false;
        this.a.removeCallbacksAndMessages(null);
        C0961q0 c0961q0 = this.c;
        if (c0961q0 != null) {
            this.c = null;
            try {
                NsdManager nsdManager = this.b;
                if (nsdManager != null) {
                    nsdManager.stopServiceDiscovery(c0961q0);
                }
            } catch (Throwable unused) {
            }
        }
        super.onDestroy();
    }

    /* JADX WARN: Code duplicated, block: B:52:0x00c7 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:53:0x00c8  */
    @Override // android.app.Service
    public final int onStartCommand(Intent intent, int i, int i2) {
        CharSequence charSequence;
        String action = intent != null ? intent.getAction() : null;
        if (action != null) {
            int iHashCode = action.hashCode();
            if (iHashCode != -442068259) {
                if (iHashCode == 1371257231 && action.equals("com.hh1059.hhtool.PAIR_STOP")) {
                    g();
                    return 2;
                }
            } else if (action.equals("com.hh1059.hhtool.PAIR_REPLY")) {
                if (!d(c())) {
                    return 2;
                }
                h();
                Bundle resultsFromIntent = RemoteInput.getResultsFromIntent(intent);
                String string = (resultsFromIntent == null || (charSequence = resultsFromIntent.getCharSequence("six_digit_code")) == null) ? null : charSequence.toString();
                if (string == null) {
                    string = BuildConfig.FLAVOR;
                }
                StringBuilder sb = new StringBuilder();
                int length = string.length();
                for (int i3 = 0; i3 < length; i3++) {
                    char cCharAt = string.charAt(i3);
                    if (Character.isDigit(cCharAt)) {
                        sb.append(cCharAt);
                    }
                }
                String string2 = sb.toString();
                X8.d(string2, "toString(...)");
                if (string2.length() != 6) {
                    f("HH Tool Pro • Ghép nối ADB", true, "Mã phải đúng 6 số. Nhập lại.");
                } else {
                    String str = this.e;
                    int i4 = this.f;
                    if (str == null || i4 <= 0) {
                        f("HH Tool Pro • Ghép nối ADB", true, "Chưa thấy cổng ghép nối. Mở \"Ghép nối thiết bị bằng mã ghép nối\" trong Cài đặt, đợi vài giây rồi nhập lại.");
                    } else if (!this.g) {
                        this.g = true;
                        f("HH Tool Pro • Ghép nối ADB", false, "Đang ghép nối…");
                        AbstractC1246wA.a(false, null, new C0777m0(getApplicationContext(), str, i4, string2, this, 0), 31);
                    }
                }
            }
            if (!d(c())) {
                return 2;
            }
            h();
            this.a.removeCallbacks(this.k);
            this.a.postDelayed(this.k, 4000L);
        } else {
            if (!d(c())) {
                return 2;
            }
            h();
            this.a.removeCallbacks(this.k);
            this.a.postDelayed(this.k, 4000L);
        }
        return 2;
    }
}
