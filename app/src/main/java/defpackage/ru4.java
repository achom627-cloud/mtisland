package defpackage;

import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class ru4 extends d1 {
    public static final Parcelable.Creator<ru4> CREATOR = new y3(26);
    public final boolean U;
    public final int V;

    public ru4(int i, boolean z) {
        this.U = z;
        this.V = i;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int iM = lz9.m(parcel, 20293);
        lz9.l(parcel, 1, 4);
        parcel.writeInt(this.U ? 1 : 0);
        lz9.l(parcel, 2, 4);
        parcel.writeInt(this.V);
        lz9.n(parcel, iM);
    }
}
