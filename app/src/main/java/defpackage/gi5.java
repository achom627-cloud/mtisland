package defpackage;

import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class gi5 extends a07 implements Parcelable, nw6, vx3, oy4 {
    public static final Parcelable.Creator<gi5> CREATOR = new y3(19);
    public lw6 V;

    public gi5(int i) {
        dw6 dw6VarJ = iw6.j();
        lw6 lw6Var = new lw6(i, dw6VarJ.g());
        if (!(dw6VarJ instanceof oe3)) {
            lw6Var.b = new lw6(i, 1L);
        }
        this.V = lw6Var;
    }

    @Override // defpackage.vx3
    public final int a() {
        return ((lw6) iw6.t(this.V, this)).c;
    }

    @Override // defpackage.zz6
    public final c07 b() {
        return this.V;
    }

    @Override // defpackage.zz6
    public final c07 c(c07 c07Var, c07 c07Var2, c07 c07Var3) {
        if (((lw6) c07Var2).c == ((lw6) c07Var3).c) {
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
        this.V = (lw6) c07Var;
    }

    @Override // defpackage.nw6
    public final pw6 f() {
        return z09.b0;
    }

    @Override // defpackage.qz6
    public Object getValue() {
        return Integer.valueOf(a());
    }

    public final void i(int i) {
        dw6 dw6VarJ;
        lw6 lw6Var = (lw6) iw6.h(this.V);
        if (lw6Var.c != i) {
            lw6 lw6Var2 = this.V;
            synchronized (iw6.c) {
                dw6VarJ = iw6.j();
                ((lw6) iw6.o(lw6Var2, this, dw6VarJ, lw6Var)).c = i;
            }
            iw6.n(dw6VarJ, this);
        }
    }

    @Override // defpackage.oy4
    public void setValue(Object obj) {
        i(((Number) obj).intValue());
    }

    public final String toString() {
        return hi0.i(((lw6) iw6.h(this.V)).c, hashCode(), "MutableIntState(value=", ")@");
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        parcel.writeInt(a());
    }
}
