package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class xi3 implements n93 {
    public final /* synthetic */ int U = 1;
    public final /* synthetic */ int V;
    public final /* synthetic */ boolean W;
    public final /* synthetic */ z83 X;

    public /* synthetic */ xi3(int i, int i2, z83 z83Var, boolean z) {
        this.V = i;
        this.W = z;
        this.X = z83Var;
    }

    @Override // defpackage.n93
    public final Object k(Object obj, Object obj2) {
        int i = this.U;
        mm7 mm7Var = mm7.a;
        z83 z83Var = this.X;
        boolean z = this.W;
        int i2 = this.V;
        ra3 ra3Var = (ra3) obj;
        Integer num = (Integer) obj2;
        switch (i) {
            case 0:
                num.intValue();
                y2a.a(z, z83Var, ra3Var, hv9.j(i2 | 1));
                break;
            default:
                num.getClass();
                p09.b(i2, z, z83Var, ra3Var, hv9.j(1));
                break;
        }
        return mm7Var;
    }

    public /* synthetic */ xi3(int i, z83 z83Var, boolean z) {
        this.W = z;
        this.X = z83Var;
        this.V = i;
    }
}
