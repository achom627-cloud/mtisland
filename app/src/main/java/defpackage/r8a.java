package defpackage;

import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class r8a extends d1 {
    public static final Parcelable.Creator<r8a> CREATOR = new h7a(11);
    public final int U;
    public final String V;

    public r8a(String str, int i) {
        this.U = i;
        this.V = str;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int iM = lz9.m(parcel, 20293);
        lz9.l(parcel, 1, 4);
        parcel.writeInt(this.U);
        lz9.h(parcel, 2, this.V);
        lz9.n(parcel, iM);
    }
}
