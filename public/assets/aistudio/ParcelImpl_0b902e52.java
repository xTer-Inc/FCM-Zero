package androidx.versionedparcelable;

import android.os.Parcel;
import android.os.Parcelable;
import defpackage.C0142Ph;
import defpackage.C0752lc;
import defpackage.InterfaceC0151Qh;

/* JADX INFO: loaded from: classes.dex */
public class ParcelImpl implements Parcelable {
    public static final Parcelable.Creator<ParcelImpl> CREATOR = new C0752lc(1);
    public final InterfaceC0151Qh a;

    public ParcelImpl(Parcel parcel) {
        this.a = new C0142Ph(parcel).g();
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        new C0142Ph(parcel).i(this.a);
    }
}
