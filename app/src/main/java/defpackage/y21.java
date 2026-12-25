package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class y21 implements n93 {
    public final /* synthetic */ int U;
    public final /* synthetic */ int V;
    public final /* synthetic */ z83 W;

    public /* synthetic */ y21(int i, int i2, int i3, z83 z83Var) {
        this.U = i3;
        this.V = i;
        this.W = z83Var;
    }

    @Override // defpackage.n93
    public final Object k(Object obj, Object obj2) {
        int i = this.U;
        mm7 mm7Var = mm7.a;
        z83 z83Var = this.W;
        int i2 = this.V;
        ra3 ra3Var = (ra3) obj;
        ((Integer) obj2).getClass();
        switch (i) {
            case 0:
                o58.e(i2, z83Var, ra3Var, hv9.j(7));
                break;
            case 1:
                zw3.a(i2, z83Var, ra3Var, hv9.j(1));
                break;
            case 2:
                w48.e(i2, z83Var, ra3Var, hv9.j(1));
                break;
            default:
                gs9.a(i2, z83Var, ra3Var, hv9.j(1));
                break;
        }
        return mm7Var;
    }
}
