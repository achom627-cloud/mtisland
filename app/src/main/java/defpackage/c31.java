package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class c31 implements n93 {
    public final /* synthetic */ int U;
    public final /* synthetic */ x6 V;
    public final /* synthetic */ qz6 W;

    public /* synthetic */ c31(x6 x6Var, oy4 oy4Var, int i) {
        this.U = i;
        this.V = x6Var;
        this.W = oy4Var;
    }

    @Override // defpackage.n93
    public final Object k(Object obj, Object obj2) {
        int i = this.U;
        mm7 mm7Var = mm7.a;
        lo8 lo8Var = wk1.a;
        qz6 qz6Var = this.W;
        x6 x6Var = this.V;
        int i2 = 0;
        ra3 ra3Var = (ra3) obj;
        int iIntValue = ((Integer) obj2).intValue();
        switch (i) {
            case 0:
                if (!ra3Var.R(iIntValue & 1, (iIntValue & 3) != 2)) {
                    ra3Var.U();
                } else {
                    boolean z = ((n31) qz6Var.getValue()).b;
                    boolean zH = ra3Var.h(x6Var);
                    Object objO = ra3Var.O();
                    if (zH || objO == lo8Var) {
                        objO = new w21(x6Var, i2);
                        ra3Var.k0(objO);
                    }
                    vt5.b(z, (x83) objO, ra3Var, 0);
                }
                break;
            default:
                if (!ra3Var.R(iIntValue & 1, (iIntValue & 3) != 2)) {
                    ra3Var.U();
                } else {
                    boolean z2 = ((n31) qz6Var.getValue()).b;
                    boolean zH2 = ra3Var.h(x6Var);
                    Object objO2 = ra3Var.O();
                    if (zH2 || objO2 == lo8Var) {
                        objO2 = new w21(x6Var, 12);
                        ra3Var.k0(objO2);
                    }
                    vt5.a(z2, (x83) objO2, ra3Var, 0);
                }
                break;
        }
        return mm7Var;
    }
}
