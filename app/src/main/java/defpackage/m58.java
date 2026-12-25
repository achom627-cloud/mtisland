package defpackage;

import com.pryshedko.mtisland.R;
import java.util.Arrays;
import java.util.Locale;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public abstract class m58 {
    public static final /* synthetic */ int a = 0;

    public static final void a(q6 q6Var, ra3 ra3Var, int i) {
        int i2;
        q6 q6Var2 = q6Var;
        q6Var2.getClass();
        ra3Var.c0(1164993440);
        int i3 = 2;
        int i4 = (ra3Var.h(q6Var2) ? 4 : 2) | i;
        int i5 = 1;
        int i6 = 0;
        if (ra3Var.R(i4 & 1, (i4 & 3) != 2)) {
            oy4 oy4VarC = a5a.c(q6Var2.l, ra3Var);
            oy4 oy4VarC2 = a5a.c(q6Var2.o, ra3Var);
            oy4 oy4VarC3 = a5a.c(q6Var2.p, ra3Var);
            pg1 pg1Var = (pg1) ra3Var.j(xq7.a);
            Object obj = ((y31) oy4VarC3.getValue()).a;
            boolean z = ((n31) oy4VarC2.getValue()).e;
            Object obj2 = wk1.a;
            if (z) {
                ra3Var.a0(-1427756502);
                int i7 = i4 & 14;
                boolean z2 = i7 == 4 || ra3Var.h(q6Var2);
                Object objO = ra3Var.O();
                Object obj3 = objO;
                if (z2 || objO == obj2) {
                    Object n21Var = new n21(q6Var2, i6);
                    ra3Var.k0(n21Var);
                    obj3 = n21Var;
                }
                x83 x83Var = (x83) obj3;
                boolean z3 = i7 == 4 || ra3Var.h(q6Var2);
                Object objO2 = ra3Var.O();
                Object obj4 = objO2;
                if (z3 || objO2 == obj2) {
                    Object n21Var2 = new n21(q6Var2, i5);
                    ra3Var.k0(n21Var2);
                    obj4 = n21Var2;
                }
                n04 n04VarC = lb9.c(x83Var, (x83) obj4);
                boolean z4 = i7 == 4 || ra3Var.h(q6Var2);
                Object objO3 = ra3Var.O();
                Object obj5 = objO3;
                if (z4 || objO3 == obj2) {
                    Object n21Var3 = new n21(q6Var2, i3);
                    ra3Var.k0(n21Var3);
                    obj5 = n21Var3;
                }
                i2 = 0;
                s6a.b(n04VarC, (x83) obj5, ra3Var, 0);
                ra3Var.p(false);
            } else {
                i2 = 0;
                ra3Var.a0(-1310553726);
                ra3Var.p(false);
            }
            xz2 xz2Var = nt6.c;
            float f = gn1.a;
            ij1 ij1VarC = i29.c(791272250, new e8(11, (Object) oy4VarC2, (Object) q6Var2, obj), ra3Var);
            int i8 = (ra3Var.f(oy4VarC) ? 1 : 0) | (ra3Var.h(obj) ? 1 : 0) | (ra3Var.h(pg1Var) ? 1 : 0);
            if ((i4 & 14) != 4 && !ra3Var.h(q6Var2)) {
                i5 = i2;
            }
            int i9 = i8 | i5;
            Object objO4 = ra3Var.O();
            if (i9 != 0 || objO4 == obj2) {
                Object n7Var = new n7(oy4VarC, obj, pg1Var, (u10) q6Var2, 6);
                ra3Var.k0(n7Var);
                objO4 = n7Var;
            }
            gf5.c(xz2Var, wm8.a, ij1VarC, (z83) objO4, false, null, null, null, ra3Var, 3462, 480);
        } else {
            q6Var2 = q6Var2;
            ra3Var.U();
        }
        m16 m16VarT = ra3Var.t();
        if (m16VarT != null) {
            m16VarT.d = new o6(q6Var2, i, 5);
        }
    }

    public static final void b(hs4 hs4Var, int i, a01 a01Var, ht0 ht0Var, ra3 ra3Var, int i2) {
        ra3 ra3Var2;
        Integer num;
        int i3 = hs4Var.a;
        iu0 iu0Var = a01Var.a;
        ht0Var.getClass();
        ra3Var.c0(-1942670391);
        int i4 = i2 | (ra3Var.f(hs4Var) ? 4 : 2) | (ra3Var.d(i) ? 32 : 16) | (ra3Var.f(a01Var) ? 256 : 128) | (ra3Var.f(ht0Var) ? 2048 : 1024);
        if (ra3Var.R(i4 & 1, (i4 & 1171) != 1170)) {
            lu4 lu4Var = ht0Var.f;
            Object objO = ra3Var.O();
            lo8 lo8Var = wk1.a;
            if (objO == lo8Var) {
                objO = Boolean.valueOf(hs4Var.a());
                ra3Var.k0(objO);
            }
            Boolean bool = (Boolean) objO;
            boolean zBooleanValue = bool.booleanValue();
            Object objO2 = ra3Var.O();
            if (objO2 == lo8Var) {
                objO2 = j33.h(zBooleanValue ? i3 : 0, ra3Var);
            }
            gi5 gi5Var = (gi5) objO2;
            Object objO3 = ra3Var.O();
            if (objO3 == lo8Var) {
                objO3 = a5a.k(bool);
                ra3Var.k0(objO3);
            }
            oy4 oy4Var = (oy4) objO3;
            Integer numValueOf = Integer.valueOf(i3);
            boolean z = (i4 & 14) == 4;
            Object objO4 = ra3Var.O();
            rp1 rp1Var = null;
            if (z || objO4 == lo8Var) {
                num = numValueOf;
                q qVar = new q(hs4Var, oy4Var, gi5Var, rp1Var, 28);
                ra3Var.k0(qVar);
                objO4 = qVar;
            } else {
                num = numValueOf;
            }
            f79.c((n93) objO4, ra3Var, num);
            float f = a01Var.j;
            boolean z2 = f <= 0.0f;
            int i5 = (((Boolean) oy4Var.getValue()).booleanValue() || z2) ? i : 0;
            int iOrdinal = iu0Var.ordinal();
            if (iOrdinal != 38) {
                switch (iOrdinal) {
                    case 10:
                    case 11:
                        ra3Var2 = ra3Var;
                        ra3Var2.a0(1404604954);
                        s69.b(new v85(i5, iu0Var == iu0.e0 ? Integer.valueOf(R.drawable.ic_percentage_small_alt) : null, d.U), lu4Var, a01Var, null, ra3Var2, i4 & 896, 8);
                        ra3Var2.p(false);
                        break;
                    case 12:
                    case 13:
                        ra3Var.a0(592098474);
                        float fFloatValue = ((Number) wj.c(i5, u2a.f((!((Boolean) oy4Var.getValue()).booleanValue() || z2) ? 0 : (int) (700.0f / f), 0, new ca1(xu9.b(0.4f, 0.0f, 1.0f)), 2), ra3Var, 12).getValue()).floatValue() / 100.0f;
                        float f2 = 0.0f;
                        int i6 = a01Var.g;
                        if (iu0Var == iu0.g0) {
                            f2 = 90.0f;
                        }
                        za9.a(fFloatValue, i6, lu4Var, a01Var, null, f2, ra3Var, (i4 << 3) & 7168, 16);
                        ra3Var2 = ra3Var;
                        ra3Var2.p(false);
                        break;
                    default:
                        ra3Var.a0(593453143);
                        ra3Var.p(false);
                        ra3Var2 = ra3Var;
                        break;
                }
            } else {
                ra3Var.a0(1404597104);
                f9a.c(ht0Var, false, a01Var, taa.m(i), "100%", null, hs4Var, null, false, ra3Var, ((i4 >> 9) & 14) | 24624 | (i4 & 896) | ((i4 << 18) & 3670016), 416);
                ra3Var2 = ra3Var;
                ra3Var2.p(false);
            }
        } else {
            ra3Var2 = ra3Var;
            ra3Var2.U();
        }
        m16 m16VarT = ra3Var2.t();
        if (m16VarT != null) {
            m16VarT.d = new y91(hs4Var, i, a01Var, ht0Var, i2);
        }
    }

    public static final void c(final int i, final x25 x25Var, final z83 z83Var, ra3 ra3Var, int i2) {
        String strValueOf;
        x25Var.getClass();
        z83Var.getClass();
        ra3Var.c0(-1662247069);
        int i3 = i2 | (ra3Var.d(i) ? 4 : 2) | (ra3Var.d(x25Var.ordinal()) ? 32 : 16) | (ra3Var.h(z83Var) ? 256 : 128);
        if (ra3Var.R(i3 & 1, (i3 & 147) != 146)) {
            x25 x25Var2 = x25.U;
            boolean z = x25Var == x25Var2;
            final dt7 dt7Var = (dt7) ra3Var.j(xq7.f);
            float f = z ? 1.0f : 8.0f;
            int iE = e(i, x25Var);
            g77 g77Var = k21.h1;
            int iE2 = e(v90.a().f1, x25Var);
            if (z) {
                strValueOf = String.valueOf(iE);
            } else {
                float f2 = iE / f;
                strValueOf = f2 % 1.0f == 0.0f ? String.valueOf((int) f2) : String.format(Locale.getDefault(), "%.1f", Arrays.copyOf(new Object[]{Float.valueOf(f2)}, 1));
            }
            String str = strValueOf;
            int i4 = z ? R.string.net_speed_threshold_title : R.string.net_speed_threshold_title_mbyte;
            float f3 = iE / f;
            float f4 = iE2 / f;
            float f5 = 20.0f / f;
            float f6 = 100.0f / f;
            float f7 = (x25Var == x25Var2 ? 5 : 4) / f;
            boolean zC = ((i3 & 14) == 4) | ra3Var.c(f) | ((i3 & 112) == 32) | ra3Var.h(dt7Var) | ((i3 & 896) == 256);
            Object objO = ra3Var.O();
            if (zC || objO == wk1.a) {
                final float f8 = f;
                Object obj = new z83() { // from class: p21
                    @Override // defpackage.z83
                    public final Object n(Object obj2) {
                        int iE3 = m58.e((int) Math.rint(((Float) obj2).floatValue() * f8), x25Var);
                        if (iE3 != i) {
                            dt7Var.d();
                            z83Var.n(Integer.valueOf(iE3));
                        }
                        return mm7.a;
                    }
                };
                ra3Var.k0(obj);
                objO = obj;
            }
            e0a.d(null, i4, f3, f4, f5, f6, f7, str, (z83) objO, ra3Var, 0, 1);
        } else {
            ra3Var.U();
        }
        m16 m16VarT = ra3Var.t();
        if (m16VarT != null) {
            m16VarT.d = new xq(i, x25Var, z83Var, i2, 2);
        }
    }

    public static a69 d(int i) {
        if (i != 0) {
            return i != 1 ? new u86() : new lu1();
        }
        return new u86();
    }

    public static final int e(int i, x25 x25Var) {
        x25Var.getClass();
        float f = x25Var == x25.U ? 5 : 4;
        return xu9.c(((int) (((float) Math.rint((i - 20) / f)) * f)) + 20, 20, 100);
    }
}
