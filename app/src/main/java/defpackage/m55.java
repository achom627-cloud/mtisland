package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class m55 implements n93 {
    public final /* synthetic */ int U;
    public final /* synthetic */ oy4 V;
    public final /* synthetic */ oy4 W;

    public /* synthetic */ m55(oy4 oy4Var, oy4 oy4Var2, int i) {
        this.U = i;
        this.V = oy4Var;
        this.W = oy4Var2;
    }

    @Override // defpackage.n93
    public final Object k(Object obj, Object obj2) {
        int i = this.U;
        mm7 mm7Var = mm7.a;
        iu4 iu4Var = iu4.b;
        lo8 lo8Var = wk1.a;
        oy4 oy4Var = this.W;
        oy4 oy4Var2 = this.V;
        switch (i) {
            case 0:
                ra3 ra3Var = (ra3) obj;
                int iIntValue = ((Integer) obj2).intValue();
                if (!ra3Var.R(iIntValue & 1, (iIntValue & 3) != 2)) {
                    ra3Var.U();
                } else {
                    String str = (String) oy4Var2.getValue();
                    Object objO = ra3Var.O();
                    if (objO == lo8Var) {
                        objO = new sh(oy4Var2, 13);
                        ra3Var.k0(objO);
                    }
                    i07 i07Var = jn4.a;
                    rc9.e(str, (z83) objO, hd7.a(((hn4) ra3Var.j(i07Var)).b.g, 0L, 0L, n63.c0, null, 0L, 0L, null, null, 0, 16777211), null, true, ra3Var, 196656);
                    rc9.b(0.0f, 6, 2, ef1.b(0.6f, ((hn4) ra3Var.j(i07Var)).a.B), ra3Var, ze9.k(iu4Var, 0.0f, 10.0f, 1));
                    String str2 = (String) oy4Var.getValue();
                    Object objO2 = ra3Var.O();
                    if (objO2 == lo8Var) {
                        objO2 = new sh(oy4Var, 14);
                        ra3Var.k0(objO2);
                    }
                    rc9.f(str2, (z83) objO2, ((hn4) ra3Var.j(i07Var)).b.j, null, ra3Var, 48);
                }
                break;
            default:
                ra3 ra3Var2 = (ra3) obj;
                int iIntValue2 = ((Integer) obj2).intValue();
                if (!ra3Var2.R(iIntValue2 & 1, (iIntValue2 & 3) != 2)) {
                    ra3Var2.U();
                } else {
                    String str3 = (String) oy4Var2.getValue();
                    Object objO3 = ra3Var2.O();
                    if (objO3 == lo8Var) {
                        objO3 = new sh(oy4Var2, 15);
                        ra3Var2.k0(objO3);
                    }
                    i07 i07Var2 = jn4.a;
                    rc9.e(str3, (z83) objO3, hd7.a(((hn4) ra3Var2.j(i07Var2)).b.g, 0L, 0L, n63.c0, null, 0L, 0L, null, null, 0, 16777211), null, true, ra3Var2, 196656);
                    rc9.b(0.0f, 6, 2, ef1.b(0.6f, ((hn4) ra3Var2.j(i07Var2)).a.B), ra3Var2, ze9.k(iu4Var, 0.0f, 10.0f, 1));
                    String str4 = (String) oy4Var.getValue();
                    Object objO4 = ra3Var2.O();
                    if (objO4 == lo8Var) {
                        objO4 = new sh(oy4Var, 16);
                        ra3Var2.k0(objO4);
                    }
                    rc9.f(str4, (z83) objO4, ((hn4) ra3Var2.j(i07Var2)).b.j, null, ra3Var2, 48);
                }
                break;
        }
        return mm7Var;
    }
}
