package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class pd implements n93 {
    public final /* synthetic */ int U = 0;
    public final /* synthetic */ long V;
    public final /* synthetic */ Object W;

    public /* synthetic */ pd(long j, lu4 lu4Var) {
        this.V = j;
        this.W = lu4Var;
    }

    @Override // defpackage.n93
    public final Object k(Object obj, Object obj2) {
        int i = this.U;
        e04 e04Var = u64.M0;
        mm7 mm7Var = mm7.a;
        long j = this.V;
        Object obj3 = this.W;
        switch (i) {
            case 0:
                lu4 lu4Var = (lu4) obj3;
                ra3 ra3Var = (ra3) obj;
                int iIntValue = ((Integer) obj2).intValue();
                if (!ra3Var.R(iIntValue & 1, (iIntValue & 3) != 2)) {
                    ra3Var.U();
                } else if (j == 9205357640488583168L) {
                    ra3Var.a0(-1243644858);
                    td.b(0, 0, ra3Var, lu4Var);
                    ra3Var.p(false);
                } else {
                    ra3Var.a0(-1244013944);
                    lu4 lu4VarH = nt6.h(lu4Var, fh2.b(j), fh2.a(j), 0.0f, 0.0f, 12);
                    sn4 sn4VarD = o70.d(ro3.W, false);
                    int iHashCode = Long.hashCode(ra3Var.T);
                    qk5 qk5VarL = ra3Var.l();
                    lu4 lu4VarD = x29.d(ra3Var, lu4VarH);
                    qk1.h.getClass();
                    ra3Var.e0();
                    if (ra3Var.S) {
                        ra3Var.k(e04Var);
                    } else {
                        ra3Var.n0();
                    }
                    t58.e(m7a.a0, ra3Var, sn4VarD);
                    t58.e(m7a.Z, ra3Var, qk5VarL);
                    t58.e(m7a.b0, ra3Var, Integer.valueOf(iHashCode));
                    t58.d(ra3Var);
                    t58.e(m7a.Y, ra3Var, lu4VarD);
                    td.b(0, 1, ra3Var, null);
                    ra3Var.p(true);
                    ra3Var.p(false);
                }
                break;
            case 1:
                ((Integer) obj2).getClass();
                jh5.a(j, (lu4) obj3, (ra3) obj, hv9.j(1));
                break;
            default:
                qz6 qz6Var = (qz6) obj3;
                ra3 ra3Var2 = (ra3) obj;
                int iIntValue2 = ((Integer) obj2).intValue();
                if (!ra3Var2.R(iIntValue2 & 1, (iIntValue2 & 3) != 2)) {
                    ra3Var2.U();
                } else {
                    iu4 iu4Var = iu4.b;
                    lu4 lu4VarE = nt6.e(iu4Var, 16.0f);
                    sn4 sn4VarD2 = o70.d(ro3.Z, false);
                    int iHashCode2 = Long.hashCode(ra3Var2.T);
                    qk5 qk5VarL2 = ra3Var2.l();
                    lu4 lu4VarD2 = x29.d(ra3Var2, lu4VarE);
                    qk1.h.getClass();
                    ra3Var2.e0();
                    if (ra3Var2.S) {
                        ra3Var2.k(e04Var);
                    } else {
                        ra3Var2.n0();
                    }
                    t58.e(m7a.a0, ra3Var2, sn4VarD2);
                    t58.e(m7a.Z, ra3Var2, qk5VarL2);
                    t58.e(m7a.b0, ra3Var2, Integer.valueOf(iHashCode2));
                    t58.d(ra3Var2);
                    t58.e(m7a.Y, ra3Var2, lu4VarD2);
                    o70.a(r48.d(nt6.i(iu4Var, ((ch2) qz6Var.getValue()).U), j, t86.a), ra3Var2, 0);
                    ra3Var2.p(true);
                }
                break;
        }
        return mm7Var;
    }

    public /* synthetic */ pd(long j, lu4 lu4Var, int i) {
        this.V = j;
        this.W = lu4Var;
    }

    public /* synthetic */ pd(qz6 qz6Var, long j) {
        this.W = qz6Var;
        this.V = j;
    }
}
