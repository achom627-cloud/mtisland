package defpackage;

import android.content.res.Resources;
import java.util.Arrays;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public abstract class p6a {
    public static kt3 a;

    public static final kt3 a() {
        kt3 kt3Var = a;
        if (kt3Var != null) {
            return kt3Var;
        }
        jt3 jt3Var = new jt3("Rounded.Bluetooth", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 96);
        int i = as7.a;
        ex6 ex6Var = new ex6(ef1.b);
        bj5 bj5VarW = j33.w(17.0f, 7.0f, -4.29f, -4.29f);
        bj5VarW.e(-0.63f, -0.63f, -1.71f, -0.19f, -1.71f, 0.7f);
        bj5VarW.o(6.18f);
        bj5VarW.h(7.11f, 5.7f);
        bj5VarW.e(-0.39f, -0.39f, -1.02f, -0.39f, -1.41f, 0.0f);
        bj5VarW.e(-0.39f, 0.39f, -0.39f, 1.02f, 0.0f, 1.41f);
        bj5VarW.h(10.59f, 12.0f);
        bj5VarW.h(5.7f, 16.89f);
        bj5VarW.e(-0.39f, 0.39f, -0.39f, 1.02f, 0.0f, 1.41f);
        bj5VarW.e(0.39f, 0.39f, 1.02f, 0.39f, 1.41f, 0.0f);
        bj5VarW.h(11.0f, 14.41f);
        bj5VarW.o(6.18f);
        bj5VarW.e(0.0f, 0.89f, 1.08f, 1.34f, 1.71f, 0.71f);
        bj5VarW.h(17.0f, 17.0f);
        bj5VarW.e(0.39f, -0.39f, 0.39f, -1.02f, 0.0f, -1.41f);
        bj5VarW.h(13.41f, 12.0f);
        bj5VarW.h(17.0f, 8.42f);
        bj5VarW.e(0.39f, -0.39f, 0.39f, -1.03f, 0.0f, -1.42f);
        kq5.C(bj5VarW, 13.0f, 5.83f, 1.88f, 1.88f);
        hi0.A(bj5VarW, 13.0f, 9.59f, 13.0f, 5.83f);
        bj5VarW.j(14.88f, 16.29f);
        bj5VarW.h(13.0f, 18.17f);
        bj5VarW.o(-3.76f);
        bj5VarW.i(1.88f, 1.88f);
        bj5VarW.c();
        jt3.a(jt3Var, bj5VarW.a, 0, ex6Var);
        kt3 kt3VarB = jt3Var.b();
        a = kt3VarB;
        return kt3VarB;
    }

    public static final boolean b(float[] fArr, float[] fArr2) {
        if (fArr.length < 16 || fArr2.length < 16) {
            return false;
        }
        float f = fArr[0];
        float f2 = fArr[1];
        float f3 = fArr[2];
        float f4 = fArr[3];
        float f5 = fArr[4];
        float f6 = fArr[5];
        float f7 = fArr[6];
        float f8 = fArr[7];
        float f9 = fArr[8];
        float f10 = fArr[9];
        float f11 = fArr[10];
        float f12 = fArr[11];
        float f13 = fArr[12];
        float f14 = fArr[13];
        float f15 = fArr[14];
        float f16 = fArr[15];
        float f17 = (f * f6) - (f2 * f5);
        float f18 = (f * f7) - (f3 * f5);
        float f19 = (f * f8) - (f4 * f5);
        float f20 = (f2 * f7) - (f3 * f6);
        float f21 = (f2 * f8) - (f4 * f6);
        float f22 = (f3 * f8) - (f4 * f7);
        float f23 = (f9 * f14) - (f10 * f13);
        float f24 = (f9 * f15) - (f11 * f13);
        float f25 = (f9 * f16) - (f12 * f13);
        float f26 = (f10 * f15) - (f11 * f14);
        float f27 = (f10 * f16) - (f12 * f14);
        float f28 = (f11 * f16) - (f12 * f15);
        float f29 = (f22 * f23) + (((f20 * f25) + ((f19 * f26) + ((f17 * f28) - (f18 * f27)))) - (f21 * f24));
        if (f29 != 0.0f) {
            float f30 = 1.0f / f29;
            fArr2[0] = uq1.z(f8, f26, (f6 * f28) - (f7 * f27), f30);
            fArr2[1] = j33.a(f4, f26, (f3 * f27) + ((-f2) * f28), f30);
            fArr2[2] = uq1.z(f16, f20, (f14 * f22) - (f15 * f21), f30);
            fArr2[3] = j33.a(f12, f20, (f11 * f21) + ((-f10) * f22), f30);
            float f31 = -f5;
            fArr2[4] = j33.a(f8, f24, (f7 * f25) + (f31 * f28), f30);
            fArr2[5] = uq1.z(f4, f24, (f28 * f) - (f3 * f25), f30);
            float f32 = -f13;
            fArr2[6] = j33.a(f16, f18, (f15 * f19) + (f32 * f22), f30);
            fArr2[7] = uq1.z(f12, f18, (f9 * f22) - (f11 * f19), f30);
            fArr2[8] = uq1.z(f8, f23, (f5 * f27) - (f6 * f25), f30);
            fArr2[9] = j33.a(f4, f23, (f25 * f2) + ((-f) * f27), f30);
            fArr2[10] = uq1.z(f16, f17, (f13 * f21) - (f14 * f19), f30);
            fArr2[11] = j33.a(f12, f17, (f19 * f10) + ((-f9) * f21), f30);
            fArr2[12] = j33.a(f7, f23, (f6 * f24) + (f31 * f26), f30);
            fArr2[13] = uq1.z(f3, f23, (f * f26) - (f2 * f24), f30);
            fArr2[14] = j33.a(f15, f17, (f14 * f18) + (f32 * f20), f30);
            fArr2[15] = uq1.z(f11, f17, (f9 * f20) - (f10 * f18), f30);
        }
        return !(f29 == 0.0f);
    }

    public static final String c(int i, ra3 ra3Var) {
        return ((Resources) ra3Var.j(id.c)).getString(i);
    }

    public static final String d(int i, Object[] objArr, ra3 ra3Var) {
        return ((Resources) ra3Var.j(id.c)).getString(i, Arrays.copyOf(objArr, objArr.length));
    }
}
