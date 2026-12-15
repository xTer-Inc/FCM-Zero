package com.hh1059.hhtool;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.os.Handler;
import android.os.Looper;
import android.os.SystemClock;
import android.os.UserManager;
import com.hh1059.hhtool.GuardKickReceiver;
import defpackage.AbstractC0059Gf;
import defpackage.AbstractC0078Ig;
import defpackage.AbstractC0294ba;
import defpackage.C0114Mg;
import defpackage.C0141Pg;
import defpackage.C0213Yb;
import defpackage.DI;
import defpackage.EnumC0878o9;
import defpackage.RunnableC0503g0;
import defpackage.T6;
import defpackage.X8;
import java.util.List;
import java.util.concurrent.atomic.AtomicBoolean;
import org.conscrypt.BuildConfig;

/* JADX INFO: loaded from: classes.dex */
public final class GuardKickReceiver extends BroadcastReceiver {
    public static final /* synthetic */ int a = 0;

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    public static void a(Context context, String str, String str2, boolean z) {
        boolean zIsUserUnlocked;
        int iHashCode = str.hashCode();
        EnumC0878o9 enumC0878o9 = EnumC0878o9.a;
        switch (iHashCode) {
            case -840442044:
                if (str.equals("unlock") && C0213Yb.q(context) && License.a.j(context) == enumC0878o9 && T6.d(context)) {
                    C0213Yb.l(context);
                    C0114Mg c0114Mg = C0114Mg.a;
                    C0114Mg.c = SystemClock.elapsedRealtime();
                    c0114Mg.p(context, z);
                    C0141Pg c0141Pg = C0141Pg.a;
                    C0141Pg.d(context, "kiểm tra khi mở khoá");
                    return;
                }
                return;
            case -819951495:
                if (str.equals("verify")) {
                    List list = BlockService.b;
                    if (DI.h(context)) {
                        if (License.a.j(context) == enumC0878o9 && T6.d(context)) {
                            C0213Yb.l(context);
                            return;
                        }
                        C0213Yb.g(context, "ok_until");
                        DI.n(context, "Bản quyền hoặc Tự khởi động/Pin không đạt: dừng dịch vụ");
                        DI.s(context);
                        DI.o(context, 0L);
                        return;
                    }
                    return;
                }
                return;
            case 98404:
                if (str.equals("cfg") && C0213Yb.q(context) && License.a.j(context) == enumC0878o9 && T6.d(context)) {
                    C0213Yb.l(context);
                    C0141Pg c0141Pg2 = C0141Pg.a;
                    C0141Pg.m(context);
                    return;
                }
                return;
            case 113291:
                if (!str.equals("run")) {
                    return;
                }
                break;
            case 3327407:
                if (str.equals("logs")) {
                    AtomicBoolean atomicBoolean = AbstractC0294ba.a;
                    if (str2.length() == 0) {
                        str2 = "nhịp 1 phút";
                    }
                    AbstractC0294ba.a(context, str2, z);
                    return;
                }
                return;
            case 107947501:
                if (str.equals("quick") && C0213Yb.q(context) && License.a.j(context) == enumC0878o9 && T6.d(context)) {
                    C0213Yb.l(context);
                    C0141Pg c0141Pg3 = C0141Pg.a;
                    if (str2.length() == 0) {
                        str2 = "kiểm tra định kỳ";
                    }
                    C0141Pg.d(context, str2);
                    return;
                }
                return;
            case 108404047:
                if (str.equals("reset")) {
                    List list2 = BlockService.b;
                    if (DI.h(context) && C0213Yb.q(context) && License.a.j(context) == enumC0878o9 && T6.d(context)) {
                        C0213Yb.l(context);
                        C0114Mg.a.k(context, str2);
                        return;
                    }
                    return;
                }
                return;
            case 109850348:
                if (!str.equals("sweep")) {
                    return;
                }
                break;
            case 552736587:
                if (str.equals("after_apply")) {
                    X8.e(context, "c");
                    try {
                        Object systemService = context.getSystemService("user");
                        X8.c(systemService, "null cannot be cast to non-null type android.os.UserManager");
                        zIsUserUnlocked = ((UserManager) systemService).isUserUnlocked();
                        break;
                    } catch (Throwable unused) {
                        zIsUserUnlocked = true;
                    }
                    if (zIsUserUnlocked && License.a.j(context) == enumC0878o9 && T6.d(context)) {
                        C0114Mg c0114Mg2 = C0114Mg.a;
                        String string = AbstractC0059Gf.N(AbstractC0059Gf.I(str2, '|', BuildConfig.FLAVOR)).toString();
                        if (string.length() == 0) {
                            string = "không rõ tên";
                        }
                        c0114Mg2.k(context, "theme '" + ((Object) string) + "' bị app Chủ đề gỡ ngay sau khi áp; tự áp lại");
                        return;
                    }
                    return;
                }
                return;
            case 1097519758:
                if (str.equals("restore")) {
                    List list3 = BlockService.b;
                    if (DI.h(context)) {
                        return;
                    }
                    AbstractC0078Ig.b(context);
                    return;
                }
                return;
            default:
                return;
        }
        List list4 = BlockService.b;
        if (DI.h(context) && C0213Yb.q(context) && License.a.j(context) == enumC0878o9 && T6.d(context)) {
            C0213Yb.l(context);
            if (str.equals("run")) {
                String str3 = AbstractC0078Ig.a;
                if (str2.length() == 0) {
                    str2 = "định kỳ";
                }
                AbstractC0078Ig.c(context, str2, z);
            } else {
                String str4 = AbstractC0078Ig.a;
                if (str2.length() == 0) {
                    str2 = null;
                }
                AbstractC0078Ig.e(context, str2, false);
            }
            C0114Mg.a.p(context, false);
        }
    }

