package defpackage;

import com.pryshedko.mtisland.utils.shizuku.ShadeBlockUserService;
import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class l81 {
    public static kt3 b;
    public final nd5 a = new nd5();

    public static final void a(lu4 lu4Var, x83 x83Var, zg5 zg5Var, long j, ch2 ch2Var, hs1 hs1Var, ra3 ra3Var, int i) {
        int i2;
        x83Var.getClass();
        zg5Var.getClass();
        ra3Var.c0(1187535565);
        if ((i & 6) == 0) {
            i2 = (ra3Var.f(lu4Var) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= ra3Var.h(x83Var) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= (i & 512) == 0 ? ra3Var.f(zg5Var) : ra3Var.h(zg5Var) ? 256 : 128;
        }
        if ((i & 3072) == 0) {
            i2 |= ra3Var.e(j) ? 2048 : 1024;
        }
        if ((i & 24576) == 0) {
            i2 |= ra3Var.f(ch2Var) ? 16384 : 8192;
        }
        if ((196608 & i) == 0) {
            i2 |= ra3Var.d(hs1Var == null ? -1 : hs1Var.ordinal()) ? 131072 : ShadeBlockUserService.DISABLE_EXPAND;
        }
        if (ra3Var.R(i2 & 1, (74899 & i2) != 74898)) {
            ra3Var.W();
            if ((i & 1) != 0 && !ra3Var.A()) {
                ra3Var.U();
            }
            ra3Var.q();
            lu4 lu4VarD = l79.d(lu4Var, x83Var, j, ch2Var, hs1Var, 0.0f, 112);
            sn4 sn4VarD = o70.d(ro3.V, false);
            int iHashCode = Long.hashCode(ra3Var.T);
            qk5 qk5VarL = ra3Var.l();
            lu4 lu4VarD2 = x29.d(ra3Var, lu4VarD);
            qk1.h.getClass();
            ra3Var.e0();
            if (ra3Var.S) {
                ra3Var.k(u64.M0);
            } else {
                ra3Var.n0();
            }
            t58.e(m7a.a0, ra3Var, sn4VarD);
            t58.e(m7a.Z, ra3Var, qk5VarL);
            t58.e(m7a.b0, ra3Var, Integer.valueOf(iHashCode));
            t58.d(ra3Var);
            t58.e(m7a.Y, ra3Var, lu4VarD2);
            uq3.b(zg5Var, null, nt6.c, j, ra3Var, (i2 & 7168) | ((i2 >> 6) & 14) | 440, 0);
            ra3Var.p(true);
        } else {
            ra3Var.U();
        }
        m16 m16VarT = ra3Var.t();
        if (m16VarT != null) {
            m16VarT.d = new nq3(lu4Var, x83Var, zg5Var, j, ch2Var, hs1Var, i, 0);
        }
    }

    public static final void b(int i, a01 a01Var, ra3 ra3Var, hs4 hs4Var, lu4 lu4Var) {
        lu4Var.getClass();
        int i2 = a01Var.f;
        ra3Var.c0(1838689976);
        int i3 = (ra3Var.f(hs4Var) ? 4 : 2) | i | (ra3Var.f(lu4Var) ? 32 : 16) | (ra3Var.f(a01Var) ? 256 : 128);
        if (ra3Var.R(i3 & 1, (i3 & 147) != 146)) {
            bm bmVarF = l79.f(hs4Var, Integer.valueOf(i2), a01Var.j, ra3Var, i3 & 14);
            lu4 lu4VarB = c2a.b(lu4Var, a01Var, null, ra3Var, (i3 >> 3) & 126, 2);
            boolean zF = ra3Var.f(bmVarF);
            Object objO = ra3Var.O();
            if (zF || objO == wk1.a) {
                objO = new fq0(bmVarF, 15);
                ra3Var.k0(objO);
            }
            a(lu4VarB, (x83) objO, r89.b(i2, ra3Var, 0), a01Var.c(null), a01Var.l, a01Var.m, ra3Var, 512);
        } else {
            ra3Var.U();
        }
        m16 m16VarT = ra3Var.t();
        if (m16VarT != null) {
            m16VarT.d = new id0(hs4Var, lu4Var, a01Var, i, 1);
        }
    }

    public static final kt3 d() {
        kt3 kt3Var = b;
        if (kt3Var != null) {
            return kt3Var;
        }
        jt3 jt3Var = new jt3("Outlined.Palette", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 96);
        int i = as7.a;
        long j = ef1.b;
        ex6 ex6Var = new ex6(j);
        bj5 bj5VarI = j33.i(12.0f, 22.0f);
        bj5VarI.d(6.49f, 22.0f, 2.0f, 17.51f, 2.0f, 12.0f);
        bj5VarI.l(6.49f, 2.0f, 12.0f, 2.0f);
        bj5VarI.m(10.0f, 4.04f, 10.0f, 9.0f);
        bj5VarI.e(0.0f, 3.31f, -2.69f, 6.0f, -6.0f, 6.0f);
        bj5VarI.g(-1.77f);
        bj5VarI.e(-0.28f, 0.0f, -0.5f, 0.22f, -0.5f, 0.5f);
        bj5VarI.e(0.0f, 0.12f, 0.05f, 0.23f, 0.13f, 0.33f);
        bj5VarI.e(0.41f, 0.47f, 0.64f, 1.06f, 0.64f, 1.67f);
        bj5VarI.d(14.5f, 20.88f, 13.38f, 22.0f, 12.0f, 22.0f);
        bj5VarI.c();
        bj5VarI.j(12.0f, 4.0f);
        bj5VarI.e(-4.41f, 0.0f, -8.0f, 3.59f, -8.0f, 8.0f);
        bj5VarI.m(3.59f, 8.0f, 8.0f, 8.0f);
        bj5VarI.e(0.28f, 0.0f, 0.5f, -0.22f, 0.5f, -0.5f);
        bj5VarI.e(0.0f, -0.16f, -0.08f, -0.28f, -0.14f, -0.35f);
        bj5VarI.e(-0.41f, -0.46f, -0.63f, -1.05f, -0.63f, -1.65f);
        bj5VarI.e(0.0f, -1.38f, 1.12f, -2.5f, 2.5f, -2.5f);
        bj5VarI.f(16.0f);
        bj5VarI.e(2.21f, 0.0f, 4.0f, -1.79f, 4.0f, -4.0f);
        bj5VarI.d(20.0f, 7.14f, 16.41f, 4.0f, 12.0f, 4.0f);
        bj5VarI.c();
        jt3.a(jt3Var, bj5VarI.a, 0, ex6Var);
        ex6 ex6Var2 = new ex6(j);
        ArrayList arrayList = new ArrayList(32);
        arrayList.add(new lj5(6.5f, 11.5f));
        arrayList.add(new tj5(-1.5f, 0.0f));
        arrayList.add(new pj5(1.5f, 1.5f, 0.0f, true, true, 3.0f, 0.0f));
        arrayList.add(new pj5(1.5f, 1.5f, 0.0f, true, true, -3.0f, 0.0f));
        jt3.a(jt3Var, arrayList, 0, ex6Var2);
        ex6 ex6Var3 = new ex6(j);
        ArrayList arrayList2 = new ArrayList(32);
        arrayList2.add(new lj5(9.5f, 7.5f));
        arrayList2.add(new tj5(-1.5f, 0.0f));
        arrayList2.add(new pj5(1.5f, 1.5f, 0.0f, true, true, 3.0f, 0.0f));
        arrayList2.add(new pj5(1.5f, 1.5f, 0.0f, true, true, -3.0f, 0.0f));
        jt3.a(jt3Var, arrayList2, 0, ex6Var3);
        ex6 ex6Var4 = new ex6(j);
        ArrayList arrayList3 = new ArrayList(32);
        arrayList3.add(new lj5(14.5f, 7.5f));
        arrayList3.add(new tj5(-1.5f, 0.0f));
        arrayList3.add(new pj5(1.5f, 1.5f, 0.0f, true, true, 3.0f, 0.0f));
        arrayList3.add(new pj5(1.5f, 1.5f, 0.0f, true, true, -3.0f, 0.0f));
        jt3.a(jt3Var, arrayList3, 0, ex6Var4);
        ex6 ex6Var5 = new ex6(j);
        ArrayList arrayList4 = new ArrayList(32);
        arrayList4.add(new lj5(17.5f, 11.5f));
        arrayList4.add(new tj5(-1.5f, 0.0f));
        arrayList4.add(new pj5(1.5f, 1.5f, 0.0f, true, true, 3.0f, 0.0f));
        arrayList4.add(new pj5(1.5f, 1.5f, 0.0f, true, true, -3.0f, 0.0f));
        jt3.a(jt3Var, arrayList4, 0, ex6Var5);
        kt3 kt3VarB = jt3Var.b();
        b = kt3VarB;
        return kt3VarB;
    }

    public static int e(int i) {
        return (i >>> 1) ^ (-(i & 1));
    }

    public final void c(yr yrVar, mv6 mv6Var, ev1 ev1Var, md5 md5Var) {
        this.a.d(yrVar, mv6Var, ev1Var, md5Var);
    }
}
