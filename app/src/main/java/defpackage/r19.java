package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public abstract class r19 {
    public static final ij1 a = new ij1(897429591, false, new mj1(25));
    public static final ij1 b = new ij1(38266446, false, new mj1(26));
    public static kt3 c;

    public static final void a(ht0 ht0Var, pq3 pq3Var, pq3 pq3Var2, ij1 ij1Var, ij1 ij1Var2, ra3 ra3Var, int i) {
        int i2;
        pq3 pq3Var3;
        pq3 pq3Var4;
        int i3;
        xj1 xj1Var = m7a.Y;
        xj1 xj1Var2 = m7a.b0;
        xj1 xj1Var3 = m7a.Z;
        xj1 xj1Var4 = m7a.a0;
        ht0Var.getClass();
        pq3Var.getClass();
        pq3Var2.getClass();
        ra3Var.c0(2115160318);
        if ((i & 6) == 0) {
            i2 = ((i & 8) == 0 ? ra3Var.f(ht0Var) : ra3Var.h(ht0Var) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= ra3Var.d(pq3Var.ordinal()) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= ra3Var.d(pq3Var2.ordinal()) ? 256 : 128;
        }
        if ((i & 3072) == 0) {
            i2 |= ra3Var.h(ij1Var) ? 2048 : 1024;
        }
        if ((i & 24576) == 0) {
            i2 |= ra3Var.h(ij1Var2) ? 16384 : 8192;
        }
        if (ra3Var.R(i2 & 1, (i2 & 9363) != 9362)) {
            int iIntValue = ((Number) ra3Var.j(qq3.a)).intValue();
            boolean zBooleanValue = ((Boolean) ra3Var.j(qq3.b)).booleanValue();
            boolean z = ht0Var.l;
            e04 e04Var = u64.M0;
            if (z) {
                ra3Var.a0(1276513785);
                lu4 lu4VarA = ht0Var.a;
                if (zBooleanValue) {
                    pq3Var3 = pq3Var;
                    lu4VarA = qq3.a(pq3Var3, lu4VarA, iIntValue);
                } else {
                    pq3Var3 = pq3Var;
                }
                sn4 sn4VarD = o70.d(ht0Var.c, false);
                lu4 lu4Var = lu4VarA;
                int iHashCode = Long.hashCode(ra3Var.T);
                qk5 qk5VarL = ra3Var.l();
                i3 = i2;
                lu4 lu4VarD = x29.d(ra3Var, lu4Var);
                qk1.h.getClass();
                ra3Var.e0();
                if (ra3Var.S) {
                    ra3Var.k(e04Var);
                } else {
                    ra3Var.n0();
                }
                t58.e(xj1Var4, ra3Var, sn4VarD);
                t58.e(xj1Var3, ra3Var, qk5VarL);
                t58.e(xj1Var2, ra3Var, Integer.valueOf(iHashCode));
                t58.d(ra3Var);
                t58.e(xj1Var, ra3Var, lu4VarD);
                ij1Var.k(ra3Var, Integer.valueOf((i3 >> 9) & 14));
                ra3Var.p(true);
                ra3Var.p(false);
            } else {
                pq3Var3 = pq3Var;
                i3 = i2;
                ra3Var.a0(1276770372);
                ra3Var.p(false);
            }
            if (ht0Var.m) {
                ra3Var.a0(1276806580);
                lu4 lu4VarA2 = ht0Var.b;
                if (zBooleanValue) {
                    pq3Var4 = pq3Var2;
                    lu4VarA2 = qq3.a(pq3Var4, lu4VarA2, iIntValue);
                } else {
                    pq3Var4 = pq3Var2;
                }
                sn4 sn4VarD2 = o70.d(ht0Var.d, false);
                int iHashCode2 = Long.hashCode(ra3Var.T);
                qk5 qk5VarL2 = ra3Var.l();
                lu4 lu4VarD2 = x29.d(ra3Var, lu4VarA2);
                qk1.h.getClass();
                ra3Var.e0();
                if (ra3Var.S) {
                    ra3Var.k(e04Var);
                } else {
                    ra3Var.n0();
                }
                t58.e(xj1Var4, ra3Var, sn4VarD2);
                t58.e(xj1Var3, ra3Var, qk5VarL2);
                t58.e(xj1Var2, ra3Var, Integer.valueOf(iHashCode2));
                t58.d(ra3Var);
                t58.e(xj1Var, ra3Var, lu4VarD2);
                ij1Var2.k(ra3Var, Integer.valueOf((i3 >> 12) & 14));
                ra3Var.p(true);
                ra3Var.p(false);
            } else {
                pq3Var4 = pq3Var2;
                ra3Var.a0(1277067972);
                ra3Var.p(false);
            }
        } else {
            pq3Var3 = pq3Var;
            pq3Var4 = pq3Var2;
            ra3Var.U();
        }
        m16 m16VarT = ra3Var.t();
        if (m16VarT != null) {
            m16VarT.d = new j20(ht0Var, pq3Var3, pq3Var4, ij1Var, ij1Var2, i);
        }
    }

    public static final void b(uz4 uz4Var, ha6 ha6Var, ij1 ij1Var, ra3 ra3Var, int i) {
        int i2;
        ra3Var.c0(233973821);
        int i3 = 2;
        if ((i & 6) == 0) {
            i2 = (ra3Var.h(uz4Var) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= ra3Var.h(ha6Var) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= ra3Var.h(ij1Var) ? 256 : 128;
        }
        if ((i2 & 147) == 146 && ra3Var.D()) {
            ra3Var.U();
        } else {
            e39.b(new gx5[]{if4.a.a(uz4Var), df4.a.a(uz4Var), hf4.a.a(uz4Var)}, i29.c(1808964477, new a41(i3, ha6Var, ij1Var), ra3Var), ra3Var, 56);
        }
        m16 m16VarT = ra3Var.t();
        if (m16VarT != null) {
            m16VarT.d = new yd(i, 14, uz4Var, ha6Var, ij1Var);
        }
    }

    public static final void c(ha6 ha6Var, ij1 ij1Var, ra3 ra3Var, int i) {
        ra3Var.c0(832919318);
        int i2 = (ra3Var.h(ha6Var) ? 4 : 2) | i | (ra3Var.h(ij1Var) ? 32 : 16);
        if ((i2 & 19) == 18 && ra3Var.D()) {
            ra3Var.U();
        } else {
            Object objO = ra3Var.O();
            if (objO == wk1.a) {
                objO = new ib4(19);
                ra3Var.k0(objO);
            }
            z83 z83Var = (z83) objO;
            ju7 ju7VarA = if4.a(ra3Var);
            if (ju7VarA == null) {
                ev2.r("No ViewModelStoreOwner was provided via LocalViewModelStoreOwner");
                return;
            }
            pb1 pb1VarA = m26.a(qy.class);
            qv3 qv3Var = new qv3(0);
            qv3Var.a(m26.a(qy.class), z83Var);
            qy qyVar = (qy) fz8.c(pb1VarA, ju7VarA, qv3Var.b(), ju7VarA instanceof yi3 ? ((yi3) ju7VarA).f() : as1.b, ra3Var);
            qyVar.c = new zw7(ha6Var);
            ha6Var.b(qyVar.b, ij1Var, ra3Var, ((i2 << 6) & 896) | (i2 & 112));
        }
        m16 m16VarT = ra3Var.t();
        if (m16VarT != null) {
            m16VarT.d = new ow4(i, ha6Var, ij1Var, 3);
        }
    }

    public static final kt3 d() {
        kt3 kt3Var = c;
        if (kt3Var != null) {
            return kt3Var;
        }
        jt3 jt3Var = new jt3("Outlined.VisibilityOff", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 96);
        int i = as7.a;
        ex6 ex6Var = new ex6(ef1.b);
        bj5 bj5VarI = j33.i(12.0f, 6.0f);
        bj5VarI.e(3.79f, 0.0f, 7.17f, 2.13f, 8.82f, 5.5f);
        bj5VarI.e(-0.59f, 1.22f, -1.42f, 2.27f, -2.41f, 3.12f);
        bj5VarI.i(1.41f, 1.41f);
        bj5VarI.e(1.39f, -1.23f, 2.49f, -2.77f, 3.18f, -4.53f);
        bj5VarI.d(21.27f, 7.11f, 17.0f, 4.0f, 12.0f, 4.0f);
        bj5VarI.e(-1.27f, 0.0f, -2.49f, 0.2f, -3.64f, 0.57f);
        bj5VarI.i(1.65f, 1.65f);
        bj5VarI.d(10.66f, 6.09f, 11.32f, 6.0f, 12.0f, 6.0f);
        hi0.y(bj5VarI, 10.93f, 7.14f, 13.0f, 9.21f);
        bj5VarI.e(0.57f, 0.25f, 1.03f, 0.71f, 1.28f, 1.28f);
        bj5VarI.i(2.07f, 2.07f);
        bj5VarI.e(0.08f, -0.34f, 0.14f, -0.7f, 0.14f, -1.07f);
        bj5VarI.d(16.5f, 9.01f, 14.48f, 7.0f, 12.0f, 7.0f);
        bj5VarI.e(-0.37f, 0.0f, -0.72f, 0.05f, -1.07f, 0.14f);
        kq5.C(bj5VarI, 2.01f, 3.87f, 2.68f, 2.68f);
        bj5VarI.d(3.06f, 7.83f, 1.77f, 9.53f, 1.0f, 11.5f);
        bj5VarI.d(2.73f, 15.89f, 7.0f, 19.0f, 12.0f, 19.0f);
        bj5VarI.e(1.52f, 0.0f, 2.98f, -0.29f, 4.32f, -0.82f);
        bj5VarI.i(3.42f, 3.42f);
        bj5VarI.i(1.41f, -1.41f);
        hi0.A(bj5VarI, 3.42f, 2.45f, 2.01f, 3.87f);
        bj5VarI.j(9.51f, 11.37f);
        bj5VarI.i(2.61f, 2.61f);
        bj5VarI.e(-0.04f, 0.01f, -0.08f, 0.02f, -0.12f, 0.02f);
        bj5VarI.e(-1.38f, 0.0f, -2.5f, -1.12f, -2.5f, -2.5f);
        bj5VarI.e(0.0f, -0.05f, 0.01f, -0.08f, 0.01f, -0.13f);
        kq5.C(bj5VarI, 6.11f, 7.97f, 1.75f, 1.75f);
        bj5VarI.e(-0.23f, 0.55f, -0.36f, 1.15f, -0.36f, 1.78f);
        bj5VarI.e(0.0f, 2.48f, 2.02f, 4.5f, 4.5f, 4.5f);
        bj5VarI.e(0.63f, 0.0f, 1.23f, -0.13f, 1.77f, -0.36f);
        bj5VarI.i(0.98f, 0.98f);
        bj5VarI.e(-0.88f, 0.24f, -1.8f, 0.38f, -2.75f, 0.38f);
        bj5VarI.e(-3.79f, 0.0f, -7.17f, -2.13f, -8.82f, -5.5f);
        bj5VarI.e(0.7f, -1.43f, 1.72f, -2.61f, 2.93f, -3.53f);
        bj5VarI.c();
        jt3.a(jt3Var, bj5VarI.a, 0, ex6Var);
        kt3 kt3VarB = jt3Var.b();
        c = kt3VarB;
        return kt3VarB;
    }
}
