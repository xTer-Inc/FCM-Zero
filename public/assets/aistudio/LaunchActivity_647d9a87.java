package com.hh1059.hhtool;

import android.app.Activity;
import android.content.Intent;
import android.os.Bundle;
import defpackage.AbstractC1246wA;
import defpackage.C0916p1;

/* JADX INFO: loaded from: classes.dex */
public final class LaunchActivity extends Activity {
    @Override // android.app.Activity
    public final void onCreate(Bundle bundle) {
        String stringExtra;
        super.onCreate(bundle);
        overridePendingTransition(0, 0);
        Intent intent = getIntent();
        if (intent == null || (stringExtra = intent.getStringExtra("action")) == null) {
            stringExtra = "gemini";
        }
        AbstractC1246wA.a(false, null, new C0916p1((Object) stringExtra, getApplicationContext(), (Object) this, 3), 31);
    }
}
