package androidx.core.app;

import android.app.PendingIntent;
import android.os.Parcel;
import android.text.TextUtils;
import androidx.core.graphics.drawable.IconCompat;
import defpackage.AbstractC0133Oh;
import defpackage.C0142Ph;
import defpackage.InterfaceC0151Qh;

/* JADX INFO: loaded from: classes.dex */
public class RemoteActionCompatParcelizer {
    public static RemoteActionCompat read(AbstractC0133Oh abstractC0133Oh) {
        RemoteActionCompat remoteActionCompat = new RemoteActionCompat();
        InterfaceC0151Qh interfaceC0151QhG = remoteActionCompat.a;
        if (abstractC0133Oh.e(1)) {
            interfaceC0151QhG = abstractC0133Oh.g();
        }
        remoteActionCompat.a = (IconCompat) interfaceC0151QhG;
        CharSequence charSequence = remoteActionCompat.b;
        if (abstractC0133Oh.e(2)) {
            charSequence = (CharSequence) TextUtils.CHAR_SEQUENCE_CREATOR.createFromParcel(((C0142Ph) abstractC0133Oh).e);
        }
        remoteActionCompat.b = charSequence;
        CharSequence charSequence2 = remoteActionCompat.c;
        if (abstractC0133Oh.e(3)) {
            charSequence2 = (CharSequence) TextUtils.CHAR_SEQUENCE_CREATOR.createFromParcel(((C0142Ph) abstractC0133Oh).e);
        }
        remoteActionCompat.c = charSequence2;
        remoteActionCompat.d = (PendingIntent) abstractC0133Oh.f(remoteActionCompat.d, 4);
        boolean z = remoteActionCompat.e;
        if (abstractC0133Oh.e(5)) {
            z = ((C0142Ph) abstractC0133Oh).e.readInt() != 0;
        }
        remoteActionCompat.e = z;
        boolean z2 = remoteActionCompat.f;
        if (abstractC0133Oh.e(6)) {
            z2 = ((C0142Ph) abstractC0133Oh).e.readInt() != 0;
        }
        remoteActionCompat.f = z2;
        return remoteActionCompat;
    }

    public static void write(RemoteActionCompat remoteActionCompat, AbstractC0133Oh abstractC0133Oh) {
        abstractC0133Oh.getClass();
        IconCompat iconCompat = remoteActionCompat.a;
        abstractC0133Oh.h(1);
        abstractC0133Oh.i(iconCompat);
        CharSequence charSequence = remoteActionCompat.b;
        abstractC0133Oh.h(2);
        Parcel parcel = ((C0142Ph) abstractC0133Oh).e;
        TextUtils.writeToParcel(charSequence, parcel, 0);
        CharSequence charSequence2 = remoteActionCompat.c;
        abstractC0133Oh.h(3);
        TextUtils.writeToParcel(charSequence2, parcel, 0);
        PendingIntent pendingIntent = remoteActionCompat.d;
        abstractC0133Oh.h(4);
        parcel.writeParcelable(pendingIntent, 0);
        boolean z = remoteActionCompat.e;
        abstractC0133Oh.h(5);
        parcel.writeInt(z ? 1 : 0);
        boolean z2 = remoteActionCompat.f;
        abstractC0133Oh.h(6);
        parcel.writeInt(z2 ? 1 : 0);
    }
}
