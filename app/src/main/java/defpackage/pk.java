package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class pk extends t54 implements z83 {
    public final /* synthetic */ int V;
    public final /* synthetic */ rk W;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ pk(rk rkVar, int i) {
        super(1);
        this.V = i;
        this.W = rkVar;
    }

    @Override // defpackage.z83
    public final Object n(Object obj) {
        int i = this.V;
        mm7 mm7Var = mm7.a;
        rk rkVar = this.W;
        switch (i) {
            case 0:
                tl5 tl5Var = rkVar.n0;
                tl5Var.getClass();
                long j = rkVar.p0;
                sl5.k((sl5) obj, tl5Var, rkVar.l0.b.a((((long) tl5Var.U) << 32) | (4294967295L & ((long) tl5Var.V)), j, d64.U));
                break;
            default:
                tl5 tl5Var2 = rkVar.m0;
                tl5Var2.getClass();
                long j2 = rkVar.o0;
                sl5.k((sl5) obj, tl5Var2, rkVar.l0.b.a((((long) tl5Var2.U) << 32) | (4294967295L & ((long) tl5Var2.V)), j2, d64.U));
                break;
        }
        return mm7Var;
    }
}
