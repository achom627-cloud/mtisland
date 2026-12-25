package defpackage;

import com.pryshedko.mtisland.R;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public abstract class p3a {
    public static kt3 a;
    public static kt3 b;

    public static final void a(er6 er6Var, boolean z, x83 x83Var, ra3 ra3Var, int i, int i2) {
        int i3;
        boolean z2;
        int i4;
        er6Var.getClass();
        x83Var.getClass();
        ra3Var.c0(-189354860);
        int i5 = (ra3Var.d(er6Var.ordinal()) ? 4 : 2) | i;
        int i6 = i2 & 2;
        if (i6 != 0) {
            i3 = i5 | 48;
        } else {
            i3 = i5 | (ra3Var.g(z) ? 32 : 16);
        }
        int i7 = i3 | (ra3Var.h(x83Var) ? 256 : 128);
        boolean z3 = false;
        if (ra3Var.R(i7 & 1, (i7 & 147) != 146)) {
            boolean z4 = i6 != 0 ? true : z;
            int iOrdinal = er6Var.ordinal();
            if (iOrdinal == 0) {
                i4 = R.string.shizuku_not_installed;
            } else if (iOrdinal == 1) {
                i4 = R.string.shizuku_not_running;
            } else {
                if (iOrdinal != 2 && iOrdinal != 3) {
                    ev2.m();
                    return;
                }
                i4 = R.string.shizuku_no_permission;
            }
            int i8 = i4;
            if (z4 && er6Var != er6.X) {
                z3 = true;
            }
            ia9.a(z3, R.drawable.ic_more_settings, i8, x83Var, ra3Var, (i7 << 3) & 7168);
            z2 = z4;
        } else {
            ra3Var.U();
            z2 = z;
        }
        m16 m16VarT = ra3Var.t();
        if (m16VarT != null) {
            m16VarT.d = new fl(er6Var, z2, x83Var, i, i2);
        }
    }

    public static final kt3 b() {
        kt3 kt3Var = a;
        if (kt3Var != null) {
            return kt3Var;
        }
        jt3 jt3Var = new jt3("Outlined.ArrowBack", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 96);
        int i = as7.a;
        ex6 ex6Var = new ex6(ef1.b);
        bj5 bj5Var = new bj5(0);
        bj5Var.j(20.0f, 11.0f);
        bj5Var.f(7.83f);
        bj5Var.i(5.59f, -5.59f);
        bj5Var.h(12.0f, 4.0f);
        bj5Var.i(-8.0f, 8.0f);
        bj5Var.i(8.0f, 8.0f);
        bj5Var.i(1.41f, -1.41f);
        bj5Var.h(7.83f, 13.0f);
        bj5Var.f(20.0f);
        bj5Var.o(-2.0f);
        bj5Var.c();
        jt3.a(jt3Var, bj5Var.a, 0, ex6Var);
        kt3 kt3VarB = jt3Var.b();
        a = kt3VarB;
        return kt3VarB;
    }

    public static final kt3 c() {
        kt3 kt3Var = b;
        if (kt3Var != null) {
            return kt3Var;
        }
        jt3 jt3Var = new jt3("Rounded.History", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 96);
        int i = as7.a;
        ex6 ex6Var = new ex6(ef1.b);
        bj5 bj5VarI = j33.i(13.26f, 3.0f);
        bj5VarI.d(8.17f, 2.86f, 4.0f, 6.95f, 4.0f, 12.0f);
        bj5VarI.h(2.21f, 12.0f);
        bj5VarI.e(-0.45f, 0.0f, -0.67f, 0.54f, -0.35f, 0.85f);
        bj5VarI.i(2.79f, 2.8f);
        bj5VarI.e(0.2f, 0.2f, 0.51f, 0.2f, 0.71f, 0.0f);
        bj5VarI.i(2.79f, -2.8f);
        bj5VarI.e(0.31f, -0.31f, 0.09f, -0.85f, -0.36f, -0.85f);
        bj5VarI.h(6.0f, 12.0f);
        bj5VarI.e(0.0f, -3.9f, 3.18f, -7.05f, 7.1f, -7.0f);
        bj5VarI.e(3.72f, 0.05f, 6.85f, 3.18f, 6.9f, 6.9f);
        bj5VarI.e(0.05f, 3.91f, -3.1f, 7.1f, -7.0f, 7.1f);
        bj5VarI.e(-1.61f, 0.0f, -3.1f, -0.55f, -4.28f, -1.48f);
        bj5VarI.e(-0.4f, -0.31f, -0.96f, -0.28f, -1.32f, 0.08f);
        bj5VarI.e(-0.42f, 0.42f, -0.39f, 1.13f, 0.08f, 1.49f);
        bj5VarI.d(9.0f, 20.29f, 10.91f, 21.0f, 13.0f, 21.0f);
        bj5VarI.e(5.05f, 0.0f, 9.14f, -4.17f, 9.0f, -9.26f);
        bj5VarI.e(-0.13f, -4.69f, -4.05f, -8.61f, -8.74f, -8.74f);
        bj5VarI.c();
        bj5VarI.j(12.75f, 8.0f);
        bj5VarI.e(-0.41f, 0.0f, -0.75f, 0.34f, -0.75f, 0.75f);
        bj5VarI.o(3.68f);
        bj5VarI.e(0.0f, 0.35f, 0.19f, 0.68f, 0.49f, 0.86f);
        bj5VarI.i(3.12f, 1.85f);
        bj5VarI.e(0.36f, 0.21f, 0.82f, 0.09f, 1.03f, -0.26f);
        bj5VarI.e(0.21f, -0.36f, 0.09f, -0.82f, -0.26f, -1.03f);
        bj5VarI.i(-2.88f, -1.71f);
        bj5VarI.o(-3.4f);
        bj5VarI.e(0.0f, -0.4f, -0.34f, -0.74f, -0.75f, -0.74f);
        bj5VarI.c();
        jt3.a(jt3Var, bj5VarI.a, 0, ex6Var);
        kt3 kt3VarB = jt3Var.b();
        b = kt3VarB;
        return kt3VarB;
    }
}
