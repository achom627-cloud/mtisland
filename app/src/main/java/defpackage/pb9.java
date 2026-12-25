package defpackage;

import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public abstract class pb9 {
    public static kt3 a;

    public static final void a(int i) {
        if (i > 0) {
            return;
        }
        ev2.o("px must be > 0.");
    }

    public static final void b(b8 b8Var, ra3 ra3Var, int i) {
        b8Var.getClass();
        ra3Var.c0(1389798575);
        int i2 = (ra3Var.h(b8Var) ? 4 : 2) | i;
        if (ra3Var.R(i2 & 1, (i2 & 3) != 2)) {
            oy4 oy4VarC = a5a.c(b8Var.l, ra3Var);
            oy4 oy4VarC2 = a5a.c(b8Var.p, ra3Var);
            oy4 oy4VarC3 = a5a.c(b8Var.o, ra3Var);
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
            ij1 ij1VarC = i29.c(-2074318944, new yn2(29, b8Var, oy4VarC3), ra3Var);
            ij1 ij1VarC2 = i29.c(347434815, new a8(b8Var, 7), ra3Var);
            int i3 = i2 & 14;
            boolean z = i3 == 4 || ra3Var.h(b8Var);
            Object objO = ra3Var.O();
            lo8 lo8Var = wk1.a;
            if (z || objO == lo8Var) {
                objO = new u31(b8Var, 6);
                ra3Var.k0(objO);
            }
            z83 z83Var = (z83) objO;
            boolean z2 = ((y31) oy4VarC2.getValue()).a.w0;
            boolean z3 = i3 == 4 || ra3Var.h(b8Var);
            Object objO2 = ra3Var.O();
            if (z3 || objO2 == lo8Var) {
                objO2 = new t31(b8Var, 3);
                ra3Var.k0(objO2);
            }
            gf5.c(xz2Var, ij1VarC, ij1VarC2, z83Var, z2, (x83) objO2, i29.c(1444515259, new a8(b8Var, 8), ra3Var), i29.c(-428698278, new e8(28, oy4VarC2, (Object) b8Var, (Object) oy4VarC), ra3Var), ra3Var, 113249670, 0);
            ra3Var.p(true);
        } else {
            ra3Var.U();
        }
        m16 m16VarT = ra3Var.t();
        if (m16VarT != null) {
            m16VarT.d = new a8(b8Var, i, 9);
        }
    }

    public static final kt3 c() {
        kt3 kt3Var = a;
        if (kt3Var != null) {
            return kt3Var;
        }
        jt3 jt3Var = new jt3("Rounded.PhotoCamera", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 96);
        int i = as7.a;
        long j = ef1.b;
        ex6 ex6Var = new ex6(j);
        ArrayList arrayList = new ArrayList(32);
        arrayList.add(new lj5(12.0f, 12.0f));
        arrayList.add(new tj5(-3.0f, 0.0f));
        arrayList.add(new pj5(3.0f, 3.0f, 0.0f, true, true, 6.0f, 0.0f));
        arrayList.add(new pj5(3.0f, 3.0f, 0.0f, true, true, -6.0f, 0.0f));
        jt3.a(jt3Var, arrayList, 0, ex6Var);
        ex6 ex6Var2 = new ex6(j);
        bj5 bj5Var = new bj5(0);
        bj5Var.j(20.0f, 4.0f);
        bj5Var.g(-3.17f);
        bj5Var.i(-1.24f, -1.35f);
        bj5Var.e(-0.37f, -0.41f, -0.91f, -0.65f, -1.47f, -0.65f);
        bj5Var.h(9.88f, 2.0f);
        bj5Var.e(-0.56f, 0.0f, -1.1f, 0.24f, -1.48f, 0.65f);
        bj5Var.h(7.17f, 4.0f);
        bj5Var.h(4.0f, 4.0f);
        bj5Var.e(-1.1f, 0.0f, -2.0f, 0.9f, -2.0f, 2.0f);
        bj5Var.o(12.0f);
        bj5Var.e(0.0f, 1.1f, 0.9f, 2.0f, 2.0f, 2.0f);
        bj5Var.g(16.0f);
        bj5Var.e(1.1f, 0.0f, 2.0f, -0.9f, 2.0f, -2.0f);
        bj5Var.h(22.0f, 6.0f);
        bj5Var.e(0.0f, -1.1f, -0.9f, -2.0f, -2.0f, -2.0f);
        bj5Var.c();
        bj5Var.j(12.0f, 17.0f);
        bj5Var.e(-2.76f, 0.0f, -5.0f, -2.24f, -5.0f, -5.0f);
        bj5Var.m(2.24f, -5.0f, 5.0f, -5.0f);
        bj5Var.m(5.0f, 2.24f, 5.0f, 5.0f);
        bj5Var.m(-2.24f, 5.0f, -5.0f, 5.0f);
        bj5Var.c();
        jt3.a(jt3Var, bj5Var.a, 0, ex6Var2);
        kt3 kt3VarB = jt3Var.b();
        a = kt3VarB;
        return kt3VarB;
    }
}
