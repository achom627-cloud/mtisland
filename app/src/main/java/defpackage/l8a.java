package defpackage;

import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class l8a extends d1 {
    public static final Parcelable.Creator<l8a> CREATOR = new h7a(8);
    public final int U;
    public final String V;
    public final String W;
    public final String X;

    public l8a(int i, String str, String str2, String str3) {
        this.U = i;
        this.V = str;
        this.W = str2;
        this.X = str3;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int iM = lz9.m(parcel, 20293);
        lz9.l(parcel, 1, 4);
        parcel.writeInt(this.U);
        lz9.h(parcel, 2, this.V);
        lz9.h(parcel, 3, this.W);
        lz9.h(parcel, 4, this.X);
        lz9.n(parcel, iM);
    }
}
