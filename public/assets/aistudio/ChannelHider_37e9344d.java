package com.hh1059.hhtool;

import android.app.NotificationChannel;
import android.app.NotificationManager;
import android.content.Context;
import android.os.IBinder;
import android.os.SystemClock;
import defpackage.AbstractC0023Cf;
import defpackage.AbstractC0059Gf;
import defpackage.AbstractC0870o1;
import defpackage.C0190Vc;
import defpackage.F6;
import defpackage.H2;
import defpackage.I2;
import defpackage.J2;
import defpackage.X8;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import org.conscrypt.BuildConfig;

/* JADX INFO: loaded from: classes.dex */
public final class ChannelHider {
    public static final List a = I2.c(new C0190Vc("apphide", "App khó tánh"), new C0190Vc("bar", "Thanh Gemini"), new C0190Vc("block", "Chống reset theme"), new C0190Vc("guard", "Giữ Millet + FCM"), new C0190Vc("hh_watch", "Ẩn cài đặt / ép giao diện tối"), new C0190Vc("voice", "Gọi Gemini bằng giọng nói"), new C0190Vc("hh_xa_log", "Tiểu Ái → Gemini"));
    public static volatile long b;

    public static String a(F6 f6, Context context, boolean z) {
        int i;
        X8.e(context, "ctx");
        c(context);
        try {
            i = context.getPackageManager().getApplicationInfo(context.getPackageName(), 0).uid;
        } catch (Throwable unused) {
            i = -1;
        }
        String packageCodePath = context.getPackageCodePath();
        String packageName = context.getPackageName();
        String str = z ? "hide" : "show";
        StringBuilder sbL = AbstractC0023Cf.l("CLASSPATH=", packageCodePath, " app_process /system/bin com.hh1059.hhtool.ChannelHider ", packageName, " ");
        sbL.append(i);
        sbL.append(" ");
        sbL.append(str);
        sbL.append(" 2>&1");
        String string = AbstractC0059Gf.N((String) f6.c(sbL.toString())).toString();
        int iD = d(context);
        String str2 = BuildConfig.FLAVOR;
        if (!z) {
            if (iD == 0) {
                return "✅ Đã hiện lại thông báo dịch vụ nền";
            }
            String str3 = (String) H2.s(AbstractC0059Gf.x(string));
            if (str3 != null) {
                str2 = str3;
            }
            return "⚠ Còn " + iD + " kênh đang ẩn. " + AbstractC0059Gf.M(160, str2);
        }
        List list = a;
        if (iD >= list.size()) {
            return "✅ Đã ẩn " + iD + "/" + list.size() + " thông báo dịch vụ nền";
        }
        if (iD <= 0) {
            String str4 = (String) H2.s(AbstractC0059Gf.x(string));
            if (str4 != null) {
                str2 = str4;
            }
            return "❌ Không ẩn được. ".concat(AbstractC0059Gf.M(160, str2));
        }
        int size = list.size();
        String str5 = (String) H2.s(AbstractC0059Gf.x(string));
        if (str5 != null) {
            str2 = str5;
        }
        return "⚠ Ẩn được " + iD + "/" + size + " kênh. " + AbstractC0059Gf.M(160, str2);
    }

    public static String b(Context context, F6 f6) {
        X8.e(context, "c");
        if (!context.getSharedPreferences("granter", 0).getBoolean("noti_auto_hide", true)) {
            return null;
        }
        c(context);
        if (d(context) >= a.size()) {
            return null;
        }
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        if (b != 0 && jElapsedRealtime - b < 60000) {
            return null;
        }
        b = jElapsedRealtime;
        try {
            return a(f6, context, true);
        } catch (Throwable unused) {
            return null;
        }
    }

    public static void c(Context context) {
        X8.e(context, "ctx");
        Object systemService = context.getSystemService("notification");
        X8.c(systemService, "null cannot be cast to non-null type android.app.NotificationManager");
        NotificationManager notificationManager = (NotificationManager) systemService;
        for (C0190Vc c0190Vc : a) {
            String str = (String) c0190Vc.a;
            String str2 = (String) c0190Vc.b;
            try {
                if (notificationManager.getNotificationChannel(str) == null) {
                    notificationManager.createNotificationChannel(new NotificationChannel(str, str2, 1));
                }
            } catch (Throwable unused) {
            }
        }
    }

