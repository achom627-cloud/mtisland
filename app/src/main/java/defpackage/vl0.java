package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class vl0 implements o93 {
    public final /* synthetic */ int U;
    public final /* synthetic */ z83 V;

    public /* synthetic */ vl0(int i, z83 z83Var) {
        this.U = i;
        this.V = z83Var;
    }

    @Override // defpackage.o93
    public final Object h(Object obj, Object obj2, Object obj3) {
        int i = this.U;
        z83 z83Var = this.V;
        switch (i) {
            case 0:
                z83Var.n((Throwable) obj);
                return mm7.a;
            default:
                ra3 ra3Var = (ra3) obj2;
                ((Integer) obj3).getClass();
                ra3Var.a0(374375707);
                Object objO = ra3Var.O();
                if (objO == wk1.a) {
                    objO = new rq5();
                    ra3Var.k0(objO);
                }
                rq5 rq5Var = (rq5) objO;
                rq5Var.b = z83Var;
                ng ngVar = rq5Var.c;
                if (ngVar != null) {
                    ngVar.V = null;
                }
                rq5Var.c = null;
                ra3Var.p(false);
                return rq5Var;
        }
    }
}
