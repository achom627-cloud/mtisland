package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class w87 extends d1 {
    public static final Parcelable.Creator<w87> CREATOR = new y3(27);
    public final int U;
    public List V;

    public w87(int i, List list) {
        this.U = i;
        this.V = list;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int iM = lz9.m(parcel, 20293);
        lz9.l(parcel, 1, 4);
        parcel.writeInt(this.U);
        lz9.k(parcel, 2, this.V);
        lz9.n(parcel, iM);
    }
}
