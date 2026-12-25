package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public abstract class jb9 {
    public static kt3 a;

    public static final void a(z6 z6Var, ra3 ra3Var, int i) {
        z6Var.getClass();
        ra3Var.c0(-679098306);
        int i2 = 4;
        int i3 = (ra3Var.h(z6Var) ? 4 : 2) | i;
        int i4 = 1;
        if (ra3Var.R(i3 & 1, (i3 & 3) != 2)) {
            oy4 oy4VarC = a5a.c(z6Var.l, ra3Var);
            oy4 oy4VarC2 = a5a.c(z6Var.p, ra3Var);
            oy4 oy4VarC3 = a5a.c(z6Var.o, ra3Var);
            xz2 xz2Var = nt6.c;
            hh1 hh1VarA = gh1.a(i18.c, ro3.h0, ra3Var, 48);
            int iHashCode = Long.hashCode(ra3Var.T);
            qk5 qk5VarL = ra3Var.l();
            lu4 lu4VarD = x29.d(ra3Var, xz2Var);
            qk1.h.getClass();
            ra3Var.e0();
            if (ra3Var.S) {
                ra3Var.k(u64.M0);
            } else {
                ra3Var.n0();
            }
            t58.e(m7a.a0, ra3Var, hh1VarA);
            t58.e(m7a.Z, ra3Var, qk5VarL);
            t58.e(m7a.b0, ra3Var, Integer.valueOf(iHashCode));
            t58.d(ra3Var);
            t58.e(m7a.Y, ra3Var, lu4VarD);
            float f = gn1.a;
            int i5 = 27;
            ij1 ij1VarC = i29.c(-1110333009, new yn2(i5, z6Var, oy4VarC3), ra3Var);
            ij1 ij1VarC2 = i29.c(1228487374, new y6(z6Var, i2), ra3Var);
            int i6 = i3 & 14;
            boolean z = i6 == 4 || ra3Var.h(z6Var);
            Object objO = ra3Var.O();
            lo8 lo8Var = wk1.a;
            if (z || objO == lo8Var) {
                objO = new j31(z6Var, 7);
                ra3Var.k0(objO);
            }
            z83 z83Var = (z83) objO;
            boolean z2 = ((y31) oy4VarC2.getValue()).a.w0;
            boolean z3 = i6 == 4 || ra3Var.h(z6Var);
            Object objO2 = ra3Var.O();
            if (z3 || objO2 == lo8Var) {
                objO2 = new i31(z6Var, i4);
                ra3Var.k0(objO2);
            }
            gf5.c(xz2Var, ij1VarC, ij1VarC2, z83Var, z2, (x83) objO2, i29.c(1993834314, new y6(z6Var, 5), ra3Var), i29.c(37687401, new e8(i5, oy4VarC2, (Object) z6Var, (Object) oy4VarC), ra3Var), ra3Var, 113249670, 0);
            ra3Var.p(true);
        } else {
            ra3Var.U();
        }
        m16 m16VarT = ra3Var.t();
        if (m16VarT != null) {
            m16VarT.d = new y6(z6Var, i, 6);
        }
    }

    public static final kt3 b() {
        kt3 kt3Var = a;
        if (kt3Var != null) {
            return kt3Var;
        }
        jt3 jt3Var = new jt3("Rounded.Phone", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 96);
        int i = as7.a;
        ex6 ex6Var = new ex6(ef1.b);
        bj5 bj5VarW = j33.w(19.23f, 15.26f, -2.54f, -0.29f);
        bj5VarW.e(-0.61f, -0.07f, -1.21f, 0.14f, -1.64f, 0.57f);
        bj5VarW.i(-1.84f, 1.84f);
        bj5VarW.e(-2.83f, -1.44f, -5.15f, -3.75f, -6.59f, -6.59f);
        bj5VarW.i(1.85f, -1.85f);
        bj5VarW.e(0.43f, -0.43f, 0.64f, -1.03f, 0.57f, -1.64f);
        bj5VarW.i(-0.29f, -2.52f);
        bj5VarW.e(-0.12f, -1.01f, -0.97f, -1.77f, -1.99f, -1.77f);
        bj5VarW.f(5.03f);
        bj5VarW.e(-1.13f, 0.0f, -2.07f, 0.94f, -2.0f, 2.07f);
        bj5VarW.e(0.53f, 8.54f, 7.36f, 15.36f, 15.89f, 15.89f);
        bj5VarW.e(1.13f, 0.07f, 2.07f, -0.87f, 2.07f, -2.0f);
        bj5VarW.o(-1.73f);
        bj5VarW.e(0.01f, -1.01f, -0.75f, -1.86f, -1.76f, -1.98f);
        bj5VarW.c();
        jt3.a(jt3Var, bj5VarW.a, 0, ex6Var);
        kt3 kt3VarB = jt3Var.b();
        a = kt3VarB;
        return kt3VarB;
    }
}
