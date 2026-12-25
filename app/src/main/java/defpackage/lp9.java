package defpackage;

import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class lp9 extends d1 {
    public static final Parcelable.Creator<lp9> CREATOR = new u28(11);
    public double U;
    public double V;

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int iM = lz9.m(parcel, 20293);
        double d = this.U;
        lz9.l(parcel, 2, 8);
        parcel.writeDouble(d);
        double d2 = this.V;
        lz9.l(parcel, 3, 8);
        parcel.writeDouble(d2);
        lz9.n(parcel, iM);
    }
}
