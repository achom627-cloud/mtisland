package defpackage;

import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public abstract class fb9 {
    public static kt3 a;
    public static kt3 b;

    public static final void a(n6 n6Var, ra3 ra3Var, int i) {
        n6Var.getClass();
        ra3Var.c0(1076857670);
        int i2 = (ra3Var.h(n6Var) ? 4 : 2) | i;
        int i3 = 1;
        if (ra3Var.R(i2 & 1, (i2 & 3) != 2)) {
            oy4 oy4VarC = a5a.c(n6Var.p, ra3Var);
            oy4 oy4VarC2 = a5a.c(n6Var.o, ra3Var);
            boolean zBooleanValue = ((Boolean) a5a.c(n6Var.l, ra3Var).getValue()).booleanValue();
            xz2 xz2Var = nt6.c;
            ij1 ij1VarC = i29.c(339441601, new yn2(25, n6Var, oy4VarC2), ra3Var);
            int i4 = 6;
            ij1 ij1VarC2 = i29.c(-145503648, new k6(n6Var, i4), ra3Var);
            int i5 = i2 & 14;
            boolean z = i5 == 4 || ra3Var.h(n6Var);
            Object objO = ra3Var.O();
            lo8 lo8Var = wk1.a;
            if (z || objO == lo8Var) {
                objO = new r11(n6Var, i3);
                ra3Var.k0(objO);
            }
            z83 z83Var = (z83) objO;
            boolean z2 = ((y31) oy4VarC.getValue()).a.w0;
            boolean z3 = i5 == 4 || ra3Var.h(n6Var);
            Object objO2 = ra3Var.O();
            if (z3 || objO2 == lo8Var) {
                objO2 = new q11(n6Var, 4);
                ra3Var.k0(objO2);
            }
            gf5.c(xz2Var, ij1VarC, ij1VarC2, z83Var, z2, (x83) objO2, i29.c(-2085284644, new k6(n6Var, 7), ra3Var), i29.c(1724737403, new j8(zBooleanValue, n6Var, oy4VarC, i4), ra3Var), ra3Var, 113249718, 0);
        } else {
            ra3Var.U();
        }
        m16 m16VarT = ra3Var.t();
        if (m16VarT != null) {
            m16VarT.d = new k6(n6Var, i, 8);
        }
    }

    public static final kt3 b() {
        kt3 kt3Var = a;
        if (kt3Var != null) {
            return kt3Var;
        }
        jt3 jt3Var = new jt3("Outlined.Devices", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 96);
        int i = as7.a;
        ex6 ex6Var = new ex6(ef1.b);
        bj5 bj5Var = new bj5(0);
        bj5Var.j(4.0f, 6.0f);
        bj5Var.g(18.0f);
        bj5Var.h(22.0f, 4.0f);
        bj5Var.h(4.0f, 4.0f);
        bj5Var.e(-1.1f, 0.0f, -2.0f, 0.9f, -2.0f, 2.0f);
        bj5Var.o(11.0f);
        bj5Var.h(0.0f, 17.0f);
        bj5Var.o(3.0f);
        hi0.u(bj5Var, 14.0f, -3.0f, 4.0f, 17.0f);
        hi0.z(bj5Var, 4.0f, 6.0f, 23.0f, 8.0f);
        bj5Var.g(-6.0f);
        bj5Var.e(-0.55f, 0.0f, -1.0f, 0.45f, -1.0f, 1.0f);
        bj5Var.o(10.0f);
        bj5Var.e(0.0f, 0.55f, 0.45f, 1.0f, 1.0f, 1.0f);
        bj5Var.g(6.0f);
        bj5Var.e(0.55f, 0.0f, 1.0f, -0.45f, 1.0f, -1.0f);
        bj5Var.h(24.0f, 9.0f);
        bj5Var.e(0.0f, -0.55f, -0.45f, -1.0f, -1.0f, -1.0f);
        uq1.t(bj5Var, 22.0f, 17.0f, -4.0f, -7.0f);
        bj5Var.g(4.0f);
        bj5Var.o(7.0f);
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
        jt3 jt3Var = new jt3("Outlined.PersonRemove", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 96);
        int i = as7.a;
        long j = ef1.b;
        ex6 ex6Var = new ex6(j);
        bj5 bj5VarI = j33.i(14.0f, 8.0f);
        bj5VarI.e(0.0f, -2.21f, -1.79f, -4.0f, -4.0f, -4.0f);
        bj5VarI.d(7.79f, 4.0f, 6.0f, 5.79f, 6.0f, 8.0f);
        bj5VarI.e(0.0f, 2.21f, 1.79f, 4.0f, 4.0f, 4.0f);
        bj5VarI.d(12.21f, 12.0f, 14.0f, 10.21f, 14.0f, 8.0f);
        bj5VarI.c();
        bj5VarI.j(12.0f, 8.0f);
        bj5VarI.e(0.0f, 1.1f, -0.9f, 2.0f, -2.0f, 2.0f);
        bj5VarI.e(-1.1f, 0.0f, -2.0f, -0.9f, -2.0f, -2.0f);
        bj5VarI.m(0.9f, -2.0f, 2.0f, -2.0f);
        bj5VarI.d(11.1f, 6.0f, 12.0f, 6.9f, 12.0f, 8.0f);
        bj5VarI.c();
        jt3.a(jt3Var, bj5VarI.a, 0, ex6Var);
        ex6 ex6Var2 = new ex6(j);
        bj5 bj5Var = new bj5(0);
        bj5Var.j(2.0f, 18.0f);
        bj5Var.o(2.0f);
        bj5Var.g(16.0f);
        bj5Var.o(-2.0f);
        bj5Var.e(0.0f, -2.66f, -5.33f, -4.0f, -8.0f, -4.0f);
        bj5Var.d(7.33f, 14.0f, 2.0f, 15.34f, 2.0f, 18.0f);
        bj5Var.c();
        bj5Var.j(4.0f, 18.0f);
        bj5Var.e(0.2f, -0.71f, 3.3f, -2.0f, 6.0f, -2.0f);
        bj5Var.e(2.69f, 0.0f, 5.77f, 1.28f, 6.0f, 2.0f);
        bj5Var.f(4.0f);
        bj5Var.c();
        jt3.a(jt3Var, bj5Var.a, 0, ex6Var2);
        ex6 ex6Var3 = new ex6(j);
        ArrayList arrayList = new ArrayList(32);
        arrayList.add(new lj5(17.0f, 10.0f));
        arrayList.add(new rj5(6.0f));
        arrayList.add(new xj5(2.0f));
        arrayList.add(new rj5(-6.0f));
        arrayList.add(hj5.c);
        jt3.a(jt3Var, arrayList, 0, ex6Var3);
        kt3 kt3VarB = jt3Var.b();
        b = kt3VarB;
        return kt3VarB;
    }
}
