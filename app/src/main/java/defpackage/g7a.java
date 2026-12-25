package defpackage;

import android.view.KeyEvent;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public abstract class g7a {
    public static kt3 a;
    public static final /* synthetic */ int b = 0;

    public static final kt3 a() {
        kt3 kt3Var = a;
        if (kt3Var != null) {
            return kt3Var;
        }
        jt3 jt3Var = new jt3("Rounded.BrightnessMedium", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 96);
        int i = as7.a;
        ex6 ex6Var = new ex6(ef1.b);
        bj5 bj5VarW = j33.w(20.0f, 15.31f, 1.9f, -1.9f);
        bj5VarW.e(0.78f, -0.78f, 0.78f, -2.05f, 0.0f, -2.83f);
        bj5VarW.h(20.0f, 8.69f);
        bj5VarW.h(20.0f, 6.0f);
        bj5VarW.e(0.0f, -1.1f, -0.9f, -2.0f, -2.0f, -2.0f);
        bj5VarW.g(-2.69f);
        bj5VarW.i(-1.9f, -1.9f);
        bj5VarW.e(-0.78f, -0.78f, -2.05f, -0.78f, -2.83f, 0.0f);
        bj5VarW.h(8.69f, 4.0f);
        bj5VarW.h(6.0f, 4.0f);
        bj5VarW.e(-1.1f, 0.0f, -2.0f, 0.9f, -2.0f, 2.0f);
        bj5VarW.o(2.69f);
        bj5VarW.i(-1.9f, 1.9f);
        bj5VarW.e(-0.78f, 0.78f, -0.78f, 2.05f, 0.0f, 2.83f);
        bj5VarW.i(1.9f, 1.9f);
        bj5VarW.h(4.0f, 18.0f);
        bj5VarW.e(0.0f, 1.1f, 0.9f, 2.0f, 2.0f, 2.0f);
        bj5VarW.g(2.69f);
        bj5VarW.i(1.9f, 1.9f);
        bj5VarW.e(0.78f, 0.78f, 2.05f, 0.78f, 2.83f, 0.0f);
        bj5VarW.i(1.9f, -1.9f);
        bj5VarW.h(18.0f, 20.0f);
        bj5VarW.e(1.1f, 0.0f, 2.0f, -0.9f, 2.0f, -2.0f);
        bj5VarW.o(-2.69f);
        bj5VarW.c();
        bj5VarW.j(12.0f, 16.9f);
        bj5VarW.h(12.0f, 7.1f);
        bj5VarW.e(0.0f, -0.61f, 0.55f, -1.11f, 1.15f, -0.99f);
        bj5VarW.d(15.91f, 6.65f, 18.0f, 9.08f, 18.0f, 12.0f);
        bj5VarW.m(-2.09f, 5.35f, -4.85f, 5.89f);
        bj5VarW.e(-0.6f, 0.12f, -1.15f, -0.38f, -1.15f, -0.99f);
        bj5VarW.c();
        jt3.a(jt3Var, bj5VarW.a, 0, ex6Var);
        kt3 kt3VarB = jt3Var.b();
        a = kt3VarB;
        return kt3VarB;
    }

    public static final int b(KeyEvent keyEvent) {
        return (keyEvent.isAltPressed() ? 1 : 0) | (keyEvent.isCtrlPressed() ? 2 : 0) | (keyEvent.isMetaPressed() ? 4 : 0) | (keyEvent.isShiftPressed() ? 8 : 0);
    }
}
