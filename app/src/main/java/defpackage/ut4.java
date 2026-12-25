package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class ut4 implements z83 {
    public final /* synthetic */ int U;
    public final /* synthetic */ String V;
    public final /* synthetic */ x83 W;

    public /* synthetic */ ut4(String str, x83 x83Var, int i) {
        this.U = i;
        this.V = str;
        this.W = x83Var;
    }

    @Override // defpackage.z83
    public final Object n(Object obj) {
        int i = this.U;
        mm7 mm7Var = mm7.a;
        x83 x83Var = this.W;
        String str = this.V;
        zk6 zk6Var = (zk6) obj;
        switch (i) {
            case 0:
                xk6.e(zk6Var, str);
                xk6.b(zk6Var, new xs1(29, x83Var));
                break;
            default:
                o34[] o34VarArr = xk6.a;
                yk6 yk6Var = wk6.u;
                o34 o34Var = xk6.a[11];
                Float fValueOf = Float.valueOf(1.0f);
                yk6Var.getClass();
                zk6Var.b(yk6Var, fValueOf);
                if (str != null) {
                    xk6.e(zk6Var, str);
                }
                xk6.b(zk6Var, new f55(16, x83Var));
                break;
        }
        return mm7Var;
    }
}
