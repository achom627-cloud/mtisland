package defpackage;

import androidx.compose.ui.input.pointer.PointerInputEventHandler;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class k60 implements n93 {
    public final /* synthetic */ int U = 0;
    public final /* synthetic */ lu4 V;
    public final /* synthetic */ mo6 W;
    public final /* synthetic */ long X;
    public final /* synthetic */ float Y;
    public final /* synthetic */ float Z;
    public final /* synthetic */ Object a0;

    public /* synthetic */ k60(lu4 lu4Var, mo6 mo6Var, long j, float f, float f2, ij1 ij1Var) {
        this.V = lu4Var;
        this.W = mo6Var;
        this.X = j;
        this.Y = f;
        this.Z = f2;
        this.a0 = ij1Var;
    }

    @Override // defpackage.n93
    public final Object k(Object obj, Object obj2) {
        int i = this.U;
        mm7 mm7Var = mm7.a;
        Object obj3 = this.a0;
        switch (i) {
            case 0:
                ((Integer) obj2).getClass();
                ((g68) obj3).c(this.V, this.Y, this.Z, this.W, this.X, (ra3) obj, hv9.j(196609));
                break;
            default:
                ij1 ij1Var = (ij1) obj3;
                ra3 ra3Var = (ra3) obj;
                int iIntValue = ((Integer) obj2).intValue();
                if (!ra3Var.R(iIntValue & 1, (iIntValue & 3) != 2)) {
                    ra3Var.U();
                } else {
                    d92 d92Var = (d92) ra3Var.j(bq2.a);
                    i07 i07Var = qg1.a;
                    long jA = ((og1) ra3Var.j(i07Var)).a();
                    long jF = this.X;
                    if (!ef1.d(jF, jA) || d92Var == null) {
                        ra3Var.a0(-1124546347);
                        ra3Var.p(false);
                    } else {
                        ra3Var.a0(-1124614454);
                        ra3Var.a0(-1687113661);
                        og1 og1Var = (og1) ra3Var.j(i07Var);
                        float f = this.Y;
                        if (ch2.a(f, 0.0f) <= 0 || ((Boolean) og1Var.m.getValue()).booleanValue()) {
                            ra3Var.a0(-1095489470);
                            ra3Var.p(false);
                        } else {
                            ra3Var.a0(-1095627978);
                            jF = hw4.f(ef1.b(((((float) Math.log(f + 1.0f)) * 4.5f) + 2.0f) / 100.0f, qg1.a(jF, ra3Var)), jF);
                            ra3Var.p(false);
                        }
                        ra3Var.p(false);
                        ra3Var.p(false);
                    }
                    lu4 lu4Var = this.V;
                    float f2 = this.Z;
                    mo6 mo6Var = this.W;
                    lu4 lu4VarE = ln8.e(r48.d(z2a.c(lu4Var, f2, mo6Var, 0L, 24).c(iu4.b), jF, mo6Var), mo6Var);
                    Object objO = ra3Var.O();
                    lo8 lo8Var = wk1.a;
                    if (objO == lo8Var) {
                        objO = new ri6(16);
                        ra3Var.k0(objO);
                    }
                    lu4 lu4VarB = pk6.b(lu4VarE, false, (z83) objO);
                    Object objO2 = ra3Var.O();
                    if (objO2 == lo8Var) {
                        objO2 = q15.d;
                        ra3Var.k0(objO2);
                    }
                    lu4 lu4VarA = h67.a(lu4VarB, mm7Var, (PointerInputEventHandler) objO2);
                    sn4 sn4VarD = o70.d(ro3.V, true);
                    int iB = l29.b(ra3Var);
                    qk5 qk5VarL = ra3Var.l();
                    lu4 lu4VarD = x29.d(ra3Var, lu4VarA);
                    qk1.h.getClass();
                    ra3Var.e0();
                    if (ra3Var.S) {
                        ra3Var.k(u64.M0);
                    } else {
                        ra3Var.n0();
                    }
                    t58.e(m7a.a0, ra3Var, sn4VarD);
                    t58.e(m7a.Z, ra3Var, qk5VarL);
                    xj1 xj1Var = m7a.b0;
                    if (ra3Var.S || !oz3.d(ra3Var.O(), Integer.valueOf(iB))) {
                        ra3Var.k0(Integer.valueOf(iB));
                        ra3Var.b(xj1Var, Integer.valueOf(iB));
                    }
                    t58.e(m7a.Y, ra3Var, lu4VarD);
                    j33.r(0, ij1Var, ra3Var, true);
                }
                break;
        }
        return mm7Var;
    }

    public /* synthetic */ k60(g68 g68Var, lu4 lu4Var, float f, float f2, mo6 mo6Var, long j, int i) {
        this.a0 = g68Var;
        this.V = lu4Var;
        this.Y = f;
        this.Z = f2;
        this.W = mo6Var;
        this.X = j;
    }
}
