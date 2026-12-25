package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class my2 extends d1 {
    public static final Parcelable.Creator<my2> CREATOR = new u28(20);
    public final String U;
    public final int V;
    public final long W;
    public final boolean X;

    public my2(String str, int i, long j, boolean z) {
        this.U = str;
        this.V = i;
        this.W = j;
        this.X = z;
    }

    public final long a() {
        long j = this.W;
        return j == -1 ? this.V : j;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof my2) {
            my2 my2Var = (my2) obj;
            if (u69.c(this.U, my2Var.U) && a() == my2Var.a() && this.X == my2Var.X) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.U, Long.valueOf(a()), Boolean.valueOf(this.X)});
    }

    public final String toString() {
        gu3 gu3Var = new gu3(this);
        gu3Var.a(this.U, "name");
        gu3Var.a(Long.valueOf(a()), "version");
        gu3Var.a(Boolean.valueOf(this.X), "is_fully_rolled_out");
        return gu3Var.toString();
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int iM = lz9.m(parcel, 20293);
        lz9.h(parcel, 1, this.U);
        lz9.l(parcel, 2, 4);
        parcel.writeInt(this.V);
        long jA = a();
        lz9.l(parcel, 3, 8);
        parcel.writeLong(jA);
        lz9.l(parcel, 4, 4);
        parcel.writeInt(this.X ? 1 : 0);
        lz9.n(parcel, iM);
    }

    public my2(long j, String str) {
        this(str, -1, j, false);
    }
}
