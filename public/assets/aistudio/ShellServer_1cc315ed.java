package com.hh1059.hhtool;

import android.util.Base64;
import defpackage.RunnableC1006r0;
import defpackage.Z;
import java.io.ByteArrayOutputStream;
import java.io.DataOutputStream;
import java.io.IOException;
import java.net.InetAddress;
import java.net.InetSocketAddress;
import java.net.ServerSocket;
import java.net.Socket;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.security.InvalidKeyException;
import java.security.KeyFactory;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.security.PublicKey;
import java.security.Signature;
import java.security.SignatureException;
import java.security.spec.InvalidKeySpecException;
import java.security.spec.X509EncodedKeySpec;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: loaded from: classes.dex */
public final class ShellServer {
    public static byte[] a;
    public static final AtomicInteger b = new AtomicInteger();

    /*  JADX ERROR: JadxRuntimeException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxRuntimeException: Can't find top splitter block for handler:B:24:0x006b
        	at jadx.core.utils.BlockUtils.getTopSplitterForHandler(BlockUtils.java:1478)
        	at jadx.core.dex.visitors.regions.maker.ExcHandlersRegionMaker.collectHandlerRegions(ExcHandlersRegionMaker.java:53)
        	at jadx.core.dex.visitors.regions.maker.ExcHandlersRegionMaker.process(ExcHandlersRegionMaker.java:38)
        	at jadx.core.dex.visitors.regions.RegionMakerVisitor.visit(RegionMakerVisitor.java:27)
        */
    public static void a(java.net.Socket r9) {
        /*
            Method dump skipped, instruction units count: 217
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.hh1059.hhtool.ShellServer.a(java.net.Socket):void");
    }

    public static void b(String str, DataOutputStream dataOutputStream) throws InterruptedException, IOException {
        int iExitValue;
        Process processStart = new ProcessBuilder("sh", "-c", str).redirectErrorStream(true).start();
        try {
            processStart.getOutputStream().close();
        } catch (IOException unused) {
        }
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        Thread thread = new Thread(new Z(processStart.getInputStream(), byteArrayOutputStream, 6, false));
        thread.setDaemon(true);
        thread.start();
        Thread thread2 = new Thread(new RunnableC1006r0(11, processStart));
        thread2.setDaemon(true);
        thread2.start();
        thread2.join(60000L);
        boolean zIsAlive = true ^ thread2.isAlive();
        if (!zIsAlive) {
            thread2.interrupt();
        }
        if (zIsAlive) {
            thread.join(1500L);
            iExitValue = processStart.exitValue();
        } else {
            processStart.destroy();
            thread.join(500L);
            byte[] bytes = "\n[quá thời gian, đã dừng lệnh]".getBytes(StandardCharsets.UTF_8);
            byteArrayOutputStream.write(bytes, 0, bytes.length);
            iExitValue = -2;
        }
        c(dataOutputStream, iExitValue, byteArrayOutputStream.toByteArray());
    }

    public static void c(DataOutputStream dataOutputStream, int i, byte[] bArr) throws IOException {
        dataOutputStream.writeInt(i);
        dataOutputStream.writeInt(bArr.length);
        dataOutputStream.write(bArr);
        dataOutputStream.flush();
    }

    public static void d(String[] strArr) throws InvalidKeySpecException, NoSuchAlgorithmException, SignatureException, InvalidKeyException, IOException {
        long j;
        if (strArr.length < 3) {
            System.err.println("usage: ShellServer <payloadB64> <sigB64> <port>");
            System.exit(2);
            return;
        }
        byte[] bArrDecode = Base64.decode(strArr[0], 2);
        Charset charset = StandardCharsets.UTF_8;
        String str = new String(bArrDecode, charset);
        byte[] bArrDecode2 = Base64.decode(strArr[1], 2);
        int i = Integer.parseInt(strArr[2]);
        try {
            PublicKey publicKeyGeneratePublic = KeyFactory.getInstance("RSA").generatePublic(new X509EncodedKeySpec(Base64.decode("MIIBIjANBgkqhkiG9w0BAQEFAAOCAQ8AMIIBCgKCAQEArY4q5Gvmyd9wJc/byTaJJaxkYQEmrUFq2Ta/d92voB6Owdm4/nQXYXqOsiqwFftmnOms/JMRuG2fX9WLs5rKW951/1mWjVDgTMCb31e3Yrd07xsEG5Uw9L0W9GFOgf4RZsE8Nw5AikrvuVw0zOa48R6MnXbrMfG/VOa4yH23gJRdeV0/5FuGhFr1ecFdkWYDgxLnixK63pBkj5GTpYCHRhVUmiM+XvWRXX14oK2A9mkT3gpd21zZ0cEY5v4gVZxmmIIUQlz7Wll9TTz9l1KoWXFOpNRMabvPFR5whqJPmS8/2Kd94mN23zv+rYZUvGdUpLO0djM2PmDcWSCbvpx7cQIDAQAB", 2)));
            Signature signature = Signature.getInstance("SHA256withRSA");
            signature.initVerify(publicKeyGeneratePublic);
            signature.update(str.getBytes(charset));
            if (signature.verify(bArrDecode2)) {
                String[] strArrSplit = str.split("\\|", -1);
                if (strArrSplit.length == 8 && "v3".equals(strArrSplit[0])) {
                    String str2 = strArrSplit[5];
                    String str3 = strArrSplit[6];
                    String str4 = strArrSplit[7];
                    if ("ACTIVE".equals(str2)) {
                        long j2 = Long.parseLong(str4);
                        long jCurrentTimeMillis = System.currentTimeMillis();
                        if (jCurrentTimeMillis >= j2 - 300000) {
                            long j3 = jCurrentTimeMillis - j2;
                            if (j3 <= 43200000) {
                                try {
                                    j = Long.parseLong(str3);
                                } catch (NumberFormatException unused) {
                                    j = 0;
                                }
                                if (j <= 0 || j2 + j3 <= j) {
                                    a = MessageDigest.getInstance("SHA-256").digest(bArrDecode2);
                                    ServerSocket serverSocket = new ServerSocket();
                                    serverSocket.bind(new InetSocketAddress(InetAddress.getByName("127.0.0.1"), i), 8);
                                    while (true) {
                                        Socket socketAccept = serverSocket.accept();
                                        AtomicInteger atomicInteger = b;
                                        if (atomicInteger.incrementAndGet() > 16) {
                                            atomicInteger.decrementAndGet();
                                            try {
                                                socketAccept.close();
                                            } catch (IOException unused2) {
                                            }
                                        } else {
                                            Thread thread = new Thread(new RunnableC1006r0(10, socketAccept));
                                            thread.setDaemon(true);
                                            thread.start();
                                        }
                                    }
                                }
                            }
                        }
                    }
                }
            }
        } catch (NumberFormatException unused3) {
        }
        System.err.println("LICENSE_REJECTED");
        System.exit(3);
    }

    public static void main(String[] strArr) {
        try {
            d(strArr);
        } catch (Throwable th) {
            th.printStackTrace();
            System.exit(1);
        }
    }
}
