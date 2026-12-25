package defpackage;

import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class j86 extends d1 {
    public static final Parcelable.Creator<j86> CREATOR = new u28(16);
    public final int U;
    public final boolean V;
    public final boolean W;
    public final int X;
    public final int Y;

    public j86(int i, boolean z, boolean z2, int i2, int i3) {
        this.U = i;
        this.V = z;
        this.W = z2;
        this.X = i2;
        this.Y = i3;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int iM = lz9.m(parcel, 20293);
        lz9.l(parcel, 1, 4);
        parcel.writeInt(this.U);
        lz9.l(parcel, 2, 4);
        parcel.writeInt(this.V ? 1 : 0);
        lz9.l(parcel, 3, 4);
        parcel.writeInt(this.W ? 1 : 0);
        lz9.l(parcel, 4, 4);
        parcel.writeInt(this.X);
        lz9.l(parcel, 5, 4);
        parcel.writeInt(this.Y);
        lz9.n(parcel, iM);
    }
}
