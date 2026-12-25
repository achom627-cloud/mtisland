package defpackage;

import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class eh9 extends d1 {
    public static final Parcelable.Creator<eh9> CREATOR = new h7a(2);
    public rr9 U;
    public String V;
    public String W;
    public yt9[] X;
    public en9[] Y;
    public String[] Z;
    public w69[] a0;

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int iM = lz9.m(parcel, 20293);
        lz9.g(parcel, 2, this.U, i);
        lz9.h(parcel, 3, this.V);
        lz9.h(parcel, 4, this.W);
        lz9.j(parcel, 5, this.X, i);
        lz9.j(parcel, 6, this.Y, i);
        lz9.i(parcel, 7, this.Z);
        lz9.j(parcel, 8, this.a0, i);
        lz9.n(parcel, iM);
    }
}
