package defpackage;

import android.content.Context;
import com.pryshedko.mtisland.utils.shizuku.ShadeBlockUserService;
import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public abstract class xo8 {
    public static final ij1 a = new ij1(788146255, false, new sj1(25));
    public static final ij1 b = new ij1(117756109, false, new sj1(26));
    public static kt3 c;
    public static kt3 d;

    public static final void a(lu4 lu4Var, a01 a01Var, int i, td1 td1Var, long j, boolean z, ra3 ra3Var, int i2) {
        ra3Var.c0(-1397274426);
        int i3 = i2 | (ra3Var.f(lu4Var) ? 4 : 2) | (ra3Var.f(a01Var) ? 32 : 16) | (ra3Var.d(i) ? 256 : 128) | (ra3Var.d(td1Var.ordinal()) ? 2048 : 1024) | (ra3Var.e(j) ? 16384 : 8192) | (ra3Var.g(z) ? 131072 : ShadeBlockUserService.DISABLE_EXPAND);
        if (ra3Var.R(i3 & 1, (74899 & i3) != 74898)) {
            int i4 = i3 >> 6;
            oy4 oy4VarF = kw9.f(i, ra3Var, i4 & 14);
            q48.b((ji4) oy4VarF.getValue(), ro8.f((ji4) oy4VarF.getValue(), td1Var, j, z, a01Var.j, ra3Var, i4 & 8176, 0), c2a.b(lu4Var, a01Var, null, ra3Var, i3 & 126, 2), r48.f(a01Var.c(null), ra3Var), ra3Var, 1073741824);
        } else {
            ra3Var.U();
        }
        m16 m16VarT = ra3Var.t();
        if (m16VarT != null) {
            m16VarT.d = new dd1(lu4Var, a01Var, i, td1Var, j, z, i2);
        }
    }

    public static final void b(final a01 a01Var, final a01 a01Var2, final ht0 ht0Var, final int i, final td1 td1Var, final long j, final boolean z, final v85 v85Var, final String str, ra3 ra3Var, final int i2) {
        int i3;
        ht0Var.getClass();
        td1Var.getClass();
        v85Var.getClass();
        str.getClass();
        ra3Var.c0(246454322);
        if ((i2 & 6) == 0) {
            i3 = ((i2 & 8) == 0 ? ra3Var.f(a01Var) : ra3Var.h(a01Var) ? 4 : 2) | i2;
        } else {
            i3 = i2;
        }
        if ((i2 & 48) == 0) {
            i3 |= (i2 & 64) == 0 ? ra3Var.f(a01Var2) : ra3Var.h(a01Var2) ? 32 : 16;
        }
        if ((i2 & 384) == 0) {
            i3 |= (i2 & 512) == 0 ? ra3Var.f(ht0Var) : ra3Var.h(ht0Var) ? 256 : 128;
        }
        if ((i2 & 3072) == 0) {
            i3 |= ra3Var.d(i) ? 2048 : 1024;
        }
        if ((i2 & 24576) == 0) {
            i3 |= ra3Var.d(td1Var.ordinal()) ? 16384 : 8192;
        }
        if ((196608 & i2) == 0) {
            i3 |= ra3Var.e(j) ? 131072 : ShadeBlockUserService.DISABLE_EXPAND;
        }
        if ((1572864 & i2) == 0) {
            i3 |= ra3Var.g(z) ? 1048576 : 524288;
        }
        if ((12582912 & i2) == 0) {
            i3 |= (16777216 & i2) == 0 ? ra3Var.f(v85Var) : ra3Var.h(v85Var) ? 8388608 : 4194304;
        }
        if ((100663296 & i2) == 0) {
            i3 |= ra3Var.f(str) ? 67108864 : 33554432;
        }
        int i4 = i3;
        if (ra3Var.R(i4 & 1, (38347923 & i4) != 38347922)) {
            r19.a(ht0Var, a01Var.e, a01Var2.e, i29.c(561594785, new dd1(ht0Var, a01Var, i, td1Var, j, z), ra3Var), i29.c(167190946, new vq3(a01Var2, ht0Var, str, v85Var, 8), ra3Var), ra3Var, ((i4 >> 6) & 14) | 27648);
        } else {
            ra3Var.U();
        }
        m16 m16VarT = ra3Var.t();
        if (m16VarT != null) {
            m16VarT.d = new n93() { // from class: ed1
                @Override // defpackage.n93
                public final Object k(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    xo8.b(a01Var, a01Var2, ht0Var, i, td1Var, j, z, v85Var, str, (ra3) obj, hv9.j(i2 | 1));
                    return mm7.a;
                }
            };
        }
    }

    public static final void c(fr0 fr0Var, ht0 ht0Var, ra3 ra3Var, int i) {
        int i2;
        td1 td1Var;
        a01 a01Var;
        a01 a01Var2;
        fr0Var.getClass();
        ht0Var.getClass();
        ra3Var.c0(-406389097);
        if ((i & 6) == 0) {
            i2 = ((i & 8) == 0 ? ra3Var.f(fr0Var) : ra3Var.h(fr0Var) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= (i & 64) == 0 ? ra3Var.f(ht0Var) : ra3Var.h(ht0Var) ? 32 : 16;
        }
        int i3 = 0;
        if (ra3Var.R(i2 & 1, (i2 & 19) != 18)) {
            boolean zD = j89.d(ra3Var);
            Context context = (Context) ra3Var.j(id.b);
            pg1 pg1Var = (pg1) ra3Var.j(xq7.a);
            qx0 qx0Var = (qx0) ra3Var.j(xq7.b);
            a01 a01VarB = fr0Var.b(context, zD, pg1Var);
            a01 a01VarC = fr0Var.c(context, zD, pg1Var);
            Object objO = ra3Var.O();
            Object obj = wk1.a;
            if (objO == obj) {
                objO = (tc1) qx0Var.E.U.getValue();
                ra3Var.k0(objO);
            }
            tc1 tc1Var = (tc1) objO;
            if (tc1Var == null || (td1Var = tc1Var.a) == null) {
                td1Var = td1.V;
            }
            Object objO2 = ra3Var.O();
            if (objO2 == obj) {
                objO2 = a5a.k(td1Var);
                ra3Var.k0(objO2);
            }
            oy4 oy4Var = (oy4) objO2;
            Object objO3 = ra3Var.O();
            if (objO3 == obj) {
                objO3 = a5a.k(Integer.valueOf(d(a01VarB.a, td1Var)));
                ra3Var.k0(objO3);
            }
            oy4 oy4Var2 = (oy4) objO3;
            Object objO4 = ra3Var.O();
            if (objO4 == obj) {
                Object hi5Var = new hi5(tc1Var != null ? tc1Var.b : 0L);
                ra3Var.k0(hi5Var);
                objO4 = hi5Var;
            }
            hi5 hi5Var2 = (hi5) objO4;
            Object objO5 = ra3Var.O();
            if (objO5 == obj) {
                objO5 = a5a.k(Boolean.valueOf(tc1Var != null && tc1Var.f));
                ra3Var.k0(objO5);
            }
            oy4 oy4Var3 = (oy4) objO5;
            Object objO6 = ra3Var.O();
            if (objO6 == obj) {
                objO6 = a5a.k(new v85(0, null, d.U));
                ra3Var.k0(objO6);
            }
            oy4 oy4Var4 = (oy4) objO6;
            Object objO7 = ra3Var.O();
            if (objO7 == obj) {
                objO7 = a5a.k(po8.f(0L));
                ra3Var.k0(objO7);
            }
            oy4 oy4Var5 = (oy4) objO7;
            boolean zH = ra3Var.h(qx0Var) | ra3Var.h(a01VarB) | ra3Var.h(a01VarC);
            Object objO8 = ra3Var.O();
            if (zH || objO8 == obj) {
                a01Var = a01VarC;
                a01Var2 = a01VarB;
                Object rd1Var = new rd1(a01Var, qx0Var, oy4Var, oy4Var2, a01Var2, oy4Var4, hi5Var2, oy4Var3, oy4Var5, null);
                ra3Var.k0(rd1Var);
                objO8 = rd1Var;
            } else {
                a01Var = a01VarC;
                a01Var2 = a01VarB;
            }
            f79.c((n93) objO8, ra3Var, mm7.a);
            b(a01Var2, a01Var, ht0Var, ((Number) oy4Var2.getValue()).intValue(), (td1) oy4Var.getValue(), hi5Var2.i(), ((Boolean) oy4Var3.getValue()).booleanValue(), (v85) oy4Var4.getValue(), (String) oy4Var5.getValue(), ra3Var, (i2 << 3) & 896);
        } else {
            ra3Var.U();
        }
        m16 m16VarT = ra3Var.t();
        if (m16VarT != null) {
            m16VarT.d = new cd1(fr0Var, ht0Var, i, i3);
        }
    }

    public static final int d(iu0 iu0Var, td1 td1Var) {
        iu0Var.getClass();
        td1Var.getClass();
        int iOrdinal = iu0Var.ordinal();
        td1 td1Var2 = td1.V;
        if (iOrdinal == 27) {
            return td1Var == td1Var2 ? 76 : 67;
        }
        if (iOrdinal == 44) {
            return td1Var == td1Var2 ? 77 : 69;
        }
        if (iOrdinal != 45) {
            return td1Var == td1Var2 ? 79 : 68;
        }
        return td1Var == td1Var2 ? 78 : 70;
    }

    public static final kt3 e() {
        kt3 kt3Var = c;
        if (kt3Var != null) {
            return kt3Var;
        }
        jt3 jt3Var = new jt3("Rounded.MobileOff", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 96);
        int i = as7.a;
        ex6 ex6Var = new ex6(ef1.b);
        bj5 bj5VarK = j33.k(17.0f, 16.44f, 3.61f, 3.05f);
        bj5VarK.e(-0.39f, -0.39f, -1.02f, -0.39f, -1.41f, 0.0f);
        bj5VarK.e(-0.39f, 0.39f, -0.39f, 1.02f, 0.0f, 1.41f);
        bj5VarK.h(5.0f, 7.27f);
        bj5VarK.n(21.0f);
        bj5VarK.e(0.0f, 1.1f, 0.9f, 2.0f, 2.0f, 2.0f);
        bj5VarK.g(10.0f);
        bj5VarK.e(1.02f, 0.0f, 1.85f, -0.77f, 1.98f, -1.75f);
        bj5VarK.h(20.0f, 22.27f);
        bj5VarK.e(0.39f, 0.39f, 1.02f, 0.39f, 1.41f, 0.0f);
        bj5VarK.m(0.39f, -1.02f, 0.0f, -1.41f);
        bj5VarK.h(19.0f, 18.44f);
        bj5VarK.i(-2.0f, -2.0f);
        bj5VarK.c();
        bj5VarK.j(7.0f, 19.0f);
        bj5VarK.n(9.27f);
        bj5VarK.h(16.73f, 19.0f);
        bj5VarK.f(7.0f);
        bj5VarK.c();
        bj5VarK.j(17.0f, 5.0f);
        bj5VarK.o(8.61f);
        bj5VarK.i(2.0f, 2.0f);
        bj5VarK.n(3.0f);
        bj5VarK.e(0.0f, -1.1f, -0.9f, -2.0f, -2.0f, -2.0f);
        bj5VarK.f(7.0f);
        bj5VarK.e(-0.71f, 0.0f, -1.33f, 0.37f, -1.68f, 0.93f);
        bj5VarK.h(8.39f, 5.0f);
        bj5VarK.f(17.0f);
        bj5VarK.c();
        jt3.a(jt3Var, bj5VarK.a, 0, ex6Var);
        kt3 kt3VarB = jt3Var.b();
        c = kt3VarB;
        return kt3VarB;
    }

    public static final kt3 f() {
        kt3 kt3Var = d;
        if (kt3Var != null) {
            return kt3Var;
        }
        jt3 jt3Var = new jt3("Outlined.Verified", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 96);
        int i = as7.a;
        long j = ef1.b;
        ex6 ex6Var = new ex6(j);
        bj5 bj5VarW = j33.w(23.0f, 11.99f, -2.44f, -2.79f);
        bj5VarW.i(0.34f, -3.69f);
        bj5VarW.i(-3.61f, -0.82f);
        bj5VarW.h(15.4f, 1.5f);
        bj5VarW.h(12.0f, 2.96f);
        bj5VarW.h(8.6f, 1.5f);
        bj5VarW.h(6.71f, 4.69f);
        bj5VarW.h(3.1f, 5.5f);
        bj5VarW.h(3.44f, 9.2f);
        bj5VarW.h(1.0f, 11.99f);
        bj5VarW.i(2.44f, 2.79f);
        bj5VarW.i(-0.34f, 3.7f);
        bj5VarW.i(3.61f, 0.82f);
        bj5VarW.h(8.6f, 22.5f);
        bj5VarW.i(3.4f, -1.47f);
        bj5VarW.i(3.4f, 1.46f);
        bj5VarW.i(1.89f, -3.19f);
        bj5VarW.i(3.61f, -0.82f);
        j33.x(bj5VarW, -0.34f, -3.69f, 23.0f, 11.99f);
        bj5VarW.j(19.05f, 13.47f);
        bj5VarW.i(-0.56f, 0.65f);
        bj5VarW.i(0.08f, 0.85f);
        bj5VarW.i(0.18f, 1.95f);
        bj5VarW.i(-1.9f, 0.43f);
        bj5VarW.i(-0.84f, 0.19f);
        bj5VarW.i(-0.44f, 0.74f);
        bj5VarW.i(-0.99f, 1.68f);
        bj5VarW.i(-1.78f, -0.77f);
        bj5VarW.h(12.0f, 18.85f);
        bj5VarW.i(-0.79f, 0.34f);
        bj5VarW.i(-1.78f, 0.77f);
        bj5VarW.i(-0.99f, -1.67f);
        bj5VarW.i(-0.44f, -0.74f);
        bj5VarW.i(-0.84f, -0.19f);
        bj5VarW.i(-1.9f, -0.43f);
        bj5VarW.i(0.18f, -1.96f);
        bj5VarW.i(0.08f, -0.85f);
        bj5VarW.i(-0.56f, -0.65f);
        bj5VarW.i(-1.29f, -1.47f);
        bj5VarW.i(1.29f, -1.48f);
        bj5VarW.i(0.56f, -0.65f);
        bj5VarW.h(5.43f, 9.01f);
        bj5VarW.h(5.25f, 7.07f);
        bj5VarW.i(1.9f, -0.43f);
        bj5VarW.i(0.84f, -0.19f);
        bj5VarW.i(0.44f, -0.74f);
        bj5VarW.i(0.99f, -1.68f);
        bj5VarW.i(1.78f, 0.77f);
        bj5VarW.h(12.0f, 5.14f);
        bj5VarW.i(0.79f, -0.34f);
        bj5VarW.i(1.78f, -0.77f);
        bj5VarW.i(0.99f, 1.68f);
        bj5VarW.i(0.44f, 0.74f);
        bj5VarW.i(0.84f, 0.19f);
        bj5VarW.i(1.9f, 0.43f);
        bj5VarW.i(-0.18f, 1.95f);
        bj5VarW.i(-0.08f, 0.85f);
        bj5VarW.i(0.56f, 0.65f);
        j33.x(bj5VarW, 1.29f, 1.47f, 19.05f, 13.47f);
        jt3.a(jt3Var, bj5VarW.a, 0, ex6Var);
        ex6 ex6Var2 = new ex6(j);
        ArrayList arrayList = new ArrayList(32);
        arrayList.add(new lj5(10.09f, 13.75f));
        arrayList.add(new sj5(-2.32f, -2.33f));
        arrayList.add(new sj5(-1.48f, 1.49f));
        arrayList.add(new sj5(3.8f, 3.81f));
        arrayList.add(new sj5(7.34f, -7.36f));
        arrayList.add(new sj5(-1.48f, -1.49f));
        arrayList.add(hj5.c);
        jt3.a(jt3Var, arrayList, 0, ex6Var2);
        kt3 kt3VarB = jt3Var.b();
        d = kt3VarB;
        return kt3VarB;
    }
}
