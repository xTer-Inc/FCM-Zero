package androidx.profileinstaller;

import android.content.Context;
import defpackage.AbstractC1120td;
import defpackage.C0213Yb;
import defpackage.P8;
import defpackage.RunnableC0503g0;
import java.util.Collections;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public class ProfileInstallerInitializer implements P8 {
    @Override // defpackage.P8
    public final List a() {
        return Collections.emptyList();
    }

    @Override // defpackage.P8
    public final Object b(Context context) {
        AbstractC1120td.a(new RunnableC0503g0(17, this, context.getApplicationContext()));
        return new C0213Yb(6);
    }
}
