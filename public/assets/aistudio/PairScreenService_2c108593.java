package com.hh1059.hhtool;

import android.R;
import android.app.Notification;
import android.app.NotificationChannel;
import android.app.NotificationManager;
import android.app.PendingIntent;
import android.app.Service;
import android.content.Context;
import android.content.Intent;
import android.hardware.display.VirtualDisplay;
import android.media.ImageReader;
import android.media.projection.MediaProjection;
import android.media.projection.MediaProjectionManager;
import android.net.nsd.NsdManager;
import android.net.nsd.NsdServiceInfo;
import android.os.Build;
import android.os.Handler;
import android.os.IBinder;
import android.os.Looper;
import android.os.PowerManager;
import android.util.DisplayMetrics;
import android.view.WindowManager;
import android.widget.LinearLayout;
import defpackage.AbstractC0023Cf;
import defpackage.AbstractC0059Gf;
import defpackage.AbstractC0870o1;
import defpackage.AbstractC1096sz;
import defpackage.AbstractC1246wA;
import defpackage.C0190Vc;
import defpackage.C0198Wc;
import defpackage.C0297bd;
import defpackage.C0342cd;
import defpackage.C0388dd;
import defpackage.C0433ed;
import defpackage.C0481ff;
import defpackage.C0549h0;
import defpackage.C1289x7;
import defpackage.H2;
import defpackage.Nw;
import defpackage.RunnableC0222Zc;
import defpackage.RunnableC0251ad;
import defpackage.X8;
import java.util.HashSet;

/* JADX INFO: loaded from: classes.dex */
public final class PairScreenService extends Service {
    public static volatile boolean j;
    public volatile boolean a;
    public MediaProjection b;
    public VirtualDisplay c;
    public ImageReader d;
    public C0433ed e;
    public PowerManager.WakeLock f;
    public volatile C0190Vc g;
    public final HashSet h = new HashSet();
    public final Handler i = new Handler(Looper.getMainLooper());

    public final void a(int i, Intent intent) {
        Object systemService = getSystemService("media_projection");
        X8.c(systemService, "null cannot be cast to non-null type android.media.projection.MediaProjectionManager");
        MediaProjection mediaProjection = ((MediaProjectionManager) systemService).getMediaProjection(i, intent);
        if (mediaProjection == null) {
            throw new IllegalStateException("không nhận được quyền ghi màn hình");
        }
        this.b = mediaProjection;
        mediaProjection.registerCallback(new C0297bd(this), this.i);
        DisplayMetrics displayMetrics = getResources().getDisplayMetrics();
        int i2 = displayMetrics.widthPixels;
        int i3 = displayMetrics.heightPixels;
        int iMin = (Math.min(i2, 720) / 2) * 2;
        long j2 = iMin;
        long j3 = i2;
        int i4 = (((int) ((((long) i3) * j2) / j3)) / 2) * 2;
        int i5 = (int) ((((long) displayMetrics.densityDpi) * j2) / j3);
        int i6 = i5 < 120 ? 120 : i5;
        ImageReader imageReaderNewInstance = ImageReader.newInstance(iMin, i4, 1, 2);
        X8.d(imageReaderNewInstance, "newInstance(...)");
        this.d = imageReaderNewInstance;
        this.c = mediaProjection.createVirtualDisplay("hh_pair", iMin, i4, i6, 16, imageReaderNewInstance.getSurface(), null, this.i);
        this.a = true;
        try {
            Object systemService2 = getSystemService("power");
            X8.c(systemService2, "null cannot be cast to non-null type android.os.PowerManager");
            PowerManager.WakeLock wakeLockNewWakeLock = ((PowerManager) systemService2).newWakeLock(1, "hhtool:pairscreen");
            wakeLockNewWakeLock.acquire(240000L);
            this.f = wakeLockNewWakeLock;
        } catch (Throwable unused) {
        }
        Object systemService3 = getSystemService("servicediscovery");
        X8.c(systemService3, "null cannot be cast to non-null type android.net.nsd.NsdManager");
        NsdManager nsdManager = (NsdManager) systemService3;
        C0433ed c0433ed = new C0433ed(this, nsdManager);
        this.e = c0433ed;
        try {
            nsdManager.discoverServices("_adb-tls-pairing._tcp", 1, c0433ed);
        } catch (Throwable unused2) {
            this.e = null;
        }
        AbstractC1246wA.a(false, "hh-pair-ocr", new C0342cd(this, imageReaderNewInstance, iMin, i4), 23);
    }

