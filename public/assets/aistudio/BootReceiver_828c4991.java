package com.hh1059.hhtool;

import android.R;
import android.app.Notification;
import android.app.NotificationChannel;
import android.app.NotificationManager;
import android.app.PendingIntent;
import android.app.job.JobInfo;
import android.app.job.JobScheduler;
import android.content.BroadcastReceiver;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Build;
import android.os.PowerManager;
import android.util.Log;
import defpackage.AbstractC0059Gf;
import defpackage.AbstractC0331cB;
import defpackage.AbstractC1184uv;
import defpackage.AbstractC1246wA;
import defpackage.C0213Yb;
import defpackage.C0828n5;
import defpackage.C7;
import defpackage.DI;
import defpackage.EnumC0878o9;
import defpackage.H2;
import defpackage.I2;
import defpackage.L7;
import defpackage.Qt;
import defpackage.Qv;
import defpackage.RunnableC0503g0;
import defpackage.T6;
import defpackage.Wt;
import defpackage.Wv;
import defpackage.X1;
import defpackage.X8;
import defpackage.YA;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Set;

/* JADX INFO: loaded from: classes.dex */
public final class BootReceiver extends BroadcastReceiver {
    public static final /* synthetic */ int a = 0;

    @Override // android.content.BroadcastReceiver
    public final void onReceive(Context context, Intent intent) {
        X8.e(context, "c");
        X8.e(intent, "i");
        String action = intent.getAction();
        if (X8.a(action, "android.intent.action.LOCKED_BOOT_COMPLETED")) {
            List list = BlockService.b;
            if (!DI.h(context) || C0213Yb.j(context, "ok_until") <= System.currentTimeMillis()) {
                return;
            }
            DI.m(context, true);
            return;
        }
        boolean zA = X8.a(action, "android.intent.action.MY_PACKAGE_REPLACED");
        try {
            if (C0213Yb.q(context)) {
                if (!C0213Yb.i(context, "block_on") && context.getSharedPreferences("granter", 0).getBoolean("block_on", false)) {
                    C0213Yb.n(context, "block_on", true);
                }
                SharedPreferences sharedPreferences = context.getSharedPreferences("granter", 0);
                BarService barService = BarService.o;
                X8.b(sharedPreferences);
                C0213Yb.n(context, "bar_on", Wt.e(sharedPreferences));
                C0213Yb.n(context, "xa_on", sharedPreferences.getBoolean("xa_redirect_on", false));
            }
        } catch (Throwable unused) {
        }
        SharedPreferences sharedPreferences2 = context.getSharedPreferences("granter", 0);
        AbstractC0331cB.a(context);
        if (License.a.j(context) == EnumC0878o9.a && T6.d(context)) {
            if (context.getSharedPreferences("granter", 0).getBoolean("devopts_hide", false)) {
                try {
                    AbstractC1184uv.a(context);
                } catch (Throwable th) {
                    Log.w("DevOptsHide", "reapply", th);
                }
            }
            if (context.getSharedPreferences("granter", 0).getBoolean("apphide_on", false)) {
                int i = AppHideWatchService.j;
                Qt.a(context);
            }
            BarService barService2 = BarService.o;
            X8.b(sharedPreferences2);
            if (Wt.e(sharedPreferences2)) {
                Wt.c(context);
            }
            List list2 = BlockService.b;
            if (DI.h(context)) {
                DI.r(context);
                if (!zA) {
                    try {
                        String lowerCase = (Build.BRAND + " " + Build.MANUFACTURER).toLowerCase(Locale.ROOT);
                        X8.d(lowerCase, "toLowerCase(...)");
                        List listC = I2.c("xiaomi", "redmi", "poco");
                        if (!listC.isEmpty()) {
                            Iterator it = listC.iterator();
                            while (it.hasNext()) {
                                if (AbstractC0059Gf.m(lowerCase, (String) it.next(), false)) {
                                    Object systemService = context.getSystemService("power");
                                    X8.c(systemService, "null cannot be cast to non-null type android.os.PowerManager");
                                    if (!((PowerManager) systemService).isIgnoringBatteryOptimizations(context.getPackageName())) {
                                        Object systemService2 = context.getSystemService("notification");
                                        X8.c(systemService2, "null cannot be cast to non-null type android.app.NotificationManager");
                                        NotificationManager notificationManager = (NotificationManager) systemService2;
                                        if (!notificationManager.areNotificationsEnabled()) {
                                            break;
                                        }
                                        notificationManager.createNotificationChannel(new NotificationChannel("block_alert", "Cảnh báo chống reset theme", 3));
                                        Notification notificationBuild = new Notification.Builder(context, "block_alert").setSmallIcon(R.drawable.ic_dialog_info).setContentTitle("Chống reset theme có thể bị hệ thống tắt").setContentText("Bấm để bật Tự khởi động / bỏ giới hạn pin cho HH Tool Pro.").setContentIntent(PendingIntent.getActivity(context, 9411, DI.a(context), 201326592)).setAutoCancel(true).build();
                                        X8.d(notificationBuild, "build(...)");
                                        notificationManager.notify(4210, notificationBuild);
                                        break;
                                    }
                                    break;
                                }
                            }
                        }
                    } catch (Throwable unused2) {
                    }
                }
                if (zA) {
                    List list3 = BlockService.b;
                    DI.n(context, "App vừa được cập nhật, đã bật lại dịch vụ");
                }
            }
            int i2 = HH1059WatchService.m;
            if (C7.h(context) || Wv.c(context)) {
                try {
                    context.startForegroundService(new Intent(context, (Class<?>) HH1059WatchService.class));
                } catch (Throwable unused3) {
                }
            }
            if (Build.VERSION.SDK_INT >= 33) {
                SharedPreferences sharedPreferences3 = context.getApplicationContext().getSharedPreferences("hh1059_core", 0);
                X8.d(sharedPreferences3, "getSharedPreferences(...)");
                Set<String> setF = C0828n5.a;
                Set<String> stringSet = sharedPreferences3.getStringSet("fw_blocked", setF);
                if (stringSet != null) {
                    setF = H2.F(stringSet);
                }
                if (!setF.isEmpty()) {
                    AbstractC1246wA.a(false, null, new X1(context.getApplicationContext(), 4), 31);
                }
            }
            int i3 = WatchdogJob.a;
            YA.b(context);
            L7 l7 = L7.a;
            if (L7.i(context)) {
                context.getApplicationContext().getSharedPreferences("granter", 0).edit().putInt("hh_autostart_tries", 0).apply();
                L7.v(context, 20000L);
                L7.c(context);
            }
            if (context.getSharedPreferences("granter", 0).getBoolean("ast_on", false)) {
                try {
                    Object systemService3 = context.getSystemService("jobscheduler");
                    X8.c(systemService3, "null cannot be cast to non-null type android.app.job.JobScheduler");
                    ((JobScheduler) systemService3).schedule(new JobInfo.Builder(7103, new ComponentName(context, (Class<?>) AssistantRebindJob.class)).setMinimumLatency(30000L).setOverrideDeadline(180000L).build());
                } catch (Throwable unused4) {
                }
            }
            if (sharedPreferences2.getBoolean("guard_on", false)) {
                int i4 = GuardJob.a;
                if (Qv.b(context)) {
                    new Thread(new RunnableC0503g0(5, context.getApplicationContext(), goAsync())).start();
                } else {
                    try {
                        context.startForegroundService(new Intent(context, (Class<?>) GuardService.class));
                    } catch (Throwable unused5) {
                    }
                }
            }
        }
    }
}
