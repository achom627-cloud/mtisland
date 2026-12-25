package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class cd1 implements n93 {
    public final /* synthetic */ int U;
    public final /* synthetic */ fr0 V;
    public final /* synthetic */ ht0 W;
    public final /* synthetic */ int X;

    public /* synthetic */ cd1(fr0 fr0Var, ht0 ht0Var, int i, int i2) {
        this.U = i2;
        this.V = fr0Var;
        this.W = ht0Var;
        this.X = i;
    }

    @Override // defpackage.n93
    public final Object k(Object obj, Object obj2) {
        int i = this.U;
        mm7 mm7Var = mm7.a;
        int i2 = this.X;
        ht0 ht0Var = this.W;
        fr0 fr0Var = this.V;
        ra3 ra3Var = (ra3) obj;
        ((Integer) obj2).intValue();
        switch (i) {
            case 0:
                xo8.c(fr0Var, ht0Var, ra3Var, hv9.j(i2 | 1));
                break;
            case 1:
                hz9.b(fr0Var, ht0Var, ra3Var, hv9.j(i2 | 1));
                break;
            case 2:
                x39.b(fr0Var, ht0Var, ra3Var, hv9.j(i2 | 1));
                break;
            case 3:
                me9.c(fr0Var, ht0Var, ra3Var, hv9.j(i2 | 1));
                break;
            case 4:
                os9.b(fr0Var, ht0Var, ra3Var, hv9.j(i2 | 1));
                break;
            default:
                iv7.g(fr0Var, ht0Var, ra3Var, hv9.j(i2 | 1));
                break;
        }
        return mm7Var;
    }
}
