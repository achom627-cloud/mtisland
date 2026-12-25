package defpackage;

import java.util.List;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
final class kk3 extends qu4 {
    public final List b;
    public final mo6 c;

    public kk3(List list, mo6 mo6Var) {
        list.getClass();
        this.b = list;
        this.c = mo6Var;
    }

    @Override // defpackage.qu4
    public final ku4 d() {
        List list = this.b;
        list.getClass();
        tk3 tk3Var = new tk3();
        tk3Var.k0 = list;
        tk3Var.l0 = this.c;
        he heVar = new he(4, tk3Var);
        dq5 dq5Var = h67.a;
        tk3Var.X0(new l67(null, null, null, heVar));
        return tk3Var;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof kk3)) {
            return false;
        }
        kk3 kk3Var = (kk3) obj;
        return oz3.d(this.b, kk3Var.b) && this.c.equals(kk3Var.c);
    }

    @Override // defpackage.qu4
    public final void g(ku4 ku4Var) {
        tk3 tk3Var = (tk3) ku4Var;
        tk3Var.getClass();
        List list = this.b;
        list.getClass();
        tk3Var.l0 = this.c;
        if (list.equals(tk3Var.k0)) {
            return;
        }
        tk3Var.k0 = list;
        o1a.c(tk3Var);
    }

    public final int hashCode() {
        return this.c.hashCode() + kq5.g(this.b.hashCode() * 31, 31, false);
    }

    public final String toString() {
        return "HoldMenuElement(items=" + this.b + ", openOnTap=false, shape=" + this.c + ")";
    }
}
