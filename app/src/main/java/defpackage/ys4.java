package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class ys4 implements n93 {
    public final /* synthetic */ int U = 0;
    public final /* synthetic */ boolean V;
    public final /* synthetic */ m85 W;

    public /* synthetic */ ys4(m85 m85Var, boolean z) {
        this.W = m85Var;
        this.V = z;
    }

    @Override // defpackage.n93
    public final Object k(Object obj, Object obj2) {
        int i = this.U;
        mm7 mm7Var = mm7.a;
        switch (i) {
            case 0:
                long jLongValue = ((Long) obj).longValue();
                boolean zBooleanValue = ((Boolean) obj2).booleanValue();
                m85 m85Var = this.W;
                xq7.I(m85Var, new k85(m85Var, this.V, m85Var.f(), jLongValue, zBooleanValue, null));
                break;
            default:
                ra3 ra3Var = (ra3) obj;
                int iIntValue = ((Integer) obj2).intValue();
                if (!ra3Var.R(iIntValue & 1, (iIntValue & 3) != 2)) {
                    ra3Var.U();
                } else {
                    m85 m85Var2 = this.W;
                    boolean zH = ra3Var.h(m85Var2);
                    Object objO = ra3Var.O();
                    if (zH || objO == wk1.a) {
                        objO = new t21(m85Var2, 1);
                        ra3Var.k0(objO);
                    }
                    vt5.a(this.V, (x83) objO, ra3Var, 0);
                }
                break;
        }
        return mm7Var;
    }

    public /* synthetic */ ys4(boolean z, m85 m85Var) {
        this.V = z;
        this.W = m85Var;
    }
}
