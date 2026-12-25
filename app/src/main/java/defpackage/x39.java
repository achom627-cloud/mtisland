package defpackage;

import android.content.Context;
import android.content.res.Resources;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public abstract class x39 {
    public static final ij1 a = new ij1(1770918505, false, new uj1(15));
    public static final ij1 b = new ij1(-1794182517, false, new uj1(16));
    public static kt3 c;

    public static final void a(a01 a01Var, a01 a01Var2, ht0 ht0Var, long j, x25 x25Var, ra3 ra3Var, int i) {
        int i2;
        ht0Var.getClass();
        x25Var.getClass();
        ra3Var.c0(-1918380467);
        int i3 = 4;
        if ((i & 6) == 0) {
            i2 = ((i & 8) == 0 ? ra3Var.f(a01Var) : ra3Var.h(a01Var) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= (i & 64) == 0 ? ra3Var.f(a01Var2) : ra3Var.h(a01Var2) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= (i & 512) == 0 ? ra3Var.f(ht0Var) : ra3Var.h(ht0Var) ? 256 : 128;
        }
        if ((i & 3072) == 0) {
            i2 |= ra3Var.e(j) ? 2048 : 1024;
        }
        if ((i & 24576) == 0) {
            i2 |= ra3Var.d(x25Var.ordinal()) ? 16384 : 8192;
        }
        int i4 = i2;
        if (ra3Var.R(i4 & 1, (i4 & 9363) != 9362)) {
            r19.a(ht0Var, a01Var.e, a01Var2.e, i29.c(827983486, new ow4(i3, a01Var, ht0Var), ra3Var), i29.c(-507390243, new t25(a01Var2, (Resources) ra3Var.j(id.c), x25Var, ht0Var, j), ra3Var), ra3Var, 27648 | ((i4 >> 6) & 14));
        } else {
            ra3Var.U();
        }
        m16 m16VarT = ra3Var.t();
        if (m16VarT != null) {
            m16VarT.d = new u25(a01Var, a01Var2, ht0Var, j, x25Var, i, 0);
        }
    }

    public static final void b(fr0 fr0Var, ht0 ht0Var, ra3 ra3Var, int i) {
        int i2;
        fr0Var.getClass();
        ht0Var.getClass();
        ra3Var.c0(1214022859);
        if ((i & 6) == 0) {
            i2 = ((i & 8) == 0 ? ra3Var.f(fr0Var) : ra3Var.h(fr0Var) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= (i & 64) == 0 ? ra3Var.f(ht0Var) : ra3Var.h(ht0Var) ? 32 : 16;
        }
        if (ra3Var.R(i2 & 1, (i2 & 19) != 18)) {
            boolean zD = j89.d(ra3Var);
            Context context = (Context) ra3Var.j(id.b);
            pg1 pg1Var = (pg1) ra3Var.j(xq7.a);
            oy4 oy4VarC = a5a.c(((qx0) ra3Var.j(xq7.b)).i0, ra3Var);
            int i3 = i2;
            a01 a01VarB = fr0Var.b(context, zD, pg1Var);
            a01 a01VarC = fr0Var.c(context, zD, pg1Var);
            l25 l25Var = (l25) oy4VarC.getValue();
            a(a01VarB, a01VarC, ht0Var, l25Var != null ? Math.max(l25Var.a, l25Var.b) : 0L, fr0Var.a.g1, ra3Var, (i3 << 3) & 896);
        } else {
            ra3Var.U();
        }
        m16 m16VarT = ra3Var.t();
        if (m16VarT != null) {
            m16VarT.d = new cd1(fr0Var, ht0Var, i, 2);
        }
    }

    public static final void c(lu4 lu4Var, a01 a01Var, long j, x25 x25Var, ra3 ra3Var, int i) {
        ra3Var.c0(1179213630);
        int i2 = i | (ra3Var.f(lu4Var) ? 4 : 2) | (ra3Var.f(a01Var) ? 32 : 16) | (ra3Var.e(j) ? 256 : 128) | (ra3Var.d(x25Var.ordinal()) ? 2048 : 1024);
        if (ra3Var.R(i2 & 1, (i2 & 1171) != 1170)) {
            Resources resources = (Resources) ra3Var.j(id.c);
            dc2 dc2Var = (dc2) ra3Var.j(ol1.h);
            w25 w25VarJ = q39.j(j, x25Var, false);
            long jC = a01Var.c(null);
            hd7 hd7Var = ((hn4) ra3Var.j(jn4.a)).b.k;
            bu1 bu1VarD = a01Var.d(ra3Var);
            b7a.a(bu1VarD != null ? ln8.e(r48.d(lu4Var, a01Var.b(null), bu1VarD), bu1VarD) : lu4Var, ro3.Z, i29.c(2096174356, new v25(dc2Var, w25VarJ, hd7Var, jC, resources, 0), ra3Var), ra3Var, 3120, 4);
        } else {
            ra3Var.U();
        }
        m16 m16VarT = ra3Var.t();
        if (m16VarT != null) {
            m16VarT.d = new br(lu4Var, a01Var, j, x25Var, i);
        }
    }

    public static long d(int i, int i2, int i3, int i4) {
        int i5 = 262142;
        int iMin = Math.min(i3, 262142);
        int iMin2 = i4 == Integer.MAX_VALUE ? Integer.MAX_VALUE : Math.min(i4, 262142);
        int i6 = iMin2 == Integer.MAX_VALUE ? iMin : iMin2;
        if (i6 >= 8191) {
            if (i6 < 32767) {
                i5 = 65534;
            } else if (i6 < 65535) {
                i5 = 32766;
            } else {
                if (i6 >= 262143) {
                    jn1.l(i6);
                    ev2.q();
                    return 0L;
                }
                i5 = 8190;
            }
        }
        return jn1.a(Math.min(i5, i), i2 != Integer.MAX_VALUE ? Math.min(i5, i2) : Integer.MAX_VALUE, iMin, iMin2);
    }

    public static long e(int i, int i2, int i3, int i4) {
        int i5 = 262142;
        int iMin = Math.min(i, 262142);
        int iMin2 = i2 == Integer.MAX_VALUE ? Integer.MAX_VALUE : Math.min(i2, 262142);
        int i6 = iMin2 == Integer.MAX_VALUE ? iMin : iMin2;
        if (i6 >= 8191) {
            if (i6 < 32767) {
                i5 = 65534;
            } else if (i6 < 65535) {
                i5 = 32766;
            } else {
                if (i6 >= 262143) {
                    jn1.l(i6);
                    ev2.q();
                    return 0L;
                }
                i5 = 8190;
            }
        }
        return jn1.a(iMin, iMin2, Math.min(i5, i3), i4 != Integer.MAX_VALUE ? Math.min(i5, i4) : Integer.MAX_VALUE);
    }

    public static final kt3 f() {
        kt3 kt3Var = c;
        if (kt3Var != null) {
            return kt3Var;
        }
        jt3 jt3Var = new jt3("Outlined.WbIridescent", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 96);
        int i = as7.a;
        ex6 ex6Var = new ex6(ef1.b);
        bj5 bj5Var = new bj5(0);
        bj5Var.j(5.0f, 15.0f);
        bj5Var.g(14.0f);
        bj5Var.h(19.0f, 9.0f);
        j33.s(bj5Var, 5.0f, 9.0f, 6.0f);
        hi0.B(bj5Var, 7.0f, 11.0f, 10.0f, 2.0f);
        j33.s(bj5Var, 7.0f, 13.0f, -2.0f);
        hi0.B(bj5Var, 11.0f, 1.0f, 2.0f, 3.0f);
        bj5Var.g(-2.0f);
        bj5Var.c();
        bj5Var.j(20.46f, 5.01f);
        bj5Var.h(19.04f, 3.6f);
        j33.t(bj5Var, -1.79f, 1.79f, 1.41f, 1.41f);
        hi0.B(bj5Var, 11.0f, 20.0f, 2.0f, 3.0f);
        bj5Var.g(-2.0f);
        bj5Var.c();
        bj5Var.j(17.24f, 18.71f);
        bj5Var.i(1.79f, 1.8f);
        j33.t(bj5Var, 1.42f, -1.42f, -1.8f, -1.79f);
        bj5Var.j(4.96f, 3.595f);
        bj5Var.i(1.788f, 1.79f);
        hi0.A(bj5Var, 5.34f, 6.79f, 3.553f, 5.003f);
        bj5Var.j(3.55f, 19.08f);
        bj5Var.i(1.41f, 1.42f);
        j33.t(bj5Var, 1.79f, -1.8f, -1.41f, -1.41f);
        jt3.a(jt3Var, bj5Var.a, 0, ex6Var);
        kt3 kt3VarB = jt3Var.b();
        c = kt3VarB;
        return kt3VarB;
    }
}
