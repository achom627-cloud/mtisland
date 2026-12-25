package defpackage;

import android.graphics.Point;
import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class y1a extends d1 {
    public static final Parcelable.Creator<y1a> CREATOR = new u28(28);
    public int U;
    public String V;
    public String W;
    public int X;
    public Point[] Y;
    public en9 Z;
    public yt9 a0;
    public vv9 b0;
    public wz9 c0;
    public rx9 d0;
    public lp9 e0;
    public rd9 f0;
    public eh9 g0;
    public pk9 h0;
    public byte[] i0;
    public boolean j0;
    public double k0;

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int iM = lz9.m(parcel, 20293);
        int i2 = this.U;
        lz9.l(parcel, 2, 4);
        parcel.writeInt(i2);
        lz9.h(parcel, 3, this.V);
        lz9.h(parcel, 4, this.W);
        int i3 = this.X;
        lz9.l(parcel, 5, 4);
        parcel.writeInt(i3);
        lz9.j(parcel, 6, this.Y, i);
        lz9.g(parcel, 7, this.Z, i);
        lz9.g(parcel, 8, this.a0, i);
        lz9.g(parcel, 9, this.b0, i);
        lz9.g(parcel, 10, this.c0, i);
        lz9.g(parcel, 11, this.d0, i);
        lz9.g(parcel, 12, this.e0, i);
        lz9.g(parcel, 13, this.f0, i);
        lz9.g(parcel, 14, this.g0, i);
        lz9.g(parcel, 15, this.h0, i);
        byte[] bArr = this.i0;
        if (bArr != null) {
            int iM2 = lz9.m(parcel, 16);
            parcel.writeByteArray(bArr);
            lz9.n(parcel, iM2);
        }
        boolean z = this.j0;
        lz9.l(parcel, 17, 4);
        parcel.writeInt(z ? 1 : 0);
        double d = this.k0;
        lz9.l(parcel, 18, 8);
        parcel.writeDouble(d);
        lz9.n(parcel, iM);
    }
}
