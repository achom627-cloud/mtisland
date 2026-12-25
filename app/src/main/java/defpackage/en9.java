package defpackage;

import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class en9 extends d1 {
    public static final Parcelable.Creator<en9> CREATOR = new u28(10);
    public int U;
    public String V;
    public String W;
    public String X;

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int iM = lz9.m(parcel, 20293);
        int i2 = this.U;
        lz9.l(parcel, 2, 4);
        parcel.writeInt(i2);
        lz9.h(parcel, 3, this.V);
        lz9.h(parcel, 4, this.W);
        lz9.h(parcel, 5, this.X);
        lz9.n(parcel, iM);
    }
}
