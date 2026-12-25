package defpackage;

import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class xv9 extends d1 {
    public static final Parcelable.Creator<xv9> CREATOR = new u28(27);
    public final boolean U;
    public final String V;
    public final int W;
    public final int X;
    public final long Y;

    public xv9(boolean z, String str, int i, int i2, long j) {
        this.U = z;
        this.V = str;
        this.W = aa9.e(i) - 1;
        this.X = o79.c(i2) - 1;
        this.Y = j;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int iM = lz9.m(parcel, 20293);
        lz9.l(parcel, 1, 4);
        parcel.writeInt(this.U ? 1 : 0);
        lz9.h(parcel, 2, this.V);
        lz9.l(parcel, 3, 4);
        parcel.writeInt(this.W);
        lz9.l(parcel, 4, 4);
        parcel.writeInt(this.X);
        lz9.l(parcel, 5, 8);
        parcel.writeLong(this.Y);
        lz9.n(parcel, iM);
    }
}
