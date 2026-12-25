package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class fd0 implements n93 {
    public final /* synthetic */ int U;
    public final /* synthetic */ hs4 V;
    public final /* synthetic */ fr0 W;
    public final /* synthetic */ ht0 X;
    public final /* synthetic */ int Y;

    public /* synthetic */ fd0(hs4 hs4Var, ht0 ht0Var, fr0 fr0Var, int i) {
        this.U = 2;
        this.V = hs4Var;
        this.X = ht0Var;
        this.W = fr0Var;
        this.Y = i;
    }

    @Override // defpackage.n93
    public final Object k(Object obj, Object obj2) {
        int i = this.U;
        mm7 mm7Var = mm7.a;
        int i2 = this.Y;
        fr0 fr0Var = this.W;
        ht0 ht0Var = this.X;
        hs4 hs4Var = this.V;
        ra3 ra3Var = (ra3) obj;
        ((Integer) obj2).getClass();
        switch (i) {
            case 0:
                w8a.d(hv9.j(i2 | 1), fr0Var, ht0Var, ra3Var, hs4Var);
                break;
            case 1:
                f58.k(hv9.j(i2 | 1), fr0Var, ht0Var, ra3Var, hs4Var);
                break;
            default:
                k58.c(hv9.j(i2 | 1), fr0Var, ht0Var, ra3Var, hs4Var);
                break;
        }
        return mm7Var;
    }

    public /* synthetic */ fd0(hs4 hs4Var, fr0 fr0Var, ht0 ht0Var, int i, int i2) {
        this.U = i2;
        this.V = hs4Var;
        this.W = fr0Var;
        this.X = ht0Var;
        this.Y = i;
    }
}
