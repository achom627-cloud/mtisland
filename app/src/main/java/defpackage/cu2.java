package defpackage;

import com.pryshedko.mtisland.R;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class cu2 implements n93 {
    public final /* synthetic */ int U;
    public final /* synthetic */ av2 V;

    public /* synthetic */ cu2(av2 av2Var, int i) {
        this.U = i;
        this.V = av2Var;
    }

    @Override // defpackage.n93
    public final Object k(Object obj, Object obj2) {
        int i = this.U;
        mm7 mm7Var = mm7.a;
        switch (i) {
            case 0:
                ra3 ra3Var = (ra3) obj;
                int iIntValue = ((Integer) obj2).intValue();
                if (!ra3Var.R(iIntValue & 1, (iIntValue & 3) != 2)) {
                    ra3Var.U();
                } else {
                    hh1 hh1VarA = gh1.a(i18.c, ro3.h0, ra3Var, 0);
                    int iHashCode = Long.hashCode(ra3Var.T);
                    qk5 qk5VarL = ra3Var.l();
                    lu4 lu4VarD = x29.d(ra3Var, iu4.b);
                    qk1.h.getClass();
                    ra3Var.e0();
                    if (ra3Var.S) {
                        ra3Var.k(u64.M0);
                    } else {
                        ra3Var.n0();
                    }
                    t58.e(m7a.a0, ra3Var, hh1VarA);
                    t58.e(m7a.Z, ra3Var, qk5VarL);
                    t58.e(m7a.b0, ra3Var, Integer.valueOf(iHashCode));
                    t58.d(ra3Var);
                    t58.e(m7a.Y, ra3Var, lu4VarD);
                    av2 av2Var = this.V;
                    if (av2Var.i == rv2.g0) {
                        ra3Var.a0(1921452101);
                        e3a.a(((Boolean) a5a.c(av2Var.e.j, ra3Var).getValue()).booleanValue(), R.string.notification_materialpods_description, "https://play.google.com/store/apps/details?id=com.pryshedko.materialpods&hl=en", ra3Var, 3072);
                        ra3Var.p(false);
                    } else {
                        ra3Var.a0(1922003715);
                        ra3Var.p(false);
                    }
                    ra3Var.p(true);
                }
                break;
            default:
                long jLongValue = ((Long) obj).longValue();
                boolean zBooleanValue = ((Boolean) obj2).booleanValue();
                av2 av2Var2 = this.V;
                xq7.I(av2Var2, new nl2(av2Var2, jLongValue, zBooleanValue, ((ru2) av2Var2.p.U.getValue()).a, (rp1) null));
                break;
        }
        return mm7Var;
    }
}
