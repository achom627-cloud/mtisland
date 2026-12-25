package defpackage;

import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class rr9 extends d1 {
    public static final Parcelable.Creator<rr9> CREATOR = new u28(12);
    public String U;
    public String V;
    public String W;
    public String X;
    public String Y;
    public String Z;
    public String a0;

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int iM = lz9.m(parcel, 20293);
        lz9.h(parcel, 2, this.U);
        lz9.h(parcel, 3, this.V);
        lz9.h(parcel, 4, this.W);
        lz9.h(parcel, 5, this.X);
        lz9.h(parcel, 6, this.Y);
        lz9.h(parcel, 7, this.Z);
        lz9.h(parcel, 8, this.a0);
        lz9.n(parcel, iM);
    }
}
