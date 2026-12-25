package defpackage;

import com.pryshedko.mtisland.R;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class af5 implements n93 {
    public final /* synthetic */ int U;
    public final /* synthetic */ lu4 V;
    public final /* synthetic */ ij1 W;

    public /* synthetic */ af5(lu4 lu4Var, ij1 ij1Var, int i) {
        this.U = i;
        this.V = lu4Var;
        this.W = ij1Var;
    }

    @Override // defpackage.n93
    public final Object k(Object obj, Object obj2) {
        int i = this.U;
        e04 e04Var = u64.M0;
        int i2 = 1;
        mm7 mm7Var = mm7.a;
        ij1 ij1Var = this.W;
        lu4 lu4Var = this.V;
        ra3 ra3Var = (ra3) obj;
        Integer num = (Integer) obj2;
        switch (i) {
            case 0:
                int iIntValue = num.intValue();
                if (!ra3Var.R(iIntValue & 1, (iIntValue & 3) != 2)) {
                    ra3Var.U();
                } else {
                    lu4 lu4VarC = nt6.c.c(lu4Var);
                    sn4 sn4VarD = o70.d(ro3.V, false);
                    int iHashCode = Long.hashCode(ra3Var.T);
                    qk5 qk5VarL = ra3Var.l();
                    lu4 lu4VarD = x29.d(ra3Var, lu4VarC);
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
                    j33.r(0, ij1Var, ra3Var, true);
                }
                break;
            case 1:
                int iIntValue2 = num.intValue();
                if (!ra3Var.R(iIntValue2 & 1, (iIntValue2 & 3) != 2)) {
                    ra3Var.U();
                } else {
                    String strB = w6a.b(R.string.m3c_dialog, ra3Var);
                    lu4 lu4VarM = nt6.m(lu4Var, 280.0f, 560.0f, 10);
                    boolean zF = ra3Var.f(strB);
                    Object objO = ra3Var.O();
                    if (zF || objO == wk1.a) {
                        objO = new m5(strB, i2);
                        ra3Var.k0(objO);
                    }
                    lu4 lu4VarC2 = lu4VarM.c(pk6.b(iu4.b, false, (z83) objO));
                    sn4 sn4VarD2 = o70.d(ro3.V, true);
                    int iHashCode2 = Long.hashCode(ra3Var.T);
                    qk5 qk5VarL2 = ra3Var.l();
                    lu4 lu4VarD2 = x29.d(ra3Var, lu4VarC2);
                    qk1.h.getClass();
                    ra3Var.e0();
                    if (ra3Var.S) {
                        ra3Var.k(e04Var);
                    } else {
                        ra3Var.n0();
                    }
                    t58.e(m7a.a0, ra3Var, sn4VarD2);
                    t58.e(m7a.Z, ra3Var, qk5VarL2);
                    t58.e(m7a.b0, ra3Var, Integer.valueOf(iHashCode2));
                    t58.d(ra3Var);
                    t58.e(m7a.Y, ra3Var, lu4VarD2);
                    j33.r(0, ij1Var, ra3Var, true);
                }
                break;
            case 2:
                num.getClass();
                rk3.b(lu4Var, ij1Var, ra3Var, hv9.j(55));
                break;
            default:
                num.getClass();
                c4a.a(lu4Var, ij1Var, ra3Var, hv9.j(49));
                break;
        }
        return mm7Var;
    }

    public /* synthetic */ af5(lu4 lu4Var, ij1 ij1Var, int i, int i2) {
        this.U = i2;
        this.V = lu4Var;
        this.W = ij1Var;
    }
}
