package com.google.android.gms.common.api;

import android.app.PendingIntent;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.ReflectedParcelable;
import defpackage.AbstractC0023Cf;
import defpackage.AbstractC1051s;
import defpackage.C0369d3;
import defpackage.C0752lc;
import defpackage.C1282x0;
import defpackage.Pw;
import defpackage.Qz;
import io.github.muntashirakon.adb.LocalServices;
import java.util.Arrays;

/* JADX INFO: loaded from: classes.dex */
public final class Status extends AbstractC1051s implements ReflectedParcelable {
    public static final Parcelable.Creator<Status> CREATOR = new C0752lc(23);
    public final int a;
    public final String b;
    public final PendingIntent c;
    public final C0369d3 d;

    public Status(int i, String str, PendingIntent pendingIntent, C0369d3 c0369d3) {
        this.a = i;
        this.b = str;
        this.c = pendingIntent;
        this.d = c0369d3;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof Status)) {
            return false;
        }
        Status status = (Status) obj;
        return this.a == status.a && Pw.a(this.b, status.b) && Pw.a(this.c, status.c) && Pw.a(this.d, status.d);
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{Integer.valueOf(this.a), this.b, this.c, this.d});
    }

    public final String toString() {
        C1282x0 c1282x0 = new C1282x0(this);
        String strD = this.b;
        if (strD == null) {
            int i = this.a;
            switch (i) {
                case -1:
                    strD = "SUCCESS_CACHE";
                    break;
                case 0:
                    strD = "SUCCESS";
                    break;
                case 1:
                case LocalServices.FRAMEBUFFER /* 9 */:
                case LocalServices.TRACK_JDWP /* 11 */:
                case 12:
                default:
                    strD = AbstractC0023Cf.d(i, "unknown status code: ");
                    break;
                case 2:
                    strD = "SERVICE_VERSION_UPDATE_REQUIRED";
                    break;
                case 3:
                    strD = "SERVICE_DISABLED";
                    break;
                case LocalServices.TCP_CONNECT /* 4 */:
                    strD = "SIGN_IN_REQUIRED";
                    break;
                case 5:
                    strD = "INVALID_ACCOUNT";
                    break;
                case LocalServices.LOCAL_UNIX_SOCKET_RESERVED /* 6 */:
                    strD = "RESOLUTION_REQUIRED";
                    break;
                case LocalServices.LOCAL_UNIX_SOCKET_ABSTRACT /* 7 */:
                    strD = "NETWORK_ERROR";
                    break;
                case 8:
                    strD = "INTERNAL_ERROR";
                    break;
                case LocalServices.CONNECT_JDWP /* 10 */:
                    strD = "DEVELOPER_ERROR";
                    break;
                case 13:
                    strD = "ERROR";
                    break;
                case LocalServices.BACKUP /* 14 */:
                    strD = "INTERRUPTED";
                    break;
                case LocalServices.RESTORE /* 15 */:
                    strD = "TIMEOUT";
                    break;
                case 16:
                    strD = "CANCELED";
                    break;
                case 17:
                    strD = "API_NOT_CONNECTED";
                    break;
                case 18:
                    strD = "DEAD_CLIENT";
                    break;
                case 19:
                    strD = "REMOTE_EXCEPTION";
                    break;
                case 20:
                    strD = "CONNECTION_SUSPENDED_DURING_CALL";
                    break;
                case 21:
                    strD = "RECONNECTION_TIMED_OUT_DURING_UPDATE";
                    break;
                case 22:
                    strD = "RECONNECTION_TIMED_OUT";
                    break;
            }
        }
        c1282x0.d(strD, "statusCode");
        c1282x0.d(this.c, "resolution");
        return c1282x0.toString();
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int iE = Qz.e(parcel, 20293);
        Qz.g(parcel, 1, 4);
        parcel.writeInt(this.a);
        Qz.b(parcel, 2, this.b);
        Qz.a(parcel, 3, this.c, i);
        Qz.a(parcel, 4, this.d, i);
        Qz.f(parcel, iE);
    }
}
