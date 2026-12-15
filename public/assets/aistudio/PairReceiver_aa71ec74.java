package com.hh1059.hhtool;

import android.app.RemoteInput;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import defpackage.AbstractC0059Gf;
import defpackage.AbstractC1246wA;
import defpackage.C0777m0;
import defpackage.X8;

/* JADX INFO: loaded from: classes.dex */
public final class PairReceiver extends BroadcastReceiver {
    @Override // android.content.BroadcastReceiver
    public final void onReceive(Context context, Intent intent) {
        CharSequence charSequence;
        String string;
        String string2;
        String stringExtra;
        X8.e(context, "c");
        X8.e(intent, "i");
        Bundle resultsFromIntent = RemoteInput.getResultsFromIntent(intent);
        if (resultsFromIntent == null || (charSequence = resultsFromIntent.getCharSequence("code")) == null || (string = charSequence.toString()) == null || (string2 = AbstractC0059Gf.N(string).toString()) == null || (stringExtra = intent.getStringExtra("host")) == null) {
            return;
        }
        AbstractC1246wA.a(false, null, new C0777m0(context, stringExtra, intent.getIntExtra("port", 0), string2, goAsync(), 1), 31);
    }
}
