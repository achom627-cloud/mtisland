package defpackage;

import android.os.Build;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
final class ns0 extends qu4 {
    public final x83 b;
    public final x83 c;
    public final of3 d;

    public ns0(x83 x83Var, x83 x83Var2, of3 of3Var) {
        x83Var.getClass();
        this.b = x83Var;
        this.c = x83Var2;
        this.d = of3Var;
    }

    @Override // defpackage.qu4
    public final ku4 d() {
        int i = Build.VERSION.SDK_INT;
        of3 of3Var = this.d;
        x83 x83Var = this.c;
        x83 x83Var2 = this.b;
        return i >= 33 ? new ps0(x83Var2, x83Var, of3Var) : new os0(x83Var2, x83Var, of3Var);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ns0)) {
            return false;
        }
        ns0 ns0Var = (ns0) obj;
        return oz3.d(this.b, ns0Var.b) && this.c.equals(ns0Var.c) && this.d.equals(ns0Var.d);
    }

    @Override // defpackage.qu4
    public final void g(ku4 ku4Var) {
        ku4Var.getClass();
        int i = Build.VERSION.SDK_INT;
        of3 of3Var = this.d;
        x83 x83Var = this.c;
        x83 x83Var2 = this.b;
        if (i >= 33 && (ku4Var instanceof ps0)) {
            ps0 ps0Var = (ps0) ku4Var;
            x83Var2.getClass();
            ps0Var.i0 = x83Var2;
            ps0Var.j0 = x83Var;
            ps0Var.k0 = of3Var;
            return;
        }
        if (ku4Var instanceof os0) {
            os0 os0Var = (os0) ku4Var;
            x83Var2.getClass();
            os0Var.i0 = x83Var2;
            os0Var.j0 = x83Var;
            os0Var.k0 = of3Var;
        }
    }

    public final int hashCode() {
        return this.d.hashCode() + ((this.c.hashCode() + (this.b.hashCode() * 31)) * 31);
    }

    public final String toString() {
        return "CapsuleGradientElement(shape=" + this.b + ", gradientShape=" + this.c + ", params=" + this.d + ")";
    }
}
