package defpackage;

import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class c9a extends d1 {
    public static final Parcelable.Creator<c9a> CREATOR = new h7a(14);
    public final String U;
    public final String V;
    public final int W;

    public c9a(int i, String str, String str2) {
        this.U = str;
        this.V = str2;
        this.W = i;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int iM = lz9.m(parcel, 20293);
        lz9.h(parcel, 1, this.U);
        lz9.h(parcel, 2, this.V);
        lz9.l(parcel, 3, 4);
        parcel.writeInt(this.W);
        lz9.n(parcel, iM);
    }
}
