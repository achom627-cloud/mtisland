package defpackage;

import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class hi5 extends a07 implements Parcelable, nw6, qz6, oy4 {
    public static final Parcelable.Creator<hi5> CREATOR = new y3(20);
    public mw6 V;

    public hi5(long j) {
        dw6 dw6VarJ = iw6.j();
        mw6 mw6Var = new mw6(dw6VarJ.g(), j);
        if (!(dw6VarJ instanceof oe3)) {
            mw6Var.b = new mw6(1L, j);
        }
        this.V = mw6Var;
    }

    @Override // defpackage.zz6
    public final c07 b() {
        return this.V;
    }

    @Override // defpackage.zz6
    public final c07 c(c07 c07Var, c07 c07Var2, c07 c07Var3) {
        if (((mw6) c07Var2).c == ((mw6) c07Var3).c) {
            return c07Var2;
        }
        return null;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    @Override // defpackage.zz6
    public final void e(c07 c07Var) {
        c07Var.getClass();
        this.V = (mw6) c07Var;
    }

    @Override // defpackage.nw6
    public final pw6 f() {
        return z09.b0;
    }

    @Override // defpackage.qz6
    public final Object getValue() {
        return Long.valueOf(i());
    }

    public final long i() {
        return ((mw6) iw6.t(this.V, this)).c;
    }

    public final void j(long j) {
        dw6 dw6VarJ;
        mw6 mw6Var = (mw6) iw6.h(this.V);
        if (mw6Var.c != j) {
            mw6 mw6Var2 = this.V;
            synchronized (iw6.c) {
                dw6VarJ = iw6.j();
                ((mw6) iw6.o(mw6Var2, this, dw6VarJ, mw6Var)).c = j;
            }
            iw6.n(dw6VarJ, this);
        }
    }

    @Override // defpackage.oy4
    public final void setValue(Object obj) {
        j(((Number) obj).longValue());
    }

    public final String toString() {
        return "MutableLongState(value=" + ((mw6) iw6.h(this.V)).c + ")@" + hashCode();
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        parcel.writeLong(i());
    }
}
