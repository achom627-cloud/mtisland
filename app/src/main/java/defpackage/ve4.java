package defpackage;

import java.util.List;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public abstract class ve4 {
    public static final List a;
    public static final float b;

    static {
        z09 z09Var = en4.a;
        y86 y86VarQ = z09Var.q();
        y86 y86VarL = z09.l();
        y86 y86VarM = z09Var.m();
        y86 y86VarP = z09Var.p();
        y86 y86VarR = z09.r();
        y86 y86VarK = z09Var.k();
        y86 y86VarB = en4.n;
        if (y86VarB == null) {
            float[] fArrA = mn4.a();
            mn4.g(fArrA, 1.0f, 0.64f, 4);
            y86VarB = c3a.g(c3a.g(f3a.a(0, 15), fArrA), en4.f).b();
            en4.n = y86VarB;
        }
        a = qz8.l(y86VarQ, y86VarL, y86VarM, y86VarP, y86VarR, y86VarK, y86VarB);
        y86 y86VarB2 = en4.i;
        if (y86VarB2 == null) {
            y86VarB2 = f3a.a(10, 14).b();
            en4.i = y86VarB2;
        }
        float[] fArrA2 = mn4.a();
        mn4.e(fArrA2, 18.0f);
        qz8.l(c3a.g(y86VarB2, fArrA2), z09Var.q());
        b = 38.0f / Math.min(48.0f, 48.0f);
    }
}
