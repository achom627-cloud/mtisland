package defpackage;

import com.pryshedko.mtisland.R;
import java.io.File;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public abstract class u5a {
    public static final void a(s70 s70Var, boolean z, x83 x83Var, x83 x83Var2, ra3 ra3Var, int i) {
        int i2;
        boolean z2;
        ra3Var.c0(-549884278);
        if ((i & 6) == 0) {
            i2 = (ra3Var.f(s70Var) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            z2 = z;
            i2 |= ra3Var.g(z2) ? 32 : 16;
        } else {
            z2 = z;
        }
        if ((i & 384) == 0) {
            i2 |= ra3Var.h(x83Var) ? 256 : 128;
        }
        if ((i & 3072) == 0) {
            i2 |= ra3Var.h(x83Var2) ? 2048 : 1024;
        }
        if (ra3Var.R(i2 & 1, (i2 & 1171) != 1170)) {
            b30 b30Var = ro3.c0;
            iu4 iu4Var = iu4.b;
            lu4 lu4VarG = x79.g(s70Var.a(iu4Var, b30Var));
            f96 f96VarA = e96.a(i18.a, ro3.f0, ra3Var, 48);
            int iHashCode = Long.hashCode(ra3Var.T);
            qk5 qk5VarL = ra3Var.l();
            lu4 lu4VarD = x29.d(ra3Var, lu4VarG);
            qk1.h.getClass();
            ra3Var.e0();
            if (ra3Var.S) {
                ra3Var.k(u64.M0);
            } else {
                ra3Var.n0();
            }
            t58.e(m7a.a0, ra3Var, f96VarA);
            t58.e(m7a.Z, ra3Var, qk5VarL);
            t58.e(m7a.b0, ra3Var, Integer.valueOf(iHashCode));
            t58.d(ra3Var);
            t58.e(m7a.Y, ra3Var, lu4VarD);
            if (1.0f <= 0.0d) {
                tv3.a("invalid weight; must be greater than zero");
            }
            do4.e(z2, new k74(1.0f <= Float.MAX_VALUE ? 1.0f : Float.MAX_VALUE, false), mn1.s, mn1.t, null, i29.c(209682894, new kq0(12, x83Var), ra3Var), ra3Var, 1572870 | (i2 & 112), 16);
            String strC = p6a.c(R.string.settings_done, ra3Var);
            boolean zF = ra3Var.f(strC);
            Object objO = ra3Var.O();
            Object obj = wk1.a;
            if (zF || objO == obj) {
                objO = new bq5(strC, 5);
                ra3Var.k0(objO);
            }
            lu4 lu4VarB = pk6.b(iu4Var, false, (z83) objO);
            boolean z3 = (i2 & 7168) == 2048;
            Object objO2 = ra3Var.O();
            if (z3 || objO2 == obj) {
                objO2 = new f55(29, x83Var2);
                ra3Var.k0(objO2);
            }
            cl8.a(lu4VarB, (x83) objO2, ra3Var, 0);
            ra3Var.p(true);
        } else {
            ra3Var.U();
        }
        m16 m16VarT = ra3Var.t();
        if (m16VarT != null) {
            m16VarT.d = new u07(s70Var, z, x83Var, x83Var2, i, 0);
        }
    }

    public static final void b(int i, ra3 ra3Var, int i2) {
        ra3Var.c0(370331846);
        int i3 = i2 | (ra3Var.d(i) ? 4 : 2);
        if (ra3Var.R(i3 & 1, (i3 & 3) != 2)) {
            lu4 lu4VarM = ze9.m(nt6.p(nt6.c(iu4.b, 1.0f), 3), 24.0f, 22.0f, 0.0f, 0.0f, 12);
            String strC = p6a.c(i, ra3Var);
            i07 i07Var = jn4.a;
            nc7.b(strC, lu4VarM, ((hn4) ra3Var.j(i07Var)).a.a, null, 0L, null, null, 0L, null, 0L, 0, false, 0, 0, ((hn4) ra3Var.j(i07Var)).b.h, ra3Var, 0, 0, 131064);
        } else {
            ra3Var.U();
        }
        m16 m16VarT = ra3Var.t();
        if (m16VarT != null) {
            m16VarT.d = new z61(i, i2, 10);
        }
    }

    public static final rv3 c(p34 p34Var, String str) {
        return new rv3(str, new sv3(p34Var));
    }

    public static final void d(c17 c17Var, final q05 q05Var, ra3 ra3Var, int i) {
        final c17 c17Var2;
        c17 c17Var3;
        int i2;
        ra3Var.c0(1524813044);
        int i3 = i | 2 | (ra3Var.h(q05Var) ? 32 : 16);
        int i4 = 1;
        if (ra3Var.R(i3 & 1, (i3 & 19) != 18)) {
            ra3Var.W();
            if ((i & 1) == 0 || ra3Var.A()) {
                ju7 ju7VarA = if4.a(ra3Var);
                if (ju7VarA == null) {
                    ev2.r("No ViewModelStoreOwner was provided via LocalViewModelStoreOwner");
                    return;
                } else {
                    c17Var3 = (c17) fz8.c(m26.a(c17.class), ju7VarA, o3a.c(iz8.d(ju7VarA), ra3Var), iz8.c(ju7VarA), ra3Var);
                    i2 = i3 & (-15);
                }
            } else {
                ra3Var.U();
                i2 = i3 & (-15);
                c17Var3 = c17Var;
            }
            ra3Var.q();
            final oy4 oy4VarC = a5a.c(c17Var3.h, ra3Var);
            final oy4 oy4VarC2 = a5a.c(c17Var3.i, ra3Var);
            final oy4 oy4VarC3 = a5a.c(c17Var3.d, ra3Var);
            final oy4 oy4VarC4 = a5a.c(c17Var3.e, ra3Var);
            final boolean zBooleanValue = ((Boolean) ra3Var.j(xq7.g)).booleanValue();
            Object[] objArr = new Object[0];
            Object objO = ra3Var.O();
            lo8 lo8Var = wk1.a;
            if (objO == lo8Var) {
                objO = new cm6(9);
                ra3Var.k0(objO);
            }
            final gi5 gi5Var = (gi5) iw9.c(objArr, (x83) objO, ra3Var, 48);
            Object objO2 = ra3Var.O();
            if (objO2 == lo8Var) {
                objO2 = new rt5(0, false, false, false);
                ra3Var.k0(objO2);
            }
            final rt5 rt5Var = (rt5) objO2;
            boolean zH = ra3Var.h(c17Var3);
            Object objO3 = ra3Var.O();
            if (zH || objO3 == lo8Var) {
                objO3 = new t07(c17Var3, i4);
                ra3Var.k0(objO3);
            }
            xq7.c((x83) objO3, ra3Var, 0);
            xl4.b(c17Var3.g, q05Var, ra3Var, i2 & 112);
            c17Var2 = c17Var3;
            g69.b(i29.c(924062124, new o93() { // from class: w07
                @Override // defpackage.o93
                public final Object h(Object obj, Object obj2, Object obj3) {
                    ra3 ra3Var2 = (ra3) obj2;
                    int iIntValue = ((Integer) obj3).intValue();
                    ((ih1) obj).getClass();
                    if (ra3Var2.R(iIntValue & 1, (iIntValue & 17) != 16)) {
                        xz2 xz2Var = nt6.c;
                        qz6 qz6Var = oy4VarC;
                        boolean z = qz6Var.getValue() != null;
                        qz6 qz6Var2 = oy4VarC2;
                        c17 c17Var4 = c17Var2;
                        q05 q05Var2 = q05Var;
                        gf5.e(xz2Var, z, null, i29.c(927471628, new n55(10, qz6Var2, c17Var4, q05Var2), ra3Var2), i29.c(584587819, new x07(qz6Var, gi5Var, c17Var4, zBooleanValue, rt5Var, oy4VarC3, oy4VarC4, q05Var2), ra3Var2), ra3Var2, 27654, 4);
                    } else {
                        ra3Var2.U();
                    }
                    return mm7.a;
                }
            }, ra3Var), ra3Var, 6);
        } else {
            ra3Var.U();
            c17Var2 = c17Var;
        }
        m16 m16VarT = ra3Var.t();
        if (m16VarT != null) {
            m16VarT.d = new ds6(i, c17Var2, q05Var, i4);
        }
    }

    public static boolean e(File file) {
        if (!file.isDirectory()) {
            file.delete();
            return true;
        }
        File[] fileArrListFiles = file.listFiles();
        if (fileArrListFiles == null) {
            return false;
        }
        boolean z = true;
        for (File file2 : fileArrListFiles) {
            z = e(file2) && z;
        }
        return z;
    }
}
