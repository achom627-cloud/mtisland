package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
final class si2<T> extends qu4 {
    public final fb b;
    public final a0 c;

    public si2(fb fbVar, a0 a0Var) {
        this.b = fbVar;
        this.c = a0Var;
    }

    @Override // defpackage.qu4
    public final ku4 d() {
        ui2 ui2Var = new ui2();
        ui2Var.i0 = this.b;
        ui2Var.j0 = this.c;
        ui2Var.k0 = vd5.U;
        return ui2Var;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof si2)) {
            return false;
        }
        si2 si2Var = (si2) obj;
        return oz3.d(this.b, si2Var.b) && this.c == si2Var.c;
    }

    @Override // defpackage.qu4
    public final void g(ku4 ku4Var) {
        ui2 ui2Var = (ui2) ku4Var;
        ui2Var.i0 = this.b;
        ui2Var.j0 = this.c;
        ui2Var.k0 = vd5.U;
    }

    public final int hashCode() {
        return vd5.U.hashCode() + ((this.c.hashCode() + (this.b.hashCode() * 31)) * 31);
    }
}
