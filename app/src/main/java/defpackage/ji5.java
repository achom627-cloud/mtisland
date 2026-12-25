package defpackage;

import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class ji5 extends a07 implements Parcelable, nw6 {
    public static final Parcelable.Creator<ji5> CREATOR = new ii5(0);
    public final pw6 V;
    public ow6 W;

    public ji5(Object obj, pw6 pw6Var) {
        this.V = pw6Var;
        dw6 dw6VarJ = iw6.j();
        ow6 ow6Var = new ow6(dw6VarJ.g(), obj);
        if (!(dw6VarJ instanceof oe3)) {
            ow6Var.b = new ow6(1L, obj);
        }
        this.W = ow6Var;
    }

    @Override // defpackage.zz6
    public final c07 b() {
        return this.W;
    }

    @Override // defpackage.zz6
    public final c07 c(c07 c07Var, c07 c07Var2, c07 c07Var3) {
        if (this.V.c(((ow6) c07Var2).c, ((ow6) c07Var3).c)) {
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
        this.W = (ow6) c07Var;
    }

    @Override // defpackage.nw6
    public final pw6 f() {
        return this.V;
    }

    @Override // defpackage.qz6
    public final Object getValue() {
        return ((ow6) iw6.t(this.W, this)).c;
    }

    @Override // defpackage.oy4
    public final void setValue(Object obj) {
        dw6 dw6VarJ;
        ow6 ow6Var = (ow6) iw6.h(this.W);
        if (this.V.c(ow6Var.c, obj)) {
            return;
        }
        ow6 ow6Var2 = this.W;
        synchronized (iw6.c) {
            dw6VarJ = iw6.j();
            ((ow6) iw6.o(ow6Var2, this, dw6VarJ, ow6Var)).c = obj;
        }
        iw6.n(dw6VarJ, this);
    }

    public final String toString() {
        return "MutableState(value=" + ((ow6) iw6.h(this.W)).c + ")@" + hashCode();
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int i2;
        parcel.writeValue(getValue());
        lo8 lo8Var = lo8.Z;
        pw6 pw6Var = this.V;
        if (oz3.d(pw6Var, lo8Var)) {
            i2 = 0;
        } else if (oz3.d(pw6Var, z09.b0)) {
            i2 = 1;
        } else {
            if (!oz3.d(pw6Var, hu4.a0)) {
                ev2.r("Only known types of MutableState's SnapshotMutationPolicy are supported");
                return;
            }
            i2 = 2;
        }
        parcel.writeInt(i2);
    }
}
