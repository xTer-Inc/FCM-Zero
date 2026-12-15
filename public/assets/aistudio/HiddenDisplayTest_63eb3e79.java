package com.hh1059.hhtool;

import android.os.Build;
import android.os.HandlerThread;
import defpackage.G8;
import java.io.PrintStream;

/* JADX INFO: loaded from: classes.dex */
public final class HiddenDisplayTest {
    public static void main(String[] strArr) {
        try {
            long j = strArr.length > 0 ? (long) (Double.parseDouble(strArr[0]) * 1000.0d) : 3000L;
            String str = "HDT start sdk=" + Build.VERSION.SDK_INT;
            PrintStream printStream = System.out;
            printStream.println(str);
            printStream.flush();
            HandlerThread handlerThread = new HandlerThread("hh-vd-test");
            handlerThread.start();
            G8 g8A = G8.a(handlerThread.getLooper());
            if (g8A == null) {
                printStream.println("HDT none " + G8.e);
                printStream.flush();
            } else {
                printStream.println("HDT ok id=" + g8A.a + " mode=" + g8A.b);
                printStream.flush();
                Thread.sleep(j);
                g8A.e();
                printStream.println("HDT released");
                printStream.flush();
            }
        } catch (Throwable th) {
            String str2 = "HDT ERR " + th.getClass().getSimpleName() + ": " + String.valueOf(th.getMessage()).replace('\n', ' ');
            PrintStream printStream2 = System.out;
            printStream2.println(str2);
            printStream2.flush();
        }
        System.exit(0);
    }
}
