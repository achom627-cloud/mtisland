package defpackage;

import android.content.Intent;
import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class s28 extends d1 {
    public static final Parcelable.Creator<s28> CREATOR = new y3(29);
    public final int U;
    public final int V;
    public final Intent W;

    public s28(int i, int i2, Intent intent) {
        this.U = i;
        this.V = i2;
        this.W = intent;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int iM = lz9.m(parcel, 20293);
        lz9.l(parcel, 1, 4);
        parcel.writeInt(this.U);
        lz9.l(parcel, 2, 4);
        parcel.writeInt(this.V);
        lz9.g(parcel, 3, this.W, i);
        lz9.n(parcel, iM);
    }
}
