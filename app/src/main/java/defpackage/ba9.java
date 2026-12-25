package defpackage;

import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class ba9 extends d1 {
    public static final Parcelable.Creator<ba9> CREATOR = new u28(24);
    public Bundle U;
    public my2[] V;
    public int W;
    public rm1 X;

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int iM = lz9.m(parcel, 20293);
        Bundle bundle = this.U;
        if (bundle != null) {
            int iM2 = lz9.m(parcel, 1);
            parcel.writeBundle(bundle);
            lz9.n(parcel, iM2);
        }
        lz9.j(parcel, 2, this.V, i);
        int i2 = this.W;
        lz9.l(parcel, 3, 4);
        parcel.writeInt(i2);
        lz9.g(parcel, 4, this.X, i);
        lz9.n(parcel, iM);
    }
}
