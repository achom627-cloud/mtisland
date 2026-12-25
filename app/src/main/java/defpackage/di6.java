package defpackage;

import java.util.List;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class di6 implements p93 {
    public final /* synthetic */ int U;
    public final /* synthetic */ List V;
    public final /* synthetic */ long W;
    public final /* synthetic */ boolean X;
    public final /* synthetic */ List Y;
    public final /* synthetic */ long Z;
    public final /* synthetic */ dt7 a0;
    public final /* synthetic */ n93 b0;

    public /* synthetic */ di6(List list, long j, boolean z, List list2, long j2, dt7 dt7Var, n93 n93Var, int i) {
        this.U = i;
        this.V = list;
        this.W = j;
        this.X = z;
        this.Y = list2;
        this.Z = j2;
        this.a0 = dt7Var;
        this.b0 = n93Var;
    }

    @Override // defpackage.p93
    public final Object s(Object obj, Object obj2, Object obj3, Object obj4) {
        iu4 iu4Var;
        boolean z;
        boolean z2;
        iu4 iu4Var2;
        boolean z3;
        boolean z4;
        int i = this.U;
        mm7 mm7Var = mm7.a;
        long j = this.Z;
        lo8 lo8Var = wk1.a;
        List list = this.Y;
        e04 e04Var = u64.M0;
        is isVar = i18.a;
        boolean z5 = this.X;
        long j2 = this.W;
        List list2 = this.V;
        dt7 dt7Var = this.a0;
        n93 n93Var = this.b0;
        switch (i) {
            case 0:
                q74 q74Var = (q74) obj;
                int iIntValue = ((Number) obj2).intValue();
                ra3 ra3Var = (ra3) obj3;
                int iIntValue2 = ((Number) obj4).intValue();
                int i2 = (iIntValue2 & 6) == 0 ? iIntValue2 | (ra3Var.f(q74Var) ? 4 : 2) : iIntValue2;
                if ((iIntValue2 & 48) == 0) {
                    i2 |= ra3Var.d(iIntValue) ? 32 : 16;
                }
                if (!ra3Var.R(i2 & 1, (i2 & 147) != 146)) {
                    ra3Var.U();
                } else {
                    gf1 gf1Var = (gf1) list2.get(iIntValue);
                    ra3Var.a0(-1717795507);
                    boolean z6 = gf1Var.a == j2 && z5;
                    f96 f96VarA = e96.a(isVar, ro3.f0, ra3Var, 48);
                    int iHashCode = Long.hashCode(ra3Var.T);
                    qk5 qk5VarL = ra3Var.l();
                    iu4 iu4Var3 = iu4.b;
                    lu4 lu4VarD = x29.d(ra3Var, iu4Var3);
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
                    Object objO = ra3Var.O();
                    if (objO == lo8Var) {
                        objO = mg.i0;
                        ra3Var.k0(objO);
                    }
                    if (jh5.c((z83) objO, list, iIntValue)) {
                        ra3Var.a0(147576010);
                        iu4Var = iu4Var3;
                        z = false;
                        jh5.a(j, ze9.m(iu4Var, 16.0f, 0.0f, 0.0f, 0.0f, 14), ra3Var, 0);
                    } else {
                        iu4Var = iu4Var3;
                        z = false;
                        ra3Var.a0(279965896);
                    }
                    ra3Var.p(z);
                    lu4 lu4VarM = ze9.m(iu4Var, 16.0f, 0.0f, 0.0f, 0.0f, 14);
                    Object objO2 = ra3Var.O();
                    if (objO2 == lo8Var) {
                        objO2 = px.e0;
                        ra3Var.k0(objO2);
                    }
                    x83 x83Var = (x83) objO2;
                    boolean zH = ra3Var.h(dt7Var) | ra3Var.f(n93Var) | ra3Var.h(gf1Var);
                    Object objO3 = ra3Var.O();
                    if (zH || objO3 == lo8Var) {
                        z2 = false;
                        objO3 = new ci6(dt7Var, n93Var, gf1Var, 0);
                        ra3Var.k0(objO3);
                    } else {
                        z2 = false;
                    }
                    gf9.a(lu4VarM, gf1Var, z6, x83Var, (x83) objO3, null, ra3Var, 3136, 32);
                    ra3Var.p(true);
                    ra3Var.p(z2);
                }
                break;
            default:
                q74 q74Var2 = (q74) obj;
                int iIntValue3 = ((Number) obj2).intValue();
                ra3 ra3Var2 = (ra3) obj3;
                int iIntValue4 = ((Number) obj4).intValue();
                int i3 = (iIntValue4 & 6) == 0 ? iIntValue4 | (ra3Var2.f(q74Var2) ? 4 : 2) : iIntValue4;
                if ((iIntValue4 & 48) == 0) {
                    i3 |= ra3Var2.d(iIntValue3) ? 32 : 16;
                }
                if (!ra3Var2.R(i3 & 1, (i3 & 147) != 146)) {
                    ra3Var2.U();
                } else {
                    if1 if1Var = (if1) list2.get(iIntValue3);
                    ra3Var2.a0(-1494438489);
                    boolean z7 = if1Var.a == j2 && z5;
                    f96 f96VarA2 = e96.a(isVar, ro3.f0, ra3Var2, 48);
                    int iHashCode2 = Long.hashCode(ra3Var2.T);
                    qk5 qk5VarL2 = ra3Var2.l();
                    iu4 iu4Var4 = iu4.b;
                    lu4 lu4VarD2 = x29.d(ra3Var2, iu4Var4);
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
                    Object objO4 = ra3Var2.O();
                    if (objO4 == lo8Var) {
                        objO4 = mg.j0;
                        ra3Var2.k0(objO4);
                    }
                    if (jh5.c((z83) objO4, list, iIntValue3)) {
                        ra3Var2.a0(-1161535173);
                        iu4Var2 = iu4Var4;
                        z3 = false;
                        jh5.a(j, ze9.m(iu4Var2, 16.0f, 0.0f, 0.0f, 0.0f, 14), ra3Var2, 0);
                    } else {
                        iu4Var2 = iu4Var4;
                        z3 = false;
                        ra3Var2.a0(-1647775113);
                    }
                    ra3Var2.p(z3);
                    lu4 lu4VarM2 = ze9.m(iu4Var2, 16.0f, 0.0f, 0.0f, 0.0f, 14);
                    Object objO5 = ra3Var2.O();
                    if (objO5 == lo8Var) {
                        objO5 = px.g0;
                        ra3Var2.k0(objO5);
                    }
                    x83 x83Var2 = (x83) objO5;
                    boolean zH2 = ra3Var2.h(dt7Var) | ra3Var2.f(n93Var) | ra3Var2.h(if1Var);
                    Object objO6 = ra3Var2.O();
                    if (zH2 || objO6 == lo8Var) {
                        z4 = false;
                        objO6 = new sj6(dt7Var, n93Var, if1Var, 0);
                        ra3Var2.k0(objO6);
                    } else {
                        z4 = false;
                    }
                    mf9.b(lu4VarM2, if1Var, z7, x83Var2, (x83) objO6, null, ra3Var2, 3136, 32);
                    ra3Var2.p(true);
                    ra3Var2.p(z4);
                }
                break;
        }
        return mm7Var;
    }
}
