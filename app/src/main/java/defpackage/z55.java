package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class z55 implements z83 {
    public final /* synthetic */ int U;
    public final /* synthetic */ String V;
    public final /* synthetic */ String W;

    public /* synthetic */ z55(int i, String str, String str2) {
        this.U = i;
        this.V = str;
        this.W = str2;
    }

    @Override // defpackage.z83
    public final Object n(Object obj) {
        int i = this.U;
        mm7 mm7Var = mm7.a;
        String str = this.W;
        String str2 = this.V;
        zk6 zk6Var = (zk6) obj;
        switch (i) {
            case 0:
                zk6Var.getClass();
                xk6.e(zk6Var, str2 + ": " + str);
                break;
            default:
                zk6Var.getClass();
                xk6.e(zk6Var, str2 + " " + str);
                xk6.k(zk6Var, 0);
                break;
        }
        return mm7Var;
    }
}
