package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class py implements n93 {
    public final /* synthetic */ int U;
    public final /* synthetic */ boolean V;
    public final /* synthetic */ x83 W;

    public /* synthetic */ py(int i, int i2, x83 x83Var, boolean z) {
        this.U = i2;
        this.V = z;
        this.W = x83Var;
    }

    @Override // defpackage.n93
    public final Object k(Object obj, Object obj2) {
        int i = this.U;
        mm7 mm7Var = mm7.a;
        x83 x83Var = this.W;
        boolean z = this.V;
        ra3 ra3Var = (ra3) obj;
        ((Integer) obj2).getClass();
        switch (i) {
            case 0:
                b5a.a(z, x83Var, ra3Var, hv9.j(1));
                break;
            case 1:
                u89.a(z, x83Var, ra3Var, hv9.j(1));
                break;
            case 2:
                uf9.a(z, x83Var, ra3Var, hv9.j(1));
                break;
            case 3:
                vt5.a(z, x83Var, ra3Var, hv9.j(1));
                break;
            default:
                vt5.b(z, x83Var, ra3Var, hv9.j(1));
                break;
        }
        return mm7Var;
    }
}
