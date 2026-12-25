package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class qk extends t54 implements z83 {
    public final /* synthetic */ int V;
    public final /* synthetic */ rk W;
    public final /* synthetic */ long X;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ qk(rk rkVar, long j, int i) {
        super(1);
        this.V = i;
        this.W = rkVar;
        this.X = j;
    }

    @Override // defpackage.z83
    public final Object n(Object obj) {
        d03 d03Var;
        int i = this.V;
        long j = 0;
        long j2 = this.X;
        rk rkVar = this.W;
        switch (i) {
            case 0:
                bi7 bi7Var = (bi7) obj;
                if (!oz3.d(bi7Var.c(), rkVar.l0.c())) {
                    qz6 qz6Var = (qz6) rkVar.l0.d.g(bi7Var.c());
                    j2 = qz6Var != null ? ((tx3) qz6Var.getValue()).a : 0L;
                } else if (!tx3.a(rkVar.s0, -9223372034707292160L)) {
                    j2 = rkVar.s0;
                }
                qz6 qz6Var2 = (qz6) rkVar.l0.d.g(bi7Var.d());
                j = qz6Var2 != null ? ((tx3) qz6Var2.getValue()).a : 0L;
                qt6 qt6Var = (qt6) rkVar.k0.getValue();
                return (qt6Var == null || (d03Var = (d03) qt6Var.b.k(new tx3(j2), new tx3(j))) == null) ? u2a.e(0.0f, 400.0f, null, 5) : d03Var;
            default:
                if (oz3.d(obj, rkVar.l0.c())) {
                    j = tx3.a(rkVar.s0, -9223372034707292160L) ? j2 : rkVar.s0;
                } else {
                    qz6 qz6Var3 = (qz6) rkVar.l0.d.g(obj);
                    if (qz6Var3 != null) {
                        j = ((tx3) qz6Var3.getValue()).a;
                    }
                }
                return new tx3(j);
        }
    }
}
