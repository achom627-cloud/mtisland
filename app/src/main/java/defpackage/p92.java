package defpackage;

import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class p92 implements Parcelable {
    public static final Parcelable.Creator<p92> CREATOR = new y3(5);
    public final int U;

    public p92(int i) {
        this.U = i;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof p92) && this.U == ((p92) obj).U;
    }

    public final int hashCode() {
        return Integer.hashCode(this.U);
    }

    public final String toString() {
        return j33.m(this.U, "DefaultLazyKey(index=", ")");
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        parcel.writeInt(this.U);
    }
}
