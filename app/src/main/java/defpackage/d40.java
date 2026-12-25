package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class d40 implements n93 {
    public final /* synthetic */ int U;
    public final /* synthetic */ ye V;
    public final /* synthetic */ lu4 W;
    public final /* synthetic */ a01 X;

    public /* synthetic */ d40(ye yeVar, lu4 lu4Var, a01 a01Var, int i, int i2) {
        this.U = i2;
        this.V = yeVar;
        this.W = lu4Var;
        this.X = a01Var;
    }

    @Override // defpackage.n93
    public final Object k(Object obj, Object obj2) {
        int i = this.U;
        mm7 mm7Var = mm7.a;
        a01 a01Var = this.X;
        lu4 lu4Var = this.W;
        ye yeVar = this.V;
        ra3 ra3Var = (ra3) obj;
        ((Integer) obj2).getClass();
        switch (i) {
            case 0:
                y48.b(yeVar, lu4Var, a01Var, ra3Var, hv9.j(1));
                break;
            case 1:
                y48.a(yeVar, lu4Var, a01Var, ra3Var, hv9.j(1));
                break;
            default:
                y48.c(yeVar, lu4Var, a01Var, ra3Var, hv9.j(1));
                break;
        }
        return mm7Var;
    }
}
