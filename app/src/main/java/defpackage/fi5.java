package defpackage;

import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class fi5 extends a07 implements Parcelable, nw6, oy4, qz6 {
    public static final Parcelable.Creator<fi5> CREATOR = new y3(18);
    public kw6 V;

    public fi5(float f) {
        dw6 dw6VarJ = iw6.j();
        kw6 kw6Var = new kw6(f, dw6VarJ.g());
        if (!(dw6VarJ instanceof oe3)) {
            kw6Var.b = new kw6(f, 1L);
        }
        this.V = kw6Var;
    }

    @Override // defpackage.zz6
    public final c07 b() {
        return this.V;
    }

    @Override // defpackage.zz6
    public final c07 c(c07 c07Var, c07 c07Var2, c07 c07Var3) {
        if (((kw6) c07Var2).c == ((kw6) c07Var3).c) {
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
        this.V = (kw6) c07Var;
    }

    @Override // defpackage.nw6
    public final pw6 f() {
        return z09.b0;
    }

    public final float i() {
        return ((kw6) iw6.t(this.V, this)).c;
    }

    @Override // defpackage.qz6
    /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
    public Float getValue() {
        return Float.valueOf(i());
    }

    public final void k(float f) {
        dw6 dw6VarJ;
        kw6 kw6Var = (kw6) iw6.h(this.V);
        if (kw6Var.c == f) {
            return;
        }
        kw6 kw6Var2 = this.V;
        synchronized (iw6.c) {
            dw6VarJ = iw6.j();
            ((kw6) iw6.o(kw6Var2, this, dw6VarJ, kw6Var)).c = f;
        }
        iw6.n(dw6VarJ, this);
    }

    @Override // defpackage.oy4
    public void setValue(Object obj) {
        k(((Number) obj).floatValue());
    }

    public final String toString() {
        return "MutableFloatState(value=" + ((kw6) iw6.h(this.V)).c + ")@" + hashCode();
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        parcel.writeFloat(i());
    }
}
