package com.hh1059.hhtool;

import android.app.NotificationChannel;
import android.media.AudioAttributes;
import android.net.Uri;
import android.os.IBinder;
import android.provider.Settings;
import defpackage.AbstractC0023Cf;
import defpackage.AbstractC0059Gf;
import defpackage.H2;
import defpackage.R1;
import defpackage.X8;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import org.conscrypt.BuildConfig;

/* JADX INFO: loaded from: classes.dex */
public final class ChannelFixer {
    /* JADX WARN: Code duplicated, block: B:53:0x01d9  */
    public static final void main(String[] strArr) {
        boolean z;
        boolean z2;
        boolean z3;
        boolean z4;
        X8.e(strArr, "args");
        int i = 0;
        try {
            String str = strArr[0];
            int i2 = Integer.parseInt(strArr[1]);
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
            Object objInvoke3 = cls.getMethod("getNotificationChannelsForPackage", String.class, cls2, cls3).invoke(objInvoke2, str, Integer.valueOf(i2), Boolean.FALSE);
            X8.b(objInvoke3);
            Object objInvoke4 = objInvoke3.getClass().getMethod("getList", null).invoke(objInvoke3, null);
            X8.c(objInvoke4, "null cannot be cast to non-null type kotlin.collections.List<*>");
            List list = (List) objInvoke4;
            Uri uri = Settings.System.DEFAULT_NOTIFICATION_URI;
            AudioAttributes audioAttributesBuild = new AudioAttributes.Builder().setUsage(5).setContentType(4).build();
            Iterator it = list.iterator();
            int i3 = 0;
            while (it.hasNext()) {
                Object next = it.next();
                X8.c(next, "null cannot be cast to non-null type android.app.NotificationChannel");
                NotificationChannel notificationChannel = (NotificationChannel) next;
                it = it;
                if (notificationChannel.getImportance() != 4) {
                    notificationChannel.setImportance(4);
                    z2 = true;
                } else {
                    z2 = false;
                }
                if (notificationChannel.getSound() == null) {
                    notificationChannel.setSound(uri, audioAttributesBuild);
                    z2 = true;
                }
                if (!notificationChannel.shouldVibrate()) {
                    notificationChannel.enableVibration(true);
                    z2 = true;
                }
                uri = uri;
                if (notificationChannel.getLockscreenVisibility() == -1 || notificationChannel.getLockscreenVisibility() == 0) {
                    z3 = true;
                    notificationChannel.setLockscreenVisibility(1);
                    z4 = true;
                } else {
                    z4 = z2;
                    z3 = true;
                }
                if (!notificationChannel.canShowBadge()) {
                    notificationChannel.setShowBadge(z3);
                    z4 = z3;
                }
                if (z4) {
                    int i4 = i3 + 1;
                    try {
                        cls.getMethod("updateNotificationChannelForPackage", String.class, cls2, NotificationChannel.class).invoke(objInvoke2, str, Integer.valueOf(i2), notificationChannel);
                        i++;
                    } catch (Throwable th) {
                        th = th;
                        Throwable cause = th.getCause();
                        if (cause != null) {
                            th = cause;
                        }
                        str2 = th.getClass().getSimpleName() + ": " + th.getMessage();
                    }
                    i3 = i4;
                }
            }
            if (i3 <= 0 || i != 0) {
                System.out.println((Object) ("Kênh thông báo: đã sửa " + i + "/" + i3 + " kênh cần sửa (tổng " + list.size() + " kênh)" + (str2 != null ? ". Lỗi cuối: " + str2 : BuildConfig.FLAVOR)));
                return;
            }
            System.out.println((Object) ("KHÔNG sửa được kênh nào (" + i3 + " kênh cần sửa, " + list.size() + " kênh). Lỗi: " + str2));
            Method[] methods = cls.getMethods();
            X8.d(methods, "getMethods(...)");
            ArrayList arrayList = new ArrayList();
            for (Method method : methods) {
                String name = method.getName();
                X8.d(name, "getName(...)");
                if (AbstractC0059Gf.m(name, "NotificationChannel", false)) {
                    String name2 = method.getName();
                    X8.d(name2, "getName(...)");
                    if (AbstractC0059Gf.m(name2, "Group", false)) {
                        z = false;
                    } else {
                        z = true;
                    }
                } else {
                    z = false;
                }
                if (z) {
                    arrayList.add(method);
                }
            }
            System.out.println((Object) ("Các hàm kênh có trên máy này:\n" + H2.q(arrayList, "\n", null, null, R1.f, 30)));
        } catch (Throwable th2) {
            th = th2;
            Throwable cause2 = th.getCause();
            if (cause2 != null) {
                th = cause2;
            }
            System.out.println((Object) AbstractC0023Cf.w("Không bật được kênh thông báo: ", th.getMessage()));
        }
    }
}
