package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class mi5 extends qu4 {
    public final ni b;

    public mi5(ni niVar) {
        this.b = niVar;
    }

    @Override // defpackage.qu4
    public final ku4 d() {
        li5 li5Var = new li5();
        li5Var.i0 = this.b;
        return li5Var;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof mi5) {
            return this.b == ((mi5) obj).b;
        }
        return false;
    }

    @Override // defpackage.qu4
    public final void g(ku4 ku4Var) {
        li5 li5Var = (li5) ku4Var;
        li5Var.i0 = this.b;
        o1a.c(li5Var);
    }

    public final int hashCode() {
        return this.b.hashCode();
    }
}
