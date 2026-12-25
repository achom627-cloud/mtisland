package defpackage;

import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class j8a extends d1 {
    public static final Parcelable.Creator<j8a> CREATOR = new h7a(7);
    public final String U;
    public final String V;
    public final String W;
    public final String X;
    public final String Y;
    public final String Z;
    public final String a0;
    public final String b0;
    public final String c0;
    public final String d0;
    public final String e0;
    public final String f0;
    public final String g0;
    public final String h0;

    public j8a(String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, String str9, String str10, String str11, String str12, String str13, String str14) {
        this.U = str;
        this.V = str2;
        this.W = str3;
        this.X = str4;
        this.Y = str5;
        this.Z = str6;
        this.a0 = str7;
        this.b0 = str8;
        this.c0 = str9;
        this.d0 = str10;
        this.e0 = str11;
        this.f0 = str12;
        this.g0 = str13;
        this.h0 = str14;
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
        lz9.h(parcel, 8, this.b0);
        lz9.h(parcel, 9, this.c0);
        lz9.h(parcel, 10, this.d0);
        lz9.h(parcel, 11, this.e0);
        lz9.h(parcel, 12, this.f0);
        lz9.h(parcel, 13, this.g0);
        lz9.h(parcel, 14, this.h0);
        lz9.n(parcel, iM);
    }
}
