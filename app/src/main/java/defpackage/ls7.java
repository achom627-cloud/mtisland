package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class ls7 extends t54 implements z83 {
    public final /* synthetic */ int V;
    public final /* synthetic */ ms7 W;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ ls7(ms7 ms7Var, int i) {
        super(1);
        this.V = i;
        this.W = ms7Var;
    }

    @Override // defpackage.z83
    public final Object n(Object obj) {
        long j;
        int i = this.V;
        ms7 ms7Var = this.W;
        switch (i) {
            case 0:
                bi7 bi7Var = (bi7) obj;
                js2 js2Var = js2.U;
                js2 js2Var2 = js2.V;
                if (bi7Var.b(js2Var, js2Var2)) {
                    ei7 ei7Var = ms7Var.j0.a;
                    return ts2.c;
                }
                if (!bi7Var.b(js2Var2, js2.W)) {
                    return ts2.c;
                }
                ei7 ei7Var2 = ms7Var.k0.a;
                return ts2.c;
            default:
                int iOrdinal = ((js2) obj).ordinal();
                if (iOrdinal == 0) {
                    ei7 ei7Var3 = ms7Var.j0.a;
                    j = ef1.i;
                } else if (iOrdinal == 1) {
                    ei7 ei7Var4 = ms7Var.j0.a;
                    ei7 ei7Var5 = ms7Var.k0.a;
                    j = ef1.i;
                } else {
                    if (iOrdinal != 2) {
                        ev2.m();
                        return null;
                    }
                    ei7 ei7Var6 = ms7Var.k0.a;
                    j = ms7Var.l0.e;
                }
                return new ef1(j);
        }
    }
}
