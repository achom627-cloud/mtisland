package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class ge3 implements n93 {
    public final /* synthetic */ int U;
    public final /* synthetic */ int V;
    public final /* synthetic */ Object W;

    public /* synthetic */ ge3(int i, x83 x83Var) {
        this.U = 0;
        this.V = i;
        this.W = x83Var;
    }

    @Override // defpackage.n93
    public final Object k(Object obj, Object obj2) {
        int i = this.U;
        int i2 = this.V;
        mm7 mm7Var = mm7.a;
        Object obj3 = this.W;
        switch (i) {
            case 0:
                x83 x83Var = (x83) obj3;
                ra3 ra3Var = (ra3) obj;
                int iIntValue = ((Integer) obj2).intValue();
                if (!ra3Var.R(iIntValue & 1, (iIntValue & 3) != 2)) {
                    ra3Var.U();
                } else {
                    qd7.a(0, this.V, null, false, false, i29.c(-909737762, new t1(8, x83Var), ra3Var), ra3Var, 221184, 13);
                }
                break;
            case 1:
                k94 k94Var = (k94) obj3;
                ra3 ra3Var2 = (ra3) obj;
                int iIntValue2 = ((Integer) obj2).intValue();
                if (!ra3Var2.R(iIntValue2 & 1, (iIntValue2 & 3) != 2)) {
                    ra3Var2.U();
                } else {
                    cz3 cz3VarI = k94Var.b.a.i(i2);
                    ((i94) cz3VarI.c).c.s(k94Var.c, Integer.valueOf(i2 - cz3VarI.a), ra3Var2, 0);
                }
                break;
            case 2:
                fa4 fa4Var = (fa4) obj3;
                ra3 ra3Var3 = (ra3) obj;
                int iIntValue3 = ((Integer) obj2).intValue();
                if (!ra3Var3.R(iIntValue3 & 1, (iIntValue3 & 3) != 2)) {
                    ra3Var3.U();
                } else {
                    cz3 cz3VarI2 = fa4Var.b.a.i(i2);
                    ((da4) cz3VarI2.c).d.s(ga4.a, Integer.valueOf(i2 - cz3VarI2.a), ra3Var3, 6);
                }
                break;
            case 3:
                jg5 jg5Var = (jg5) obj3;
                ra3 ra3Var4 = (ra3) obj;
                int iIntValue4 = ((Integer) obj2).intValue();
                if (!ra3Var4.R(iIntValue4 & 1, (iIntValue4 & 3) != 2)) {
                    ra3Var4.U();
                } else {
                    cz3 cz3VarI3 = jg5Var.b.e().i(i2);
                    ((dg5) cz3VarI3.c).b.s(mg5.a, Integer.valueOf(i2 - cz3VarI3.a), ra3Var4, 0);
                }
                break;
            case 4:
                ((Integer) obj2).intValue();
                m2a.e((String) obj3, (ra3) obj, hv9.j(i2 | 1));
                break;
            default:
                ((Integer) obj2).getClass();
                f7a.a((b47) obj3, (ra3) obj, hv9.j(i2 | 1));
                break;
        }
        return mm7Var;
    }

    public /* synthetic */ ge3(Object obj, int i, int i2) {
        this.U = i2;
        this.W = obj;
        this.V = i;
    }
}
