package com.google.android.gms.common.api;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.ReflectedParcelable;
import defpackage.AbstractC1051s;
import defpackage.AbstractC1280wz;
import defpackage.C0752lc;
import defpackage.Qz;

/* JADX INFO: loaded from: classes.dex */
public final class Scope extends AbstractC1051s implements ReflectedParcelable {
    public static final Parcelable.Creator<Scope> CREATOR = new C0752lc(21);
    public final int a;
    public final String b;

    public Scope(int i, String str) {
        AbstractC1280wz.c(str, "scopeUri must not be null or empty");
        this.a = i;
        this.b = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof Scope)) {
            return false;
        }
        return this.b.equals(((Scope) obj).b);
    }

    public final int hashCode() {
        return this.b.hashCode();
    }

    public final String toString() {
        return this.b;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int iE = Qz.e(parcel, 20293);
        Qz.g(parcel, 1, 4);
        parcel.writeInt(this.a);
        Qz.b(parcel, 2, this.b);
        Qz.f(parcel, iE);
    }
}
