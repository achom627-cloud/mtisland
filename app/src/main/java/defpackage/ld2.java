package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class ld2 implements n93 {
    public final /* synthetic */ uz4 U;
    public final /* synthetic */ od2 V;
    public final /* synthetic */ ha6 W;
    public final /* synthetic */ tw6 X;
    public final /* synthetic */ nd2 Y;

    public ld2(uz4 uz4Var, od2 od2Var, ia6 ia6Var, tw6 tw6Var, nd2 nd2Var) {
        this.U = uz4Var;
        this.V = od2Var;
        this.W = ia6Var;
        this.X = tw6Var;
        this.Y = nd2Var;
    }

    @Override // defpackage.n93
    public final Object k(Object obj, Object obj2) {
        ra3 ra3Var = (ra3) obj;
        if ((((Number) obj2).intValue() & 3) == 2 && ra3Var.D()) {
            ra3Var.U();
        } else {
            uz4 uz4Var = this.U;
            boolean zH = ra3Var.h(uz4Var);
            od2 od2Var = this.V;
            boolean zH2 = zH | ra3Var.h(od2Var);
            Object objO = ra3Var.O();
            if (zH2 || objO == wk1.a) {
                objO = new ni(15, this.X, uz4Var, od2Var);
                ra3Var.k0(objO);
            }
            f79.a(uz4Var, (z83) objO, ra3Var);
            r19.b(uz4Var, this.W, i29.c(-497631156, new a41(1, this.Y, uz4Var), ra3Var), ra3Var, 384);
        }
        return mm7.a;
    }
}
