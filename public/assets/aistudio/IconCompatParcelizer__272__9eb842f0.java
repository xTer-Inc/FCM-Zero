package androidx.core.graphics.drawable;

import android.content.res.ColorStateList;
import android.graphics.PorterDuff;
import android.os.Parcel;
import android.os.Parcelable;
import defpackage.AbstractC0133Oh;
import defpackage.C0142Ph;
import io.github.muntashirakon.adb.LocalServices;
import java.nio.charset.Charset;

/* JADX INFO: loaded from: classes.dex */
public class IconCompatParcelizer {
    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    public static IconCompat read(AbstractC0133Oh abstractC0133Oh) {
        IconCompat iconCompat = new IconCompat();
        int i = iconCompat.a;
        if (abstractC0133Oh.e(1)) {
            i = ((C0142Ph) abstractC0133Oh).e.readInt();
        }
        iconCompat.a = i;
        byte[] bArr = iconCompat.c;
        if (abstractC0133Oh.e(2)) {
            Parcel parcel = ((C0142Ph) abstractC0133Oh).e;
            int i2 = parcel.readInt();
            if (i2 < 0) {
                bArr = null;
            } else {
                byte[] bArr2 = new byte[i2];
                parcel.readByteArray(bArr2);
                bArr = bArr2;
            }
        }
        iconCompat.c = bArr;
        iconCompat.d = abstractC0133Oh.f(iconCompat.d, 3);
        int i3 = iconCompat.e;
        if (abstractC0133Oh.e(4)) {
            i3 = ((C0142Ph) abstractC0133Oh).e.readInt();
        }
        iconCompat.e = i3;
        int i4 = iconCompat.f;
        if (abstractC0133Oh.e(5)) {
            i4 = ((C0142Ph) abstractC0133Oh).e.readInt();
        }
        iconCompat.f = i4;
        iconCompat.g = (ColorStateList) abstractC0133Oh.f(iconCompat.g, 6);
        String string = iconCompat.i;
        if (abstractC0133Oh.e(7)) {
            string = ((C0142Ph) abstractC0133Oh).e.readString();
        }
        iconCompat.i = string;
        String string2 = iconCompat.j;
        if (abstractC0133Oh.e(8)) {
            string2 = ((C0142Ph) abstractC0133Oh).e.readString();
        }
        iconCompat.j = string2;
        iconCompat.h = PorterDuff.Mode.valueOf(iconCompat.i);
        switch (iconCompat.a) {
            case -1:
                Parcelable parcelable = iconCompat.d;
                if (parcelable == null) {
                    throw new IllegalArgumentException("Invalid icon");
                }
                iconCompat.b = parcelable;
                return iconCompat;
            case 0:
            default:
                return iconCompat;
            case 1:
            case 5:
                Parcelable parcelable2 = iconCompat.d;
                if (parcelable2 != null) {
                    iconCompat.b = parcelable2;
                } else {
                    byte[] bArr3 = iconCompat.c;
                    iconCompat.b = bArr3;
                    iconCompat.a = 3;
                    iconCompat.e = 0;
                    iconCompat.f = bArr3.length;
                }
                return iconCompat;
            case 2:
            case LocalServices.TCP_CONNECT /* 4 */:
            case LocalServices.LOCAL_UNIX_SOCKET_RESERVED /* 6 */:
                String str = new String(iconCompat.c, Charset.forName("UTF-16"));
                iconCompat.b = str;
                if (iconCompat.a == 2 && iconCompat.j == null) {
                    iconCompat.j = str.split(":", -1)[0];
                }
                return iconCompat;
            case 3:
                iconCompat.b = iconCompat.c;
                return iconCompat;
        }
    }

    public static void write(IconCompat iconCompat, AbstractC0133Oh abstractC0133Oh) {
        abstractC0133Oh.getClass();
        iconCompat.i = iconCompat.h.name();
        switch (iconCompat.a) {
            case -1:
                iconCompat.d = (Parcelable) iconCompat.b;
                break;
            case 1:
            case 5:
                iconCompat.d = (Parcelable) iconCompat.b;
                break;
            case 2:
                iconCompat.c = ((String) iconCompat.b).getBytes(Charset.forName("UTF-16"));
                break;
            case 3:
                iconCompat.c = (byte[]) iconCompat.b;
                break;
            case LocalServices.TCP_CONNECT /* 4 */:
            case LocalServices.LOCAL_UNIX_SOCKET_RESERVED /* 6 */:
                iconCompat.c = iconCompat.b.toString().getBytes(Charset.forName("UTF-16"));
                break;
        }
        int i = iconCompat.a;
        if (-1 != i) {
            abstractC0133Oh.h(1);
            ((C0142Ph) abstractC0133Oh).e.writeInt(i);
        }
        byte[] bArr = iconCompat.c;
        if (bArr != null) {
            abstractC0133Oh.h(2);
            int length = bArr.length;
            Parcel parcel = ((C0142Ph) abstractC0133Oh).e;
            parcel.writeInt(length);
            parcel.writeByteArray(bArr);
        }
        Parcelable parcelable = iconCompat.d;
        if (parcelable != null) {
            abstractC0133Oh.h(3);
            ((C0142Ph) abstractC0133Oh).e.writeParcelable(parcelable, 0);
        }
        int i2 = iconCompat.e;
        if (i2 != 0) {
            abstractC0133Oh.h(4);
            ((C0142Ph) abstractC0133Oh).e.writeInt(i2);
        }
        int i3 = iconCompat.f;
        if (i3 != 0) {
            abstractC0133Oh.h(5);
            ((C0142Ph) abstractC0133Oh).e.writeInt(i3);
        }
        ColorStateList colorStateList = iconCompat.g;
        if (colorStateList != null) {
            abstractC0133Oh.h(6);
            ((C0142Ph) abstractC0133Oh).e.writeParcelable(colorStateList, 0);
        }
        String str = iconCompat.i;
        if (str != null) {
            abstractC0133Oh.h(7);
            ((C0142Ph) abstractC0133Oh).e.writeString(str);
        }
        String str2 = iconCompat.j;
        if (str2 != null) {
            abstractC0133Oh.h(8);
            ((C0142Ph) abstractC0133Oh).e.writeString(str2);
        }
    }
}
