package defpackage;

import android.content.Context;
import androidx.compose.ui.input.pointer.PointerInputEventHandler;
import com.pryshedko.mtisland.R;
import com.pryshedko.mtisland.utils.shizuku.ShadeBlockUserService;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public abstract class wb9 {
    public static kt3 a;
    public static kt3 b;

    public static final void a(final o93 o93Var, final lu4 lu4Var, final cu4 cu4Var, final boolean z, final mo6 mo6Var, final float f, final long j, final long j2, final long j3, final ij1 ij1Var, ra3 ra3Var, final int i) {
        int i2;
        ij1 ij1Var2;
        lu4 lu4VarG;
        ra3Var.c0(-336264970);
        if ((i & 6) == 0) {
            i2 = (ra3Var.h(o93Var) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= ra3Var.f(lu4Var) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= ra3Var.h(cu4Var) ? 256 : 128;
        }
        if ((i & 3072) == 0) {
            i2 |= ra3Var.g(z) ? 2048 : 1024;
        }
        if ((i & 24576) == 0) {
            i2 |= ra3Var.f(mo6Var) ? 16384 : 8192;
        }
        if ((196608 & i) == 0) {
            i2 |= ra3Var.c(f) ? 131072 : ShadeBlockUserService.DISABLE_EXPAND;
        }
        if ((i & 1572864) == 0) {
            i2 |= ra3Var.e(j) ? 1048576 : 524288;
        }
        if ((12582912 & i) == 0) {
            i2 |= ra3Var.e(j2) ? 8388608 : 4194304;
        }
        if ((100663296 & i) == 0) {
            i2 |= ra3Var.e(j3) ? 67108864 : 33554432;
        }
        if ((805306368 & i) == 0) {
            ij1Var2 = ij1Var;
            i2 |= ra3Var.h(ij1Var2) ? 536870912 : 268435456;
        } else {
            ij1Var2 = ij1Var;
        }
        int i3 = i2;
        if (ra3Var.R(i3 & 1, (i3 & 306783379) != 306783378)) {
            ra3Var.W();
            if ((i & 1) != 0 && !ra3Var.A()) {
                ra3Var.U();
            }
            ra3Var.q();
            Object objO = ra3Var.O();
            Object obj = wk1.a;
            if (objO == obj) {
                objO = f79.j(ra3Var);
                ra3Var.k0(objO);
            }
            gr1 gr1Var = (gr1) objO;
            b30 b30Var = ro3.V;
            sn4 sn4VarD = o70.d(b30Var, false);
            int iB = l29.b(ra3Var);
            qk5 qk5VarL = ra3Var.l();
            lu4 lu4VarD = x29.d(ra3Var, lu4Var);
            qk1.h.getClass();
            ra3Var.e0();
            boolean z2 = ra3Var.S;
            x83 x83Var = u64.M0;
            if (z2) {
                ra3Var.k(x83Var);
            } else {
                ra3Var.n0();
            }
            xj1 xj1Var = m7a.a0;
            t58.e(xj1Var, ra3Var, sn4VarD);
            xj1 xj1Var2 = m7a.Z;
            t58.e(xj1Var2, ra3Var, qk5VarL);
            n93 n93Var = m7a.b0;
            if (ra3Var.S || !oz3.d(ra3Var.O(), Integer.valueOf(iB))) {
                ra3Var.k0(Integer.valueOf(iB));
                ra3Var.b(n93Var, Integer.valueOf(iB));
            }
            xj1 xj1Var3 = m7a.Y;
            t58.e(xj1Var3, ra3Var, lu4VarD);
            xz2 xz2Var = nt6.c;
            sn4 sn4VarD2 = o70.d(b30Var, false);
            int iB2 = l29.b(ra3Var);
            qk5 qk5VarL2 = ra3Var.l();
            lu4 lu4VarD2 = x29.d(ra3Var, xz2Var);
            ra3Var.e0();
            if (ra3Var.S) {
                ra3Var.k(x83Var);
            } else {
                ra3Var.n0();
            }
            t58.e(xj1Var, ra3Var, sn4VarD2);
            t58.e(xj1Var2, ra3Var, qk5VarL2);
            if (ra3Var.S || !oz3.d(ra3Var.O(), Integer.valueOf(iB2))) {
                ra3Var.k0(Integer.valueOf(iB2));
                ra3Var.b(n93Var, Integer.valueOf(iB2));
            }
            t58.e(xj1Var3, ra3Var, lu4VarD2);
            ij1Var2.k(ra3Var, Integer.valueOf((i3 >> 27) & 14));
            boolean zH = ra3Var.h(cu4Var) | ra3Var.h(gr1Var);
            Object objO2 = ra3Var.O();
            int i4 = 3;
            if (zH || objO2 == obj) {
                objO2 = new pt4(cu4Var, gr1Var, i4);
                ra3Var.k0(objO2);
            }
            x83 x83Var2 = (x83) objO2;
            fb fbVar = cu4Var.b;
            Object value = fbVar.h.getValue();
            du4 du4Var = du4.U;
            b((i3 >> 24) & 14, j3, x83Var2, ra3Var, value != du4Var);
            ra3Var.p(true);
            b30 b30Var2 = ro3.W;
            t70 t70Var = t70.a;
            lu4 lu4VarB = iu4.b;
            lu4 lu4VarC = nt6.c(nt6.o(t70Var.a(lu4VarB, b30Var2), 0.0f, 640.0f, 1), 1.0f);
            if (z) {
                ra3Var.a0(351375666);
                boolean zF = ra3Var.f(fbVar);
                Object objO3 = ra3Var.O();
                if (zF || objO3 == obj) {
                    objO3 = new yt4(fbVar);
                    ra3Var.k0(objO3);
                }
                lu4VarG = kc9.g(lu4VarB, (y15) objO3, null);
                ra3Var.p(false);
            } else {
                ra3Var.a0(1258275768);
                ra3Var.p(false);
                lu4VarG = lu4VarB;
            }
            lu4 lu4VarA = dj2.a(lu4VarC.c(lu4VarG).c(new si2(fbVar, new a0(28, cu4Var))), fbVar.f, vd5.U, z && fbVar.g.getValue() != du4Var, null, fbVar.l.getValue() != null, new ga(fbVar, null), false);
            if (z) {
                ra3Var.a0(352377090);
                boolean zH2 = ra3Var.h(cu4Var) | ra3Var.h(gr1Var);
                Object objO4 = ra3Var.O();
                if (zH2 || objO4 == obj) {
                    objO4 = new z94(i4, cu4Var, gr1Var);
                    ra3Var.k0(objO4);
                }
                lu4VarB = pk6.b(lu4VarB, false, (z83) objO4);
                ra3Var.p(false);
            } else {
                ra3Var.a0(1258354200);
                ra3Var.p(false);
            }
            int i5 = i3 >> 12;
            l7a.a(lu4VarA.c(lu4VarB), mo6Var, j, j2, f, i29.c(-1557535116, new a0(29, o93Var), ra3Var), ra3Var, ((i3 >> 9) & 112) | 1572864 | (i5 & 896) | (i5 & 7168) | (i3 & 458752));
            ra3Var.p(true);
        } else {
            ra3Var.U();
        }
        m16 m16VarT = ra3Var.t();
        if (m16VarT != null) {
            m16VarT.d = new n93() { // from class: tt4
                @Override // defpackage.n93
                public final Object k(Object obj2, Object obj3) {
                    ((Integer) obj3).getClass();
                    int iJ = hv9.j(i | 1);
                    wb9.a(o93Var, lu4Var, cu4Var, z, mo6Var, f, j, j2, j3, ij1Var, (ra3) obj2, iJ);
                    return mm7.a;
                }
            };
        }
    }

    public static final void b(int i, long j, x83 x83Var, ra3 ra3Var, boolean z) {
        int i2;
        ra3Var.c0(-526532668);
        int i3 = 2;
        if ((i & 6) == 0) {
            i2 = (ra3Var.e(j) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= ra3Var.h(x83Var) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= ra3Var.g(z) ? 256 : 128;
        }
        if (!ra3Var.R(i2 & 1, (i2 & 147) != 146)) {
            ra3Var.U();
        } else if (j != 16) {
            ra3Var.a0(-714029408);
            qz6 qz6VarB = wj.b(z ? 1.0f : 0.0f, new lj7(0, (km2) null, 7), null, ra3Var, 48, 28);
            ra3Var.j(id.a);
            String string = ((Context) ra3Var.j(id.b)).getResources().getString(R.string.close_sheet);
            lu4 lu4VarB = iu4.b;
            Object obj = wk1.a;
            if (z) {
                ra3Var.a0(-713811509);
                int i4 = i2 & 112;
                boolean z2 = i4 == 32;
                Object objO = ra3Var.O();
                if (z2 || objO == obj) {
                    objO = new un1(i3, x83Var);
                    ra3Var.k0(objO);
                }
                lu4 lu4VarA = h67.a(lu4VarB, x83Var, (PointerInputEventHandler) objO);
                boolean zF = (i4 == 32) | ra3Var.f(string);
                Object objO2 = ra3Var.O();
                if (zF || objO2 == obj) {
                    objO2 = new ut4(string, x83Var, 0);
                    ra3Var.k0(objO2);
                }
                lu4VarB = pk6.b(lu4VarA, true, (z83) objO2);
                ra3Var.p(false);
            } else {
                ra3Var.a0(-713447786);
                ra3Var.p(false);
            }
            lu4 lu4VarC = nt6.c.c(lu4VarB);
            boolean zF2 = ra3Var.f(qz6VarB) | ((i2 & 14) == 4);
            Object objO3 = ra3Var.O();
            if (zF2 || objO3 == obj) {
                objO3 = new vt4(j, qz6VarB, 0);
                ra3Var.k0(objO3);
            }
            naa.a(lu4VarC, (z83) objO3, ra3Var, 0);
            ra3Var.p(false);
        } else {
            ra3Var.a0(-713262530);
            ra3Var.p(false);
        }
        m16 m16VarT = ra3Var.t();
        if (m16VarT != null) {
            m16VarT.d = new it2(i, j, x83Var, z);
        }
    }

    public static final kt3 c() {
        kt3 kt3Var = a;
        if (kt3Var != null) {
            return kt3Var;
        }
        jt3 jt3Var = new jt3("Outlined.Dining", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 96);
        int i = as7.a;
        ex6 ex6Var = new ex6(ef1.b);
        bj5 bj5VarI = j33.i(14.75f, 6.0f);
        bj5VarI.e(-1.37f, 0.0f, -2.5f, 1.52f, -2.5f, 3.4f);
        bj5VarI.e(0.0f, 1.48f, 0.7f, 2.71f, 1.67f, 3.18f);
        bj5VarI.h(14.0f, 12.62f);
        bj5VarI.n(19.0f);
        bj5VarI.g(1.5f);
        bj5VarI.o(-6.38f);
        bj5VarI.i(0.08f, -0.03f);
        bj5VarI.e(0.97f, -0.47f, 1.67f, -1.7f, 1.67f, -3.18f);
        bj5VarI.d(17.25f, 7.53f, 16.13f, 6.0f, 14.75f, 6.0f);
        bj5VarI.j(6.5f, 9.96f);
        bj5VarI.j(10.5f, 6.0f);
        bj5VarI.d(10.23f, 6.0f, 10.0f, 6.22f, 10.0f, 6.5f);
        bj5VarI.n(9.0f);
        bj5VarI.f(9.25f);
        bj5VarI.n(6.5f);
        bj5VarI.e(0.0f, -0.28f, -0.22f, -0.5f, -0.5f, -0.5f);
        bj5VarI.m(-0.5f, 0.22f, -0.5f, 0.5f);
        bj5VarI.n(9.0f);
        bj5VarI.f(7.5f);
        bj5VarI.n(6.5f);
        bj5VarI.d(7.5f, 6.22f, 7.28f, 6.0f, 7.0f, 6.0f);
        bj5VarI.l(6.5f, 6.22f, 6.5f, 6.5f);
        bj5VarI.o(3.8f);
        bj5VarI.e(0.0f, 0.93f, 0.64f, 1.71f, 1.5f, 1.93f);
        bj5VarI.n(19.0f);
        bj5VarI.g(1.5f);
        bj5VarI.o(-6.77f);
        bj5VarI.e(0.86f, -0.22f, 1.5f, -1.0f, 1.5f, -1.93f);
        bj5VarI.n(6.5f);
        bj5VarI.d(11.0f, 6.22f, 10.78f, 6.0f, 10.5f, 6.0f);
        bj5VarI.c();
        bj5VarI.j(20.0f, 4.0f);
        bj5VarI.f(4.0f);
        bj5VarI.o(16.0f);
        bj5VarI.g(16.0f);
        bj5VarI.n(4.0f);
        bj5VarI.j(20.0f, 2.0f);
        bj5VarI.e(1.1f, 0.0f, 2.0f, 0.9f, 2.0f, 2.0f);
        bj5VarI.o(16.0f);
        bj5VarI.e(0.0f, 1.1f, -0.9f, 2.0f, -2.0f, 2.0f);
        bj5VarI.f(4.0f);
        bj5VarI.e(-1.1f, 0.0f, -2.0f, -0.9f, -2.0f, -2.0f);
        bj5VarI.n(4.0f);
        bj5VarI.e(0.0f, -1.1f, 0.9f, -2.0f, 2.0f, -2.0f);
        bj5VarI.f(20.0f);
        bj5VarI.c();
        jt3.a(jt3Var, bj5VarI.a, 0, ex6Var);
        kt3 kt3VarB = jt3Var.b();
        a = kt3VarB;
        return kt3VarB;
    }

    public static final kt3 d() {
        kt3 kt3Var = b;
        if (kt3Var != null) {
            return kt3Var;
        }
        jt3 jt3Var = new jt3("Rounded.Photo", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 96);
        int i = as7.a;
        ex6 ex6Var = new ex6(ef1.b);
        bj5 bj5Var = new bj5(0);
        bj5Var.j(21.0f, 19.0f);
        bj5Var.n(5.0f);
        bj5Var.e(0.0f, -1.1f, -0.9f, -2.0f, -2.0f, -2.0f);
        bj5Var.f(5.0f);
        bj5Var.e(-1.1f, 0.0f, -2.0f, 0.9f, -2.0f, 2.0f);
        bj5Var.o(14.0f);
        bj5Var.e(0.0f, 1.1f, 0.9f, 2.0f, 2.0f, 2.0f);
        bj5Var.g(14.0f);
        bj5Var.e(1.1f, 0.0f, 2.0f, -0.9f, 2.0f, -2.0f);
        kq5.C(bj5Var, 8.9f, 13.98f, 2.1f, 2.53f);
        bj5Var.i(3.1f, -3.99f);
        bj5Var.e(0.2f, -0.26f, 0.6f, -0.26f, 0.8f, 0.01f);
        bj5Var.i(3.51f, 4.68f);
        bj5Var.e(0.25f, 0.33f, 0.01f, 0.8f, -0.4f, 0.8f);
        bj5Var.f(6.02f);
        bj5Var.e(-0.42f, 0.0f, -0.65f, -0.48f, -0.39f, -0.81f);
        bj5Var.h(8.12f, 14.0f);
        bj5Var.e(0.19f, -0.26f, 0.57f, -0.27f, 0.78f, -0.02f);
        bj5Var.c();
        jt3.a(jt3Var, bj5Var.a, 0, ex6Var);
        kt3 kt3VarB = jt3Var.b();
        b = kt3VarB;
        return kt3VarB;
    }
}
