package defpackage;

import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class h8a extends d1 {
    public static final Parcelable.Creator<h8a> CREATOR = new h7a(6);
    public final p8a U;
    public final String V;
    public final String W;
    public final r8a[] X;
    public final l8a[] Y;
    public final String[] Z;
    public final b8a[] a0;

    public h8a(p8a p8aVar, String str, String str2, r8a[] r8aVarArr, l8a[] l8aVarArr, String[] strArr, b8a[] b8aVarArr) {
        this.U = p8aVar;
        this.V = str;
        this.W = str2;
        this.X = r8aVarArr;
        this.Y = l8aVarArr;
        this.Z = strArr;
        this.a0 = b8aVarArr;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int iM = lz9.m(parcel, 20293);
        lz9.g(parcel, 1, this.U, i);
        lz9.h(parcel, 2, this.V);
        lz9.h(parcel, 3, this.W);
        lz9.j(parcel, 4, this.X, i);
        lz9.j(parcel, 5, this.Y, i);
        lz9.i(parcel, 6, this.Z);
        lz9.j(parcel, 7, this.a0, i);
        lz9.n(parcel, iM);
    }
}
