package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public abstract class v19 {
    public static final ij1 a = new ij1(1618389368, false, new yj1(3));
    public static kt3 b;

    public static int a(int i) {
        if (i == 0) {
            return 0;
        }
        if (i == 90) {
            return 1;
        }
        if (i == 180) {
            return 2;
        }
        if (i == 270) {
            return 3;
        }
        ev2.o(kq5.n("Invalid rotation: ", i));
        return 0;
    }

    public static c05 b(iu7 iu7Var) {
        l4 l4Var = d05.a;
        as1 as1Var = as1.b;
        l4Var.getClass();
        as1Var.getClass();
        gh5 gh5Var = new gh5(iu7Var, l4Var, as1Var);
        pb1 pb1VarA = m26.a(c05.class);
        String strC = pb1VarA.c();
        if (strC != null) {
            return (c05) gh5Var.B(pb1VarA, "androidx.lifecycle.ViewModelProvider.DefaultKey:".concat(strC));
        }
        ev2.o("Local and anonymous classes can not be ViewModels");
        return null;
    }

    public static final kt3 c() {
        kt3 kt3Var = b;
        if (kt3Var != null) {
            return kt3Var;
        }
        jt3 jt3Var = new jt3("AutoMirrored.Rounded.VolumeDown", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, true, 96);
        int i = as7.a;
        ex6 ex6Var = new ex6(ef1.b);
        bj5 bj5VarI = j33.i(18.5f, 12.0f);
        bj5VarI.e(0.0f, -1.77f, -1.02f, -3.29f, -2.5f, -4.03f);
        bj5VarI.o(8.05f);
        bj5VarI.e(1.48f, -0.73f, 2.5f, -2.25f, 2.5f, -4.02f);
        kq5.u(bj5VarI, 5.0f, 10.0f, 4.0f);
        bj5VarI.e(0.0f, 0.55f, 0.45f, 1.0f, 1.0f, 1.0f);
        bj5VarI.g(3.0f);
        bj5VarI.i(3.29f, 3.29f);
        bj5VarI.e(0.63f, 0.63f, 1.71f, 0.18f, 1.71f, -0.71f);
        bj5VarI.n(6.41f);
        bj5VarI.e(0.0f, -0.89f, -1.08f, -1.34f, -1.71f, -0.71f);
        bj5VarI.h(9.0f, 9.0f);
        bj5VarI.f(6.0f);
        bj5VarI.e(-0.55f, 0.0f, -1.0f, 0.45f, -1.0f, 1.0f);
        bj5VarI.c();
        jt3.a(jt3Var, bj5VarI.a, 0, ex6Var);
        kt3 kt3VarB = jt3Var.b();
        b = kt3VarB;
        return kt3VarB;
    }
}
