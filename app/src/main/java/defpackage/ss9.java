package defpackage;

import java.util.List;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public abstract class ss9 {
    public static final ce7 a = new ce7(0, new long[0], new Object[0]);
    public static kt3 b;

    public static final void a(ow5 ow5Var, x83 x83Var, long j, long j2, lu4 lu4Var, ra3 ra3Var, int i) {
        int i2;
        x83Var.getClass();
        lu4Var.getClass();
        ra3Var.c0(550447309);
        if ((i & 6) == 0) {
            i2 = (ra3Var.d(ow5Var.ordinal()) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= ra3Var.h(x83Var) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= ra3Var.e(j) ? 256 : 128;
        }
        if ((i & 3072) == 0) {
            i2 |= ra3Var.e(j2) ? 2048 : 1024;
        }
        if ((i & 24576) == 0) {
            i2 |= ra3Var.f(lu4Var) ? 16384 : 8192;
        }
        if (ra3Var.R(i2 & 1, (i2 & 9363) != 9362)) {
            int iOrdinal = ow5Var.ordinal();
            lo8 lo8Var = wk1.a;
            if (iOrdinal == 0 || iOrdinal == 1) {
                ra3Var.a0(698893857);
                boolean z = (i2 & 14) == 4;
                Object objO = ra3Var.O();
                if (z || objO == lo8Var) {
                    objO = new wv5(1, ow5Var);
                    ra3Var.k0(objO);
                }
                pw7.b(x83Var, lu4Var, j, j2, null, null, 0.0f, 0.0f, (z83) objO, 28.0f, 14.0f, ra3Var, ((i2 >> 3) & 14) | 805306368 | ((i2 >> 9) & 112) | (i2 & 896) | (i2 & 7168), 240);
                ra3Var.p(false);
            } else if (iOrdinal == 2) {
                ra3Var.a0(191304082);
                List listD = we3.d(ra3Var);
                boolean zH = ((i2 & 7168) == 2048) | ((i2 & 112) == 32) | ((i2 & 896) == 256) | ra3Var.h(listD);
                Object objO2 = ra3Var.O();
                if (zH || objO2 == lo8Var) {
                    r50 r50Var = new r50(x83Var, j, j2, listD, 3);
                    ra3Var.k0(r50Var);
                    objO2 = r50Var;
                }
                naa.a(lu4Var, (z83) objO2, ra3Var, (i2 >> 12) & 14);
                ra3Var.p(false);
            } else {
                if (iOrdinal != 3) {
                    throw j33.c(698893296, ra3Var, false);
                }
                ra3Var.a0(698923732);
                boolean z2 = ((i2 & 112) == 32) | ((i2 & 7168) == 2048) | ((i2 & 896) == 256);
                Object objO3 = ra3Var.O();
                if (z2 || objO3 == lo8Var) {
                    vf2 vf2Var = new vf2(x83Var, j2, j, 1);
                    ra3Var.k0(vf2Var);
                    objO3 = vf2Var;
                }
                naa.a(lu4Var, (z83) objO3, ra3Var, (i2 >> 12) & 14);
                ra3Var.p(false);
            }
        } else {
            ra3Var.U();
        }
        m16 m16VarT = ra3Var.t();
        if (m16VarT != null) {
            m16VarT.d = new xe4(ow5Var, x83Var, j, j2, lu4Var, i);
        }
    }

    public static final kt3 b() {
        kt3 kt3Var = b;
        if (kt3Var != null) {
            return kt3Var;
        }
        jt3 jt3Var = new jt3("Outlined.Engineering", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 96);
        int i = as7.a;
        long j = ef1.b;
        ex6 ex6Var = new ex6(j);
        bj5 bj5VarI = j33.i(9.0f, 15.0f);
        bj5VarI.e(-2.67f, 0.0f, -8.0f, 1.34f, -8.0f, 4.0f);
        bj5VarI.o(2.0f);
        bj5VarI.g(16.0f);
        bj5VarI.o(-2.0f);
        bj5VarI.d(17.0f, 16.34f, 11.67f, 15.0f, 9.0f, 15.0f);
        bj5VarI.c();
        bj5VarI.j(3.0f, 19.0f);
        bj5VarI.e(0.22f, -0.72f, 3.31f, -2.0f, 6.0f, -2.0f);
        bj5VarI.e(2.7f, 0.0f, 5.8f, 1.29f, 6.0f, 2.0f);
        bj5VarI.f(3.0f);
        bj5VarI.c();
        jt3.a(jt3Var, bj5VarI.a, 0, ex6Var);
        ex6 ex6Var2 = new ex6(j);
        bj5 bj5VarJ = j33.j(4.74f, 9.0f, 5.0f);
        bj5VarJ.e(0.0f, 2.21f, 1.79f, 4.0f, 4.0f, 4.0f);
        bj5VarJ.m(4.0f, -1.79f, 4.0f, -4.0f);
        bj5VarJ.g(0.26f);
        bj5VarJ.e(0.27f, 0.0f, 0.49f, -0.22f, 0.49f, -0.49f);
        bj5VarJ.n(8.49f);
        bj5VarJ.e(0.0f, -0.27f, -0.22f, -0.49f, -0.49f, -0.49f);
        bj5VarJ.f(13.0f);
        bj5VarJ.e(0.0f, -1.48f, -0.81f, -2.75f, -2.0f, -3.45f);
        bj5VarJ.n(5.5f);
        bj5VarJ.d(11.0f, 5.78f, 10.78f, 6.0f, 10.5f, 6.0f);
        bj5VarJ.l(10.0f, 5.78f, 10.0f, 5.5f);
        bj5VarJ.n(4.14f);
        bj5VarJ.d(9.68f, 4.06f, 9.35f, 4.0f, 9.0f, 4.0f);
        bj5VarJ.l(8.32f, 4.06f, 8.0f, 4.14f);
        bj5VarJ.n(5.5f);
        bj5VarJ.d(8.0f, 5.78f, 7.78f, 6.0f, 7.5f, 6.0f);
        bj5VarJ.l(7.0f, 5.78f, 7.0f, 5.5f);
        bj5VarJ.n(4.55f);
        bj5VarJ.d(5.81f, 5.25f, 5.0f, 6.52f, 5.0f, 8.0f);
        bj5VarJ.f(4.74f);
        bj5VarJ.d(4.47f, 8.0f, 4.25f, 8.22f, 4.25f, 8.49f);
        bj5VarJ.o(0.03f);
        bj5VarJ.d(4.25f, 8.78f, 4.47f, 9.0f, 4.74f, 9.0f);
        bj5VarJ.c();
        bj5VarJ.j(11.0f, 9.0f);
        bj5VarJ.e(0.0f, 1.1f, -0.9f, 2.0f, -2.0f, 2.0f);
        bj5VarJ.m(-2.0f, -0.9f, -2.0f, -2.0f);
        bj5VarJ.f(11.0f);
        bj5VarJ.c();
        jt3.a(jt3Var, bj5VarJ.a, 0, ex6Var2);
        ex6 ex6Var3 = new ex6(j);
        bj5 bj5VarW = j33.w(21.98f, 6.23f, 0.93f, -0.83f);
        bj5VarW.i(-0.75f, -1.3f);
        bj5VarW.i(-1.19f, 0.39f);
        bj5VarW.e(-0.14f, -0.11f, -0.3f, -0.2f, -0.47f, -0.27f);
        bj5VarW.h(20.25f, 3.0f);
        bj5VarW.g(-1.5f);
        bj5VarW.h(18.5f, 4.22f);
        bj5VarW.e(-0.17f, 0.07f, -0.33f, 0.16f, -0.48f, 0.27f);
        bj5VarW.h(16.84f, 4.1f);
        bj5VarW.i(-0.75f, 1.3f);
        bj5VarW.i(0.93f, 0.83f);
        bj5VarW.d(17.0f, 6.4f, 17.0f, 6.58f, 17.02f, 6.75f);
        bj5VarW.h(16.09f, 7.6f);
        bj5VarW.i(0.75f, 1.3f);
        bj5VarW.i(1.2f, -0.38f);
        bj5VarW.e(0.13f, 0.1f, 0.28f, 0.18f, 0.43f, 0.25f);
        bj5VarW.h(18.75f, 10.0f);
        bj5VarW.g(1.5f);
        bj5VarW.i(0.27f, -1.22f);
        bj5VarW.e(0.16f, -0.07f, 0.3f, -0.15f, 0.44f, -0.25f);
        bj5VarW.i(1.19f, 0.38f);
        bj5VarW.i(0.75f, -1.3f);
        bj5VarW.i(-0.93f, -0.85f);
        bj5VarW.d(22.0f, 6.57f, 21.99f, 6.4f, 21.98f, 6.23f);
        bj5VarW.c();
        bj5VarW.j(19.5f, 7.75f);
        bj5VarW.e(-0.69f, 0.0f, -1.25f, -0.56f, -1.25f, -1.25f);
        bj5VarW.m(0.56f, -1.25f, 1.25f, -1.25f);
        bj5VarW.m(1.25f, 0.56f, 1.25f, 1.25f);
        bj5VarW.l(20.19f, 7.75f, 19.5f, 7.75f);
        bj5VarW.c();
        jt3.a(jt3Var, bj5VarW.a, 0, ex6Var3);
        ex6 ex6Var4 = new ex6(j);
        bj5 bj5VarW2 = j33.w(19.4f, 10.79f, -0.85f, 0.28f);
        bj5VarW2.e(-0.1f, -0.08f, -0.21f, -0.14f, -0.33f, -0.19f);
        bj5VarW2.h(18.04f, 10.0f);
        bj5VarW2.g(-1.07f);
        bj5VarW2.i(-0.18f, 0.87f);
        bj5VarW2.e(-0.12f, 0.05f, -0.24f, 0.12f, -0.34f, 0.19f);
        bj5VarW2.i(-0.84f, -0.28f);
        bj5VarW2.i(-0.54f, 0.93f);
        bj5VarW2.i(0.66f, 0.59f);
        bj5VarW2.e(-0.01f, 0.13f, -0.01f, 0.25f, 0.0f, 0.37f);
        bj5VarW2.i(-0.66f, 0.61f);
        bj5VarW2.i(0.54f, 0.93f);
        bj5VarW2.i(0.86f, -0.27f);
        bj5VarW2.e(0.1f, 0.07f, 0.2f, 0.13f, 0.31f, 0.18f);
        bj5VarW2.h(16.96f, 15.0f);
        bj5VarW2.g(1.07f);
        bj5VarW2.i(0.19f, -0.87f);
        bj5VarW2.e(0.11f, -0.05f, 0.22f, -0.11f, 0.32f, -0.18f);
        bj5VarW2.i(0.85f, 0.27f);
        bj5VarW2.i(0.54f, -0.93f);
        bj5VarW2.i(-0.66f, -0.61f);
        bj5VarW2.e(0.01f, -0.13f, 0.01f, -0.25f, 0.0f, -0.37f);
        j33.x(bj5VarW2, 0.66f, -0.59f, 19.4f, 10.79f);
        bj5VarW2.j(17.5f, 13.39f);
        bj5VarW2.e(-0.49f, 0.0f, -0.89f, -0.4f, -0.89f, -0.89f);
        bj5VarW2.e(0.0f, -0.49f, 0.4f, -0.89f, 0.89f, -0.89f);
        bj5VarW2.m(0.89f, 0.4f, 0.89f, 0.89f);
        bj5VarW2.d(18.39f, 12.99f, 17.99f, 13.39f, 17.5f, 13.39f);
        bj5VarW2.c();
        jt3.a(jt3Var, bj5VarW2.a, 0, ex6Var4);
        kt3 kt3VarB = jt3Var.b();
        b = kt3VarB;
        return kt3VarB;
    }
}
