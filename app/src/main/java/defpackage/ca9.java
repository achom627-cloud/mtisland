package defpackage;

import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class ca9 extends d1 {
    public static final Parcelable.Creator<ca9> CREATOR = new u28(29);
    public int U;
    public int V;
    public int W;
    public int X;
    public int Y;
    public int Z;
    public boolean a0;
    public String b0;

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int iM = lz9.m(parcel, 20293);
        int i2 = this.U;
        lz9.l(parcel, 2, 4);
        parcel.writeInt(i2);
        int i3 = this.V;
        lz9.l(parcel, 3, 4);
        parcel.writeInt(i3);
        int i4 = this.W;
        lz9.l(parcel, 4, 4);
        parcel.writeInt(i4);
        int i5 = this.X;
        lz9.l(parcel, 5, 4);
        parcel.writeInt(i5);
        int i6 = this.Y;
        lz9.l(parcel, 6, 4);
        parcel.writeInt(i6);
        int i7 = this.Z;
        lz9.l(parcel, 7, 4);
        parcel.writeInt(i7);
        boolean z = this.a0;
        lz9.l(parcel, 8, 4);
        parcel.writeInt(z ? 1 : 0);
        lz9.h(parcel, 9, this.b0);
        lz9.n(parcel, iM);
    }
}
