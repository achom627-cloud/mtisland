package defpackage;

import android.os.Bundle;
import com.pryshedko.mtisland.utils.shizuku.ShadeBlockUserService;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public abstract class zz9 {
    public static final void a(r5 r5Var, q05 q05Var, ra3 ra3Var, int i) {
        ra3 ra3Var2;
        r5 r5Var2;
        ra3Var.c0(171676993);
        int i2 = i | 2 | (ra3Var.h(q05Var) ? 32 : 16);
        int i3 = 0;
        if (ra3Var.R(i2 & 1, (i2 & 19) != 18)) {
            ra3Var.W();
            if ((i & 1) == 0 || ra3Var.A()) {
                ju7 ju7VarA = if4.a(ra3Var);
                if (ju7VarA == null) {
                    ev2.r("No ViewModelStoreOwner was provided via LocalViewModelStoreOwner");
                    return;
                }
                r5Var2 = (r5) fz8.c(m26.a(r5.class), ju7VarA, o3a.c(iz8.d(ju7VarA), ra3Var), iz8.c(ju7VarA), ra3Var);
            } else {
                ra3Var.U();
                r5Var2 = r5Var;
            }
            ra3Var.q();
            oy4 oy4VarB = a5a.b(r5Var2.h, kr2.U, null, ra3Var, 112, 2);
            sd6 sd6Var = r5Var2.c;
            int i4 = ln4.i(((dc2) ra3Var.j(ol1.h)).C(st6.m));
            r5Var2.d.getClass();
            zf zfVarA = dk5.a(er3.W, i4);
            oy4 oy4VarC = a5a.c(r5Var2.g, ra3Var);
            Object objO = ra3Var.O();
            lo8 lo8Var = wk1.a;
            if (objO == lo8Var) {
                objO = new r43();
                ra3Var.k0(objO);
            }
            r43 r43Var = (r43) objO;
            bx6 bx6Var = (bx6) ra3Var.j(ol1.q);
            boolean z = ((l5) oy4VarC.getValue()).a;
            boolean zH = ra3Var.h(r5Var2);
            Object objO2 = ra3Var.O();
            if (zH || objO2 == lo8Var) {
                objO2 = new y4(r5Var2, i3);
                ra3Var.k0(objO2);
            }
            j79.a(z, null, (x83) objO2, ra3Var, 0, 2);
            ra3Var2 = ra3Var;
            g69.b(i29.c(-519547911, new b5(oy4VarC, r5Var2, q05Var, bx6Var, r43Var, sd6Var, oy4VarB, i4, zfVarA, 0), ra3Var2), ra3Var2, 6);
        } else {
            ra3Var2 = ra3Var;
            ra3Var2.U();
            r5Var2 = r5Var;
        }
        m16 m16VarT = ra3Var2.t();
        if (m16VarT != null) {
            m16VarT.d = new ud0(i, r5Var2, q05Var, 5);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v20 */
    /* JADX WARN: Type inference failed for: r2v21, types: [int] */
    /* JADX WARN: Type inference failed for: r2v27 */
    public static final void b(lu4 lu4Var, ye yeVar, ye yeVar2, String str, String str2, zf zfVar, sq1 sq1Var, x83 x83Var, ra3 ra3Var, int i) {
        ra3 ra3Var2;
        e04 e04Var;
        boolean z;
        xj1 xj1Var;
        boolean z2;
        ?? r2;
        ra3 ra3Var3 = ra3Var;
        ra3Var3.c0(-189888058);
        int i2 = i | (ra3Var3.f(lu4Var) ? 4 : 2) | (ra3Var3.f(yeVar) ? 32 : 16) | (ra3Var3.f(yeVar2) ? 256 : 128) | (ra3Var3.f(str) ? 2048 : 1024) | (ra3Var3.f(str2) ? 16384 : 8192) | (ra3Var3.f(zfVar) ? 131072 : ShadeBlockUserService.DISABLE_EXPAND) | (ra3Var3.d(sq1Var == null ? -1 : sq1Var.ordinal()) ? 1048576 : 524288) | (ra3Var3.h(x83Var) ? 8388608 : 4194304);
        if (ra3Var3.R(i2 & 1, (i2 & 4793491) != 4793490)) {
            ra3Var3.W();
            if ((i & 1) != 0 && !ra3Var3.A()) {
                ra3Var3.U();
            }
            ra3Var3.q();
            lu4 lu4VarE = ln8.e(nt6.f(nt6.c(lu4Var, 1.0f), st6.n, Float.NaN), sq1Var.U);
            v76 v76VarA = k76.a(0L, null, 255);
            Object objO = ra3Var3.O();
            lo8 lo8Var = wk1.a;
            if (objO == lo8Var) {
                objO = hi0.e(ra3Var3);
            }
            nx4 nx4Var = (nx4) objO;
            boolean z3 = (i2 & 29360128) == 8388608;
            Object objO2 = ra3Var3.O();
            if (z3 || objO2 == lo8Var) {
                objO2 = new s1(6, x83Var);
                ra3Var3.k0(objO2);
            }
            lu4 lu4VarJ = ze9.j(r48.d(u58.a(lu4VarE, nx4Var, v76VarA, false, null, (x83) objO2, 28), p58.f(ra3Var3).D, sq1Var.U), 16.0f, 16.0f);
            f96 f96VarA = e96.a(i18.a, ro3.f0, ra3Var3, 48);
            int iHashCode = Long.hashCode(ra3Var3.T);
            qk5 qk5VarL = ra3Var3.l();
            lu4 lu4VarD = x29.d(ra3Var3, lu4VarJ);
            qk1.h.getClass();
            ra3Var3.e0();
            boolean z4 = ra3Var3.S;
            e04 e04Var2 = u64.M0;
            if (z4) {
                ra3Var3.k(e04Var2);
            } else {
                ra3Var3.n0();
            }
            xj1 xj1Var2 = m7a.a0;
            t58.e(xj1Var2, ra3Var3, f96VarA);
            xj1 xj1Var3 = m7a.Z;
            t58.e(xj1Var3, ra3Var3, qk5VarL);
            Integer numValueOf = Integer.valueOf(iHashCode);
            xj1 xj1Var4 = m7a.b0;
            t58.e(xj1Var4, ra3Var3, numValueOf);
            t58.d(ra3Var3);
            xj1 xj1Var5 = m7a.Y;
            t58.e(xj1Var5, ra3Var3, lu4VarD);
            sn4 sn4VarD = o70.d(ro3.V, false);
            int iHashCode2 = Long.hashCode(ra3Var3.T);
            qk5 qk5VarL2 = ra3Var3.l();
            iu4 iu4Var = iu4.b;
            lu4 lu4VarD2 = x29.d(ra3Var3, iu4Var);
            ra3Var3.e0();
            if (ra3Var3.S) {
                ra3Var3.k(e04Var2);
            } else {
                ra3Var3.n0();
            }
            t58.e(xj1Var2, ra3Var3, sn4VarD);
            t58.e(xj1Var3, ra3Var3, qk5VarL2);
            hi0.r(iHashCode2, ra3Var3, xj1Var4, ra3Var3);
            t58.e(xj1Var5, ra3Var3, lu4VarD2);
            if (yeVar == null) {
                ra3Var3.a0(1394620550);
                ra3Var3.p(false);
                z2 = false;
                e04Var = e04Var2;
                xj1Var = xj1Var3;
                z = true;
            } else {
                ra3Var3.a0(1394620551);
                e04Var = e04Var2;
                z = true;
                xj1Var = xj1Var3;
                e5a.c(yeVar, str, g0a.b(ln8.e(nt6.i(lu4Var, st6.m), new ck5(zfVar)), 1.2f, 1.2f), null, null, ra3Var3, ((i2 >> 3) & 14) | ((i2 >> 6) & 112), 248);
                z2 = false;
                ra3Var3.p(false);
            }
            if (yeVar2 == null) {
                ra3Var3.a0(1394986567);
                ra3Var3.p(z2);
                r2 = z2;
            } else {
                ra3Var3.a0(1394986568);
                e5a.c(yeVar2, str, r48.d(ln8.e(t70.a.a(nt6.i(iu4Var, 24.0f), ro3.d0), t86.a), p58.f(ra3Var3).f, ej9.a), null, new o40(5, p58.f(ra3Var3).g), ra3Var3, (i2 >> 6) & 112, 184);
                r2 = 0;
                ra3Var3.p(false);
            }
            ra3Var3.p(z);
            lu4 lu4VarK = ze9.k(iu4Var, 16.0f, 0.0f, 2);
            hh1 hh1VarA = gh1.a(i18.c, ro3.h0, ra3Var3, r2);
            int iHashCode3 = Long.hashCode(ra3Var3.T);
            qk5 qk5VarL3 = ra3Var3.l();
            lu4 lu4VarD3 = x29.d(ra3Var3, lu4VarK);
            ra3Var3.e0();
            if (ra3Var3.S) {
                ra3Var3.k(e04Var);
            } else {
                ra3Var3.n0();
            }
            t58.e(xj1Var2, ra3Var3, hh1VarA);
            t58.e(xj1Var, ra3Var3, qk5VarL3);
            hi0.r(iHashCode3, ra3Var3, xj1Var4, ra3Var3);
            t58.e(xj1Var5, ra3Var3, lu4VarD3);
            nc7.b(str, nt6.p(iu4Var, 3), p58.f(ra3Var3).q, null, 0L, null, null, 0L, null, 0L, 0, false, 0, 0, p58.g(ra3Var3).k, ra3Var3, ((i2 >> 9) & 14) | 48, 0, 131064);
            nc7.b(str2, ze9.m(nt6.p(iu4Var, 3), 0.0f, 4.0f, 0.0f, 0.0f, 13), p58.f(ra3Var).s, null, 0L, n63.a0, null, 0L, null, 0L, 0, false, 1, 0, p58.g(ra3Var).k, ra3Var, ((i2 >> 12) & 14) | 1572864, 24576, 114616);
            ra3 ra3Var4 = ra3Var;
            ra3Var4.p(z);
            ra3Var4.p(z);
            ra3Var2 = ra3Var4;
        } else {
            ra3Var3.U();
            ra3Var2 = ra3Var3;
        }
        m16 m16VarT = ra3Var2.t();
        if (m16VarT != null) {
            m16VarT.d = new a5(lu4Var, yeVar, yeVar2, str, str2, zfVar, sq1Var, x83Var, i);
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public static final void c(u13 u13Var, Object obj, Object obj2, sp1 sp1Var) {
        n23 n23Var;
        if (sp1Var instanceof n23) {
            n23Var = (n23) sp1Var;
            int i = n23Var.Z;
            if ((i & Integer.MIN_VALUE) != 0) {
                n23Var.Z = i - Integer.MIN_VALUE;
            } else {
                n23Var = new n23(sp1Var);
            }
        } else {
            n23Var = new n23(sp1Var);
        }
        Object obj3 = n23Var.Y;
        int i2 = n23Var.Z;
        if (i2 == 0) {
            fy9.e(obj3);
            n23Var.X = obj2;
            n23Var.Z = 1;
            if (u13Var.b(obj, n23Var) == hr1.U) {
                return;
            }
        } else if (i2 != 1) {
            ev2.r("call to 'resume' before 'invoke' with coroutine");
            return;
        } else {
            obj2 = n23Var.X;
            fy9.e(obj3);
        }
        throw new e(obj2);
    }

    public static final int d(String str, Bundle bundle) {
        int i = bundle.getInt(str, Integer.MIN_VALUE);
        if (i != Integer.MIN_VALUE || bundle.getInt(str, Integer.MAX_VALUE) != Integer.MAX_VALUE) {
            return i;
        }
        b0a.b(str);
        throw null;
    }

    public static final boolean e(String str, Bundle bundle) {
        str.getClass();
        return bundle.containsKey(str) && bundle.get(str) == null;
    }
}
