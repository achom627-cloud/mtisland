package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class ns2 extends t54 implements z83 {
    public final /* synthetic */ int V;
    public final /* synthetic */ ys2 W;
    public final /* synthetic */ zw2 X;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ ns2(ys2 ys2Var, zw2 zw2Var, int i) {
        super(1);
        this.V = i;
        this.W = ys2Var;
        this.X = zw2Var;
    }

    @Override // defpackage.z83
    public final Object n(Object obj) {
        d03 d03Var;
        d03 d03Var2;
        d03 d03Var3;
        d03 d03Var4;
        int i = this.V;
        zw2 zw2Var = this.X;
        js2 js2Var = js2.W;
        ys2 ys2Var = this.W;
        js2 js2Var2 = js2.V;
        js2 js2Var3 = js2.U;
        switch (i) {
            case 0:
                bi7 bi7Var = (bi7) obj;
                if (bi7Var.b(js2Var3, js2Var2)) {
                    by2 by2Var = ys2Var.a.a;
                    return (by2Var == null || (d03Var2 = by2Var.b) == null) ? ts2.b : d03Var2;
                }
                if (!bi7Var.b(js2Var2, js2Var)) {
                    return ts2.b;
                }
                by2 by2Var2 = zw2Var.a.a;
                return (by2Var2 == null || (d03Var = by2Var2.b) == null) ? ts2.b : d03Var;
            default:
                bi7 bi7Var2 = (bi7) obj;
                if (bi7Var2.b(js2Var3, js2Var2)) {
                    lb6 lb6Var = ys2Var.a.d;
                    return (lb6Var == null || (d03Var4 = lb6Var.c) == null) ? ts2.b : d03Var4;
                }
                if (!bi7Var2.b(js2Var2, js2Var)) {
                    return ts2.b;
                }
                lb6 lb6Var2 = zw2Var.a.d;
                return (lb6Var2 == null || (d03Var3 = lb6Var2.c) == null) ? ts2.b : d03Var3;
        }
    }
}
