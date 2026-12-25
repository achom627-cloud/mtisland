package defpackage;

import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class n8a extends d1 {
    public static final Parcelable.Creator<n8a> CREATOR = new h7a(9);
    public final double U;
    public final double V;

    public n8a(double d, double d2) {
        this.U = d;
        this.V = d2;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int iM = lz9.m(parcel, 20293);
        lz9.l(parcel, 1, 8);
        parcel.writeDouble(this.U);
        lz9.l(parcel, 2, 8);
        parcel.writeDouble(this.V);
        lz9.n(parcel, iM);
    }
}
