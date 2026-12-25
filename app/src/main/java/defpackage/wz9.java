package defpackage;

import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class wz9 extends d1 {
    public static final Parcelable.Creator<wz9> CREATOR = new u28(17);
    public String U;
    public String V;
    public int W;

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int iM = lz9.m(parcel, 20293);
        lz9.h(parcel, 2, this.U);
        lz9.h(parcel, 3, this.V);
        int i2 = this.W;
        lz9.l(parcel, 4, 4);
        parcel.writeInt(i2);
        lz9.n(parcel, iM);
    }
}
