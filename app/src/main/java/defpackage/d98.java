package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class d98 extends d1 {
    public static final Parcelable.Creator<d98> CREATOR = new u28(18);
    public int U;
    public boolean V;

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof d98)) {
            return false;
        }
        d98 d98Var = (d98) obj;
        return this.U == d98Var.U && u69.c(Boolean.valueOf(this.V), Boolean.valueOf(d98Var.V));
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{Integer.valueOf(this.U), Boolean.valueOf(this.V)});
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int iM = lz9.m(parcel, 20293);
        int i2 = this.U;
        lz9.l(parcel, 2, 4);
        parcel.writeInt(i2);
        boolean z = this.V;
        lz9.l(parcel, 3, 4);
        parcel.writeInt(z ? 1 : 0);
        lz9.n(parcel, iM);
    }
}
