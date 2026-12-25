package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class yx extends qu4 {
    public xx b;
    public ei1 c;

    @Override // defpackage.qu4
    public final ku4 d() {
        return new xx(this);
    }

    public final boolean equals(Object obj) {
        return obj == this;
    }

    @Override // defpackage.qu4
    public final /* bridge */ /* synthetic */ void g(ku4 ku4Var) {
    }

    public final Object h(sp1 sp1Var) {
        ei1 ei1Var = this.c;
        if (ei1Var == null) {
            ei1Var = new ei1();
            this.c = ei1Var;
            xx xxVar = this.b;
            if (xxVar != null && xxVar.h0) {
                xxVar.i0 = h79.c(xxVar, new n(11, xxVar, xxVar.j0));
            }
        }
        Object objK = ei1Var.k(sp1Var);
        return objK == hr1.U ? objK : mm7.a;
    }

    public final int hashCode() {
        return 234;
    }
}
