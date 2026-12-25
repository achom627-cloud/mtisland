package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class f71 implements n93 {
    public final /* synthetic */ int U = 0;
    public final /* synthetic */ boolean V;
    public final /* synthetic */ boolean W;
    public final /* synthetic */ Object X;

    public /* synthetic */ f71(boolean z, k81 k81Var, boolean z2) {
        this.V = z;
        this.X = k81Var;
        this.W = z2;
    }

    @Override // defpackage.n93
    public final Object k(Object obj, Object obj2) {
        int i = this.U;
        mm7 mm7Var = mm7.a;
        Object obj3 = this.X;
        boolean z = this.W;
        boolean z2 = this.V;
        switch (i) {
            case 0:
                k81 k81Var = (k81) obj3;
                ra3 ra3Var = (ra3) obj;
                int iIntValue = ((Integer) obj2).intValue();
                if (!ra3Var.R(iIntValue & 1, (iIntValue & 3) != 2)) {
                    ra3Var.U();
                } else {
                    boolean zH = ra3Var.h(k81Var) | ra3Var.g(z);
                    Object objO = ra3Var.O();
                    if (zH || objO == wk1.a) {
                        objO = new i71(k81Var, z, 0);
                        ra3Var.k0(objO);
                    }
                    vt5.b(z2, (x83) objO, ra3Var, 0);
                }
                break;
            default:
                qz6 qz6Var = (qz6) obj3;
                ra3 ra3Var2 = (ra3) obj;
                int iIntValue2 = ((Integer) obj2).intValue();
                if (!ra3Var2.R(iIntValue2 & 1, (iIntValue2 & 3) != 2)) {
                    ra3Var2.U();
                } else {
                    b49.b(z2, z, i29.c(-2106805014, new aw4(5, qz6Var), ra3Var2), ra3Var2, 384);
                }
                break;
        }
        return mm7Var;
    }

    public /* synthetic */ f71(boolean z, boolean z2, qz6 qz6Var) {
        this.V = z;
        this.W = z2;
        this.X = qz6Var;
    }
}
