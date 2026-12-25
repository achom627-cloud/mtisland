package defpackage;

import android.os.Parcelable;
import java.io.Serializable;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public abstract class n19 {
    public static final ij1 a = new ij1(389712761, false, new lj1(21));
    public static kt3 b;

    public static ig1 a(ig1 ig1Var) {
        i86 i86Var = i86.Y;
        if (b19.a(ig1Var.b, 12884901888L)) {
            d76 d76Var = (d76) ig1Var;
            dx7 dx7Var = d76Var.d;
            dx7 dx7Var2 = c99.b;
            if (!c(dx7Var, dx7Var2)) {
                return new d76(d76Var.a, d76Var.h, dx7Var2, g(b((float[]) i86Var.V, dx7Var.a(), dx7Var2.a()), d76Var.i), d76Var.k, d76Var.n, d76Var.e, d76Var.f, d76Var.g, -1);
            }
        }
        return ig1Var;
    }

    public static final float[] b(float[] fArr, float[] fArr2, float[] fArr3) {
        h(fArr, fArr2);
        h(fArr, fArr3);
        float[] fArr4 = {fArr3[0] / fArr2[0], fArr3[1] / fArr2[1], fArr3[2] / fArr2[2]};
        float[] fArrF = f(fArr);
        float f = fArr4[0];
        float f2 = fArr[0] * f;
        float f3 = fArr4[1];
        float f4 = fArr[1] * f3;
        float f5 = fArr4[2];
        return g(fArrF, new float[]{f2, f4, fArr[2] * f5, fArr[3] * f, fArr[4] * f3, fArr[5] * f5, f * fArr[6], f3 * fArr[7], f5 * fArr[8]});
    }

    public static final boolean c(dx7 dx7Var, dx7 dx7Var2) {
        if (dx7Var == dx7Var2) {
            return true;
        }
        return Math.abs(dx7Var.a - dx7Var2.a) < 0.001f && Math.abs(dx7Var.b - dx7Var2.b) < 0.001f;
    }

    public static final bn1 d(ig1 ig1Var, ig1 ig1Var2) {
        if (ig1Var == ig1Var2) {
            return new zm1(ig1Var, ig1Var, 1);
        }
        return (b19.a(ig1Var.b, 12884901888L) && b19.a(ig1Var2.b, 12884901888L)) ? new an1((d76) ig1Var, (d76) ig1Var2) : new bn1(ig1Var, ig1Var2, 0);
    }

    public static final kt3 e() {
        kt3 kt3Var = b;
        if (kt3Var != null) {
            return kt3Var;
        }
        jt3 jt3Var = new jt3("Outlined.Visibility", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 96);
        int i = as7.a;
        ex6 ex6Var = new ex6(ef1.b);
        bj5 bj5VarI = j33.i(12.0f, 6.0f);
        bj5VarI.e(3.79f, 0.0f, 7.17f, 2.13f, 8.82f, 5.5f);
        bj5VarI.d(19.17f, 14.87f, 15.79f, 17.0f, 12.0f, 17.0f);
        bj5VarI.m(-7.17f, -2.13f, -8.82f, -5.5f);
        bj5VarI.d(4.83f, 8.13f, 8.21f, 6.0f, 12.0f, 6.0f);
        bj5VarI.k(0.0f, -2.0f);
        bj5VarI.d(7.0f, 4.0f, 2.73f, 7.11f, 1.0f, 11.5f);
        bj5VarI.d(2.73f, 15.89f, 7.0f, 19.0f, 12.0f, 19.0f);
        bj5VarI.m(9.27f, -3.11f, 11.0f, -7.5f);
        bj5VarI.d(21.27f, 7.11f, 17.0f, 4.0f, 12.0f, 4.0f);
        bj5VarI.c();
        bj5VarI.j(12.0f, 9.0f);
        bj5VarI.e(1.38f, 0.0f, 2.5f, 1.12f, 2.5f, 2.5f);
        bj5VarI.l(13.38f, 14.0f, 12.0f, 14.0f);
        bj5VarI.m(-2.5f, -1.12f, -2.5f, -2.5f);
        bj5VarI.l(10.62f, 9.0f, 12.0f, 9.0f);
        bj5VarI.k(0.0f, -2.0f);
        bj5VarI.e(-2.48f, 0.0f, -4.5f, 2.02f, -4.5f, 4.5f);
        bj5VarI.l(9.52f, 16.0f, 12.0f, 16.0f);
        bj5VarI.m(4.5f, -2.02f, 4.5f, -4.5f);
        bj5VarI.l(14.48f, 7.0f, 12.0f, 7.0f);
        bj5VarI.c();
        jt3.a(jt3Var, bj5VarI.a, 0, ex6Var);
        kt3 kt3VarB = jt3Var.b();
        b = kt3VarB;
        return kt3VarB;
    }

    public static final float[] f(float[] fArr) {
        float f = fArr[0];
        float f2 = fArr[3];
        float f3 = fArr[6];
        float f4 = fArr[1];
        float f5 = fArr[4];
        float f6 = fArr[7];
        float f7 = fArr[2];
        float f8 = fArr[5];
        float f9 = fArr[8];
        float f10 = (f5 * f9) - (f6 * f8);
        float f11 = (f6 * f7) - (f4 * f9);
        float f12 = (f4 * f8) - (f5 * f7);
        float f13 = (f3 * f12) + (f2 * f11) + (f * f10);
        float[] fArr2 = new float[fArr.length];
        fArr2[0] = f10 / f13;
        fArr2[1] = f11 / f13;
        fArr2[2] = f12 / f13;
        fArr2[3] = ((f3 * f8) - (f2 * f9)) / f13;
        fArr2[4] = ((f9 * f) - (f3 * f7)) / f13;
        fArr2[5] = ((f7 * f2) - (f8 * f)) / f13;
        fArr2[6] = ((f2 * f6) - (f3 * f5)) / f13;
        fArr2[7] = ((f3 * f4) - (f6 * f)) / f13;
        fArr2[8] = ((f * f5) - (f2 * f4)) / f13;
        return fArr2;
    }

    public static final float[] g(float[] fArr, float[] fArr2) {
        float[] fArr3 = new float[9];
        if (fArr.length < 9 || fArr2.length < 9) {
            return fArr3;
        }
        float f = fArr[0] * fArr2[0];
        float f2 = fArr[3];
        float f3 = fArr2[1];
        float f4 = fArr[6];
        float f5 = fArr2[2];
        fArr3[0] = (f4 * f5) + (f2 * f3) + f;
        float f6 = fArr[1];
        float f7 = fArr2[0];
        float f8 = fArr[4];
        float f9 = fArr[7];
        float f10 = f9 * f5;
        fArr3[1] = f10 + (f3 * f8) + (f6 * f7);
        float f11 = fArr[2] * f7;
        float f12 = fArr[5];
        float f13 = (fArr2[1] * f12) + f11;
        float f14 = fArr[8];
        fArr3[2] = (f5 * f14) + f13;
        float f15 = fArr[0];
        float f16 = fArr2[3] * f15;
        float f17 = fArr2[4];
        float f18 = (f2 * f17) + f16;
        float f19 = fArr2[5];
        fArr3[3] = (f4 * f19) + f18;
        float f20 = fArr[1];
        float f21 = fArr2[3];
        float f22 = f8 * f17;
        fArr3[4] = (f9 * f19) + f22 + (f20 * f21);
        float f23 = fArr[2];
        float f24 = f19 * f14;
        fArr3[5] = f24 + (f12 * fArr2[4]) + (f21 * f23);
        float f25 = f15 * fArr2[6];
        float f26 = fArr[3];
        float f27 = fArr2[7];
        float f28 = (f26 * f27) + f25;
        float f29 = fArr2[8];
        fArr3[6] = (f4 * f29) + f28;
        float f30 = fArr2[6];
        float f31 = f9 * f29;
        fArr3[7] = f31 + (fArr[4] * f27) + (f20 * f30);
        float f32 = f14 * f29;
        fArr3[8] = f32 + (fArr[5] * fArr2[7]) + (f23 * f30);
        return fArr3;
    }

    public static final float[] h(float[] fArr, float[] fArr2) {
        if (fArr.length < 9 || fArr2.length < 3) {
            return fArr2;
        }
        float f = fArr2[0];
        float f2 = fArr2[1];
        float f3 = fArr2[2];
        fArr2[0] = (fArr[6] * f3) + (fArr[3] * f2) + (fArr[0] * f);
        fArr2[1] = (fArr[7] * f3) + (fArr[4] * f2) + (fArr[1] * f);
        fArr2[2] = (fArr[8] * f3) + (fArr[5] * f2) + (fArr[2] * f);
        return fArr2;
    }

    /* JADX WARN: Code duplicated, block: B:46:0x009a  */
    /* JADX WARN: Code duplicated, block: B:48:0x00a4  */
    /* JADX WARN: Code duplicated, block: B:50:0x00b7  */
    /* JADX WARN: Code duplicated, block: B:51:0x00c8  */
    /* JADX WARN: Code duplicated, block: B:53:0x00cc  */
    /* JADX WARN: Code duplicated, block: B:54:0x00d6  */
    /* JADX WARN: Code duplicated, block: B:56:0x00da  */
    /* JADX WARN: Code duplicated, block: B:57:0x00e4  */
    public static final qz4 i(String str, z83 z83Var) {
        f15 e15Var;
        Class<?> componentType;
        tz4 tz4Var = new tz4();
        z83Var.n(tz4Var);
        x8a x8aVar = tz4Var.a;
        f15 f15Var = (f15) x8aVar.W;
        if (f15Var == null) {
            Object obj = x8aVar.X;
            if (obj instanceof Integer) {
                e15Var = f15.a;
            } else if (obj instanceof int[]) {
                e15Var = f15.b;
            } else if (obj instanceof Long) {
                e15Var = f15.c;
            } else if (obj instanceof long[]) {
                e15Var = f15.d;
            } else if (obj instanceof Float) {
                e15Var = f15.e;
            } else if (obj instanceof float[]) {
                e15Var = f15.f;
            } else if (obj instanceof Boolean) {
                e15Var = f15.g;
            } else if (obj instanceof boolean[]) {
                e15Var = f15.h;
            } else {
                e15Var = ((obj instanceof String) || obj == null) ? f15.i : null;
            }
            if (e15Var != null) {
                f15Var = e15Var;
            } else if ((obj instanceof Object[]) && (((Object[]) obj) instanceof String[])) {
                f15Var = f15.j;
            } else {
                obj.getClass();
                if (obj.getClass().isArray()) {
                    Class<?> componentType2 = obj.getClass().getComponentType();
                    componentType2.getClass();
                    if (Parcelable.class.isAssignableFrom(componentType2)) {
                        Class<?> componentType3 = obj.getClass().getComponentType();
                        componentType3.getClass();
                        e15Var = new b15(componentType3);
                    } else if (obj.getClass().isArray()) {
                        componentType = obj.getClass().getComponentType();
                        componentType.getClass();
                        if (Serializable.class.isAssignableFrom(componentType)) {
                            Class<?> componentType4 = obj.getClass().getComponentType();
                            componentType4.getClass();
                            e15Var = new d15(componentType4);
                        } else if (obj instanceof Parcelable) {
                            e15Var = new c15(obj.getClass());
                        } else if (obj instanceof Enum) {
                            e15Var = new a15(obj.getClass());
                        } else {
                            e15Var = new e15(obj.getClass());
                        }
                    } else if (obj instanceof Parcelable) {
                        e15Var = new c15(obj.getClass());
                    } else if (obj instanceof Enum) {
                        e15Var = new a15(obj.getClass());
                    } else {
                        e15Var = new e15(obj.getClass());
                    }
                } else if (obj.getClass().isArray()) {
                    componentType = obj.getClass().getComponentType();
                    componentType.getClass();
                    if (Serializable.class.isAssignableFrom(componentType)) {
                        Class<?> componentType5 = obj.getClass().getComponentType();
                        componentType5.getClass();
                        e15Var = new d15(componentType5);
                    } else if (obj instanceof Parcelable) {
                        e15Var = new c15(obj.getClass());
                    } else if (obj instanceof Enum) {
                        e15Var = new a15(obj.getClass());
                    } else {
                        e15Var = new e15(obj.getClass());
                    }
                } else if (obj instanceof Parcelable) {
                    e15Var = new c15(obj.getClass());
                } else if (obj instanceof Enum) {
                    e15Var = new a15(obj.getClass());
                } else {
                    e15Var = new e15(obj.getClass());
                }
                f15Var = e15Var;
            }
        }
        return new qz4(str, new sz4(f15Var, x8aVar.X, x8aVar.V));
    }
}
