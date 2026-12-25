package defpackage;

import android.view.KeyEvent;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public abstract class e7a {
    public static kt3 a;

    public static y37 a() {
        return new y37(null);
    }

    public static final kt3 b() {
        kt3 kt3Var = a;
        if (kt3Var != null) {
            return kt3Var;
        }
        jt3 jt3Var = new jt3("Rounded.BrightnessHigh", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 96);
        int i = as7.a;
        ex6 ex6Var = new ex6(ef1.b);
        bj5 bj5VarK = j33.k(20.0f, 8.69f, 20.0f, 6.0f);
        bj5VarK.e(0.0f, -1.1f, -0.9f, -2.0f, -2.0f, -2.0f);
        bj5VarK.g(-2.69f);
        bj5VarK.i(-1.9f, -1.9f);
        bj5VarK.e(-0.78f, -0.78f, -2.05f, -0.78f, -2.83f, 0.0f);
        bj5VarK.h(8.69f, 4.0f);
        bj5VarK.h(6.0f, 4.0f);
        bj5VarK.e(-1.1f, 0.0f, -2.0f, 0.9f, -2.0f, 2.0f);
        bj5VarK.o(2.69f);
        bj5VarK.i(-1.9f, 1.9f);
        bj5VarK.e(-0.78f, 0.78f, -0.78f, 2.05f, 0.0f, 2.83f);
        bj5VarK.i(1.9f, 1.9f);
        bj5VarK.h(4.0f, 18.0f);
        bj5VarK.e(0.0f, 1.1f, 0.9f, 2.0f, 2.0f, 2.0f);
        bj5VarK.g(2.69f);
        bj5VarK.i(1.9f, 1.9f);
        bj5VarK.e(0.78f, 0.78f, 2.05f, 0.78f, 2.83f, 0.0f);
        bj5VarK.i(1.9f, -1.9f);
        bj5VarK.h(18.0f, 20.0f);
        bj5VarK.e(1.1f, 0.0f, 2.0f, -0.9f, 2.0f, -2.0f);
        bj5VarK.o(-2.69f);
        bj5VarK.i(1.9f, -1.9f);
        bj5VarK.e(0.78f, -0.78f, 0.78f, -2.05f, 0.0f, -2.83f);
        hi0.z(bj5VarK, 20.0f, 8.69f, 12.0f, 18.0f);
        bj5VarK.e(-3.31f, 0.0f, -6.0f, -2.69f, -6.0f, -6.0f);
        bj5VarK.m(2.69f, -6.0f, 6.0f, -6.0f);
        bj5VarK.m(6.0f, 2.69f, 6.0f, 6.0f);
        bj5VarK.m(-2.69f, 6.0f, -6.0f, 6.0f);
        bj5VarK.c();
        bj5VarK.j(12.0f, 8.0f);
        bj5VarK.e(-2.21f, 0.0f, -4.0f, 1.79f, -4.0f, 4.0f);
        bj5VarK.m(1.79f, 4.0f, 4.0f, 4.0f);
        bj5VarK.m(4.0f, -1.79f, 4.0f, -4.0f);
        bj5VarK.m(-1.79f, -4.0f, -4.0f, -4.0f);
        bj5VarK.c();
        jt3.a(jt3Var, bj5VarK.a, 0, ex6Var);
        kt3 kt3VarB = jt3Var.b();
        a = kt3VarB;
        return kt3VarB;
    }

    public static final long c(KeyEvent keyEvent) {
        return k7a.a(keyEvent.getKeyCode());
    }

    public static final int d(KeyEvent keyEvent) {
        int action = keyEvent.getAction();
        if (action != 0) {
            return action != 1 ? 0 : 1;
        }
        return 2;
    }
}
