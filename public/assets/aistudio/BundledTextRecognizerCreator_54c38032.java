package com.google.mlkit.vision.text.bundled.common;

import android.content.Context;
import android.os.RemoteException;
import defpackage.AbstractC1280wz;
import defpackage.BinderC0065Hc;
import defpackage.BinderC1264wj;
import defpackage.Gp;
import defpackage.I8;
import defpackage.Mp;

/* JADX INFO: loaded from: classes.dex */
public class BundledTextRecognizerCreator extends Gp {
    public BundledTextRecognizerCreator() {
        super("com.google.mlkit.vision.text.aidls.ITextRecognizerCreator");
    }

    @Override // defpackage.Hp
    public BinderC1264wj newTextRecognizer(I8 i8) throws RemoteException {
        throw new RemoteException("Please use newTextRecognizerWithOptions instead.");
    }

    @Override // defpackage.Hp
    public BinderC1264wj newTextRecognizerWithOptions(I8 i8, Mp mp) {
        Context context = (Context) BinderC0065Hc.h(i8);
        AbstractC1280wz.d(context);
        return new BinderC1264wj(context, mp.a, mp.c, mp.f, mp.g);
    }
}
