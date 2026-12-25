package defpackage;

import com.pryshedko.mtisland.utils.shizuku.ShadeBlockUserService;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public abstract class m3a {
    public static kt3 a;

    public static final void a(ih1 ih1Var, uz4 uz4Var, cu4 cu4Var, ha6 ha6Var, z83 z83Var, z83 z83Var2, ra3 ra3Var, int i) {
        int i2;
        ra3Var.c0(-771698376);
        if ((i & 6) == 0) {
            i2 = (ra3Var.f(ih1Var) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= ra3Var.h(uz4Var) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= (i & 512) == 0 ? ra3Var.f(cu4Var) : ra3Var.h(cu4Var) ? 256 : 128;
        }
        if ((i & 3072) == 0) {
            i2 |= ra3Var.h(ha6Var) ? 2048 : 1024;
        }
        if ((i & 24576) == 0) {
            i2 |= ra3Var.h(z83Var) ? 16384 : 8192;
        }
        if ((196608 & i) == 0) {
            i2 |= ra3Var.h(z83Var2) ? 131072 : ShadeBlockUserService.DISABLE_EXPAND;
        }
        int i3 = i2;
        boolean z = true;
        if (!ra3Var.R(i3 & 1, (74899 & i3) != 74898)) {
            ra3Var.U();
        } else if (uz4Var != null) {
            ra3Var.a0(1293950781);
            oy4 oy4VarN = a5a.n(z83Var, ra3Var);
            oy4 oy4VarN2 = a5a.n(z83Var2, ra3Var);
            if ((i3 & 896) != 256 && ((i3 & 512) == 0 || !ra3Var.h(cu4Var))) {
                z = false;
            }
            boolean zF = ra3Var.f(oy4VarN) | z | ra3Var.h(uz4Var) | ra3Var.f(oy4VarN2);
            Object objO = ra3Var.O();
            if (zF || objO == wk1.a) {
                hf hfVar = new hf(cu4Var, uz4Var, oy4VarN, oy4VarN2, null, 24);
                ra3Var.k0(hfVar);
                objO = hfVar;
            }
            f79.d(cu4Var, uz4Var, (n93) objO, ra3Var);
            r19.b(uz4Var, ha6Var, i29.c(-2050060477, new ow4(29, uz4Var, ih1Var), ra3Var), ra3Var, ((i3 >> 6) & 112) | ((i3 >> 3) & 14) | 384);
            ra3Var.p(false);
        } else {
            ra3Var.a0(1294885834);
            ra3Var.p(false);
        }
        m16 m16VarT = ra3Var.t();
        if (m16VarT != null) {
            m16VarT.d = new gj1(ih1Var, uz4Var, cu4Var, ha6Var, z83Var, z83Var2, i);
        }
    }

    public static final kt3 b() {
        kt3 kt3Var = a;
        if (kt3Var != null) {
            return kt3Var;
        }
        jt3 jt3Var = new jt3("Rounded.HighlightOff", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 96);
        int i = as7.a;
        ex6 ex6Var = new ex6(ef1.b);
        bj5 bj5VarK = j33.k(13.89f, 8.7f, 12.0f, 10.59f);
        bj5VarK.h(10.11f, 8.7f);
        bj5VarK.e(-0.39f, -0.39f, -1.02f, -0.39f, -1.41f, 0.0f);
        bj5VarK.e(-0.39f, 0.39f, -0.39f, 1.02f, 0.0f, 1.41f);
        bj5VarK.h(10.59f, 12.0f);
        bj5VarK.h(8.7f, 13.89f);
        bj5VarK.e(-0.39f, 0.39f, -0.39f, 1.02f, 0.0f, 1.41f);
        bj5VarK.e(0.39f, 0.39f, 1.02f, 0.39f, 1.41f, 0.0f);
        bj5VarK.h(12.0f, 13.41f);
        bj5VarK.i(1.89f, 1.89f);
        bj5VarK.e(0.39f, 0.39f, 1.02f, 0.39f, 1.41f, 0.0f);
        bj5VarK.e(0.39f, -0.39f, 0.39f, -1.02f, 0.0f, -1.41f);
        bj5VarK.h(13.41f, 12.0f);
        bj5VarK.i(1.89f, -1.89f);
        bj5VarK.e(0.39f, -0.39f, 0.39f, -1.02f, 0.0f, -1.41f);
        bj5VarK.e(-0.39f, -0.38f, -1.03f, -0.38f, -1.41f, 0.0f);
        bj5VarK.c();
        bj5VarK.j(12.0f, 2.0f);
        bj5VarK.d(6.47f, 2.0f, 2.0f, 6.47f, 2.0f, 12.0f);
        bj5VarK.m(4.47f, 10.0f, 10.0f, 10.0f);
        bj5VarK.m(10.0f, -4.47f, 10.0f, -10.0f);
        bj5VarK.l(17.53f, 2.0f, 12.0f, 2.0f);
        bj5VarK.c();
        bj5VarK.j(12.0f, 20.0f);
        bj5VarK.e(-4.41f, 0.0f, -8.0f, -3.59f, -8.0f, -8.0f);
        bj5VarK.m(3.59f, -8.0f, 8.0f, -8.0f);
        bj5VarK.m(8.0f, 3.59f, 8.0f, 8.0f);
        bj5VarK.m(-3.59f, 8.0f, -8.0f, 8.0f);
        bj5VarK.c();
        jt3.a(jt3Var, bj5VarK.a, 0, ex6Var);
        kt3 kt3VarB = jt3Var.b();
        a = kt3VarB;
        return kt3VarB;
    }

    public static final int c(at atVar, Object obj, int i) {
        int i2 = atVar.W;
        if (i2 == 0) {
            return -1;
        }
        try {
            int iA = e69.a(i2, i, atVar.U);
            if (iA < 0 || oz3.d(obj, atVar.V[iA])) {
                return iA;
            }
            int i3 = iA + 1;
            while (i3 < i2 && atVar.U[i3] == i) {
                if (oz3.d(obj, atVar.V[i3])) {
                    return i3;
                }
                i3++;
            }
            for (int i4 = iA - 1; i4 >= 0 && atVar.U[i4] == i; i4--) {
                if (oz3.d(obj, atVar.V[i4])) {
                    return i4;
                }
            }
            return ~i3;
        } catch (IndexOutOfBoundsException unused) {
            ev2.b();
            return 0;
        }
    }
}