    public final void b(String str) {
        if (!this.a && this.b == null && !j) {
            stopSelf();
            return;
        }
        this.a = false;
        j = false;
        C0433ed c0433ed = this.e;
        if (c0433ed != null) {
            try {
                Object systemService = getSystemService("servicediscovery");
                X8.c(systemService, "null cannot be cast to non-null type android.net.nsd.NsdManager");
                ((NsdManager) systemService).stopServiceDiscovery(c0433ed);
            } catch (Throwable unused) {
            }
        }
        this.e = null;
        try {
            VirtualDisplay virtualDisplay = this.c;
            if (virtualDisplay != null) {
                virtualDisplay.release();
            }
        } catch (Throwable unused2) {
        }
        this.c = null;
        try {
            ImageReader imageReader = this.d;
            if (imageReader != null) {
                imageReader.close();
            }
        } catch (Throwable unused3) {
        }
        this.d = null;
        try {
            MediaProjection mediaProjection = this.b;
            if (mediaProjection != null) {
                mediaProjection.stop();
            }
        } catch (Throwable unused4) {
        }
        this.b = null;
        try {
            PowerManager.WakeLock wakeLock = this.f;
            if (wakeLock != null && wakeLock.isHeld()) {
                wakeLock.release();
            }
        } catch (Throwable unused5) {
        }
        this.f = null;
        if (str != null) {
            Nw.a(this, str);
        }
        stopForeground(true);
        stopSelf();
    }

    public final boolean c(C0198Wc c0198Wc) {
        String strX;
        C0190Vc c0190Vc = this.g;
        C0190Vc c0190Vc2 = (C0190Vc) c0198Wc.c;
        boolean zC = false;
        if (c0190Vc2 == null && (c0190Vc == null || !c0198Wc.a)) {
            return false;
        }
        for (C0190Vc c0190Vc3 : H2.k(AbstractC0870o1.c(new C0190Vc[]{c0190Vc, c0190Vc2}))) {
            String str = (String) c0190Vc3.a;
            int iIntValue = ((Number) c0190Vc3.b).intValue();
            if (this.h.add(((String) c0198Wc.b) + "@" + iIntValue)) {
                C0549h0 c0549h0 = C0549h0.a;
                Context applicationContext = getApplicationContext();
                X8.d(applicationContext, "getApplicationContext(...)");
                if (c0549h0.f(iIntValue, applicationContext, str, (String) c0198Wc.b)) {
                    Context applicationContext2 = getApplicationContext();
                    for (int i = 1; i < 5; i++) {
                        C0549h0 c0549h1 = C0549h0.a;
                        X8.b(applicationContext2);
                        zC = c0549h1.c(applicationContext2);
                        if (zC) {
                            break;
                        }
                        try {
                            Thread.sleep(1500L);
                        } catch (InterruptedException unused) {
                        }
                    }
                    X8.b(applicationContext2);
                    LinearLayout linearLayout = AbstractC1096sz.a;
                    if (linearLayout != null) {
                        AbstractC1096sz.a = null;
                        try {
                            Object systemService = applicationContext2.getSystemService("window");
                            X8.c(systemService, "null cannot be cast to non-null type android.view.WindowManager");
                            ((WindowManager) systemService).removeView(linearLayout);
                        } catch (Throwable unused2) {
                        }
                    }
                    if (zC) {
                        boolean z = C0481ff.a;
                        C0481ff.b(new C1289x7(applicationContext2, 11), applicationContext2, true);
                    }
                    if (zC) {
                        strX = "Ghép nối thành công ✅ Đã tự cấp quyền cho HH Tool Pro";
                    } else {
                        C0549h0 c0549h2 = C0549h0.a;
                        strX = AbstractC0023Cf.x("Đã ghép nối nhưng chưa kết nối được (", AbstractC0059Gf.M(80, C0549h0.c), "). Hãy bật công tắc Gỡ lỗi không dây rồi mở HH Tool Pro bấm KẾT NỐI ADB.");
                    }
                    Nw.a(applicationContext2, strX);
                    this.i.post(new RunnableC0222Zc(this, 1));
                    return true;
                }
                Context applicationContext3 = getApplicationContext();
                X8.d(applicationContext3, "getApplicationContext(...)");
                Nw.a(applicationContext3, "Đọc được mã " + ((String) c0198Wc.b) + ", cổng " + iIntValue + " (" + str + ") nhưng ghép nối lỗi: " + AbstractC0059Gf.M(120, C0549h0.c));
            }
        }
        return false;
    }

