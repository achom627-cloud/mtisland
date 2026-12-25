package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class c30 implements n93 {
    public final /* synthetic */ int U;
    public final /* synthetic */ Integer V;
    public final /* synthetic */ int W;

    public /* synthetic */ c30(Integer num, int i, int i2) {
        this.U = i2;
        this.V = num;
        this.W = i;
    }

    @Override // defpackage.n93
    public final Object k(Object obj, Object obj2) {
        int i = this.U;
        e04 e04Var = u64.M0;
        tm9 tm9Var = i18.d;
        mm7 mm7Var = mm7.a;
        int i2 = this.W;
        Integer num = this.V;
        switch (i) {
            case 0:
                ra3 ra3Var = (ra3) obj;
                int iIntValue = ((Integer) obj2).intValue();
                if (!ra3Var.R(iIntValue & 1, (iIntValue & 3) != 2)) {
                    ra3Var.U();
                } else {
                    iu4 iu4Var = iu4.b;
                    lu4 lu4VarK = ze9.k(iu4Var, 16.0f, 0.0f, 2);
                    f96 f96VarA = e96.a(tm9Var, ro3.f0, ra3Var, 54);
                    int iHashCode = Long.hashCode(ra3Var.T);
                    qk5 qk5VarL = ra3Var.l();
                    lu4 lu4VarD = x29.d(ra3Var, lu4VarK);
                    qk1.h.getClass();
                    ra3Var.e0();
                    if (ra3Var.S) {
                        ra3Var.k(e04Var);
                    } else {
                        ra3Var.n0();
                    }
                    t58.e(m7a.a0, ra3Var, f96VarA);
                    t58.e(m7a.Z, ra3Var, qk5VarL);
                    t58.e(m7a.b0, ra3Var, Integer.valueOf(iHashCode));
                    t58.d(ra3Var);
                    t58.e(m7a.Y, ra3Var, lu4VarD);
                    if (num != null) {
                        ra3Var.a0(-700573723);
                        uq3.a(no8.e(num.intValue(), ra3Var, 6), null, null, 0L, ra3Var, 48, 12);
                        h5a.b(ra3Var, nt6.n(iu4Var, 12.0f));
                        ra3Var.p(false);
                    } else {
                        ra3Var.a0(-700266203);
                        ra3Var.p(false);
                    }
                    nc7.b(p6a.c(i2, ra3Var), w48.j(), 0L, null, 0L, n63.b0, null, 0L, null, 0L, 0, false, 0, 0, hd7.a(((hn4) ra3Var.j(jn4.a)).b.m, 0L, jaa.e(15.5d), null, null, 0L, 0L, null, null, 0, 16777213), ra3Var, 1572912, 0, 131004);
                    ra3Var.p(true);
                }
                break;
            case 1:
                ra3 ra3Var2 = (ra3) obj;
                int iIntValue2 = ((Integer) obj2).intValue();
                if (!ra3Var2.R(iIntValue2 & 1, (iIntValue2 & 3) != 2)) {
                    ra3Var2.U();
                } else {
                    iu4 iu4Var2 = iu4.b;
                    lu4 lu4VarM = ze9.m(iu4Var2, 16.0f, 0.0f, 18.0f, 0.0f, 10);
                    f96 f96VarA2 = e96.a(tm9Var, ro3.f0, ra3Var2, 54);
                    int iHashCode2 = Long.hashCode(ra3Var2.T);
                    qk5 qk5VarL2 = ra3Var2.l();
                    lu4 lu4VarD2 = x29.d(ra3Var2, lu4VarM);
                    qk1.h.getClass();
                    ra3Var2.e0();
                    if (ra3Var2.S) {
                        ra3Var2.k(e04Var);
                    } else {
                        ra3Var2.n0();
                    }
                    t58.e(m7a.a0, ra3Var2, f96VarA2);
                    t58.e(m7a.Z, ra3Var2, qk5VarL2);
                    t58.e(m7a.b0, ra3Var2, Integer.valueOf(iHashCode2));
                    t58.d(ra3Var2);
                    t58.e(m7a.Y, ra3Var2, lu4VarD2);
                    if (num != null) {
                        ra3Var2.a0(1217843976);
                        uq3.a(no8.e(num.intValue(), ra3Var2, 6), null, null, 0L, ra3Var2, 48, 12);
                        h5a.b(ra3Var2, nt6.n(iu4Var2, 12.0f));
                        ra3Var2.p(false);
                    } else {
                        ra3Var2.a0(1218151496);
                        ra3Var2.p(false);
                    }
                    nc7.b(p6a.c(i2, ra3Var2), ze9.m(w48.j(), 0.0f, 0.0f, 0.0f, 1.5f, 7), 0L, null, 0L, n63.b0, null, 0L, null, 0L, 0, false, 0, 0, hd7.a(((hn4) ra3Var2.j(jn4.a)).b.m, 0L, jaa.e(15.5d), null, null, 0L, 0L, new om5(), null, 0, 16252925), ra3Var2, 1572912, 0, 131004);
                    ra3Var2.p(true);
                }
                break;
            default:
                ((Integer) obj2).intValue();
                wf7.b(num, (ra3) obj, hv9.j(i2 | 1));
                break;
        }
        return mm7Var;
    }
}
