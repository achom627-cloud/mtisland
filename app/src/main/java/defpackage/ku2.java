package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class ku2 implements n93 {
    public final /* synthetic */ int U;
    public final /* synthetic */ boolean V;
    public final /* synthetic */ av2 W;

    public /* synthetic */ ku2(boolean z, av2 av2Var, int i) {
        this.U = i;
        this.V = z;
        this.W = av2Var;
    }

    @Override // defpackage.n93
    public final Object k(Object obj, Object obj2) {
        int i = this.U;
        mm7 mm7Var = mm7.a;
        boolean z = this.V;
        switch (i) {
            case 0:
                long jLongValue = ((Long) obj).longValue();
                boolean zBooleanValue = ((Boolean) obj2).booleanValue();
                av2 av2Var = this.W;
                if (!z) {
                    t7a.e(lv9.b(av2Var), null, null, new xu2(av2Var, jLongValue, zBooleanValue, null, 1), 3);
                } else {
                    t7a.e(lv9.b(av2Var), null, null, new xu2(av2Var, jLongValue, zBooleanValue, null, 0), 3);
                }
                break;
            default:
                ra3 ra3Var = (ra3) obj;
                int iIntValue = ((Integer) obj2).intValue();
                if (!ra3Var.R(iIntValue & 1, (iIntValue & 3) != 2)) {
                    ra3Var.U();
                } else {
                    av2 av2Var2 = this.W;
                    boolean zH = ra3Var.h(av2Var2);
                    Object objO = ra3Var.O();
                    if (zH || objO == wk1.a) {
                        objO = new eu2(av2Var2, 1);
                        ra3Var.k0(objO);
                    }
                    vt5.a(z, (x83) objO, ra3Var, 0);
                }
                break;
        }
        return mm7Var;
    }
}
