package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class sq3 implements n93 {
    public final /* synthetic */ int U;
    public final /* synthetic */ lu4 V;
    public final /* synthetic */ int W;
    public final /* synthetic */ int X;

    public /* synthetic */ sq3(lu4 lu4Var, int i, int i2, int i3) {
        this.U = i3;
        this.V = lu4Var;
        this.W = i;
        this.X = i2;
    }

    @Override // defpackage.n93
    public final Object k(Object obj, Object obj2) {
        int i = this.U;
        mm7 mm7Var = mm7.a;
        int i2 = this.X;
        int i3 = this.W;
        lu4 lu4Var = this.V;
        ra3 ra3Var = (ra3) obj;
        ((Integer) obj2).intValue();
        switch (i) {
            case 0:
                s4a.a(i3, hv9.j(i2 | 1), ra3Var, lu4Var);
                break;
            case 1:
                s4a.d(i3, hv9.j(i2 | 1), ra3Var, lu4Var);
                break;
            default:
                s4a.c(i3, hv9.j(i2 | 1), ra3Var, lu4Var);
                break;
        }
        return mm7Var;
    }
}
