package defpackage;

import android.content.Context;
import com.pryshedko.mtisland.utils.shizuku.ShadeBlockUserService;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public abstract class k19 {
    public static final ij1 a = new ij1(-963546849, false, new mj1(24));
    public static kt3 b;

    public static final void a(final ev6 ev6Var, final long j, final long j2, final long j3, final float f, final int i, final float f2, z83 z83Var, final z83 z83Var2, final float f3, ra3 ra3Var, final int i2) {
        int i3;
        final z83 z83Var3;
        ra3 ra3Var2;
        int i4;
        zg5 zg5VarB;
        z83Var.getClass();
        z83Var2.getClass();
        ra3Var.c0(1193735198);
        if ((i2 & 6) == 0) {
            i3 = (ra3Var.d(ev6Var == null ? -1 : ev6Var.ordinal()) ? 4 : 2) | i2;
        } else {
            i3 = i2;
        }
        if ((i2 & 48) == 0) {
            i3 |= ra3Var.e(j) ? 32 : 16;
        }
        if ((i2 & 384) == 0) {
            i3 |= ra3Var.e(j2) ? 256 : 128;
        }
        if ((i2 & 3072) == 0) {
            i3 |= ra3Var.e(j3) ? 2048 : 1024;
        }
        if ((i2 & 24576) == 0) {
            i3 |= ra3Var.c(f) ? 16384 : 8192;
        }
        if ((196608 & i2) == 0) {
            i3 |= ra3Var.d(i) ? 131072 : ShadeBlockUserService.DISABLE_EXPAND;
        }
        if ((1572864 & i2) == 0) {
            i3 |= ra3Var.c(f2) ? 1048576 : 524288;
        }
        if ((i2 & 12582912) == 0) {
            i3 |= ra3Var.h(z83Var) ? 8388608 : 4194304;
        }
        if ((i2 & 100663296) == 0) {
            i3 |= ra3Var.h(z83Var2) ? 67108864 : 33554432;
        }
        if ((i2 & 805306368) == 0) {
            i3 |= ra3Var.c(f3) ? 536870912 : 268435456;
        }
        if (ra3Var.R(i3 & 1, (i3 & 306783379) != 306783378)) {
            dc2 dc2Var = (dc2) ra3Var.j(ol1.h);
            boolean z = ev6Var != ev6.V;
            Object objO = ra3Var.O();
            lo8 lo8Var = wk1.a;
            if (objO == lo8Var) {
                i4 = 0;
                objO = j33.h(0, ra3Var);
            } else {
                i4 = 0;
            }
            gi5 gi5Var = (gi5) objO;
            Object objO2 = ra3Var.O();
            if (objO2 == lo8Var) {
                objO2 = j33.h(i4, ra3Var);
            }
            final gi5 gi5Var2 = (gi5) objO2;
            Object objO3 = ra3Var.O();
            if (objO3 == lo8Var) {
                objO3 = a5a.k(Boolean.FALSE);
                ra3Var.k0(objO3);
            }
            oy4 oy4Var = (oy4) objO3;
            z83Var3 = z83Var;
            final boolean z2 = z;
            qz6 qz6VarB = wj.b(f2, u2a.e(1.0f, ((Boolean) oy4Var.getValue()).booleanValue() ? 10000.0f : 1500.0f, null, 4), null, ra3Var, (i3 >> 18) & 14, 28);
            ra3Var2 = ra3Var;
            if (i != -1) {
                ra3Var2.a0(423286299);
                zg5VarB = r89.b(i, ra3Var2, (i3 >> 15) & 14);
                ra3Var2.p(false);
            } else {
                ra3Var2.a0(237007327);
                ra3Var2.p(false);
                zg5VarB = null;
            }
            int i5 = i3 & 896;
            boolean z3 = i5 == 256;
            Object objO4 = ra3Var2.O();
            if (z3 || objO4 == lo8Var) {
                objO4 = new o40(5, j);
                ra3Var2.k0(objO4);
            }
            final o40 o40Var = (o40) objO4;
            float fA = z2 ? gi5Var2.a() : dc2Var.C(4.0f);
            final float fA2 = gi5Var2.a() / 2.0f;
            final float fA3 = gi5Var.a() - fA2;
            float f4 = fA3 - fA2;
            final float fFloatValue = (((Number) qz6VarB.getValue()).floatValue() * f4) + fA2;
            lu4 lu4VarC = nt6.c(nt6.e(iu4.b, f), 1.0f);
            Object objO5 = ra3Var2.O();
            if (objO5 == lo8Var) {
                objO5 = new z94(5, gi5Var, gi5Var2);
                ra3Var2.k0(objO5);
            }
            lu4 lu4VarC2 = ld9.c(lu4VarC, (z83) objO5);
            boolean z4 = (234881024 & i3) == 67108864;
            Object objO6 = ra3Var2.O();
            if (z4 || objO6 == lo8Var) {
                objO6 = new q54(oy4Var, z83Var2, 1);
                ra3Var2.k0(objO6);
            }
            z83 z83Var4 = (z83) objO6;
            boolean zC = ra3Var2.c(fA2) | ((29360128 & i3) == 8388608) | ra3Var2.c(fA3) | ra3Var2.c(f4);
            Object objO7 = ra3Var2.O();
            if (zC || objO7 == lo8Var) {
                objO7 = new iz4(fA2, z83Var3, fA3, f4);
                ra3Var2.k0(objO7);
            }
            z83 z83Var5 = (z83) objO7;
            lu4VarC2.getClass();
            z83Var5.getClass();
            he heVar = new he(2, z83Var5);
            mm7 mm7Var = mm7.a;
            lu4 lu4VarA = h67.a(h67.a(lu4VarC2, mm7Var, heVar), mm7Var, new yt1(z83Var4, z83Var5, 0));
            final zg5 zg5Var = zg5VarB;
            boolean zC2 = ra3Var2.c(fA2) | ((i3 & 7168) == 2048) | ra3Var2.c(fA3) | ra3Var2.c(fA) | (i5 == 256) | ra3Var2.c(fFloatValue) | ra3Var2.h(zg5Var) | ra3Var2.g(z2) | ((i3 & 1879048192) == 536870912) | ra3Var2.f(o40Var);
            Object objO8 = ra3Var2.O();
            if (zC2 || objO8 == lo8Var) {
                final float f5 = fA;
                z83 z83Var6 = new z83() { // from class: jz4
                    @Override // defpackage.z83
                    public final Object n(Object obj) {
                        float f6 = f3;
                        o40 o40Var2 = o40Var;
                        lj2 lj2Var = (lj2) obj;
                        lj2Var.getClass();
                        gi5 gi5Var3 = gi5Var2;
                        float fA4 = gi5Var3.a() / 2.0f;
                        float f7 = fA2;
                        lj2Var.r0(j3, (((long) Float.floatToRawIntBits(fA4)) & 4294967295L) | (((long) Float.floatToRawIntBits(f7)) << 32), (((long) Float.floatToRawIntBits(gi5Var3.a() / 2.0f)) & 4294967295L) | (((long) Float.floatToRawIntBits(fA3)) << 32), f5, (480 & 16) != 0 ? 0 : 1, (480 & 256) != 0 ? 3 : 0);
                        long jFloatToRawIntBits = (((long) Float.floatToRawIntBits(gi5Var3.a() / 2.0f)) & 4294967295L) | (((long) Float.floatToRawIntBits(f7)) << 32);
                        float fA5 = gi5Var3.a() / 2.0f;
                        float f8 = fFloatValue;
                        lj2Var.r0(j2, jFloatToRawIntBits, (((long) Float.floatToRawIntBits(f8)) << 32) | (((long) Float.floatToRawIntBits(fA5)) & 4294967295L), gi5Var3.a(), (480 & 16) != 0 ? 0 : 1, (480 & 256) != 0 ? 3 : 0);
                        zg5 zg5Var2 = zg5Var;
                        if (zg5Var2 != null) {
                            float fIntBitsToFloat = z2 ? f7 - (Float.intBitsToFloat((int) (zg5Var2.i() >> 32)) / 2.0f) : f8 - (Float.intBitsToFloat((int) (zg5Var2.i() >> 32)) / 2.0f);
                            float fA6 = (gi5Var3.a() - Float.intBitsToFloat((int) (zg5Var2.i() & 4294967295L))) / 2.0f;
                            long jI = zg5Var2.i();
                            long jFloatToRawIntBits2 = (((long) Float.floatToRawIntBits((Float.intBitsToFloat((int) (jI >> 32)) / 2.0f) + fIntBitsToFloat)) << 32) | (((long) Float.floatToRawIntBits((Float.intBitsToFloat((int) (jI & 4294967295L)) / 2.0f) + fA6)) & 4294967295L);
                            ic1 ic1VarJ = lj2Var.J();
                            long jY = ic1VarJ.y();
                            ic1VarJ.q().m();
                            try {
                                ((i36) ic1VarJ.V).R(f6, jFloatToRawIntBits2);
                                ((i36) lj2Var.J().V).U(fIntBitsToFloat, fA6);
                                try {
                                    zg5Var2.g(lj2Var, jI, 1.0f, o40Var2);
                                    ((i36) lj2Var.J().V).U(-fIntBitsToFloat, -fA6);
                                    uq1.r(ic1VarJ, jY);
                                } catch (Throwable th) {
                                    ((i36) lj2Var.J().V).U(-fIntBitsToFloat, -fA6);
                                    throw th;
                                }
                            } catch (Throwable th2) {
                                uq1.r(ic1VarJ, jY);
                                throw th2;
                            }
                        }
                        return mm7.a;
                    }
                };
                ra3Var2.k0(z83Var6);
                objO8 = z83Var6;
            }
            naa.a(lu4VarA, (z83) objO8, ra3Var2, 0);
        } else {
            z83Var3 = z83Var;
            ra3Var2 = ra3Var;
            ra3Var2.U();
        }
        m16 m16VarT = ra3Var2.t();
        if (m16VarT != null) {
            m16VarT.d = new n93() { // from class: kz4
                @Override // defpackage.n93
                public final Object k(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int iJ = hv9.j(i2 | 1);
                    k19.a(ev6Var, j, j2, j3, f, i, f2, z83Var3, z83Var2, f3, (ra3) obj, iJ);
                    return mm7.a;
                }
            };
        }
    }

    public static long b(Context context, int i) {
        return hw4.b(context.getResources().getColor(i, context.getTheme()));
    }

    public static final kt3 c() {
        kt3 kt3Var = b;
        if (kt3Var != null) {
            return kt3Var;
        }
        jt3 jt3Var = new jt3("Rounded.Visibility", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 96);
        int i = as7.a;
        ex6 ex6Var = new ex6(ef1.b);
        bj5 bj5VarI = j33.i(12.0f, 4.0f);
        bj5VarI.d(7.0f, 4.0f, 2.73f, 7.11f, 1.0f, 11.5f);
        bj5VarI.d(2.73f, 15.89f, 7.0f, 19.0f, 12.0f, 19.0f);
        bj5VarI.m(9.27f, -3.11f, 11.0f, -7.5f);
        bj5VarI.d(21.27f, 7.11f, 17.0f, 4.0f, 12.0f, 4.0f);
        bj5VarI.c();
        bj5VarI.j(12.0f, 16.5f);
        bj5VarI.e(-2.76f, 0.0f, -5.0f, -2.24f, -5.0f, -5.0f);
        bj5VarI.m(2.24f, -5.0f, 5.0f, -5.0f);
        bj5VarI.m(5.0f, 2.24f, 5.0f, 5.0f);
        bj5VarI.m(-2.24f, 5.0f, -5.0f, 5.0f);
        bj5VarI.c();
        bj5VarI.j(12.0f, 8.5f);
        bj5VarI.e(-1.66f, 0.0f, -3.0f, 1.34f, -3.0f, 3.0f);
        bj5VarI.m(1.34f, 3.0f, 3.0f, 3.0f);
        bj5VarI.m(3.0f, -1.34f, 3.0f, -3.0f);
        bj5VarI.m(-1.34f, -3.0f, -3.0f, -3.0f);
        bj5VarI.c();
        jt3.a(jt3Var, bj5VarI.a, 0, ex6Var);
        kt3 kt3VarB = jt3Var.b();
        b = kt3VarB;
        return kt3VarB;
    }
}
