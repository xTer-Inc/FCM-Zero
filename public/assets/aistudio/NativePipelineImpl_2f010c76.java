package com.google.android.libraries.vision.visionkit.pipeline.alt;

import android.graphics.Bitmap;
import android.util.Log;
import defpackage.AbstractC0606iB;
import defpackage.C0783m6;
import defpackage.C0905or;
import defpackage.InterfaceC1218vj;
import defpackage.Tq;
import defpackage.Xm;
import java.nio.ByteBuffer;
import java.util.HashMap;

/* JADX INFO: loaded from: classes.dex */
class NativePipelineImpl implements InterfaceC1218vj {
    public Tq a;
    public a b;
    public a c;
    public a d;

    public NativePipelineImpl(a aVar, a aVar2, a aVar3, Tq tq) {
        this.b = aVar;
        this.c = aVar2;
        this.d = aVar3;
        this.a = tq;
    }

    @Override // defpackage.InterfaceC1218vj
    public native void close(long j, long j2, long j3, long j4, long j5);

    public void closeFileDescriptor(int i) {
        this.d.getClass();
        Log.w("VKP", "closeFileDescriptor called but is not available for this pipeline. Ignoring call.");
    }

    @Override // defpackage.InterfaceC1218vj
    public final void d() {
        this.a = null;
        this.b = null;
        this.c = null;
        this.d = null;
    }

    @Override // defpackage.InterfaceC1218vj
    public native long initialize(byte[] bArr, long j, long j2, long j3, long j4, long j5);

    @Override // defpackage.InterfaceC1218vj
    public native long initializeFrameBufferReleaseCallback(long j);

    @Override // defpackage.InterfaceC1218vj
    public native long initializeFrameManager();

    @Override // defpackage.InterfaceC1218vj
    public native long initializeIsolationCallback();

    @Override // defpackage.InterfaceC1218vj
    public native long initializeResultsCallback();

    public void onReleaseAtTimestampUs(long j) {
        C0783m6 c0783m6 = this.b.a;
        synchronized (c0783m6) {
            ((HashMap) c0783m6.b).remove(Long.valueOf(j));
        }
    }

    public void onResult(byte[] bArr) {
        try {
            Xm xmQ = Xm.q(bArr, this.a);
            a aVar = this.c;
            aVar.getClass();
            String strConcat = "Pipeline received results: ".concat(String.valueOf(xmQ));
            if (Log.isLoggable("VisionKit", 4)) {
                Log.i("VisionKit", AbstractC0606iB.a(aVar, strConcat));
            }
        } catch (C0905or e) {
            if (Log.isLoggable("VisionKit", 6)) {
                Log.e("VisionKit", "Error in result from JNI layer", e);
            }
        }
    }

    public int openFileDescriptor(String str) {
        this.d.getClass();
        Log.w("VKP", "openFileDescriptor called but is not available for this pipeline. Ignoring call.");
        return -1;
    }

    @Override // defpackage.InterfaceC1218vj
    public native byte[] process(long j, long j2, long j3, byte[] bArr, int i, int i2, int i3, int i4);

    @Override // defpackage.InterfaceC1218vj
    public native byte[] processBitmap(long j, long j2, Bitmap bitmap, int i, int i2, int i3, int i4);

    @Override // defpackage.InterfaceC1218vj
    public native byte[] processYuvFrame(long j, long j2, ByteBuffer byteBuffer, ByteBuffer byteBuffer2, ByteBuffer byteBuffer3, int i, int i2, int i3, int i4, int i5, int i6);

    @Override // defpackage.InterfaceC1218vj
    public native void start(long j);

    @Override // defpackage.InterfaceC1218vj
    public native boolean stop(long j);

    @Override // defpackage.InterfaceC1218vj
    public native void waitUntilIdle(long j);
}
