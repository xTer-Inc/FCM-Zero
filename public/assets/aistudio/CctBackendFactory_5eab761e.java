package com.google.android.datatransport.cct;

import android.content.Context;
import defpackage.AbstractC0734l3;
import defpackage.B1;
import defpackage.C1146u2;
import defpackage.InterfaceC0483fh;

/* JADX INFO: loaded from: classes.dex */
public class CctBackendFactory {
    public InterfaceC0483fh create(AbstractC0734l3 abstractC0734l3) {
        Context context = ((B1) abstractC0734l3).a;
        B1 b1 = (B1) abstractC0734l3;
        return new C1146u2(context, b1.b, b1.c);
    }
}
