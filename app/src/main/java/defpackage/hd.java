package defpackage;

import android.view.View;
import android.view.ViewParent;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public abstract class hd {
    public static final char[] a = {'0', '1', '2', '3', '4', '5', '6', '7', '8', '9', 'a', 'b', 'c', 'd', 'e', 'f'};
    public static kt3 b;
    public static kt3 c;

    public static final boolean a(View view, View view2) {
        if (view2.equals(view)) {
            return false;
        }
        for (ViewParent parent = view2.getParent(); parent != null; parent = parent.getParent()) {
            if (parent == view) {
                return true;
            }
        }
        return false;
    }

    public static final float b(float[] fArr, int i, float[] fArr2, int i2) {
        int i3 = i * 4;
        return (fArr[i3 + 3] * fArr2[12 + i2]) + (fArr[i3 + 2] * fArr2[8 + i2]) + (fArr[i3 + 1] * fArr2[4 + i2]) + (fArr[i3] * fArr2[i2]);
    }

    public static u11 c(fg1 fg1Var) {
        u11 u11Var = fg1Var.a0;
        if (u11Var != null) {
            return u11Var;
        }
        u11 u11Var2 = new u11(hg1.d(fg1Var, 38), hg1.a(fg1Var, hg1.d(fg1Var, 38)), hw4.f(ef1.b(0.38f, hg1.d(fg1Var, 43)), hg1.d(fg1Var, 38)), ef1.b(0.38f, hg1.a(fg1Var, hg1.d(fg1Var, 38))));
        fg1Var.a0 = u11Var2;
        return u11Var2;
    }

    public static final kt3 d() {
        kt3 kt3Var = b;
        if (kt3Var != null) {
            return kt3Var;
        }
        jt3 jt3Var = new jt3("AutoMirrored.Outlined.Login", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, true, 96);
        int i = as7.a;
        ex6 ex6Var = new ex6(ef1.b);
        bj5 bj5VarK = j33.k(11.0f, 7.0f, 9.6f, 8.4f);
        bj5VarK.i(2.6f, 2.6f);
        bj5VarK.f(2.0f);
        bj5VarK.o(2.0f);
        bj5VarK.g(10.2f);
        bj5VarK.i(-2.6f, 2.6f);
        bj5VarK.h(11.0f, 17.0f);
        j33.x(bj5VarK, 5.0f, -5.0f, 11.0f, 7.0f);
        hi0.B(bj5VarK, 20.0f, 19.0f, -8.0f, 2.0f);
        bj5VarK.g(8.0f);
        bj5VarK.e(1.1f, 0.0f, 2.0f, -0.9f, 2.0f, -2.0f);
        bj5VarK.n(5.0f);
        bj5VarK.e(0.0f, -1.1f, -0.9f, -2.0f, -2.0f, -2.0f);
        bj5VarK.g(-8.0f);
        bj5VarK.o(2.0f);
        bj5VarK.g(8.0f);
        bj5VarK.n(19.0f);
        bj5VarK.c();
        jt3.a(jt3Var, bj5VarK.a, 0, ex6Var);
        kt3 kt3VarB = jt3Var.b();
        b = kt3VarB;
        return kt3VarB;
    }

    public static final kt3 e() {
        kt3 kt3Var = c;
        if (kt3Var != null) {
            return kt3Var;
        }
        jt3 jt3Var = new jt3("Rounded.Timeline", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 96);
        int i = as7.a;
        ex6 ex6Var = new ex6(ef1.b);
        bj5 bj5VarI = j33.i(23.0f, 8.0f);
        bj5VarI.e(0.0f, 1.1f, -0.9f, 2.0f, -2.0f, 2.0f);
        bj5VarI.e(-0.18f, 0.0f, -0.35f, -0.02f, -0.51f, -0.07f);
        bj5VarI.i(-3.56f, 3.55f);
        bj5VarI.d(16.98f, 13.64f, 17.0f, 13.82f, 17.0f, 14.0f);
        bj5VarI.e(0.0f, 1.1f, -0.9f, 2.0f, -2.0f, 2.0f);
        bj5VarI.m(-2.0f, -0.9f, -2.0f, -2.0f);
        bj5VarI.e(0.0f, -0.18f, 0.02f, -0.36f, 0.07f, -0.52f);
        bj5VarI.i(-2.55f, -2.55f);
        bj5VarI.d(10.36f, 10.98f, 10.18f, 11.0f, 10.0f, 11.0f);
        bj5VarI.e(-0.18f, 0.0f, -0.36f, -0.02f, -0.52f, -0.07f);
        bj5VarI.i(-4.55f, 4.56f);
        bj5VarI.d(4.98f, 15.65f, 5.0f, 15.82f, 5.0f, 16.0f);
        bj5VarI.e(0.0f, 1.1f, -0.9f, 2.0f, -2.0f, 2.0f);
        bj5VarI.m(-2.0f, -0.9f, -2.0f, -2.0f);
        bj5VarI.m(0.9f, -2.0f, 2.0f, -2.0f);
        bj5VarI.e(0.18f, 0.0f, 0.35f, 0.02f, 0.51f, 0.07f);
        bj5VarI.i(4.56f, -4.55f);
        bj5VarI.d(8.02f, 9.36f, 8.0f, 9.18f, 8.0f, 9.0f);
        bj5VarI.e(0.0f, -1.1f, 0.9f, -2.0f, 2.0f, -2.0f);
        bj5VarI.m(2.0f, 0.9f, 2.0f, 2.0f);
        bj5VarI.e(0.0f, 0.18f, -0.02f, 0.36f, -0.07f, 0.52f);
        bj5VarI.i(2.55f, 2.55f);
        bj5VarI.d(14.64f, 12.02f, 14.82f, 12.0f, 15.0f, 12.0f);
        bj5VarI.e(0.18f, 0.0f, 0.36f, 0.02f, 0.52f, 0.07f);
        bj5VarI.i(3.55f, -3.56f);
        bj5VarI.d(19.02f, 8.35f, 19.0f, 8.18f, 19.0f, 8.0f);
        bj5VarI.e(0.0f, -1.1f, 0.9f, -2.0f, 2.0f, -2.0f);
        bj5VarI.l(23.0f, 6.9f, 23.0f, 8.0f);
        bj5VarI.c();
        bj5VarI.j(23.0f, 8.0f);
        bj5VarI.e(0.0f, 1.1f, -0.9f, 2.0f, -2.0f, 2.0f);
        bj5VarI.e(-0.18f, 0.0f, -0.35f, -0.02f, -0.51f, -0.07f);
        bj5VarI.i(-3.56f, 3.55f);
        bj5VarI.d(16.98f, 13.64f, 17.0f, 13.82f, 17.0f, 14.0f);
        bj5VarI.e(0.0f, 1.1f, -0.9f, 2.0f, -2.0f, 2.0f);
        bj5VarI.m(-2.0f, -0.9f, -2.0f, -2.0f);
        bj5VarI.e(0.0f, -0.18f, 0.02f, -0.36f, 0.07f, -0.52f);
        bj5VarI.i(-2.55f, -2.55f);
        bj5VarI.d(10.36f, 10.98f, 10.18f, 11.0f, 10.0f, 11.0f);
        bj5VarI.e(-0.18f, 0.0f, -0.36f, -0.02f, -0.52f, -0.07f);
        bj5VarI.i(-4.55f, 4.56f);
        bj5VarI.d(4.98f, 15.65f, 5.0f, 15.82f, 5.0f, 16.0f);
        bj5VarI.e(0.0f, 1.1f, -0.9f, 2.0f, -2.0f, 2.0f);
        bj5VarI.m(-2.0f, -0.9f, -2.0f, -2.0f);
        bj5VarI.m(0.9f, -2.0f, 2.0f, -2.0f);
        bj5VarI.e(0.18f, 0.0f, 0.35f, 0.02f, 0.51f, 0.07f);
        bj5VarI.i(4.56f, -4.55f);
        bj5VarI.d(8.02f, 9.36f, 8.0f, 9.18f, 8.0f, 9.0f);
        bj5VarI.e(0.0f, -1.1f, 0.9f, -2.0f, 2.0f, -2.0f);
        bj5VarI.m(2.0f, 0.9f, 2.0f, 2.0f);
        bj5VarI.e(0.0f, 0.18f, -0.02f, 0.36f, -0.07f, 0.52f);
        bj5VarI.i(2.55f, 2.55f);
        bj5VarI.d(14.64f, 12.02f, 14.82f, 12.0f, 15.0f, 12.0f);
        bj5VarI.e(0.18f, 0.0f, 0.36f, 0.02f, 0.52f, 0.07f);
        bj5VarI.i(3.55f, -3.56f);
        bj5VarI.d(19.02f, 8.35f, 19.0f, 8.18f, 19.0f, 8.0f);
        bj5VarI.e(0.0f, -1.1f, 0.9f, -2.0f, 2.0f, -2.0f);
        bj5VarI.l(23.0f, 6.9f, 23.0f, 8.0f);
        bj5VarI.c();
        jt3.a(jt3Var, bj5VarI.a, 0, ex6Var);
        kt3 kt3VarB = jt3Var.b();
        c = kt3VarB;
        return kt3VarB;
    }
}
