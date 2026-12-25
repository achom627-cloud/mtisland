package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class dp2 implements n93 {
    public final /* synthetic */ int U;
    public final /* synthetic */ boolean V;
    public final /* synthetic */ ln2 W;

    public /* synthetic */ dp2(boolean z, ln2 ln2Var, int i) {
        this.U = i;
        this.V = z;
        this.W = ln2Var;
    }

    @Override // defpackage.n93
    public final Object k(Object obj, Object obj2) {
        int i = this.U;
        mm7 mm7Var = mm7.a;
        boolean z = this.V;
        switch (i) {
            case 0:
                ra3 ra3Var = (ra3) obj;
                int iIntValue = ((Integer) obj2).intValue();
                if (!ra3Var.R(iIntValue & 1, (iIntValue & 3) != 2)) {
                    ra3Var.U();
                } else {
                    ln2 ln2Var = this.W;
                    boolean zH = ra3Var.h(ln2Var);
                    Object objO = ra3Var.O();
                    if (zH || objO == wk1.a) {
                        objO = new ap2(ln2Var, 1);
                        ra3Var.k0(objO);
                    }
                    vt5.a(z, (x83) objO, ra3Var, 0);
                }
                break;
            default:
                long jLongValue = ((Long) obj).longValue();
                boolean zBooleanValue = ((Boolean) obj2).booleanValue();
                ln2 ln2Var2 = this.W;
                if (!z) {
                    xq7.I(ln2Var2, new fn2(ln2Var2, jLongValue, zBooleanValue, null, 2));
                } else {
                    xq7.I(ln2Var2, new fn2(ln2Var2, jLongValue, zBooleanValue, null, 1));
                }
                break;
        }
        return mm7Var;
    }
}
