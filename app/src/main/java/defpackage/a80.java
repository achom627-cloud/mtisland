package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
final class a80 extends qu4 {
    public final ki b;

    public a80(ki kiVar) {
        this.b = kiVar;
    }

    @Override // defpackage.qu4
    public final ku4 d() {
        return new c80(this.b);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof a80) {
            return this.b == ((a80) obj).b;
        }
        return false;
    }

    @Override // defpackage.qu4
    public final void g(ku4 ku4Var) {
        c80 c80Var = (c80) ku4Var;
        ki kiVar = this.b;
        c80Var.i0 = kiVar;
        if (c80Var.h0) {
            kiVar.n(c80Var.j0);
        }
    }

    public final int hashCode() {
        return this.b.hashCode();
    }
}
