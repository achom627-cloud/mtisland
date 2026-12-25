package defpackage;

import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class w73 implements Parcelable {
    public static final Parcelable.Creator<w73> CREATOR = new y3(8);
    public final String U;
    public final String V;
    public final boolean W;
    public final int X;
    public final int Y;
    public final String Z;
    public final boolean a0;
    public final boolean b0;
    public final boolean c0;
    public final Bundle d0;
    public final boolean e0;
    public final int f0;
    public Bundle g0;

    public w73(Parcel parcel) {
        this.U = parcel.readString();
        this.V = parcel.readString();
        this.W = parcel.readInt() != 0;
        this.X = parcel.readInt();
        this.Y = parcel.readInt();
        this.Z = parcel.readString();
        this.a0 = parcel.readInt() != 0;
        this.b0 = parcel.readInt() != 0;
        this.c0 = parcel.readInt() != 0;
        this.d0 = parcel.readBundle();
        this.e0 = parcel.readInt() != 0;
        this.g0 = parcel.readBundle();
        this.f0 = parcel.readInt();
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder(128);
        sb.append("FragmentState{");
        sb.append(this.U);
        sb.append(" (");
        sb.append(this.V);
        sb.append(")}:");
        if (this.W) {
            sb.append(" fromLayout");
        }
        int i = this.Y;
        if (i != 0) {
            sb.append(" id=0x");
            sb.append(Integer.toHexString(i));
        }
        String str = this.Z;
        if (str != null && !str.isEmpty()) {
            sb.append(" tag=");
            sb.append(str);
        }
        if (this.a0) {
            sb.append(" retainInstance");
        }
        if (this.b0) {
            sb.append(" removing");
        }
        if (this.c0) {
            sb.append(" detached");
        }
        if (this.e0) {
            sb.append(" hidden");
        }
        return sb.toString();
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        parcel.writeString(this.U);
        parcel.writeString(this.V);
        parcel.writeInt(this.W ? 1 : 0);
        parcel.writeInt(this.X);
        parcel.writeInt(this.Y);
        parcel.writeString(this.Z);
        parcel.writeInt(this.a0 ? 1 : 0);
        parcel.writeInt(this.b0 ? 1 : 0);
        parcel.writeInt(this.c0 ? 1 : 0);
        parcel.writeBundle(this.d0);
        parcel.writeInt(this.e0 ? 1 : 0);
        parcel.writeBundle(this.g0);
        parcel.writeInt(this.f0);
    }

    public w73(e73 e73Var) {
        this.U = e73Var.getClass().getName();
        this.V = e73Var.Y;
        this.W = e73Var.g0;
        this.X = e73Var.p0;
        this.Y = e73Var.q0;
        this.Z = e73Var.r0;
        this.a0 = e73Var.u0;
        this.b0 = e73Var.f0;
        this.c0 = e73Var.t0;
        this.d0 = e73Var.Z;
        this.e0 = e73Var.s0;
        this.f0 = e73Var.E0.ordinal();
    }
}
