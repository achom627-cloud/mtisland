package defpackage;

import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class a48 extends d1 {
    public static final Parcelable.Creator<a48> CREATOR = new u28(8);
    public final int U;
    public final IBinder V;
    public final nm1 W;
    public final boolean X;
    public final boolean Y;

    public a48(int i, IBinder iBinder, nm1 nm1Var, boolean z, boolean z2) {
        this.U = i;
        this.V = iBinder;
        this.W = nm1Var;
        this.X = z;
        this.Y = z2;
    }

    public final boolean equals(Object obj) {
        Object yz9Var;
        if (obj == null) {
            return false;
        }
        if (this != obj) {
            if (!(obj instanceof a48)) {
                return false;
            }
            a48 a48Var = (a48) obj;
            if (!this.W.equals(a48Var.W)) {
                return false;
            }
            Object yz9Var2 = null;
            IBinder iBinder = this.V;
            if (iBinder == null) {
                yz9Var = null;
            } else {
                int i = u2.e;
                IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.common.internal.IAccountAccessor");
                yz9Var = iInterfaceQueryLocalInterface instanceof rp3 ? (rp3) iInterfaceQueryLocalInterface : new yz9(iBinder, "com.google.android.gms.common.internal.IAccountAccessor", 1);
            }
            IBinder iBinder2 = a48Var.V;
            if (iBinder2 != null) {
                int i2 = u2.e;
                IInterface iInterfaceQueryLocalInterface2 = iBinder2.queryLocalInterface("com.google.android.gms.common.internal.IAccountAccessor");
                yz9Var2 = iInterfaceQueryLocalInterface2 instanceof rp3 ? (rp3) iInterfaceQueryLocalInterface2 : new yz9(iBinder2, "com.google.android.gms.common.internal.IAccountAccessor", 1);
            }
            if (!u69.c(yz9Var, yz9Var2)) {
                return false;
            }
        }
        return true;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int iM = lz9.m(parcel, 20293);
        lz9.l(parcel, 1, 4);
        parcel.writeInt(this.U);
        lz9.f(parcel, 2, this.V);
        lz9.g(parcel, 3, this.W, i);
        lz9.l(parcel, 4, 4);
        parcel.writeInt(this.X ? 1 : 0);
        lz9.l(parcel, 5, 4);
        parcel.writeInt(this.Y ? 1 : 0);
        lz9.n(parcel, iM);
    }
}
