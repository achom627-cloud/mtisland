package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class vd implements n93 {
    public final /* synthetic */ int U;
    public final /* synthetic */ oy4 V;

    public /* synthetic */ vd(oy4 oy4Var, int i) {
        this.U = i;
        this.V = oy4Var;
    }

    @Override // defpackage.n93
    public final Object k(Object obj, Object obj2) {
        int i = this.U;
        iu4 iu4Var = iu4.b;
        lo8 lo8Var = wk1.a;
        mm7 mm7Var = mm7.a;
        oy4 oy4Var = this.V;
        switch (i) {
            case 0:
                ra3 ra3Var = (ra3) obj;
                int iIntValue = ((Integer) obj2).intValue();
                if (!ra3Var.R(iIntValue & 1, (iIntValue & 3) != 2)) {
                    ra3Var.U();
                } else {
                    Object objO = ra3Var.O();
                    if (objO == lo8Var) {
                        objO = new g1(19);
                        ra3Var.k0(objO);
                    }
                    f2a.b(pk6.b(iu4Var, false, (z83) objO), (n93) oy4Var.getValue(), ra3Var, 0);
                }
                break;
            case 1:
                ra3 ra3Var2 = (ra3) obj;
                int iIntValue2 = ((Integer) obj2).intValue();
                if (!ra3Var2.R(iIntValue2 & 1, (iIntValue2 & 3) != 2)) {
                    ra3Var2.U();
                } else {
                    boolean zBooleanValue = ((Boolean) oy4Var.getValue()).booleanValue();
                    boolean zF = ra3Var2.f(oy4Var);
                    Object objO2 = ra3Var2.O();
                    if (zF || objO2 == lo8Var) {
                        objO2 = new rh(oy4Var, 4);
                        ra3Var2.k0(objO2);
                    }
                    vt5.b(zBooleanValue, (x83) objO2, ra3Var2, 0);
                }
                break;
            case 2:
                obj.getClass();
                obj2.getClass();
                ((n93) oy4Var.getValue()).k(obj, obj2);
                break;
            default:
                ra3 ra3Var3 = (ra3) obj;
                int iIntValue3 = ((Integer) obj2).intValue();
                if (!ra3Var3.R(iIntValue3 & 1, (iIntValue3 & 3) != 2)) {
                    ra3Var3.U();
                } else {
                    Object objO3 = ra3Var3.O();
                    if (objO3 == lo8Var) {
                        objO3 = new ib4(15);
                        ra3Var3.k0(objO3);
                    }
                    lu4 lu4VarB = pk6.b(iu4Var, false, (z83) objO3);
                    sn4 sn4VarD = o70.d(ro3.V, false);
                    int iHashCode = Long.hashCode(ra3Var3.T);
                    qk5 qk5VarL = ra3Var3.l();
                    lu4 lu4VarD = x29.d(ra3Var3, lu4VarB);
                    qk1.h.getClass();
                    ra3Var3.e0();
                    if (ra3Var3.S) {
                        ra3Var3.k(u64.M0);
                    } else {
                        ra3Var3.n0();
                    }
                    t58.e(m7a.a0, ra3Var3, sn4VarD);
                    t58.e(m7a.Z, ra3Var3, qk5VarL);
                    t58.e(m7a.b0, ra3Var3, Integer.valueOf(iHashCode));
                    t58.d(ra3Var3);
                    t58.e(m7a.Y, ra3Var3, lu4VarD);
                    ((n93) oy4Var.getValue()).k(ra3Var3, 0);
                    ra3Var3.p(true);
                }
                break;
        }
        return mm7Var;
    }
}
