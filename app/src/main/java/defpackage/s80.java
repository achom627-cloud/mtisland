package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class s80 implements z83 {
    public final /* synthetic */ int U;
    public final /* synthetic */ w80 V;

    public /* synthetic */ s80(w80 w80Var, int i) {
        this.U = i;
        this.V = w80Var;
    }

    @Override // defpackage.z83
    public final Object n(Object obj) {
        int i = this.U;
        mm7 mm7Var = mm7.a;
        w80 w80Var = this.V;
        switch (i) {
            case 0:
                ((Boolean) obj).getClass();
                uq1.q(w80Var, rv2.h0);
                return mm7Var;
            case 1:
                rv2 rv2Var = (rv2) obj;
                rv2Var.getClass();
                nv2 nv2VarC = w80Var.c(rv2Var);
                if (((Boolean) w80Var.e.getValue()).booleanValue()) {
                    w80Var.i.r(nv2VarC.e());
                }
                return mm7Var;
            case 2:
                ((Integer) obj).getClass();
                uq1.q(w80Var, rv2.Z);
                return mm7Var;
            case 3:
                dq6 dq6Var = w80Var.m;
                j21 j21Var = (j21) obj;
                j21Var.getClass();
                int iOrdinal = j21Var.ordinal();
                if (iOrdinal == 0) {
                    dq6Var.r(j21.U);
                } else if (iOrdinal == 1) {
                    dq6Var.r(j21.V);
                } else if (iOrdinal == 2) {
                    dq6Var.r(j21.W);
                } else if (iOrdinal == 4) {
                    dq6Var.r(j21.Y);
                } else if (iOrdinal == 5) {
                    dq6Var.r(j21.Z);
                }
                return mm7Var;
            case 4:
                w80Var.b(w80Var.c(rv2.W).f(((Integer) obj).intValue()));
                return mm7Var;
            case 5:
                ((Boolean) obj).getClass();
                uq1.q(w80Var, rv2.o0);
                return mm7Var;
            case 6:
                w80Var.b(w80Var.c(rv2.g0).f(((Integer) obj).intValue()));
                return mm7Var;
            default:
                tz6 tz6Var = w80Var.f;
                dq6 dq6Var2 = w80Var.k;
                tz6 tz6Var2 = w80Var.e;
                dd6 dd6Var = (dd6) obj;
                dd6Var.getClass();
                rp1 rp1Var = null;
                if (dd6Var.equals(bd6.a)) {
                    Boolean bool = Boolean.TRUE;
                    tz6Var2.getClass();
                    tz6Var2.l(null, bool);
                    return mm7Var;
                }
                if (dd6Var.equals(ad6.a)) {
                    Boolean bool2 = Boolean.FALSE;
                    tz6Var2.getClass();
                    tz6Var2.l(null, bool2);
                    dq6Var2.r(um0.U);
                    return mm7Var;
                }
                if (dd6Var.equals(zc6.a)) {
                    Boolean bool3 = Boolean.TRUE;
                    tz6Var.getClass();
                    tz6Var.l(null, bool3);
                    return mm7Var;
                }
                if (!dd6Var.equals(cd6.a)) {
                    ev2.m();
                    return null;
                }
                Boolean bool4 = Boolean.FALSE;
                tz6Var.getClass();
                tz6Var.l(null, bool4);
                dq6Var2.r(um0.V);
                t7a.e(w80Var.b, null, null, new r3(w80Var, rp1Var, 7), 3);
                return mm7Var;
        }
    }
}
