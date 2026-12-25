package defpackage;

import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class p8a extends d1 {
    public static final Parcelable.Creator<p8a> CREATOR = new h7a(10);
    public final String U;
    public final String V;
    public final String W;
    public final String X;
    public final String Y;
    public final String Z;
    public final String a0;

    public p8a(String str, String str2, String str3, String str4, String str5, String str6, String str7) {
        this.U = str;
        this.V = str2;
        this.W = str3;
        this.X = str4;
        this.Y = str5;
        this.Z = str6;
        this.a0 = str7;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int iM = lz9.m(parcel, 20293);
        lz9.h(parcel, 1, this.U);
        lz9.h(parcel, 2, this.V);
        lz9.h(parcel, 3, this.W);
        lz9.h(parcel, 4, this.X);
        lz9.h(parcel, 5, this.Y);
        lz9.h(parcel, 6, this.Z);
        lz9.h(parcel, 7, this.a0);
        lz9.n(parcel, iM);
    }
}
