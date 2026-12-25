package defpackage;

import com.pryshedko.mtisland.R;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class zu implements n93 {
    public final /* synthetic */ int U = 1;
    public final /* synthetic */ long V;
    public final /* synthetic */ boolean W;
    public final /* synthetic */ Object X;

    public /* synthetic */ zu(int i, long j, x83 x83Var, boolean z) {
        this.V = j;
        this.W = z;
        this.X = x83Var;
    }

    @Override // defpackage.n93
    public final Object k(Object obj, Object obj2) {
        int i = this.U;
        iu4 iu4Var = iu4.b;
        boolean z = this.W;
        mm7 mm7Var = mm7.a;
        Object obj3 = this.X;
        switch (i) {
            case 0:
                qz6 qz6Var = (qz6) obj3;
                ra3 ra3Var = (ra3) obj;
                int iIntValue = ((Integer) obj2).intValue();
                if (!ra3Var.R(iIntValue & 1, (iIntValue & 3) != 2)) {
                    ra3Var.U();
                } else {
                    lu4 lu4VarI = nt6.i(iu4Var, 20.0f);
                    sn4 sn4VarD = o70.d(ro3.Z, false);
                    int iHashCode = Long.hashCode(ra3Var.T);
                    qk5 qk5VarL = ra3Var.l();
                    lu4 lu4VarD = x29.d(ra3Var, lu4VarI);
                    qk1.h.getClass();
                    ra3Var.e0();
                    if (ra3Var.S) {
                        ra3Var.k(u64.M0);
                    } else {
                        ra3Var.n0();
                    }
                    t58.e(m7a.a0, ra3Var, sn4VarD);
                    t58.e(m7a.Z, ra3Var, qk5VarL);
                    t58.e(m7a.b0, ra3Var, Integer.valueOf(iHashCode));
                    t58.d(ra3Var);
                    t58.e(m7a.Y, ra3Var, lu4VarD);
                    lu4 lu4VarI2 = nt6.i(iu4Var, ((ch2) qz6Var.getValue()).U);
                    long j = this.V;
                    o70.a(lu4VarI2.c(z ? r48.d(iu4Var, j, t86.a) : s27.d(iu4Var, 3.0f, j, t86.a)), ra3Var, 0);
                    ra3Var.p(true);
                }
                break;
            case 1:
                ((Integer) obj2).getClass();
                d19.e(hv9.j(1), this.V, (x83) obj3, (ra3) obj, this.W);
                break;
            case 2:
                ((Integer) obj2).getClass();
                cs4.b((t13) obj3, this.V, this.W, (ra3) obj, hv9.j(7));
                break;
            default:
                p67 p67Var = (p67) obj3;
                ra3 ra3Var2 = (ra3) obj;
                int iIntValue2 = ((Integer) obj2).intValue();
                if (!ra3Var2.R(iIntValue2 & 1, (iIntValue2 & 3) != 2)) {
                    ra3Var2.U();
                } else {
                    Integer num = z ? p67Var.f : null;
                    uq3.a(no8.e((num == null && (num = p67Var.a) == null) ? R.drawable.ic_settings : num.intValue(), ra3Var2, 6), null, nt6.i(iu4Var, 24.0f), this.V, ra3Var2, 432, 0);
                }
                break;
        }
        return mm7Var;
    }

    public /* synthetic */ zu(t13 t13Var, long j, boolean z, int i) {
        this.X = t13Var;
        this.V = j;
        this.W = z;
    }

    public /* synthetic */ zu(boolean z, long j, qz6 qz6Var) {
        this.W = z;
        this.V = j;
        this.X = qz6Var;
    }

    public /* synthetic */ zu(boolean z, p67 p67Var, long j) {
        this.W = z;
        this.X = p67Var;
        this.V = j;
    }
}
