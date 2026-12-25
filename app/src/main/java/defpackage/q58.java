package defpackage;

import android.content.Context;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public abstract class q58 {
    public static kt3 a;
    public static kt3 b;

    public static final void a(b8 b8Var, ra3 ra3Var, int i) {
        b8 b8Var2 = b8Var;
        b8Var2.getClass();
        ra3Var.c0(2092963359);
        int i2 = (ra3Var.h(b8Var2) ? 4 : 2) | i;
        if (ra3Var.R(i2 & 1, (i2 & 3) != 2)) {
            oy4 oy4VarC = a5a.c(b8Var2.p, ra3Var);
            Context context = (Context) ra3Var.j(id.b);
            oy4 oy4VarC2 = a5a.c(b8Var2.l, ra3Var);
            oy4 oy4VarC3 = a5a.c(b8Var2.o, ra3Var);
            Object objO = ra3Var.O();
            Object obj = wk1.a;
            if (objO == obj) {
                objO = Boolean.valueOf(aa9.d(context));
                ra3Var.k0(objO);
            }
            boolean zBooleanValue = ((Boolean) objO).booleanValue();
            pg1 pg1Var = (pg1) ra3Var.j(xq7.a);
            int i3 = i2 & 14;
            boolean zH = (i3 == 4 || ra3Var.h(b8Var2)) | ra3Var.h(context) | ra3Var.f(oy4VarC);
            Object objO2 = ra3Var.O();
            if (zH || objO2 == obj) {
                Object s7Var = new s7(context, zBooleanValue, b8Var2, oy4VarC, 5);
                b8Var2 = b8Var2;
                ra3Var.k0(s7Var);
                objO2 = s7Var;
            }
            xq7.c((x83) objO2, ra3Var, 0);
            xz2 xz2Var = nt6.c;
            float f = gn1.a;
            ij1 ij1VarC = i29.c(-804477767, new e8(13, b8Var2, oy4VarC3, oy4VarC), ra3Var);
            boolean zF = ra3Var.f(oy4VarC2) | ra3Var.f(oy4VarC) | ra3Var.h(pg1Var) | (i3 == 4 || ra3Var.h(b8Var2));
            Object objO3 = ra3Var.O();
            if (zF || objO3 == obj) {
                Object n7Var = new n7(pg1Var, (u10) b8Var2, oy4VarC2, oy4VarC, 7);
                ra3Var.k0(n7Var);
                objO3 = n7Var;
            }
            gf5.c(xz2Var, po8.a, ij1VarC, (z83) objO3, false, null, null, null, ra3Var, 3462, 480);
        } else {
            b8Var2 = b8Var2;
            ra3Var.U();
        }
        m16 m16VarT = ra3Var.t();
        if (m16VarT != null) {
            m16VarT.d = new a8(b8Var2, i, 6);
        }
    }

    public static final float b(float f) {
        float fIntBitsToFloat = Float.intBitsToFloat(((int) ((((long) Float.floatToRawIntBits(f)) & 8589934591L) / 3)) + 709952852);
        float f2 = fIntBitsToFloat - ((fIntBitsToFloat - (f / (fIntBitsToFloat * fIntBitsToFloat))) * 0.33333334f);
        return f2 - ((f2 - (f / (f2 * f2))) * 0.33333334f);
    }

    public static final kt3 c() {
        kt3 kt3Var = a;
        if (kt3Var != null) {
            return kt3Var;
        }
        jt3 jt3Var = new jt3("AutoMirrored.Rounded.Chat", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, true, 96);
        int i = as7.a;
        ex6 ex6Var = new ex6(ef1.b);
        bj5 bj5VarK = j33.k(20.0f, 2.0f, 4.0f, 2.0f);
        bj5VarK.e(-1.1f, 0.0f, -1.99f, 0.9f, -1.99f, 2.0f);
        bj5VarK.h(2.0f, 22.0f);
        bj5VarK.i(4.0f, -4.0f);
        bj5VarK.g(14.0f);
        bj5VarK.e(1.1f, 0.0f, 2.0f, -0.9f, 2.0f, -2.0f);
        bj5VarK.h(22.0f, 4.0f);
        bj5VarK.e(0.0f, -1.1f, -0.9f, -2.0f, -2.0f, -2.0f);
        hi0.t(bj5VarK, 7.0f, 9.0f, 10.0f);
        bj5VarK.e(0.55f, 0.0f, 1.0f, 0.45f, 1.0f, 1.0f);
        bj5VarK.m(-0.45f, 1.0f, -1.0f, 1.0f);
        bj5VarK.h(7.0f, 11.0f);
        bj5VarK.e(-0.55f, 0.0f, -1.0f, -0.45f, -1.0f, -1.0f);
        bj5VarK.m(0.45f, -1.0f, 1.0f, -1.0f);
        hi0.y(bj5VarK, 13.0f, 14.0f, 7.0f, 14.0f);
        bj5VarK.e(-0.55f, 0.0f, -1.0f, -0.45f, -1.0f, -1.0f);
        bj5VarK.m(0.45f, -1.0f, 1.0f, -1.0f);
        bj5VarK.g(6.0f);
        bj5VarK.e(0.55f, 0.0f, 1.0f, 0.45f, 1.0f, 1.0f);
        bj5VarK.m(-0.45f, 1.0f, -1.0f, 1.0f);
        hi0.y(bj5VarK, 17.0f, 8.0f, 7.0f, 8.0f);
        bj5VarK.e(-0.55f, 0.0f, -1.0f, -0.45f, -1.0f, -1.0f);
        bj5VarK.m(0.45f, -1.0f, 1.0f, -1.0f);
        bj5VarK.g(10.0f);
        bj5VarK.e(0.55f, 0.0f, 1.0f, 0.45f, 1.0f, 1.0f);
        bj5VarK.m(-0.45f, 1.0f, -1.0f, 1.0f);
        bj5VarK.c();
        jt3.a(jt3Var, bj5VarK.a, 0, ex6Var);
        kt3 kt3VarB = jt3Var.b();
        a = kt3VarB;
        return kt3VarB;
    }

    public static final kt3 d() {
        kt3 kt3Var = b;
        if (kt3Var != null) {
            return kt3Var;
        }
        jt3 jt3Var = new jt3("Outlined.UpdateDisabled", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 96);
        int i = as7.a;
        ex6 ex6Var = new ex6(ef1.b);
        bj5 bj5VarI = j33.i(20.94f, 13.0f);
        bj5VarI.e(-0.15f, 1.38f, -0.62f, 2.67f, -1.33f, 3.79f);
        bj5VarI.i(-1.47f, -1.47f);
        bj5VarI.e(0.38f, -0.71f, 0.65f, -1.49f, 0.77f, -2.32f);
        bj5VarI.f(20.94f);
        bj5VarI.c();
        bj5VarI.j(8.67f, 5.84f);
        bj5VarI.d(9.66f, 5.31f, 10.8f, 5.0f, 12.0f, 5.0f);
        bj5VarI.e(2.37f, 0.0f, 4.47f, 1.19f, 5.74f, 3.0f);
        bj5VarI.f(15.0f);
        bj5VarI.o(2.0f);
        bj5VarI.g(6.0f);
        bj5VarI.n(4.0f);
        bj5VarI.g(-2.0f);
        bj5VarI.o(2.36f);
        bj5VarI.d(17.35f, 4.32f, 14.83f, 3.0f, 12.0f, 3.0f);
        bj5VarI.e(-1.76f, 0.0f, -3.4f, 0.51f, -4.78f, 1.39f);
        hi0.z(bj5VarI, 8.67f, 5.84f, 11.0f, 7.0f);
        bj5VarI.o(1.17f);
        bj5VarI.i(2.0f, 2.0f);
        bj5VarI.n(7.0f);
        bj5VarI.f(11.0f);
        bj5VarI.c();
        bj5VarI.j(19.78f, 22.61f);
        bj5VarI.i(-3.0f, -3.0f);
        bj5VarI.d(15.39f, 20.48f, 13.76f, 21.0f, 12.0f, 21.0f);
        bj5VarI.e(-4.97f, 0.0f, -9.0f, -4.03f, -9.0f, -9.0f);
        bj5VarI.e(0.0f, -1.76f, 0.51f, -3.4f, 1.39f, -4.78f);
        bj5VarI.h(1.39f, 4.22f);
        bj5VarI.i(1.41f, -1.41f);
        j33.x(bj5VarI, 18.38f, 18.38f, 19.78f, 22.61f);
        bj5VarI.j(15.32f, 18.15f);
        bj5VarI.h(5.84f, 8.67f);
        bj5VarI.d(5.31f, 9.66f, 5.0f, 10.8f, 5.0f, 12.0f);
        bj5VarI.e(0.0f, 3.86f, 3.14f, 7.0f, 7.0f, 7.0f);
        bj5VarI.d(13.2f, 19.0f, 14.34f, 18.69f, 15.32f, 18.15f);
        bj5VarI.c();
        jt3.a(jt3Var, bj5VarI.a, 0, ex6Var);
        kt3 kt3VarB = jt3Var.b();
        b = kt3VarB;
        return kt3VarB;
    }

    public static final float e(float f, float f2, float f3) {
        return (f3 * f2) + ((1.0f - f3) * f);
    }

    public static final int f(float f, int i, int i2) {
        return i + ((int) Math.round(((double) (i2 - i)) * ((double) f)));
    }
}
