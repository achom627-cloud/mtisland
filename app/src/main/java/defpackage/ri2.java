package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
final class ri2<T> extends qu4 {
    public final gb b;
    public final n93 c;

    public ri2(gb gbVar, n93 n93Var) {
        this.b = gbVar;
        this.c = n93Var;
    }

    @Override // defpackage.qu4
    public final ku4 d() {
        ti2 ti2Var = new ti2();
        ti2Var.i0 = this.b;
        ti2Var.j0 = this.c;
        ti2Var.k0 = vd5.U;
        return ti2Var;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ri2)) {
            return false;
        }
        ri2 ri2Var = (ri2) obj;
        return oz3.d(this.b, ri2Var.b) && this.c == ri2Var.c;
    }

    @Override // defpackage.qu4
    public final void g(ku4 ku4Var) {
        ti2 ti2Var = (ti2) ku4Var;
        gb gbVar = ti2Var.i0;
        gb gbVar2 = this.b;
        boolean zD = oz3.d(gbVar, gbVar2);
        ti2Var.i0 = gbVar2;
        ti2Var.j0 = this.c;
        ti2Var.k0 = vd5.U;
        if (zD) {
            return;
        }
        ti2Var.l0 = false;
        k8a.b(ti2Var);
    }

    public final int hashCode() {
        return vd5.U.hashCode() + ((this.c.hashCode() + (this.b.hashCode() * 31)) * 31);
    }
}
