package com.google.android.gms.common.api;

import android.app.PendingIntent;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.ReflectedParcelable;
import defpackage.d1;
import defpackage.gu3;
import defpackage.kq5;
import defpackage.lz9;
import defpackage.nm1;
import defpackage.u28;
import defpackage.u69;
import java.util.Arrays;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class Status extends d1 implements ReflectedParcelable {
    public static final Parcelable.Creator<Status> CREATOR = new u28(22);
    public final int U;
    public final String V;
    public final PendingIntent W;
    public final nm1 X;

    public Status(int i, String str, PendingIntent pendingIntent, nm1 nm1Var) {
        this.U = i;
        this.V = str;
        this.W = pendingIntent;
        this.X = nm1Var;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof Status)) {
            return false;
        }
        Status status = (Status) obj;
        return this.U == status.U && u69.c(this.V, status.V) && u69.c(this.W, status.W) && u69.c(this.X, status.X);
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{Integer.valueOf(this.U), this.V, this.W, this.X});
    }

    public final String toString() {
        gu3 gu3Var = new gu3(this);
        String strL = this.V;
        if (strL == null) {
            int i = this.U;
            switch (i) {
                case -1:
                    strL = "SUCCESS_CACHE";
                    break;
                case 0:
                    strL = "SUCCESS";
                    break;
                case 1:
                case 9:
                case 11:
                case 12:
                default:
                    strL = kq5.l(i, "unknown status code: ", new StringBuilder(String.valueOf(i).length() + 21));
                    break;
                case 2:
                    strL = "SERVICE_VERSION_UPDATE_REQUIRED";
                    break;
                case 3:
                    strL = "SERVICE_DISABLED";
                    break;
                case 4:
                    strL = "SIGN_IN_REQUIRED";
                    break;
                case 5:
                    strL = "INVALID_ACCOUNT";
                    break;
                case 6:
                    strL = "RESOLUTION_REQUIRED";
                    break;
                case 7:
                    strL = "NETWORK_ERROR";
                    break;
                case 8:
                    strL = "INTERNAL_ERROR";
                    break;
                case 10:
                    strL = "DEVELOPER_ERROR";
                    break;
                case 13:
                    strL = "ERROR";
                    break;
                case 14:
                    strL = "INTERRUPTED";
                    break;
                case 15:
                    strL = "TIMEOUT";
                    break;
                case 16:
                    strL = "CANCELED";
                    break;
                case 17:
                    strL = "API_NOT_CONNECTED";
                    break;
                case 18:
                    strL = "DEAD_CLIENT";
                    break;
                case 19:
                    strL = "REMOTE_EXCEPTION";
                    break;
                case 20:
                    strL = "CONNECTION_SUSPENDED_DURING_CALL";
                    break;
                case 21:
                    strL = "RECONNECTION_TIMED_OUT_DURING_UPDATE";
                    break;
                case 22:
                    strL = "RECONNECTION_TIMED_OUT";
                    break;
            }
        }
        gu3Var.a(strL, "statusCode");
        gu3Var.a(this.W, "resolution");
        return gu3Var.toString();
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int iM = lz9.m(parcel, 20293);
        lz9.l(parcel, 1, 4);
        parcel.writeInt(this.U);
        lz9.h(parcel, 2, this.V);
        lz9.g(parcel, 3, this.W, i);
        lz9.g(parcel, 4, this.X, i);
        lz9.n(parcel, iM);
    }
}
