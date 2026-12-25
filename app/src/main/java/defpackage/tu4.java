package defpackage;

import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class tu4 extends d1 {
    public static final Parcelable.Creator<tu4> CREATOR = new u28(2);
    public final int U;
    public final boolean V;

    public tu4(int i, boolean z) {
        this.U = i;
        this.V = z;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int iM = lz9.m(parcel, 20293);
        lz9.l(parcel, 1, 4);
        parcel.writeInt(this.U);
        lz9.l(parcel, 2, 4);
        parcel.writeInt(this.V ? 1 : 0);
        lz9.n(parcel, iM);
    }
}
