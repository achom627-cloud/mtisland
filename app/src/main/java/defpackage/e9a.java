package defpackage;

import android.graphics.Point;
import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class e9a extends d1 {
    public static final Parcelable.Creator<e9a> CREATOR = new h7a(3);
    public final int U;
    public final String V;
    public final String W;
    public final byte[] X;
    public final Point[] Y;
    public final int Z;
    public final l8a a0;
    public final r8a b0;
    public final t8a c0;
    public final c9a d0;
    public final v8a e0;
    public final n8a f0;
    public final f8a g0;
    public final h8a h0;
    public final j8a i0;

    public e9a(int i, String str, String str2, byte[] bArr, Point[] pointArr, int i2, l8a l8aVar, r8a r8aVar, t8a t8aVar, c9a c9aVar, v8a v8aVar, n8a n8aVar, f8a f8aVar, h8a h8aVar, j8a j8aVar) {
        this.U = i;
        this.V = str;
        this.W = str2;
        this.X = bArr;
        this.Y = pointArr;
        this.Z = i2;
        this.a0 = l8aVar;
        this.b0 = r8aVar;
        this.c0 = t8aVar;
        this.d0 = c9aVar;
        this.e0 = v8aVar;
        this.f0 = n8aVar;
        this.g0 = f8aVar;
        this.h0 = h8aVar;
        this.i0 = j8aVar;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int iM = lz9.m(parcel, 20293);
        lz9.l(parcel, 1, 4);
        parcel.writeInt(this.U);
        lz9.h(parcel, 2, this.V);
        lz9.h(parcel, 3, this.W);
        byte[] bArr = this.X;
        if (bArr != null) {
            int iM2 = lz9.m(parcel, 4);
            parcel.writeByteArray(bArr);
            lz9.n(parcel, iM2);
        }
        lz9.j(parcel, 5, this.Y, i);
        lz9.l(parcel, 6, 4);
        parcel.writeInt(this.Z);
        lz9.g(parcel, 7, this.a0, i);
        lz9.g(parcel, 8, this.b0, i);
        lz9.g(parcel, 9, this.c0, i);
        lz9.g(parcel, 10, this.d0, i);
        lz9.g(parcel, 11, this.e0, i);
        lz9.g(parcel, 12, this.f0, i);
        lz9.g(parcel, 13, this.g0, i);
        lz9.g(parcel, 14, this.h0, i);
        lz9.g(parcel, 15, this.i0, i);
        lz9.n(parcel, iM);
    }
}
