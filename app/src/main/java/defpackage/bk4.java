package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class bk4 implements x83 {
    public final /* synthetic */ int U;
    public final /* synthetic */ al4 V;

    public /* synthetic */ bk4(al4 al4Var, int i) {
        this.U = i;
        this.V = al4Var;
    }

    @Override // defpackage.x83
    public final Object c() {
        int i = this.U;
        mm7 mm7Var = mm7.a;
        al4 al4Var = this.V;
        switch (i) {
            case 0:
                al4Var.e(rh3.U);
                break;
            case 1:
                al4Var.e(rh3.V);
                break;
            case 2:
                al4Var.e(rh3.Y);
                break;
            case 3:
                al4Var.e(rh3.e0);
                break;
            case 4:
                al4Var.e(rh3.g0);
                break;
            default:
                xq7.I(al4Var, new yk3(al4Var, null, 5));
                break;
        }
        return mm7Var;
    }
}
