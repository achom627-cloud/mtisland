package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class ku6 implements z83 {
    public final /* synthetic */ int U;
    public final /* synthetic */ boolean V;
    public final /* synthetic */ bv6 W;

    public /* synthetic */ ku6(boolean z, bv6 bv6Var, int i) {
        this.U = i;
        this.V = z;
        this.W = bv6Var;
    }

    @Override // defpackage.z83
    public final Object n(Object obj) {
        int i = this.U;
        bv6 bv6Var = this.W;
        boolean z = this.V;
        mm7 mm7Var = mm7.a;
        zk6 zk6Var = (zk6) obj;
        switch (i) {
            case 0:
                if (!z) {
                    o34[] o34VarArr = xk6.a;
                    zk6Var.b(wk6.j, mm7Var);
                }
                String strValueOf = String.valueOf(ln4.i(bv6Var.X.i() * 100.0f) / 100.0f);
                o34[] o34VarArr2 = xk6.a;
                yk6 yk6Var = wk6.b;
                o34 o34Var = xk6.a[0];
                yk6Var.getClass();
                zk6Var.b(yk6Var, strValueOf);
                xk6.i(zk6Var, new iu6(bv6Var, 0));
                break;
            default:
                zk6Var.getClass();
                if (!z) {
                    o34[] o34VarArr3 = xk6.a;
                    zk6Var.b(wk6.j, mm7Var);
                }
                xk6.i(zk6Var, new iu6(bv6Var, 5));
                break;
        }
        return mm7Var;
    }
}
