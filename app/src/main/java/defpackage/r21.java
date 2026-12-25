package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class r21 implements n93 {
    public final /* synthetic */ int U;
    public final /* synthetic */ m85 V;

    public /* synthetic */ r21(m85 m85Var, int i) {
        this.U = i;
        this.V = m85Var;
    }

    @Override // defpackage.n93
    public final Object k(Object obj, Object obj2) {
        int i = this.U;
        int i2 = 8;
        m85 m85Var = this.V;
        mm7 mm7Var = mm7.a;
        switch (i) {
            case 0:
                ra3 ra3Var = (ra3) obj;
                int iIntValue = ((Integer) obj2).intValue();
                if (!ra3Var.R(iIntValue & 1, (iIntValue & 3) != 2)) {
                    ra3Var.U();
                } else {
                    c69.b(m85Var, ra3Var, 8);
                }
                break;
            case 1:
                ((Integer) obj2).getClass();
                n58.a(m85Var, (ra3) obj, hv9.j(9));
                break;
            case 2:
                long jLongValue = ((Long) obj).longValue();
                boolean zBooleanValue = ((Boolean) obj2).booleanValue();
                m85 m85Var2 = this.V;
                xq7.I(m85Var2, new nl2(m85Var2, m85Var2.f(), jLongValue, zBooleanValue, (rp1) null));
                break;
            case 3:
                ra3 ra3Var2 = (ra3) obj;
                int iIntValue2 = ((Integer) obj2).intValue();
                if (!ra3Var2.R(iIntValue2 & 1, (iIntValue2 & 3) != 2)) {
                    ra3Var2.U();
                } else {
                    int iA = m85Var.n.a();
                    Integer num = (Integer) m85Var.o.getValue();
                    pd4 pd4VarC = pv2.c(3, false);
                    boolean zH = ra3Var2.h(m85Var);
                    Object objO = ra3Var2.O();
                    lo8 lo8Var = wk1.a;
                    if (zH || objO == lo8Var) {
                        objO = new s21(m85Var, 7);
                        ra3Var2.k0(objO);
                    }
                    z83 z83Var = (z83) objO;
                    boolean zH2 = ra3Var2.h(m85Var);
                    Object objO2 = ra3Var2.O();
                    if (zH2 || objO2 == lo8Var) {
                        objO2 = new s21(m85Var, i2);
                        ra3Var2.k0(objO2);
                    }
                    pv2.a(iA, num, pd4VarC, z83Var, (z83) objO2, null, ra3Var2, 0, 32);
                }
                break;
            case 4:
                ((Integer) obj2).getClass();
                c69.b(m85Var, (ra3) obj, hv9.j(9));
                break;
            case 5:
                ra3 ra3Var3 = (ra3) obj;
                int iIntValue3 = ((Integer) obj2).intValue();
                if (!ra3Var3.R(iIntValue3 & 1, (iIntValue3 & 3) != 2)) {
                    ra3Var3.U();
                } else {
                    n58.a(m85Var, ra3Var3, 8);
                }
                break;
            case 6:
                ra3 ra3Var4 = (ra3) obj;
                int iIntValue4 = ((Integer) obj2).intValue();
                if (!ra3Var4.R(iIntValue4 & 1, (iIntValue4 & 3) != 2)) {
                    ra3Var4.U();
                } else {
                    be9.b(m85Var, ra3Var4, 8);
                }
                break;
            default:
                ((Integer) obj2).getClass();
                be9.b(m85Var, (ra3) obj, hv9.j(9));
                break;
        }
        return mm7Var;
    }

    public /* synthetic */ r21(m85 m85Var, int i, int i2) {
        this.U = i2;
        this.V = m85Var;
    }
}
