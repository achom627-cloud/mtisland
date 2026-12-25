package defpackage;

import com.pryshedko.mtisland.R;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class cd3 implements o93 {
    public final /* synthetic */ int U = 1;
    public final /* synthetic */ qz6 V;
    public final /* synthetic */ boolean W;
    public final /* synthetic */ qz6 X;
    public final /* synthetic */ qz6 Y;
    public final /* synthetic */ qd3 Z;
    public final /* synthetic */ Object a0;

    public /* synthetic */ cd3(q05 q05Var, qd3 qd3Var, oy4 oy4Var, boolean z, oy4 oy4Var2, oy4 oy4Var3) {
        this.a0 = q05Var;
        this.Z = qd3Var;
        this.V = oy4Var;
        this.W = z;
        this.X = oy4Var2;
        this.Y = oy4Var3;
    }

    @Override // defpackage.o93
    public final Object h(Object obj, Object obj2, Object obj3) {
        int i;
        int i2 = this.U;
        mm7 mm7Var = mm7.a;
        lo8 lo8Var = wk1.a;
        e04 e04Var = u64.M0;
        js jsVar = i18.c;
        iu4 iu4Var = iu4.b;
        Object obj4 = this.a0;
        switch (i2) {
            case 0:
                q05 q05Var = (q05) obj4;
                ra3 ra3Var = (ra3) obj2;
                int iIntValue = ((Integer) obj3).intValue();
                ((ih1) obj).getClass();
                if (!ra3Var.R(iIntValue & 1, (iIntValue & 17) != 16)) {
                    ra3Var.U();
                } else {
                    hh1 hh1VarA = gh1.a(jsVar, ro3.h0, ra3Var, 0);
                    int iHashCode = Long.hashCode(ra3Var.T);
                    qk5 qk5VarL = ra3Var.l();
                    lu4 lu4VarD = x29.d(ra3Var, iu4Var);
                    qk1.h.getClass();
                    ra3Var.e0();
                    if (ra3Var.S) {
                        ra3Var.k(e04Var);
                    } else {
                        ra3Var.n0();
                    }
                    t58.e(m7a.a0, ra3Var, hh1VarA);
                    t58.e(m7a.Z, ra3Var, qk5VarL);
                    t58.e(m7a.b0, ra3Var, Integer.valueOf(iHashCode));
                    t58.d(ra3Var);
                    t58.e(m7a.Y, ra3Var, lu4VarD);
                    boolean zH = ra3Var.h(q05Var);
                    Object objO = ra3Var.O();
                    if (zH || objO == lo8Var) {
                        objO = new u5(q05Var, 24);
                        ra3Var.k0(objO);
                    }
                    x83 x83Var = (x83) objO;
                    qd3 qd3Var = this.Z;
                    boolean zH2 = ra3Var.h(qd3Var);
                    Object objO2 = ra3Var.O();
                    if (zH2 || objO2 == lo8Var) {
                        objO2 = new nz2(3, qd3Var);
                        ra3Var.k0(objO2);
                    }
                    k49.a(R.string.main_screen_gestures, true, x83Var, (x83) objO2, null, ra3Var, 48, 32);
                    Object objO3 = ra3Var.O();
                    if (objO3 == lo8Var) {
                        objO3 = j33.h(0, ra3Var);
                    }
                    b7a.a(x79.e(nt6.c, 22.0f, 0.0f, 0.0f, ra3Var, 14), null, i29.c(1676567679, new cd3((gi5) objO3, this.V, this.W, this.X, this.Y, qd3Var), ra3Var), ra3Var, 3072, 6);
                    ra3Var.p(true);
                }
                break;
            default:
                gi5 gi5Var = (gi5) obj4;
                u70 u70Var = (u70) obj;
                ra3 ra3Var2 = (ra3) obj2;
                int iIntValue2 = ((Integer) obj3).intValue();
                u70Var.getClass();
                if ((iIntValue2 & 6) == 0) {
                    iIntValue2 |= ra3Var2.f(u70Var) ? 4 : 2;
                }
                if (!ra3Var2.R(iIntValue2 & 1, (iIntValue2 & 19) != 18)) {
                    ra3Var2.U();
                } else {
                    dc2 dc2Var = (dc2) ra3Var2.j(ol1.h);
                    ze6 ze6VarC = ak9.c(ra3Var2);
                    boolean z = dc2Var.W(u70Var.c()) - gi5Var.a() >= dc2Var.W(250.0f);
                    xz2 xz2Var = nt6.c;
                    z20 z20Var = ro3.h0;
                    hh1 hh1VarA2 = gh1.a(jsVar, z20Var, ra3Var2, 0);
                    int iHashCode2 = Long.hashCode(ra3Var2.T);
                    qk5 qk5VarL2 = ra3Var2.l();
                    lu4 lu4VarD2 = x29.d(ra3Var2, xz2Var);
                    qk1.h.getClass();
                    ra3Var2.e0();
                    if (ra3Var2.S) {
                        ra3Var2.k(e04Var);
                    } else {
                        ra3Var2.n0();
                    }
                    xj1 xj1Var = m7a.a0;
                    t58.e(xj1Var, ra3Var2, hh1VarA2);
                    xj1 xj1Var2 = m7a.Z;
                    t58.e(xj1Var2, ra3Var2, qk5VarL2);
                    Integer numValueOf = Integer.valueOf(iHashCode2);
                    xj1 xj1Var3 = m7a.b0;
                    t58.e(xj1Var3, ra3Var2, numValueOf);
                    t58.d(ra3Var2);
                    xj1 xj1Var4 = m7a.Y;
                    t58.e(xj1Var4, ra3Var2, lu4VarD2);
                    boolean z2 = z;
                    lu4 lu4VarC = nt6.c(iu4Var, 1.0f).c(z2 ? iu4Var : ak9.d(ih1.b(iu4Var), ze6VarC));
                    hh1 hh1VarA3 = gh1.a(jsVar, z20Var, ra3Var2, 0);
                    int iHashCode3 = Long.hashCode(ra3Var2.T);
                    qk5 qk5VarL3 = ra3Var2.l();
                    lu4 lu4VarD3 = x29.d(ra3Var2, lu4VarC);
                    ra3Var2.e0();
                    if (ra3Var2.S) {
                        ra3Var2.k(e04Var);
                    } else {
                        ra3Var2.n0();
                    }
                    t58.e(xj1Var, ra3Var2, hh1VarA3);
                    t58.e(xj1Var2, ra3Var2, qk5VarL3);
                    hi0.r(iHashCode3, ra3Var2, xj1Var3, ra3Var2);
                    t58.e(xj1Var4, ra3Var2, lu4VarD3);
                    lu4 lu4VarC2 = nt6.c(iu4Var, 1.0f);
                    Object objO4 = ra3Var2.O();
                    if (objO4 == lo8Var) {
                        objO4 = new g31(gi5Var, 2);
                        ra3Var2.k0(objO4);
                    }
                    lu4 lu4VarC3 = ed9.c(lu4VarC2, (z83) objO4);
                    hh1 hh1VarA4 = gh1.a(jsVar, z20Var, ra3Var2, 0);
                    int iHashCode4 = Long.hashCode(ra3Var2.T);
                    qk5 qk5VarL4 = ra3Var2.l();
                    lu4 lu4VarD4 = x29.d(ra3Var2, lu4VarC3);
                    ra3Var2.e0();
                    if (ra3Var2.S) {
                        ra3Var2.k(e04Var);
                    } else {
                        ra3Var2.n0();
                    }
                    t58.e(xj1Var, ra3Var2, hh1VarA4);
                    t58.e(xj1Var2, ra3Var2, qk5VarL4);
                    hi0.r(iHashCode4, ra3Var2, xj1Var3, ra3Var2);
                    t58.e(xj1Var4, ra3Var2, lu4VarD4);
                    nq.a(lq.GESTURES, null, null, ra3Var2, 6, 6);
                    ym1.a((List) this.V.getValue(), ym1.b(ra3Var2), 0.0f, 0.0f, i29.c(-730992774, new gd3(0, this.X, this.Y, this.Z, this.W), ra3Var2), ra3Var2, 24576);
                    ra3Var2.p(true);
                    if (z2) {
                        i = 0;
                        ra3Var2.a0(-521555953);
                        ra3Var2.p(false);
                    } else {
                        ra3Var2.a0(-521649170);
                        h5a.b(ra3Var2, nt6.e(iu4Var, 38.0f));
                        i = 0;
                        ra3Var2.p(false);
                    }
                    ra3Var2.p(true);
                    do4.b(ih1.a, z2, ih1.b(nt6.c(iu4Var, 1.0f)), ts2.e(u2a.f(450, i, null, 6), 2).a(ts2.h(u2a.e(0.8f, 200.0f, null, 4), 0.85f, 4)), ts2.g(u2a.f(150, i, null, 6), 2), null, hw4.b, ra3Var2, 1600518, 16);
                    ra3Var2.p(true);
                }
                break;
        }
        return mm7Var;
    }

    public /* synthetic */ cd3(gi5 gi5Var, qz6 qz6Var, boolean z, qz6 qz6Var2, qz6 qz6Var3, qd3 qd3Var) {
        this.a0 = gi5Var;
        this.V = qz6Var;
        this.W = z;
        this.X = qz6Var2;
        this.Y = qz6Var3;
        this.Z = qd3Var;
    }
}
