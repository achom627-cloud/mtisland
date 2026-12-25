package defpackage;

import android.graphics.Bitmap;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public abstract class l2a {
    public static kt3 a;
    public static kt3 b;

    public static final void a(u95 u95Var, o9 o9Var, ij1 ij1Var, ra3 ra3Var, int i) {
        int i2;
        ra3Var.c0(-1090171650);
        if ((i & 6) == 0) {
            i2 = ((i & 8) == 0 ? ra3Var.f(u95Var) : ra3Var.h(u95Var) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= ra3Var.f(o9Var) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= ra3Var.h(ij1Var) ? 256 : 128;
        }
        boolean z = true;
        if (ra3Var.R(i2 & 1, (i2 & 147) != 146)) {
            boolean z2 = (i2 & 112) == 32;
            if ((i2 & 14) != 4 && ((i2 & 8) == 0 || !ra3Var.f(u95Var))) {
                z = false;
            }
            boolean z3 = z2 | z;
            Object objO = ra3Var.O();
            if (z3 || objO == wk1.a) {
                objO = new bi3(o9Var, u95Var);
                ra3Var.k0(objO);
            }
            pg.a((bi3) objO, null, new pr5(false, ag6.U, false), ij1Var, ra3Var, ((i2 << 3) & 7168) | 384, 2);
        } else {
            ra3Var.U();
        }
        m16 m16VarT = ra3Var.t();
        if (m16VarT != null) {
            m16VarT.d = new yd(i, 1, u95Var, o9Var, ij1Var);
        }
    }

    public static final void b(final u95 u95Var, final boolean z, final k56 k56Var, final boolean z2, long j, final float f, final lu4 lu4Var, ra3 ra3Var, final int i) {
        int i2;
        long j2;
        int i3;
        long j3;
        final boolean z3;
        ra3Var.c0(-466280168);
        if ((i & 6) == 0) {
            i2 = ((i & 8) == 0 ? ra3Var.f(u95Var) : ra3Var.h(u95Var) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= ra3Var.g(z) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= ra3Var.d(k56Var.ordinal()) ? 256 : 128;
        }
        if ((i & 3072) == 0) {
            i2 |= ra3Var.g(z2) ? 2048 : 1024;
        }
        if ((i & 24576) == 0) {
            i2 |= 8192;
        }
        if ((1572864 & i) == 0) {
            i2 |= ra3Var.f(lu4Var) ? 1048576 : 524288;
        }
        if (ra3Var.R(i2 & 1, (533651 & i2) != 533650)) {
            ra3Var.W();
            if ((i & 1) == 0 || ra3Var.A()) {
                i3 = i2 & (-57345);
                j3 = 9205357640488583168L;
            } else {
                ra3Var.U();
                i3 = i2 & (-57345);
                j3 = j;
            }
            ra3Var.q();
            k56 k56Var2 = k56.V;
            k56 k56Var3 = k56.U;
            if (z) {
                yk6 yk6Var = jk6.a;
                z3 = (k56Var == k56Var3 && !z2) || (k56Var == k56Var2 && z2);
            } else {
                yk6 yk6Var2 = jk6.a;
                z3 = (k56Var != k56Var3 || z2) && !(k56Var == k56Var2 && z2);
            }
            y20 y20Var = z3 ? ft.b : ft.a;
            int i4 = i3 & 14;
            boolean zG = (i4 == 4 || ((i3 & 8) != 0 && ra3Var.h(u95Var))) | ((i3 & 112) == 32) | ra3Var.g(z3);
            Object objO = ra3Var.O();
            if (zG || objO == wk1.a) {
                objO = new z83() { // from class: xg
                    @Override // defpackage.z83
                    public final Object n(Object obj) {
                        zk6 zk6Var = (zk6) obj;
                        long jA = u95Var.a();
                        zk6Var.b(jk6.a, new ik6(z ? ai3.V : ai3.W, jA, z3 ? hk6.U : hk6.W, (9223372034707292159L & jA) != 9205357640488583168L));
                        return mm7.a;
                    }
                };
                ra3Var.k0(objO);
            }
            long j4 = j3;
            y20 y20Var2 = y20Var;
            j2 = j4;
            a(u95Var, y20Var2, i29.c(1365123137, new yg((yt7) ra3Var.j(ol1.t), j2, z3, pk6.b(lu4Var, false, (z83) objO), u95Var), ra3Var), ra3Var, i4 | 384);
        } else {
            ra3Var.U();
            j2 = j;
        }
        m16 m16VarT = ra3Var.t();
        if (m16VarT != null) {
            final long j5 = j2;
            m16VarT.d = new n93() { // from class: zg
                @Override // defpackage.n93
                public final Object k(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    l2a.b(u95Var, z, k56Var, z2, j5, f, lu4Var, (ra3) obj, hv9.j(i | 1));
                    return mm7.a;
                }
            };
        }
    }

    public static final void c(int i, x83 x83Var, ra3 ra3Var, lu4 lu4Var, boolean z) {
        int i2;
        ra3Var.c0(2111672474);
        if ((i & 6) == 0) {
            i2 = (ra3Var.f(lu4Var) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        int i3 = i2 | (ra3Var.h(x83Var) ? 32 : 16) | (ra3Var.g(z) ? 256 : 128);
        if (ra3Var.R(i3 & 1, (i3 & 147) != 146)) {
            yk6 yk6Var = jk6.a;
            h5a.b(ra3Var, x29.a(nt6.k(lu4Var, 25.0f, 25.0f), new dh(x83Var, z)));
        } else {
            ra3Var.U();
        }
        m16 m16VarT = ra3Var.t();
        if (m16VarT != null) {
            m16VarT.d = new ch(lu4Var, x83Var, z, i);
        }
    }

    /* JADX WARN: Code duplicated, block: B:11:0x0029  */
    public static final ye d(oc0 oc0Var, float f) {
        int iCeil = ((int) Math.ceil(f)) * 2;
        ye yeVarB = s2a.a;
        yb ybVarA = s2a.b;
        cm0 cm0Var = s2a.c;
        if (yeVarB == null || ybVarA == null) {
            yeVarB = z4a.b(iCeil, iCeil, 1);
            s2a.a = yeVarB;
            ybVarA = laa.a(yeVarB);
            s2a.b = ybVarA;
        } else {
            Bitmap bitmap = yeVarB.a;
            if (iCeil > bitmap.getWidth() || iCeil > bitmap.getHeight()) {
                yeVarB = z4a.b(iCeil, iCeil, 1);
                s2a.a = yeVarB;
                ybVarA = laa.a(yeVarB);
                s2a.b = ybVarA;
            }
        }
        ye yeVar = yeVarB;
        yb ybVar = ybVarA;
        if (cm0Var == null) {
            cm0Var = new cm0();
            s2a.c = cm0Var;
        }
        cm0 cm0Var2 = cm0Var;
        bm0 bm0Var = cm0Var2.U;
        d64 layoutDirection = oc0Var.U.getLayoutDirection();
        Bitmap bitmap2 = yeVar.a;
        long jFloatToRawIntBits = (((long) Float.floatToRawIntBits(bitmap2.getWidth())) << 32) | (((long) Float.floatToRawIntBits(bitmap2.getHeight())) & 4294967295L);
        dc2 dc2Var = bm0Var.a;
        d64 d64Var = bm0Var.b;
        am0 am0Var = bm0Var.c;
        long j = bm0Var.d;
        bm0Var.a = oc0Var;
        bm0Var.b = layoutDirection;
        bm0Var.c = ybVar;
        bm0Var.d = jFloatToRawIntBits;
        ybVar.m();
        lj2.x0(cm0Var2, ef1.b, 0L, cm0Var2.d(), 0.0f, null, 0, 58);
        lj2.x0(cm0Var2, hw4.c(4278190080L), 0L, (((long) Float.floatToRawIntBits(f)) << 32) | (((long) Float.floatToRawIntBits(f)) & 4294967295L), 0.0f, null, 0, 120);
        lj2.x(cm0Var2, hw4.c(4278190080L), f, (((long) Float.floatToRawIntBits(f)) << 32) | (((long) Float.floatToRawIntBits(f)) & 4294967295L), null, 0, 120);
        ybVar.j();
        bm0Var.a = dc2Var;
        bm0Var.b = d64Var;
        bm0Var.c = am0Var;
        bm0Var.d = j;
        return yeVar;
    }

    public static final kt3 e() {
        kt3 kt3Var = a;
        if (kt3Var != null) {
            return kt3Var;
        }
        jt3 jt3Var = new jt3("Rounded.Group", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 96);
        int i = as7.a;
        ex6 ex6Var = new ex6(ef1.b);
        bj5 bj5VarI = j33.i(16.0f, 11.0f);
        bj5VarI.e(1.66f, 0.0f, 2.99f, -1.34f, 2.99f, -3.0f);
        bj5VarI.l(17.66f, 5.0f, 16.0f, 5.0f);
        bj5VarI.m(-3.0f, 1.34f, -3.0f, 3.0f);
        bj5VarI.m(1.34f, 3.0f, 3.0f, 3.0f);
        bj5VarI.c();
        bj5VarI.j(8.0f, 11.0f);
        bj5VarI.e(1.66f, 0.0f, 2.99f, -1.34f, 2.99f, -3.0f);
        bj5VarI.l(9.66f, 5.0f, 8.0f, 5.0f);
        bj5VarI.l(5.0f, 6.34f, 5.0f, 8.0f);
        bj5VarI.m(1.34f, 3.0f, 3.0f, 3.0f);
        bj5VarI.c();
        bj5VarI.j(8.0f, 13.0f);
        bj5VarI.e(-2.33f, 0.0f, -7.0f, 1.17f, -7.0f, 3.5f);
        bj5VarI.h(1.0f, 18.0f);
        bj5VarI.e(0.0f, 0.55f, 0.45f, 1.0f, 1.0f, 1.0f);
        bj5VarI.g(12.0f);
        bj5VarI.e(0.55f, 0.0f, 1.0f, -0.45f, 1.0f, -1.0f);
        bj5VarI.o(-1.5f);
        bj5VarI.e(0.0f, -2.33f, -4.67f, -3.5f, -7.0f, -3.5f);
        bj5VarI.c();
        bj5VarI.j(16.0f, 13.0f);
        bj5VarI.e(-0.29f, 0.0f, -0.62f, 0.02f, -0.97f, 0.05f);
        bj5VarI.e(0.02f, 0.01f, 0.03f, 0.03f, 0.04f, 0.04f);
        bj5VarI.e(1.14f, 0.83f, 1.93f, 1.94f, 1.93f, 3.41f);
        bj5VarI.h(17.0f, 18.0f);
        bj5VarI.e(0.0f, 0.35f, -0.07f, 0.69f, -0.18f, 1.0f);
        bj5VarI.h(22.0f, 19.0f);
        bj5VarI.e(0.55f, 0.0f, 1.0f, -0.45f, 1.0f, -1.0f);
        bj5VarI.o(-1.5f);
        bj5VarI.e(0.0f, -2.33f, -4.67f, -3.5f, -7.0f, -3.5f);
        bj5VarI.c();
        jt3.a(jt3Var, bj5VarI.a, 0, ex6Var);
        kt3 kt3VarB = jt3Var.b();
        a = kt3VarB;
        return kt3VarB;
    }

    public static final kt3 f() {
        kt3 kt3Var = b;
        if (kt3Var != null) {
            return kt3Var;
        }
        jt3 jt3Var = new jt3("Outlined.SettingsInputComponent", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 96);
        int i = as7.a;
        ex6 ex6Var = new ex6(ef1.b);
        bj5 bj5VarI = j33.i(5.0f, 2.0f);
        bj5VarI.e(0.0f, -0.55f, -0.45f, -1.0f, -1.0f, -1.0f);
        bj5VarI.m(-1.0f, 0.45f, -1.0f, 1.0f);
        bj5VarI.o(4.0f);
        bj5VarI.h(1.0f, 6.0f);
        bj5VarI.o(10.0f);
        bj5VarI.e(0.0f, 1.3f, 0.84f, 2.4f, 2.0f, 2.82f);
        uq1.B(bj5VarI, 3.0f, 23.0f, 2.0f, -4.18f);
        bj5VarI.d(6.16f, 18.4f, 7.0f, 17.3f, 7.0f, 16.0f);
        bj5VarI.h(7.0f, 6.0f);
        hi0.A(bj5VarI, 5.0f, 6.0f, 5.0f, 2.0f);
        bj5VarI.j(4.0f, 17.0f);
        bj5VarI.e(-0.55f, 0.0f, -1.0f, -0.45f, -1.0f, -1.0f);
        bj5VarI.o(-2.0f);
        bj5VarI.g(2.0f);
        bj5VarI.o(2.0f);
        bj5VarI.e(0.0f, 0.55f, -0.45f, 1.0f, -1.0f, 1.0f);
        hi0.y(bj5VarI, 3.0f, 12.0f, 3.0f, 8.0f);
        bj5VarI.g(2.0f);
        bj5VarI.o(4.0f);
        bj5VarI.h(3.0f, 12.0f);
        bj5VarI.c();
        bj5VarI.j(13.0f, 2.0f);
        bj5VarI.e(0.0f, -0.55f, -0.45f, -1.0f, -1.0f, -1.0f);
        bj5VarI.m(-1.0f, 0.45f, -1.0f, 1.0f);
        bj5VarI.o(4.0f);
        bj5VarI.h(9.0f, 6.0f);
        bj5VarI.o(10.0f);
        bj5VarI.e(0.0f, 1.3f, 0.84f, 2.4f, 2.0f, 2.82f);
        uq1.B(bj5VarI, 11.0f, 23.0f, 2.0f, -4.18f);
        bj5VarI.e(1.16f, -0.42f, 2.0f, -1.52f, 2.0f, -2.82f);
        bj5VarI.h(15.0f, 6.0f);
        bj5VarI.g(-2.0f);
        bj5VarI.h(13.0f, 2.0f);
        bj5VarI.c();
        bj5VarI.j(12.0f, 17.0f);
        bj5VarI.e(-0.55f, 0.0f, -1.0f, -0.45f, -1.0f, -1.0f);
        bj5VarI.o(-2.0f);
        bj5VarI.g(2.0f);
        bj5VarI.o(2.0f);
        bj5VarI.e(0.0f, 0.55f, -0.45f, 1.0f, -1.0f, 1.0f);
        hi0.y(bj5VarI, 11.0f, 12.0f, 11.0f, 8.0f);
        bj5VarI.g(2.0f);
        bj5VarI.o(4.0f);
        bj5VarI.g(-2.0f);
        bj5VarI.c();
        bj5VarI.j(21.0f, 6.0f);
        bj5VarI.h(21.0f, 2.0f);
        bj5VarI.e(0.0f, -0.55f, -0.45f, -1.0f, -1.0f, -1.0f);
        bj5VarI.m(-1.0f, 0.45f, -1.0f, 1.0f);
        bj5VarI.o(4.0f);
        bj5VarI.g(-2.0f);
        bj5VarI.o(10.0f);
        bj5VarI.e(0.0f, 1.3f, 0.84f, 2.4f, 2.0f, 2.82f);
        uq1.B(bj5VarI, 19.0f, 23.0f, 2.0f, -4.18f);
        bj5VarI.e(1.16f, -0.42f, 2.0f, -1.52f, 2.0f, -2.82f);
        bj5VarI.h(23.0f, 6.0f);
        bj5VarI.g(-2.0f);
        bj5VarI.c();
        bj5VarI.j(20.0f, 17.0f);
        bj5VarI.e(-0.55f, 0.0f, -1.0f, -0.45f, -1.0f, -1.0f);
        bj5VarI.o(-2.0f);
        bj5VarI.g(2.0f);
        bj5VarI.o(2.0f);
        bj5VarI.e(0.0f, 0.55f, -0.45f, 1.0f, -1.0f, 1.0f);
        hi0.y(bj5VarI, 19.0f, 12.0f, 19.0f, 8.0f);
        bj5VarI.g(2.0f);
        bj5VarI.o(4.0f);
        bj5VarI.g(-2.0f);
        bj5VarI.c();
        jt3.a(jt3Var, bj5VarI.a, 0, ex6Var);
        kt3 kt3VarB = jt3Var.b();
        b = kt3VarB;
        return kt3VarB;
    }
}
