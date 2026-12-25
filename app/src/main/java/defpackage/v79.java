package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public abstract class v79 {
    public static final sd2 a = new sd2(23);

    public static final void a(final lu4 lu4Var, final float f, final float f2, final float f3, final z83 z83Var, ra3 ra3Var, final int i) {
        int i2;
        float f4;
        lu4Var.getClass();
        z83Var.getClass();
        ra3Var.c0(-1174827885);
        if ((i & 6) == 0) {
            i2 = (ra3Var.f(lu4Var) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= ra3Var.c(f) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= ra3Var.c(f2) ? 256 : 128;
        }
        if ((i & 3072) == 0) {
            f4 = f3;
            i2 |= ra3Var.c(f4) ? 2048 : 1024;
        } else {
            f4 = f3;
        }
        if ((i & 24576) == 0) {
            i2 |= ra3Var.h(z83Var) ? 16384 : 8192;
        }
        if (ra3Var.R(i2 & 1, (i2 & 9363) != 9362)) {
            dt7 dt7Var = (dt7) ra3Var.j(xq7.f);
            Float fValueOf = Float.valueOf(f4);
            if (Math.abs(f4) > Float.MAX_VALUE) {
                fValueOf = null;
            }
            float fB = fValueOf != null ? xu9.b(fValueOf.floatValue(), f, f2) : f;
            boolean zH = ra3Var.h(dt7Var);
            Object objO = ra3Var.O();
            Object obj = wk1.a;
            if (zH || objO == obj) {
                objO = new a51(dt7Var, 3);
                ra3Var.k0(objO);
            }
            lu4 lu4VarK = ze9.k(x79.k(lu4Var, (x83) objO), 14.0f, 0.0f, 2);
            float f5 = fB;
            be1 be1Var = new be1(f, f2);
            boolean z = (i2 & 57344) == 16384;
            Object objO2 = ra3Var.O();
            if (z || objO2 == obj) {
                objO2 = new u4(18, z83Var);
                ra3Var.k0(objO2);
            }
            ru6.a(f5, (z83) objO2, lu4VarK, false, be1Var, 0, null, null, ra3Var, 0, 488);
        } else {
            ra3Var.U();
        }
        m16 m16VarT = ra3Var.t();
        if (m16VarT != null) {
            m16VarT.d = new n93() { // from class: gt1
                @Override // defpackage.n93
                public final Object k(Object obj2, Object obj3) {
                    ((Integer) obj3).intValue();
                    v79.a(lu4Var, f, f2, f3, z83Var, (ra3) obj2, hv9.j(i | 1));
                    return mm7.a;
                }
            };
        }
    }

    public static final rf2 b(t13 t13Var, z83 z83Var) {
        if (t13Var instanceof rf2) {
            rf2 rf2Var = (rf2) t13Var;
            if (rf2Var.V == z83Var) {
                return rf2Var;
            }
        }
        return new rf2(t13Var, z83Var);
    }
}
