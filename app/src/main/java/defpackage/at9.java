package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public abstract class at9 {
    public static final ro3 a = new ro3(24);
    public static final Object b = new Object();
    public static kt3 c;

    public static final void a(lu4 lu4Var, n93 n93Var, ra3 ra3Var, int i, int i2) {
        int i3;
        ra3Var.c0(-1298353104);
        int i4 = i2 & 1;
        if (i4 != 0) {
            i3 = i | 6;
        } else if ((i & 6) == 0) {
            i3 = (ra3Var.f(lu4Var) ? 4 : 2) | i;
        } else {
            i3 = i;
        }
        if ((i & 48) == 0) {
            i3 |= ra3Var.h(n93Var) ? 32 : 16;
        }
        if (ra3Var.R(i3 & 1, (i3 & 19) != 18)) {
            if (i4 != 0) {
                lu4Var = iu4.b;
            }
            Object objO = ra3Var.O();
            if (objO == wk1.a) {
                objO = new m37(wd1.b0);
                ra3Var.k0(objO);
            }
            b((m37) objO, lu4Var, n93Var, ra3Var, (i3 << 3) & 1008);
        } else {
            ra3Var.U();
        }
        m16 m16VarT = ra3Var.t();
        if (m16VarT != null) {
            m16VarT.d = new dn6(lu4Var, n93Var, i, i2);
        }
    }

    public static final void b(m37 m37Var, lu4 lu4Var, n93 n93Var, ra3 ra3Var, int i) {
        int i2;
        ra3Var.c0(-511989831);
        if ((i & 6) == 0) {
            i2 = (ra3Var.h(m37Var) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= ra3Var.f(lu4Var) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= ra3Var.h(n93Var) ? 256 : 128;
        }
        if (ra3Var.R(i2 & 1, (i2 & 147) != 146)) {
            int iHashCode = Long.hashCode(ra3Var.T);
            pa3 pa3VarE = l29.e(ra3Var);
            lu4 lu4VarD = x29.d(ra3Var, lu4Var);
            qk5 qk5VarL = ra3Var.l();
            ra3Var.e0();
            if (ra3Var.S) {
                ra3Var.k(u64.M0);
            } else {
                ra3Var.n0();
            }
            t58.e(m37Var.c, ra3Var, m37Var);
            t58.e(m37Var.d, ra3Var, pa3VarE);
            t58.e(m37Var.e, ra3Var, n93Var);
            qk1.h.getClass();
            t58.e(m7a.Z, ra3Var, qk5VarL);
            t58.d(ra3Var);
            t58.e(m7a.Y, ra3Var, lu4VarD);
            t58.e(m7a.b0, ra3Var, Integer.valueOf(iHashCode));
            ra3Var.p(true);
            if (ra3Var.D()) {
                ra3Var.a0(-1259187287);
                ra3Var.p(false);
            } else {
                ra3Var.a0(-1259245908);
                boolean zH = ra3Var.h(m37Var);
                Object objO = ra3Var.O();
                if (zH || objO == wk1.a) {
                    objO = new fa5(25, m37Var);
                    ra3Var.k0(objO);
                }
                f79.g((x83) objO, ra3Var);
                ra3Var.p(false);
            }
        } else {
            ra3Var.U();
        }
        m16 m16VarT = ra3Var.t();
        if (m16VarT != null) {
            m16VarT.d = new yd(i, 21, m37Var, lu4Var, n93Var);
        }
    }

    public static Object c(Object obj, Class cls) {
        if (obj instanceof za3) {
            return cls.cast(obj);
        }
        if (obj instanceof ab3) {
            return c(((ab3) obj).d(), cls);
        }
        throw new IllegalStateException("Given component holder " + obj.getClass() + " does not implement " + za3.class + " or " + ab3.class);
    }

    public static final kt3 d() {
        kt3 kt3Var = c;
        if (kt3Var != null) {
            return kt3Var;
        }
        jt3 jt3Var = new jt3("Rounded.Public", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 96);
        int i = as7.a;
        ex6 ex6Var = new ex6(ef1.b);
        bj5 bj5VarI = j33.i(12.0f, 2.0f);
        bj5VarI.d(6.48f, 2.0f, 2.0f, 6.48f, 2.0f, 12.0f);
        bj5VarI.m(4.48f, 10.0f, 10.0f, 10.0f);
        bj5VarI.m(10.0f, -4.48f, 10.0f, -10.0f);
        bj5VarI.l(17.52f, 2.0f, 12.0f, 2.0f);
        bj5VarI.c();
        bj5VarI.j(11.0f, 19.93f);
        bj5VarI.e(-3.95f, -0.49f, -7.0f, -3.85f, -7.0f, -7.93f);
        bj5VarI.e(0.0f, -0.62f, 0.08f, -1.21f, 0.21f, -1.79f);
        bj5VarI.h(9.0f, 15.0f);
        bj5VarI.o(1.0f);
        bj5VarI.e(0.0f, 1.1f, 0.9f, 2.0f, 2.0f, 2.0f);
        bj5VarI.o(1.93f);
        bj5VarI.c();
        bj5VarI.j(17.9f, 17.39f);
        bj5VarI.e(-0.26f, -0.81f, -1.0f, -1.39f, -1.9f, -1.39f);
        bj5VarI.g(-1.0f);
        bj5VarI.o(-3.0f);
        bj5VarI.e(0.0f, -0.55f, -0.45f, -1.0f, -1.0f, -1.0f);
        kq5.B(bj5VarI, 8.0f, 12.0f, -2.0f, 2.0f);
        bj5VarI.e(0.55f, 0.0f, 1.0f, -0.45f, 1.0f, -1.0f);
        bj5VarI.h(11.0f, 7.0f);
        bj5VarI.g(2.0f);
        bj5VarI.e(1.1f, 0.0f, 2.0f, -0.9f, 2.0f, -2.0f);
        bj5VarI.o(-0.41f);
        bj5VarI.e(2.93f, 1.19f, 5.0f, 4.06f, 5.0f, 7.41f);
        bj5VarI.e(0.0f, 2.08f, -0.8f, 3.97f, -2.1f, 5.39f);
        bj5VarI.c();
        jt3.a(jt3Var, bj5VarI.a, 0, ex6Var);
        kt3 kt3VarB = jt3Var.b();
        c = kt3VarB;
        return kt3VarB;
    }
}
