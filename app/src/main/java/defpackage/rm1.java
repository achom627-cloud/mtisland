package defpackage;

import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class rm1 extends d1 {
    public static final Parcelable.Creator<rm1> CREATOR = new u28(25);
    public final j86 U;
    public final boolean V;
    public final boolean W;
    public final int[] X;
    public final int Y;
    public final int[] Z;

    public rm1(j86 j86Var, boolean z, boolean z2, int[] iArr, int i, int[] iArr2) {
        this.U = j86Var;
        this.V = z;
        this.W = z2;
        this.X = iArr;
        this.Y = i;
        this.Z = iArr2;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int iM = lz9.m(parcel, 20293);
        lz9.g(parcel, 1, this.U, i);
        lz9.l(parcel, 2, 4);
        parcel.writeInt(this.V ? 1 : 0);
        lz9.l(parcel, 3, 4);
        parcel.writeInt(this.W ? 1 : 0);
        int[] iArr = this.X;
        if (iArr != null) {
            int iM2 = lz9.m(parcel, 4);
            parcel.writeIntArray(iArr);
            lz9.n(parcel, iM2);
        }
        lz9.l(parcel, 5, 4);
        parcel.writeInt(this.Y);
        int[] iArr2 = this.Z;
        if (iArr2 != null) {
            int iM3 = lz9.m(parcel, 6);
            parcel.writeIntArray(iArr2);
            lz9.n(parcel, iM3);
        }
        lz9.n(parcel, iM);
    }
}
