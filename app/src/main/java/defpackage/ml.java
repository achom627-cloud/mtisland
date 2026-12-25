package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class ml extends t54 implements o93 {
    public final /* synthetic */ z83 V;
    public final /* synthetic */ fi7 W;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ml(z83 z83Var, fi7 fi7Var) {
        super(3);
        this.V = z83Var;
        this.W = fi7Var;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0032  */
    @Override // defpackage.o93
    public final Object h(Object obj, Object obj2, Object obj3) {
        long j;
        vn4 vn4Var = (vn4) obj;
        tl5 tl5VarE = ((nn4) obj2).e(((in1) obj3).a);
        if (vn4Var.v()) {
            if (((Boolean) this.V.n(this.W.d.getValue())).booleanValue()) {
                j = (((long) tl5VarE.U) << 32) | (((long) tl5VarE.V) & 4294967295L);
            } else {
                j = 0;
            }
        } else {
            j = (((long) tl5VarE.U) << 32) | (((long) tl5VarE.V) & 4294967295L);
        }
        return vn4Var.p0((int) (j >> 32), (int) (4294967295L & j), lr2.U, new ll(tl5VarE, 0));
    }
}
