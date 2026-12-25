package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public abstract class bz9 {
    public static kt3 a;

    /* JADX WARN: Code duplicated, block: B:11:0x001c  */
    public static final float a(sl5 sl5Var, boolean z, gl3[] gl3VarArr, float f) {
        float f2 = Float.NaN;
        for (gl3 gl3Var : gl3VarArr) {
            float fC = sl5Var.c(gl3Var);
            if (Float.isNaN(f2)) {
                f2 = fC;
            } else if (z == (fC > f2)) {
                f2 = fC;
            }
        }
        return Float.isNaN(f2) ? f : f2;
    }

    public static final kt3 b() {
        kt3 kt3Var = a;
        if (kt3Var != null) {
            return kt3Var;
        }
        jt3 jt3Var = new jt3("Outlined.FlashlightOff", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 96);
        int i = as7.a;
        long j = ef1.b;
        ex6 ex6Var = new ex6(j);
        bj5 bj5VarK = j33.k(2.81f, 2.81f, 1.39f, 4.22f);
        bj5VarK.h(8.0f, 10.83f);
        bj5VarK.n(22.0f);
        bj5VarK.g(8.0f);
        bj5VarK.o(-3.17f);
        bj5VarK.i(3.78f, 3.78f);
        j33.x(bj5VarK, 1.41f, -1.41f, 2.81f, 2.81f);
        hi0.B(bj5VarK, 14.0f, 20.0f, -4.0f, -7.17f);
        bj5VarK.i(4.0f, 4.0f);
        bj5VarK.n(20.0f);
        bj5VarK.c();
        jt3.a(jt3Var, bj5VarK.a, 0, ex6Var);
        ex6 ex6Var2 = new ex6(j);
        bj5 bj5VarW = j33.w(16.0f, 4.0f, 0.0f, 1.0f);
        bj5VarW.i(-8.17f, 0.0f);
        bj5VarW.i(2.0f, 2.0f);
        bj5VarW.i(6.17f, 0.0f);
        bj5VarW.i(0.0f, 0.39f);
        bj5VarW.i(-2.0f, 3.01f);
        bj5VarW.i(0.0f, 0.77f);
        bj5VarW.i(2.0f, 2.0f);
        bj5VarW.i(0.0f, -2.17f);
        bj5VarW.i(2.0f, -3.0f);
        bj5VarW.i(0.0f, -6.0f);
        bj5VarW.i(-12.0f, 0.0f);
        j33.t(bj5VarW, 0.0f, 1.17f, 0.83f, 0.83f);
        jt3.a(jt3Var, bj5VarW.a, 0, ex6Var2);
        kt3 kt3VarB = jt3Var.b();
        a = kt3VarB;
        return kt3VarB;
    }
}
