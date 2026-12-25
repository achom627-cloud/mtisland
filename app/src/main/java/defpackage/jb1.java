package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class jb1 implements n93 {
    public final /* synthetic */ int U;
    public final /* synthetic */ lu4 V;
    public final /* synthetic */ x83 W;

    public /* synthetic */ jb1(int i, int i2, x83 x83Var, lu4 lu4Var) {
        this.U = i2;
        this.V = lu4Var;
        this.W = x83Var;
    }

    @Override // defpackage.n93
    public final Object k(Object obj, Object obj2) {
        int i = this.U;
        mm7 mm7Var = mm7.a;
        x83 x83Var = this.W;
        lu4 lu4Var = this.V;
        ra3 ra3Var = (ra3) obj;
        ((Integer) obj2).getClass();
        switch (i) {
            case 0:
                cl8.c(lu4Var, x83Var, ra3Var, hv9.j(1));
                break;
            default:
                cl8.b(lu4Var, x83Var, ra3Var, hv9.j(1));
                break;
        }
        return mm7Var;
    }
}
