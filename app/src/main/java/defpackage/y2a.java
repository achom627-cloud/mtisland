package defpackage;

import android.content.Context;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public abstract class y2a {
    public static final void a(boolean z, z83 z83Var, ra3 ra3Var, int i) {
        int i2;
        z83Var.getClass();
        ra3Var.c0(989751828);
        int i3 = 4;
        if ((i & 6) == 0) {
            i2 = (ra3Var.g(z) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= ra3Var.h(z83Var) ? 32 : 16;
        }
        if (ra3Var.R(i2 & 1, (i2 & 19) != 18)) {
            dt7 dt7Var = (dt7) ra3Var.j(xq7.f);
            boolean zH = ((i2 & 112) == 32) | ra3Var.h(dt7Var);
            int i4 = i2 & 14;
            boolean z2 = zH | (i4 == 4);
            Object objO = ra3Var.O();
            Object obj = wk1.a;
            if (z2 || objO == obj) {
                objO = new wi3(dt7Var, z83Var, z, 0);
                ra3Var.k0(objO);
            }
            z83 z83Var2 = (z83) objO;
            lu4 lu4VarP = nt6.p(iu4.b, 3);
            boolean zH2 = ra3Var.h(dt7Var);
            Object objO2 = ra3Var.O();
            if (zH2 || objO2 == obj) {
                objO2 = new a51(dt7Var, 13);
                ra3Var.k0(objO2);
            }
            et9.a(z, z83Var2, x79.k(lu4VarP, (x83) objO2), i29.c(-1852058800, new io2(i3, z), ra3Var), false, null, ra3Var, i4 | 3072);
        } else {
            ra3Var.U();
        }
        m16 m16VarT = ra3Var.t();
        if (m16VarT != null) {
            m16VarT.d = new xi3(i, z83Var, z);
        }
    }

    public static final void b(final Context context, final z83 z83Var, ra3 ra3Var, int i) {
        context.getClass();
        z83Var.getClass();
        ra3Var.c0(778522866);
        int i2 = (ra3Var.h(context) ? 4 : 2) | i;
        final int i3 = 1;
        final int i4 = 0;
        if (ra3Var.R(i2 & 1, (i2 & 19) != 18)) {
            boolean zH = ra3Var.h(context);
            Object objO = ra3Var.O();
            lo8 lo8Var = wk1.a;
            if (zH || objO == lo8Var) {
                objO = new x83() { // from class: qn
                    @Override // defpackage.x83
                    public final Object c() {
                        int i5 = i4;
                        mm7 mm7Var = mm7.a;
                        Context context2 = context;
                        z83 z83Var2 = z83Var;
                        switch (i5) {
                            case 0:
                                i07 i07Var = xq7.a;
                                context2.getClass();
                                z83Var2.n(Boolean.valueOf(!xq7.F(context2)));
                                break;
                            default:
                                i07 i07Var2 = xq7.a;
                                context2.getClass();
                                z83Var2.n(Boolean.valueOf(!xq7.F(context2)));
                                break;
                        }
                        return mm7Var;
                    }
                };
                ra3Var.k0(objO);
            }
            xq7.c((x83) objO, ra3Var, 0);
            float f = gn1.a;
            boolean zH2 = ra3Var.h(context);
            Object objO2 = ra3Var.O();
            if (zH2 || objO2 == lo8Var) {
                objO2 = new x83() { // from class: qn
                    @Override // defpackage.x83
                    public final Object c() {
                        int i5 = i3;
                        mm7 mm7Var = mm7.a;
                        Context context2 = context;
                        z83 z83Var2 = z83Var;
                        switch (i5) {
                            case 0:
                                i07 i07Var = xq7.a;
                                context2.getClass();
                                z83Var2.n(Boolean.valueOf(!xq7.F(context2)));
                                break;
                            default:
                                i07 i07Var2 = xq7.a;
                                context2.getClass();
                                z83Var2.n(Boolean.valueOf(!xq7.F(context2)));
                                break;
                        }
                        return mm7Var;
                    }
                };
                ra3Var.k0(objO2);
            }
            xq7.a((x83) objO2, ra3Var, 0);
        } else {
            ra3Var.U();
        }
        m16 m16VarT = ra3Var.t();
        if (m16VarT != null) {
            m16VarT.d = new ud0(i, context, z83Var, 21);
        }
    }

    public static final io6 c(io6 io6Var, io6 io6Var2, float f) {
        long jH = hw4.h(io6Var.a, io6Var2.a, f);
        long j = io6Var.b;
        long j2 = io6Var2.b;
        float fE = q58.e(Float.intBitsToFloat((int) (j >> 32)), Float.intBitsToFloat((int) (j2 >> 32)), f);
        float fE2 = q58.e(Float.intBitsToFloat((int) (j & 4294967295L)), Float.intBitsToFloat((int) (j2 & 4294967295L)), f);
        return new io6(jH, (((long) Float.floatToRawIntBits(fE)) << 32) | (((long) Float.floatToRawIntBits(fE2)) & 4294967295L), q58.e(io6Var.c, io6Var2.c, f));
    }
}
