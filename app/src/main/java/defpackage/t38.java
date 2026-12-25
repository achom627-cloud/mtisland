package defpackage;

import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class t38 extends d1 {
    public static final Parcelable.Creator<t38> CREATOR = new u28(5);
    public final int U;
    public final nm1 V;
    public final a48 W;

    public t38(int i, nm1 nm1Var, a48 a48Var) {
        this.U = i;
        this.V = nm1Var;
        this.W = a48Var;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int iM = lz9.m(parcel, 20293);
        lz9.l(parcel, 1, 4);
        parcel.writeInt(this.U);
        lz9.g(parcel, 2, this.V, i);
        lz9.g(parcel, 3, this.W, i);
        lz9.n(parcel, iM);
    }
}
