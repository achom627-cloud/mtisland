package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class y36 extends t54 implements z83 {
    public final /* synthetic */ int V;
    public final /* synthetic */ b46 W;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ y36(b46 b46Var, int i) {
        super(1);
        this.V = i;
        this.W = b46Var;
    }

    @Override // defpackage.z83
    public final Object n(Object obj) {
        int i = this.V;
        mm7 mm7Var = mm7.a;
        b46 b46Var = this.W;
        switch (i) {
            case 0:
                v66 v66Var = (v66) obj;
                v66Var.getClass();
                v66Var.I(p95.f(b46Var.e()));
                break;
            case 1:
                v66 v66Var2 = (v66) obj;
                v66Var2.getClass();
                v66Var2.F(p95.e(b46Var.e()));
                break;
            case 2:
                v66 v66Var3 = (v66) obj;
                v66Var3.getClass();
                v66Var3.I(p95.f(((p95) b46Var.t.e()).a));
                break;
            default:
                v66 v66Var4 = (v66) obj;
                v66Var4.getClass();
                v66Var4.F(p95.e(((p95) b46Var.t.e()).a));
                break;
        }
        return mm7Var;
    }
}
