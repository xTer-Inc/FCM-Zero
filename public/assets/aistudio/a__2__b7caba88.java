package com.google.android.libraries.vision.visionkit.pipeline.alt;

import android.graphics.Bitmap;
import android.util.Log;
import defpackage.AbstractC0606iB;
import defpackage.Br;
import defpackage.C0213Yb;
import defpackage.C0783m6;
import defpackage.C0905or;
import defpackage.C0946pm;
import defpackage.Fm;
import defpackage.InterfaceC1218vj;
import defpackage.Mo;
import defpackage.Oo;
import defpackage.Rm;
import defpackage.Tq;
import defpackage.Xm;
import defpackage.Yq;
import java.nio.ByteBuffer;
import java.util.HashMap;

/* JADX INFO: loaded from: classes.dex */
public abstract class a {
    public final C0783m6 a;
    public final InterfaceC1218vj b;
    public long c;
    public final long d;
    public final long e;
    public final long f;
    public final long g;
    public final Tq h;

    public a(Fm fm) {
        Tq tqA = Tq.b;
        if (tqA == null) {
            synchronized (Tq.class) {
                try {
                    tqA = Tq.b;
                    if (tqA == null) {
                        Br br = Br.c;
                        tqA = Yq.a();
                        Tq.b = tqA;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        if (tqA == null) {
            Br br2 = Br.c;
            tqA = Tq.c;
        }
        if (fm.t()) {
            this.b = new C0213Yb(7);
        } else if (fm.s()) {
            this.b = new NativePipelineImpl(this, this, this, tqA);
        } else {
            NativePipelineImpl nativePipelineImpl = new NativePipelineImpl(this, this, this, tqA);
            System.loadLibrary("mlkit_google_ocr_pipeline");
            this.b = nativePipelineImpl;
        }
        if (fm.u()) {
            this.a = new C0783m6(fm.o());
        } else {
            this.a = new C0783m6(10);
        }
        this.h = tqA;
        long jInitializeFrameManager = this.b.initializeFrameManager();
        this.d = jInitializeFrameManager;
        long jInitializeFrameBufferReleaseCallback = this.b.initializeFrameBufferReleaseCallback(jInitializeFrameManager);
        this.e = jInitializeFrameBufferReleaseCallback;
        long jInitializeResultsCallback = this.b.initializeResultsCallback();
        this.f = jInitializeResultsCallback;
        long jInitializeIsolationCallback = this.b.initializeIsolationCallback();
        this.g = jInitializeIsolationCallback;
        this.c = this.b.initialize(fm.b(), jInitializeFrameBufferReleaseCallback, jInitializeResultsCallback, jInitializeIsolationCallback, 0L, 0L);
    }

    public final Oo a(C0946pm c0946pm) {
        if (this.c == 0) {
            throw new IllegalStateException("Pipeline has been closed or was not initialized");
        }
        C0783m6 c0783m6 = this.a;
        long j = c0946pm.b;
        synchronized (c0783m6) {
            if (((HashMap) c0783m6.b).size() == c0783m6.a) {
                String str = "Buffer is full. Drop frame " + j;
                if (Log.isLoggable("VisionKit", 5)) {
                    Log.w("VisionKit", AbstractC0606iB.a(c0783m6, str));
                }
            } else {
                ((HashMap) c0783m6.b).put(Long.valueOf(j), c0946pm);
                InterfaceC1218vj interfaceC1218vj = this.b;
                long j2 = this.c;
                long j3 = this.d;
                long j4 = c0946pm.b;
                byte[] bArr = (byte[]) c0946pm.d;
                Rm rm = (Rm) c0946pm.e;
                byte[] bArrProcess = interfaceC1218vj.process(j2, j3, j4, bArr, rm.a, rm.b, c0946pm.a - 1, c0946pm.c - 1);
                if (bArrProcess != null) {
                    try {
                        return Oo.d(Xm.q(bArrProcess, this.h));
                    } catch (C0905or e) {
                        throw new IllegalStateException("Could not parse results", e);
                    }
                }
            }
        }
        return Mo.a;
    }

    public final Oo b(long j, Bitmap bitmap, int i) {
        if (this.c == 0) {
            throw new IllegalStateException("Pipeline has been closed or was not initialized");
        }
        if (bitmap.getConfig() != Bitmap.Config.ARGB_8888) {
            throw new IllegalArgumentException("Unsupported bitmap config ".concat(String.valueOf(bitmap.getConfig())));
        }
        byte[] bArrProcessBitmap = this.b.processBitmap(this.c, j, bitmap, bitmap.getWidth(), bitmap.getHeight(), 0, i - 1);
        if (bArrProcessBitmap == null) {
            return Mo.a;
        }
        try {
            return Oo.d(Xm.q(bArrProcessBitmap, this.h));
        } catch (C0905or e) {
            throw new IllegalStateException("Could not parse results", e);
        }
    }

    public final Oo c(long j, ByteBuffer byteBuffer, ByteBuffer byteBuffer2, ByteBuffer byteBuffer3, int i, int i2, int i3, int i4, int i5, int i6) {
        if (this.c == 0) {
            throw new IllegalStateException("Pipeline has been closed or was not initialized");
        }
        if (!byteBuffer.isDirect() || !byteBuffer2.isDirect() || !byteBuffer3.isDirect()) {
            throw new IllegalStateException("Byte buffers are not direct.");
        }
        byte[] bArrProcessYuvFrame = this.b.processYuvFrame(this.c, j, byteBuffer, byteBuffer2, byteBuffer3, i, i2, i3, i4, i5, i6 - 1);
        if (bArrProcessYuvFrame == null) {
            return Mo.a;
        }
        try {
            return Oo.d(Xm.q(bArrProcessYuvFrame, this.h));
        } catch (C0905or e) {
            throw new IllegalStateException("Could not parse results", e);
        }
    }
}
