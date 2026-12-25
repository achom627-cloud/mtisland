package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class b84 implements z83 {
    public final /* synthetic */ int U;
    public final /* synthetic */ tg3 V;
    public final /* synthetic */ c84 W;

    public /* synthetic */ b84(tg3 tg3Var, c84 c84Var, int i) {
        this.U = i;
        this.V = tg3Var;
        this.W = c84Var;
    }

    @Override // defpackage.z83
    public final Object n(Object obj) {
        int i = this.U;
        mm7 mm7Var = mm7.a;
        c84 c84Var = this.W;
        tg3 tg3Var = this.V;
        lj ljVar = (lj) obj;
        switch (i) {
            case 0:
                tg3Var.g(((Number) ljVar.e()).floatValue());
                c84Var.c.c();
                break;
            default:
                tg3Var.g(((Number) ljVar.e()).floatValue());
                c84Var.c.c();
                break;
        }
        return mm7Var;
    }
}
