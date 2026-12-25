package defpackage;

import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class vd8 extends d1 {
    public static final Parcelable.Creator<vd8> CREATOR = new u28(19);
    public int U;
    public final int V;
    public final int W;
    public final long X;
    public final int Y;

    public vd8(int i, int i2, int i3, int i4, long j) {
        this.U = i;
        this.V = i2;
        this.W = i3;
        this.X = j;
        this.Y = i4;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int iM = lz9.m(parcel, 20293);
        int i2 = this.U;
        lz9.l(parcel, 2, 4);
        parcel.writeInt(i2);
        lz9.l(parcel, 3, 4);
        parcel.writeInt(this.V);
        lz9.l(parcel, 4, 4);
        parcel.writeInt(this.W);
        lz9.l(parcel, 5, 8);
        parcel.writeLong(this.X);
        lz9.l(parcel, 6, 4);
        parcel.writeInt(this.Y);
        lz9.n(parcel, iM);
    }
}
