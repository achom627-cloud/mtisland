package defpackage;

import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class qr4 extends d1 {
    public static final Parcelable.Creator<qr4> CREATOR = new u28(6);
    public final int U;
    public final int V;
    public final int W;
    public final long X;
    public final long Y;
    public final String Z;
    public final String a0;
    public final int b0;
    public final int c0;

    public qr4(int i, int i2, int i3, long j, long j2, String str, String str2, int i4, int i5) {
        this.U = i;
        this.V = i2;
        this.W = i3;
        this.X = j;
        this.Y = j2;
        this.Z = str;
        this.a0 = str2;
        this.b0 = i4;
        this.c0 = i5;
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
        lz9.l(parcel, 4, 8);
        parcel.writeLong(this.X);
        lz9.l(parcel, 5, 8);
        parcel.writeLong(this.Y);
        lz9.h(parcel, 6, this.Z);
        lz9.h(parcel, 7, this.a0);
        lz9.l(parcel, 8, 4);
        parcel.writeInt(this.b0);
        lz9.l(parcel, 9, 4);
        parcel.writeInt(this.c0);
        lz9.n(parcel, iM);
    }
}
