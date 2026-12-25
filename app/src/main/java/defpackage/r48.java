package defpackage;

import android.content.Context;
import android.graphics.BlendMode;
import android.graphics.BlendModeColorFilter;
import android.graphics.ColorFilter;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public abstract class r48 {
    public static kt3 a;

    public static final void a(mr6 mr6Var, k21 k21Var, y61 y61Var, ra3 ra3Var, int i) {
        mr6Var.getClass();
        k21Var.getClass();
        y61Var.getClass();
        boolean z = y61Var.a;
        ra3Var.c0(-2117235540);
        int i2 = i | (ra3Var.h(mr6Var) ? 4 : 2) | (ra3Var.h(k21Var) ? 32 : 16) | (ra3Var.h(y61Var) ? 256 : 128);
        if (ra3Var.R(i2 & 1, (i2 & 147) != 146)) {
            pg1 pg1Var = (pg1) ra3Var.j(xq7.a);
            bu1 bu1VarB = wd5.b(k21Var.q, ra3Var, 0);
            Context context = (Context) ra3Var.j(id.b);
            boolean z2 = k21Var.o == jr3.V;
            if1 if1VarB = pg1Var.b(Boolean.valueOf(k21Var.s), Long.valueOf(k21Var.r));
            b49.b(false, false, i29.c(57025857, new w61(k21Var, bu1VarB, z2 ? if1VarB.c(z) : sh9.b(context).p, mr6Var, z2 ? if1VarB.b(z) : sh9.b(context).q), ra3Var), ra3Var, 438);
        } else {
            ra3Var.U();
        }
        m16 m16VarT = ra3Var.t();
        if (m16VarT != null) {
            m16VarT.d = new x61(mr6Var, k21Var, y61Var, i, 0);
        }
    }

    public static final void b(hs4 hs4Var, lu4 lu4Var, a01 a01Var, Integer num, ra3 ra3Var, int i, int i2) {
        Integer num2;
        int i3;
        a01 a01Var2;
        Integer num3;
        hs4Var.getClass();
        lu4Var.getClass();
        a01Var.getClass();
        ra3Var.c0(-448632315);
        int i4 = i | (ra3Var.f(hs4Var) ? 4 : 2) | (ra3Var.f(lu4Var) ? 32 : 16) | (ra3Var.f(a01Var) ? 256 : 128);
        int i5 = i2 & 8;
        if (i5 != 0) {
            i3 = i4 | 3072;
            num2 = num;
        } else {
            num2 = num;
            i3 = i4 | (ra3Var.f(num2) ? 2048 : 1024);
        }
        int i6 = i3;
        if (ra3Var.R(i6 & 1, (i6 & 1171) != 1170)) {
            Integer num4 = i5 != 0 ? null : num2;
            int iIntValue = num4 != null ? num4.intValue() : a01Var.g;
            long jC = a01Var.c(null);
            lu4 lu4VarB = c2a.b(lu4Var, a01Var, null, ra3Var, (i6 >> 3) & 126, 2);
            a01Var2 = a01Var;
            ui4 ui4VarF = f(jC, ra3Var);
            zh4 zh4VarE = t18.e(ra3Var);
            oy4 oy4VarF = kw9.f(iIntValue, ra3Var, 0);
            c(zh4VarE, (ji4) oy4VarF.getValue(), hs4Var, Integer.valueOf(iIntValue), a01Var2.j, ra3Var, (i6 << 6) & 896);
            ji4 ji4Var = (ji4) oy4VarF.getValue();
            boolean zF = ra3Var.f(zh4VarE);
            Object objO = ra3Var.O();
            if (zF || objO == wk1.a) {
                objO = new rd0(zh4VarE, 3);
                ra3Var.k0(objO);
            }
            q48.b(ji4Var, (x83) objO, lu4VarB, ui4VarF, ra3Var, 1073741824);
            num3 = num4;
        } else {
            a01Var2 = a01Var;
            ra3Var.U();
            num3 = num2;
        }
        m16 m16VarT = ra3Var.t();
        if (m16VarT != null) {
            m16VarT.d = new k9(hs4Var, lu4Var, a01Var2, num3, i, i2);
        }
    }

    public static final void c(final zh4 zh4Var, final ji4 ji4Var, final hs4 hs4Var, final Integer num, final float f, ra3 ra3Var, final int i) {
        zh4 zh4Var2;
        int i2;
        float f2;
        Integer num2;
        zh4Var.getClass();
        hs4Var.getClass();
        int i3 = hs4Var.a;
        ra3Var.c0(-1179815331);
        if ((i & 6) == 0) {
            zh4Var2 = zh4Var;
            i2 = (ra3Var.f(zh4Var2) ? 4 : 2) | i;
        } else {
            zh4Var2 = zh4Var;
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= ra3Var.h(ji4Var) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= ra3Var.f(hs4Var) ? 256 : 128;
        }
        if ((i & 3072) == 0) {
            i2 |= ra3Var.h(num) ? 2048 : 1024;
        }
        if ((i & 24576) == 0) {
            f2 = f;
            i2 |= ra3Var.c(f2) ? 16384 : 8192;
        } else {
            f2 = f;
        }
        if (ra3Var.R(i2 & 1, (i2 & 9363) != 9362)) {
            Object objO = ra3Var.O();
            lo8 lo8Var = wk1.a;
            if (objO == lo8Var) {
                objO = Boolean.valueOf(hs4Var.a());
                ra3Var.k0(objO);
            }
            boolean zBooleanValue = ((Boolean) objO).booleanValue();
            Object objO2 = ra3Var.O();
            if (objO2 == lo8Var) {
                objO2 = a5a.k(zBooleanValue ? new ch5(Integer.valueOf(i3), num) : null);
                ra3Var.k0(objO2);
            }
            oy4 oy4Var = (oy4) objO2;
            Object objO3 = ra3Var.O();
            if (objO3 == lo8Var) {
                objO3 = new hi5(0L);
                ra3Var.k0(objO3);
            }
            hi5 hi5Var = (hi5) objO3;
            Integer numValueOf = Integer.valueOf(i3);
            int i4 = i2;
            boolean zH = ra3Var.h(ji4Var) | ((i4 & 896) == 256) | ra3Var.h(num) | ((57344 & i4) == 16384) | ((i4 & 14) == 4);
            Object objO4 = ra3Var.O();
            if (zH || objO4 == lo8Var) {
                num2 = numValueOf;
                ry0 ry0Var = new ry0(ji4Var, hs4Var, num, f2, zh4Var2, oy4Var, hi5Var, (rp1) null);
                ra3Var.k0(ry0Var);
                objO4 = ry0Var;
            } else {
                num2 = numValueOf;
            }
            f79.e(ji4Var, num2, num, (n93) objO4, ra3Var);
        } else {
            ra3Var.U();
        }
        m16 m16VarT = ra3Var.t();
        if (m16VarT != null) {
            m16VarT.d = new n93() { // from class: ei4
                @Override // defpackage.n93
                public final Object k(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    r48.c(zh4Var, ji4Var, hs4Var, num, f, (ra3) obj, hv9.j(i | 1));
                    return mm7.a;
                }
            };
        }
    }

    public static final lu4 d(lu4 lu4Var, long j, mo6 mo6Var) {
        return lu4Var.c(new vy(j, mo6Var));
    }

    public static final kt3 e() {
        kt3 kt3Var = a;
        if (kt3Var != null) {
            return kt3Var;
        }
        jt3 jt3Var = new jt3("Rounded.TrendingUp", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 96);
        int i = as7.a;
        ex6 ex6Var = new ex6(ef1.b);
        bj5 bj5VarW = j33.w(16.85f, 6.85f, 1.44f, 1.44f);
        bj5VarW.i(-4.88f, 4.88f);
        bj5VarW.i(-3.29f, -3.29f);
        bj5VarW.e(-0.39f, -0.39f, -1.02f, -0.39f, -1.41f, 0.0f);
        bj5VarW.i(-6.0f, 6.01f);
        bj5VarW.e(-0.39f, 0.39f, -0.39f, 1.02f, 0.0f, 1.41f);
        bj5VarW.e(0.39f, 0.39f, 1.02f, 0.39f, 1.41f, 0.0f);
        bj5VarW.h(9.41f, 12.0f);
        bj5VarW.i(3.29f, 3.29f);
        bj5VarW.e(0.39f, 0.39f, 1.02f, 0.39f, 1.41f, 0.0f);
        bj5VarW.i(5.59f, -5.58f);
        bj5VarW.i(1.44f, 1.44f);
        bj5VarW.e(0.31f, 0.31f, 0.85f, 0.09f, 0.85f, -0.35f);
        bj5VarW.n(6.5f);
        bj5VarW.e(0.01f, -0.28f, -0.21f, -0.5f, -0.49f, -0.5f);
        bj5VarW.g(-4.29f);
        bj5VarW.e(-0.45f, 0.0f, -0.67f, 0.54f, -0.36f, 0.85f);
        bj5VarW.c();
        jt3.a(jt3Var, bj5VarW.a, 0, ex6Var);
        kt3 kt3VarB = jt3Var.b();
        a = kt3VarB;
        return kt3VarB;
    }

    public static final ui4 f(long j, ra3 ra3Var) {
        ColorFilter colorFilter = bj4.I;
        int iJ = hw4.j(j);
        BlendMode blendModeC = e6a.c(10);
        return t48.f(new vi4[]{t48.g(colorFilter, blendModeC != null ? new BlendModeColorFilter(iJ, blendModeC) : null, new String[]{"**"}, ra3Var)}, ra3Var);
    }

    public static final hs4 g(boolean z, boolean z2, ra3 ra3Var, int i) {
        Object r10Var;
        boolean z3;
        if ((i & 2) != 0) {
            z2 = false;
        }
        Object objO = ra3Var.O();
        lo8 lo8Var = wk1.a;
        if (objO == lo8Var) {
            objO = j33.h(0, ra3Var);
        }
        gi5 gi5Var = (gi5) objO;
        Object objO2 = ra3Var.O();
        if (objO2 == lo8Var) {
            objO2 = a5a.k(Boolean.FALSE);
            ra3Var.k0(objO2);
        }
        oy4 oy4Var = (oy4) objO2;
        Boolean boolValueOf = Boolean.valueOf(z);
        boolean zG = ra3Var.g(z);
        Object objO3 = ra3Var.O();
        rp1 rp1Var = null;
        if (zG || objO3 == lo8Var) {
            z3 = z;
            r10Var = new r10(z3, gi5Var, oy4Var, rp1Var, 4);
            ra3Var.k0(r10Var);
        } else {
            r10Var = objO3;
            z3 = z;
        }
        f79.c((n93) r10Var, ra3Var, boolValueOf);
        Boolean boolValueOf2 = Boolean.valueOf(z2);
        boolean zG2 = ra3Var.g(z2) | ra3Var.g(z3);
        Object objO4 = ra3Var.O();
        if (zG2 || objO4 == lo8Var) {
            objO4 = new t6(z2, z3, oy4Var, (rp1) null);
            ra3Var.k0(objO4);
        }
        f79.c((n93) objO4, ra3Var, boolValueOf2);
        return ((Boolean) oy4Var.getValue()).booleanValue() ? new hs4(0, 0) : new hs4(gi5Var.a(), 0);
    }
}