    public final void d(NsdManager nsdManager, NsdServiceInfo nsdServiceInfo, int i) {
        try {
            nsdManager.resolveService(nsdServiceInfo, new C0388dd(this, i, nsdManager, nsdServiceInfo));
        } catch (Throwable unused) {
            if (!this.a || i >= 8) {
                return;
            }
            this.i.postDelayed(new RunnableC0251ad(this, nsdManager, nsdServiceInfo, i, 0), 400L);
        }
    }

    @Override // android.app.Service
    public final IBinder onBind(Intent intent) {
        return null;
    }

    @Override // android.app.Service
    public final void onDestroy() {
        this.a = false;
        j = false;
        try {
            PowerManager.WakeLock wakeLock = this.f;
            if (wakeLock != null && wakeLock.isHeld()) {
                wakeLock.release();
            }
        } catch (Throwable unused) {
        }
        this.f = null;
        super.onDestroy();
    }

    @Override // android.app.Service
    public final int onStartCommand(Intent intent, int i, int i2) {
        if (X8.a(intent != null ? intent.getAction() : null, "com.hh1059.hhtool.PAIR_SCREEN_STOP")) {
            b("Đã dừng ghi màn hình");
            return 2;
        }
        if (j) {
            return 2;
        }
        int intExtra = intent != null ? intent.getIntExtra("rc", 0) : 0;
        Intent intent2 = intent != null ? (Intent) intent.getParcelableExtra("data") : null;
        if (intent2 == null) {
            stopSelf();
            return 2;
        }
        j = true;
        Object systemService = getSystemService("notification");
        X8.c(systemService, "null cannot be cast to non-null type android.app.NotificationManager");
        ((NotificationManager) systemService).createNotificationChannel(new NotificationChannel("pair_screen", "Đọc mã ghép nối", 2));
        Notification notificationBuild = new Notification.Builder(this, "pair_screen").setSmallIcon(R.drawable.ic_dialog_info).setContentTitle("HH Tool Pro đang đọc mã ghép nối").setContentText("Mở Gỡ lỗi không dây > Ghép nối bằng mã. Tự dừng sau 3 phút.").addAction(new Notification.Action.Builder(R.drawable.ic_delete, "Dừng", PendingIntent.getService(this, 0, new Intent(this, (Class<?>) PairScreenService.class).setAction("com.hh1059.hhtool.PAIR_SCREEN_STOP"), 201326592)).build()).setOngoing(true).build();
        X8.d(notificationBuild, "build(...)");
        if (Build.VERSION.SDK_INT >= 29) {
            startForeground(7, notificationBuild, 32);
        } else {
            startForeground(7, notificationBuild);
        }
        try {
            a(intExtra, intent2);
        } catch (Throwable th) {
            Nw.a(this, "Không bắt đầu ghi màn hình được: " + th.getMessage());
            b(null);
        }
        return 2;
    }
}
