package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class h61 implements n93 {
    public final /* synthetic */ int U = 0;
    public final /* synthetic */ q05 V;
    public final /* synthetic */ p61 W;

    public /* synthetic */ h61(p61 p61Var, q05 q05Var, int i) {
        this.W = p61Var;
        this.V = q05Var;
    }

    @Override // defpackage.n93
    public final Object k(Object obj, Object obj2) {
        int i = this.U;
        mm7 mm7Var = mm7.a;
        p61 p61Var = this.W;
        q05 q05Var = this.V;
        switch (i) {
            case 0:
                ((Integer) obj2).getClass();
                hz4.a(p61Var, q05Var, (ra3) obj, hv9.j(1));
                break;
            default:
                ra3 ra3Var = (ra3) obj;
                int iIntValue = ((Integer) obj2).intValue();
                if (!ra3Var.R(iIntValue & 1, (iIntValue & 3) != 2)) {
                    ra3Var.U();
                } else {
                    lu4 lu4VarF = iw9.f(nt6.e(ze9.k(iu4.b, et1.c, 0.0f, 2), et1.e), iw9.d);
                    f96 f96VarA = e96.a(i18.a, ro3.f0, ra3Var, 48);
                    int iHashCode = Long.hashCode(ra3Var.T);
                    qk5 qk5VarL = ra3Var.l();
                    lu4 lu4VarD = x29.d(ra3Var, lu4VarF);
                    qk1.h.getClass();
                    ra3Var.e0();
                    if (ra3Var.S) {
                        ra3Var.k(u64.M0);
                    } else {
                        ra3Var.n0();
                    }
                    t58.e(m7a.a0, ra3Var, f96VarA);
                    t58.e(m7a.Z, ra3Var, qk5VarL);
                    t58.e(m7a.b0, ra3Var, Integer.valueOf(iHashCode));
                    t58.d(ra3Var);
                    t58.e(m7a.Y, ra3Var, lu4VarD);
                    boolean zH = ra3Var.h(q05Var);
                    Object objO = ra3Var.O();
                    lo8 lo8Var = wk1.a;
                    if (zH || objO == lo8Var) {
                        objO = new u5(q05Var, 9);
                        ra3Var.k0(objO);
                    }
                    x7a.c((x83) objO, null, false, null, null, null, null, xo8.a, ra3Var, 805306368, 510);
                    h5a.b(ra3Var, new k74(1.0f, true));
                    boolean zH2 = ra3Var.h(p61Var) | ra3Var.h(q05Var);
                    Object objO2 = ra3Var.O();
                    if (zH2 || objO2 == lo8Var) {
                        objO2 = new d61(p61Var, q05Var);
                        ra3Var.k0(objO2);
                    }
                    x7a.a((x83) objO2, null, false, null, null, null, null, null, xo8.b, ra3Var, 805306368, 510);
                    ra3Var.p(true);
                }
                break;
        }
        return mm7Var;
    }

    public /* synthetic */ h61(q05 q05Var, p61 p61Var) {
        this.V = q05Var;
        this.W = p61Var;
    }
}
