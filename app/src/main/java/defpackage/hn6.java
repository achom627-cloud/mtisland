package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class hn6 implements n93 {
    public final /* synthetic */ int U;
    public final /* synthetic */ int V;
    public final /* synthetic */ int W;

    public /* synthetic */ hn6(int i, int i2, int i3) {
        this.U = i3;
        this.V = i;
        this.W = i2;
    }

    @Override // defpackage.n93
    public final Object k(Object obj, Object obj2) {
        int i = this.U;
        mm7 mm7Var = mm7.a;
        int i2 = this.W;
        int i3 = this.V;
        ra3 ra3Var = (ra3) obj;
        ((Integer) obj2).intValue();
        switch (i) {
            case 0:
                m2a.f(i3, ra3Var, hv9.j(i2 | 1));
                break;
            default:
                yg7.b(i3, ra3Var, hv9.j(i2 | 1));
                break;
        }
        return mm7Var;
    }
}
