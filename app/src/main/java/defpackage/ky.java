package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class ky implements n93 {
    public final /* synthetic */ int U;
    public final /* synthetic */ int V;
    public final /* synthetic */ boolean W;
    public final /* synthetic */ x83 X;

    public /* synthetic */ ky(boolean z, x83 x83Var, int i) {
        this.U = 0;
        this.W = z;
        this.X = x83Var;
        this.V = i;
    }

    @Override // defpackage.n93
    public final Object k(Object obj, Object obj2) {
        int i = this.U;
        mm7 mm7Var = mm7.a;
        x83 x83Var = this.X;
        boolean z = this.W;
        int i2 = this.V;
        ra3 ra3Var = (ra3) obj;
        ((Integer) obj2).getClass();
        switch (i) {
            case 0:
                z4a.a(z, x83Var, ra3Var, hv9.j(i2 | 1));
                break;
            case 1:
                w48.d(i2, z, x83Var, ra3Var, hv9.j(7));
                break;
            case 2:
                mt9.d(i2, z, x83Var, ra3Var, hv9.j(7));
                break;
            default:
                ln8.c(i2, z, x83Var, ra3Var, hv9.j(7));
                break;
        }
        return mm7Var;
    }

    public /* synthetic */ ky(int i, int i2, int i3, x83 x83Var, boolean z) {
        this.U = i3;
        this.V = i;
        this.W = z;
        this.X = x83Var;
    }
}