    @Override // android.content.BroadcastReceiver
    public final void onReceive(Context context, Intent intent) {
        X8.e(context, "c");
        X8.e(intent, "i");
        final String stringExtra = intent.getStringExtra("kind");
        if (stringExtra == null) {
            return;
        }
        String stringExtra2 = intent.getStringExtra("reason");
        if (stringExtra2 == null) {
            stringExtra2 = BuildConfig.FLAVOR;
        }
        final String str = stringExtra2;
        final boolean booleanExtra = intent.getBooleanExtra("force", false);
        final Context applicationContext = context.getApplicationContext();
        final BroadcastReceiver.PendingResult pendingResultGoAsync = goAsync();
        final AtomicBoolean atomicBoolean = new AtomicBoolean(false);
        new Handler(Looper.getMainLooper()).postDelayed(new RunnableC0503g0(8, atomicBoolean, pendingResultGoAsync), 45000L);
        new Thread(new Runnable() { // from class: n7
            @Override // java.lang.Runnable
            public final void run() {
                Context context2 = applicationContext;
                boolean z = booleanExtra;
                BroadcastReceiver.PendingResult pendingResult = pendingResultGoAsync;
                int i = GuardKickReceiver.a;
                X8.e(this.a, "this$0");
                String str2 = stringExtra;
                X8.e(str2, "$kind");
                String str3 = str;
                X8.e(str3, "$reason");
                AtomicBoolean atomicBoolean2 = atomicBoolean;
                X8.e(atomicBoolean2, "$done");
                try {
                    X8.b(context2);
                    GuardKickReceiver.a(context2, str2, str3, z);
                    if (!atomicBoolean2.compareAndSet(false, true)) {
                        return;
                    }
                } catch (Throwable unused) {
                    if (!atomicBoolean2.compareAndSet(false, true)) {
                        return;
                    }
                }
                try {
                    pendingResult.finish();
                } catch (Throwable unused2) {
                }
            }
        }).start();
    }
}
