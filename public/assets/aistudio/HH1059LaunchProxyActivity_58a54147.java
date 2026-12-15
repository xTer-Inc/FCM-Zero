package com.hh1059.hhtool;

import android.app.Activity;
import android.content.Intent;
import android.os.Bundle;
import defpackage.AbstractC1246wA;
import defpackage.C0916p1;

/* JADX INFO: loaded from: classes.dex */
public final class HH1059LaunchProxyActivity extends Activity {
    @Override // android.app.Activity
    public final void onCreate(Bundle bundle) {
        String stringExtra;
        super.onCreate(bundle);
        Intent intent = getIntent();
        String stringExtra2 = intent != null ? intent.getStringExtra("pkg") : null;
        if (stringExtra2 == null || stringExtra2.length() == 0) {
            finish();
            return;
        }
        Intent intent2 = getIntent();
        if (intent2 == null || (stringExtra = intent2.getStringExtra("src")) == null) {
            stringExtra = "snhide";
        }
        AbstractC1246wA.a(false, null, new C0916p1((Object) stringExtra, (Object) this, (Object) stringExtra2, 2), 31);
        finish();
    }
}
