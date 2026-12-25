package defpackage;

import com.pryshedko.mtisland.utils.shizuku.ShadeBlockUserService;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public abstract class l7a {
    public static kt3 a;

    public static final void a(final lu4 lu4Var, final mo6 mo6Var, final long j, final long j2, final float f, final ij1 ij1Var, ra3 ra3Var, final int i) {
        int i2;
        ra3Var.c0(174096871);
        if ((i & 6) == 0) {
            i2 = (ra3Var.f(lu4Var) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= ra3Var.f(mo6Var) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= ra3Var.e(j) ? 256 : 128;
        }
        if ((i & 3072) == 0) {
            i2 |= ra3Var.e(j2) ? 2048 : 1024;
        }
        int i3 = i2 | 24576;
        if ((196608 & i) == 0) {
            i3 |= ra3Var.c(f) ? 131072 : ShadeBlockUserService.DISABLE_EXPAND;
        }
        if ((1572864 & i) == 0) {
            i3 |= ra3Var.h(ij1Var) ? 1048576 : 524288;
        }
        if (ra3Var.R(i3 & 1, (599187 & i3) != 599186)) {
            ra3Var.W();
            if ((i & 1) != 0 && !ra3Var.A()) {
                ra3Var.U();
            }
            ra3Var.q();
            ql1 ql1Var = bq2.b;
            float f2 = ((ch2) ra3Var.j(ql1Var)).U + f;
            e39.b(new gx5[]{bo1.a.a(new ef1(j2)), ql1Var.a(new ch2(f2))}, i29.c(-2004281689, new k60(lu4Var, mo6Var, j, f2, f, ij1Var), ra3Var), ra3Var, 56);
        } else {
            ra3Var.U();
        }
        m16 m16VarT = ra3Var.t();
        if (m16VarT != null) {
            m16VarT.d = new n93() { // from class: k57
                @Override // defpackage.n93
                public final Object k(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    l7a.a(lu4Var, mo6Var, j, j2, f, ij1Var, (ra3) obj, hv9.j(i | 1));
                    return mm7.a;
                }
            };
        }
    }

    public static final Object b(ob2 ob2Var, x83 x83Var, sp1 sp1Var) {
        Object obj;
        z35 z35VarG;
        Object objC0;
        gb gbVar;
        if (((ku4) ob2Var).U.h0) {
            ku4 ku4Var = (ku4) ob2Var;
            if (!ku4Var.U.h0) {
                vv3.b("visitAncestors called on an unattached node");
            }
            ku4 ku4Var2 = ku4Var.U.Y;
            u64 u64VarH = x99.h(ob2Var);
            loop0: while (true) {
                obj = null;
                if (u64VarH == null) {
                    break;
                }
                if ((((ku4) u64VarH.z0.g).X & 524288) != 0) {
                    while (ku4Var2 != null) {
                        if ((ku4Var2.W & 524288) != 0) {
                            ku4 ku4VarB = ku4Var2;
                            ty4 ty4Var = null;
                            while (ku4VarB != null) {
                                if (ku4VarB instanceof b80) {
                                    obj = ku4VarB;
                                    break loop0;
                                }
                                if ((ku4VarB.W & 524288) != 0 && (ku4VarB instanceof qb2)) {
                                    int i = 0;
                                    for (ku4 ku4Var3 = ((qb2) ku4VarB).j0; ku4Var3 != null; ku4Var3 = ku4Var3.Z) {
                                        if ((ku4Var3.W & 524288) != 0) {
                                            i++;
                                            if (i == 1) {
                                                ku4VarB = ku4Var3;
                                            } else {
                                                if (ty4Var == null) {
                                                    ty4Var = new ty4(new ku4[16]);
                                                }
                                                if (ku4VarB != null) {
                                                    ty4Var.c(ku4VarB);
                                                    ku4VarB = null;
                                                }
                                                ty4Var.c(ku4Var3);
                                            }
                                        }
                                    }
                                    if (i == 1) {
                                    }
                                }
                                ku4VarB = x99.b(ty4Var);
                            }
                        }
                        ku4Var2 = ku4Var2.Y;
                    }
                }
                u64VarH = u64VarH.u();
                ku4Var2 = (u64VarH == null || (gbVar = u64VarH.z0) == null) ? null : (w77) gbVar.f;
            }
            b80 b80Var = (b80) obj;
            if (b80Var != null && (objC0 = b80Var.C0((z35VarG = x99.g(ob2Var)), new p3(20, x83Var, z35VarG), sp1Var)) == hr1.U) {
                return objC0;
            }
        }
        return mm7.a;
    }

    public static final kt3 c() {
        kt3 kt3Var = a;
        if (kt3Var != null) {
            return kt3Var;
        }
        jt3 jt3Var = new jt3("Rounded.KeyboardHide", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 96);
        int i = as7.a;
        ex6 ex6Var = new ex6(ef1.b);
        bj5 bj5VarK = j33.k(20.0f, 3.0f, 4.0f, 3.0f);
        bj5VarK.e(-1.1f, 0.0f, -1.99f, 0.9f, -1.99f, 2.0f);
        bj5VarK.h(2.0f, 15.0f);
        bj5VarK.e(0.0f, 1.1f, 0.9f, 2.0f, 2.0f, 2.0f);
        bj5VarK.g(16.0f);
        bj5VarK.e(1.1f, 0.0f, 2.0f, -0.9f, 2.0f, -2.0f);
        bj5VarK.h(22.0f, 5.0f);
        bj5VarK.e(0.0f, -1.1f, -0.9f, -2.0f, -2.0f, -2.0f);
        uq1.t(bj5VarK, 11.0f, 6.0f, 2.0f, 2.0f);
        bj5VarK.g(-2.0f);
        bj5VarK.h(11.0f, 6.0f);
        bj5VarK.c();
        hi0.B(bj5VarK, 11.0f, 9.0f, 2.0f, 2.0f);
        bj5VarK.g(-2.0f);
        bj5VarK.h(11.0f, 9.0f);
        bj5VarK.c();
        hi0.B(bj5VarK, 8.0f, 6.0f, 2.0f, 2.0f);
        hi0.A(bj5VarK, 8.0f, 8.0f, 8.0f, 6.0f);
        hi0.B(bj5VarK, 8.0f, 9.0f, 2.0f, 2.0f);
        hi0.A(bj5VarK, 8.0f, 11.0f, 8.0f, 9.0f);
        bj5VarK.j(7.0f, 11.0f);
        bj5VarK.h(5.0f, 11.0f);
        uq1.A(bj5VarK, 5.0f, 9.0f, 2.0f, 2.0f);
        bj5VarK.j(7.0f, 8.0f);
        bj5VarK.h(5.0f, 8.0f);
        uq1.A(bj5VarK, 5.0f, 6.0f, 2.0f, 2.0f);
        bj5VarK.j(15.0f, 15.0f);
        bj5VarK.h(9.0f, 15.0f);
        bj5VarK.e(-0.55f, 0.0f, -1.0f, -0.45f, -1.0f, -1.0f);
        bj5VarK.m(0.45f, -1.0f, 1.0f, -1.0f);
        bj5VarK.g(6.0f);
        bj5VarK.e(0.55f, 0.0f, 1.0f, 0.45f, 1.0f, 1.0f);
        bj5VarK.m(-0.45f, 1.0f, -1.0f, 1.0f);
        hi0.t(bj5VarK, 16.0f, 11.0f, -2.0f);
        uq1.A(bj5VarK, 14.0f, 9.0f, 2.0f, 2.0f);
        bj5VarK.j(16.0f, 8.0f);
        uq1.C(bj5VarK, -2.0f, 14.0f, 6.0f, 2.0f);
        bj5VarK.o(2.0f);
        bj5VarK.c();
        bj5VarK.j(19.0f, 11.0f);
        bj5VarK.g(-2.0f);
        uq1.A(bj5VarK, 17.0f, 9.0f, 2.0f, 2.0f);
        bj5VarK.j(19.0f, 8.0f);
        uq1.C(bj5VarK, -2.0f, 17.0f, 6.0f, 2.0f);
        bj5VarK.o(2.0f);
        bj5VarK.c();
        bj5VarK.j(12.35f, 22.65f);
        bj5VarK.i(2.79f, -2.79f);
        bj5VarK.e(0.31f, -0.31f, 0.09f, -0.85f, -0.35f, -0.85f);
        bj5VarK.h(9.21f, 19.01f);
        bj5VarK.e(-0.45f, 0.0f, -0.67f, 0.54f, -0.35f, 0.85f);
        bj5VarK.i(2.79f, 2.79f);
        bj5VarK.e(0.19f, 0.19f, 0.51f, 0.19f, 0.7f, 0.0f);
        bj5VarK.c();
        jt3.a(jt3Var, bj5VarK.a, 0, ex6Var);
        kt3 kt3VarB = jt3Var.b();
        a = kt3VarB;
        return kt3VarB;
    }
}
