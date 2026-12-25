package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public abstract class j79 {
    public static final int[] a = {4, 6, 6, 8, 8, 8, 8, 8, 8, 10, 10, 10, 10, 10, 10, 10, 10, 10, 10, 10, 10, 10, 10, 12, 12, 12, 12, 12, 12, 12, 12, 12, 12};

    public static final void a(boolean z, eb5 eb5Var, x83 x83Var, ra3 ra3Var, int i, int i2) {
        int i3;
        x83Var.getClass();
        ra3Var.c0(-77261866);
        int i4 = i2 & 1;
        if (i4 != 0) {
            i3 = i | 6;
        } else {
            i3 = (ra3Var.g(z) ? 4 : 2) | i;
        }
        int i5 = 16;
        int i6 = i3 | 16 | (ra3Var.h(x83Var) ? 256 : 128);
        if (ra3Var.R(i6 & 1, (i6 & 147) != 146)) {
            ra3Var.W();
            if ((i & 1) == 0 || ra3Var.A()) {
                if (i4 != 0) {
                    z = true;
                }
                fb5 fb5VarA = ff4.a(ra3Var);
                eb5Var = fb5VarA != null ? fb5VarA.b() : null;
            } else {
                ra3Var.U();
            }
            int i7 = i6 & (-113);
            ra3Var.q();
            oy4 oy4VarN = a5a.n(x83Var, ra3Var);
            Object objO = ra3Var.O();
            lo8 lo8Var = wk1.a;
            if (objO == lo8Var) {
                objO = new ob5(oy4VarN, z);
                ra3Var.k0(objO);
            }
            ob5 ob5Var = (ob5) objO;
            boolean zH = ra3Var.h(ob5Var) | ((i7 & 14) == 4);
            Object objO2 = ra3Var.O();
            if (zH || objO2 == lo8Var) {
                objO2 = new i71(ob5Var, z, 5);
                ra3Var.k0(objO2);
            }
            f79.g((x83) objO2, ra3Var);
            boolean zH2 = ra3Var.h(eb5Var) | ra3Var.h(ob5Var);
            Object objO3 = ra3Var.O();
            if (zH2 || objO3 == lo8Var) {
                objO3 = new z94(i5, eb5Var, ob5Var);
                ra3Var.k0(objO3);
            }
            f79.a(eb5Var, (z83) objO3, ra3Var);
        } else {
            ra3Var.U();
        }
        boolean z2 = z;
        eb5 eb5Var2 = eb5Var;
        m16 m16VarT = ra3Var.t();
        if (m16VarT != null) {
            m16VarT.d = new fl(z2, eb5Var2, x83Var, i, i2);
        }
    }

    public static final void b(n93 n93Var, ra3 ra3Var, int i) {
        n93Var.getClass();
        ra3Var.c0(969361077);
        int i2 = (ra3Var.h(n93Var) ? 4 : 2) | i;
        int i3 = 0;
        if (ra3Var.R(i2 & 1, (i2 & 3) != 2)) {
            oy4 oy4VarN = a5a.n(n93Var, ra3Var);
            ql1 ql1Var = id.a;
            oy4 oy4VarN2 = a5a.n(ra3Var.j(df4.a), ra3Var);
            Object value = oy4VarN2.getValue();
            boolean zF = ra3Var.f(oy4VarN2) | ra3Var.f(oy4VarN);
            Object objO = ra3Var.O();
            if (zF || objO == wk1.a) {
                objO = new nb5(oy4VarN2, oy4VarN, i3);
                ra3Var.k0(objO);
            }
            f79.a(value, (z83) objO, ra3Var);
        } else {
            ra3Var.U();
        }
        m16 m16VarT = ra3Var.t();
        if (m16VarT != null) {
            m16VarT.d = new f9(i, n93Var);
        }
    }

    public static void d(c40 c40Var, int i, int i2) {
        for (int i3 = 0; i3 < i2; i3 += 2) {
            int i4 = i - i3;
            int i5 = i4;
            while (true) {
                int i6 = i + i3;
                if (i5 <= i6) {
                    c40Var.b(i5, i4);
                    c40Var.b(i5, i6);
                    c40Var.b(i4, i5);
                    c40Var.b(i6, i5);
                    i5++;
                }
            }
        }
        int i7 = i - i2;
        c40Var.b(i7, i7);
        int i8 = i7 + 1;
        c40Var.b(i8, i7);
        c40Var.b(i7, i8);
        int i9 = i + i2;
        c40Var.b(i9, i7);
        c40Var.b(i9, i8);
        c40Var.b(i9, i9 - 1);
    }

    public static b40 e(b40 b40Var, int i, int i2) {
        mb3 mb3Var;
        int i3 = b40Var.V / i2;
        if (i2 == 4) {
            mb3Var = mb3.j;
        } else if (i2 == 6) {
            mb3Var = mb3.i;
        } else if (i2 == 8) {
            mb3Var = mb3.l;
        } else if (i2 == 10) {
            mb3Var = mb3.h;
        } else {
            if (i2 != 12) {
                ev2.o(kq5.n("Unsupported word size ", i2));
                return null;
            }
            mb3Var = mb3.g;
        }
        e26 e26Var = new e26(mb3Var);
        int i4 = i / i2;
        int[] iArr = new int[i4];
        int i5 = b40Var.V / i2;
        for (int i6 = 0; i6 < i5; i6++) {
            int i7 = 0;
            for (int i8 = 0; i8 < i2; i8++) {
                i7 |= b40Var.d((i6 * i2) + i8) ? 1 << ((i2 - i8) - 1) : 0;
            }
            iArr[i6] = i7;
        }
        e26Var.k(iArr, i4 - i3);
        b40 b40Var2 = new b40();
        b40Var2.b(0, i % i2);
        for (int i9 = 0; i9 < i4; i9++) {
            b40Var2.b(iArr[i9], i2);
        }
        return b40Var2;
    }

    public abstract int c(int i, int i2, d64 d64Var);

    public abstract long f();
}