    public static int d(Context context) {
        X8.e(context, "ctx");
        Object systemService = context.getSystemService("notification");
        X8.c(systemService, "null cannot be cast to non-null type android.app.NotificationManager");
        NotificationManager notificationManager = (NotificationManager) systemService;
        List list = a;
        int i = 0;
        if (!(list instanceof Collection) || !list.isEmpty()) {
            Iterator it = list.iterator();
            while (it.hasNext()) {
                try {
                    NotificationChannel notificationChannel = notificationManager.getNotificationChannel((String) ((C0190Vc) it.next()).a);
                    if (notificationChannel != null && notificationChannel.getImportance() == 0 && (i = i + 1) < 0) {
                        I2.f();
                        throw null;
                    }
                } catch (Throwable unused) {
                }
            }
        }
        return i;
    }

    public static final void main(String[] strArr) {
        X8.e(strArr, "args");
        int i = 0;
        try {
            String str = strArr[0];
            int i2 = Integer.parseInt(strArr[1]);
            int i3 = !X8.a(AbstractC0870o1.d(strArr, 2), "show") ? 1 : 0;
            String str2 = null;
            Object objInvoke = Class.forName("android.os.ServiceManager").getMethod("getService", String.class).invoke(null, "notification");
            X8.c(objInvoke, "null cannot be cast to non-null type android.os.IBinder");
            Class<?> cls = Class.forName("android.app.INotificationManager");
            Object objInvoke2 = Class.forName("android.app.INotificationManager$Stub").getMethod("asInterface", IBinder.class).invoke(null, (IBinder) objInvoke);
            Class cls2 = Integer.TYPE;
            X8.b(cls2);
            Class cls3 = Boolean.TYPE;
            X8.b(cls3);
            try {
                cls.getMethod("setNotificationsEnabledForPackage", String.class, cls2, cls3).invoke(objInvoke2, str, Integer.valueOf(i2), Boolean.TRUE);
            } catch (Throwable unused) {
            }
            Object objInvoke3 = cls.getMethod("getNotificationChannelsForPackage", String.class, cls2, cls3).invoke(objInvoke2, str, Integer.valueOf(i2), Boolean.TRUE);
            X8.b(objInvoke3);
            Object objInvoke4 = objInvoke3.getClass().getMethod("getList", null).invoke(objInvoke3, null);
            X8.c(objInvoke4, "null cannot be cast to non-null type kotlin.collections.List<*>");
            List list = (List) objInvoke4;
            List list2 = a;
            ArrayList arrayList = new ArrayList(J2.h(list2, 10));
            Iterator it = list2.iterator();
            while (it.hasNext()) {
                arrayList.add((String) ((C0190Vc) it.next()).a);
            }
            Set setF = H2.F(arrayList);
            for (Object obj : list) {
                X8.c(obj, "null cannot be cast to non-null type android.app.NotificationChannel");
                NotificationChannel notificationChannel = (NotificationChannel) obj;
                if (setF.contains(notificationChannel.getId())) {
                    int i4 = i3 ^ 1;
                    if (notificationChannel.getImportance() != i4) {
                        notificationChannel.setImportance(i4);
                        try {
                            cls.getMethod("updateNotificationChannelForPackage", String.class, cls2, NotificationChannel.class).invoke(objInvoke2, str, Integer.valueOf(i2), notificationChannel);
                        } catch (Throwable th) {
                            th = th;
                            Throwable cause = th.getCause();
                            if (cause != null) {
                                th = cause;
                            }
                            str2 = th.getClass().getSimpleName() + ": " + th.getMessage();
                        }
                    }
                    i++;
                }
            }
            System.out.println((Object) ("Kênh dịch vụ nền: " + i + "/" + setF.size() + " đã " + (i3 != 0 ? "ẩn" : "hiện") + (str2 != null ? ". Lỗi cuối: " + str2 : BuildConfig.FLAVOR)));
        } catch (Throwable th2) {
            th = th2;
            Throwable cause2 = th.getCause();
            if (cause2 != null) {
                th = cause2;
            }
            System.out.println((Object) AbstractC0023Cf.w("Không đổi được kênh thông báo: ", th.getMessage()));
        }
    }
}
