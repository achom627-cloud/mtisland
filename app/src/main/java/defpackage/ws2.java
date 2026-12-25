package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class ws2 extends t54 implements z83 {
    public final /* synthetic */ int V;
    public final /* synthetic */ xs2 W;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ ws2(xs2 xs2Var, int i) {
        super(1);
        this.V = i;
        this.W = xs2Var;
    }

    @Override // defpackage.z83
    public final Object n(Object obj) {
        d03 d03Var;
        d03 d03Var2;
        int i = this.V;
        js2 js2Var = js2.W;
        js2 js2Var2 = js2.V;
        js2 js2Var3 = js2.U;
        xs2 xs2Var = this.W;
        switch (i) {
            case 0:
                bi7 bi7Var = (bi7) obj;
                boolean zB = bi7Var.b(js2Var3, js2Var2);
                Object obj2 = null;
                if (zB) {
                    o81 o81Var = xs2Var.n0.a.c;
                    if (o81Var != null) {
                        obj2 = o81Var.c;
                    }
                } else if (bi7Var.b(js2Var2, js2Var)) {
                    o81 o81Var2 = xs2Var.o0.a.c;
                    if (o81Var2 != null) {
                        obj2 = o81Var2.c;
                    }
                } else {
                    obj2 = ts2.e;
                }
                return obj2 == null ? ts2.e : obj2;
            default:
                bi7 bi7Var2 = (bi7) obj;
                if (bi7Var2.b(js2Var3, js2Var2)) {
                    tt6 tt6Var = xs2Var.n0.a.b;
                    return (tt6Var == null || (d03Var2 = tt6Var.b) == null) ? ts2.d : d03Var2;
                }
                if (!bi7Var2.b(js2Var2, js2Var)) {
                    return ts2.d;
                }
                tt6 tt6Var2 = xs2Var.o0.a.b;
                return (tt6Var2 == null || (d03Var = tt6Var2.b) == null) ? ts2.d : d03Var;
        }
    }
}
