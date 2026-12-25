package defpackage;

import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class d8a extends d1 {
    public static final Parcelable.Creator<d8a> CREATOR = new h7a(4);
    public final int U;
    public final int V;
    public final int W;
    public final int X;
    public final int Y;
    public final int Z;
    public final boolean a0;
    public final String b0;

    public d8a(int i, int i2, int i3, int i4, int i5, int i6, boolean z, String str) {
        this.U = i;
        this.V = i2;
        this.W = i3;
        this.X = i4;
        this.Y = i5;
        this.Z = i6;
        this.a0 = z;
        this.b0 = str;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int iM = lz9.m(parcel, 20293);
        lz9.l(parcel, 1, 4);
        parcel.writeInt(this.U);
        lz9.l(parcel, 2, 4);
        parcel.writeInt(this.V);
        lz9.l(parcel, 3, 4);
        parcel.writeInt(this.W);
        lz9.l(parcel, 4, 4);
        parcel.writeInt(this.X);
        lz9.l(parcel, 5, 4);
        parcel.writeInt(this.Y);
        lz9.l(parcel, 6, 4);
        parcel.writeInt(this.Z);
        lz9.l(parcel, 7, 4);
        parcel.writeInt(this.a0 ? 1 : 0);
        lz9.h(parcel, 8, this.b0);
        lz9.n(parcel, iM);
    }
}
