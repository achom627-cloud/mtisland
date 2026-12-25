package defpackage;

import java.nio.charset.Charset;
import java.util.concurrent.CancellationException;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public abstract class u6a {
    public static kt3 a;

    public static final void a(xq1 xq1Var, CancellationException cancellationException) {
        t04 t04Var = (t04) xq1Var.Q(m7a.d0);
        if (t04Var != null) {
            t04Var.m(cancellationException);
        }
    }

    public static final Object b(t04 t04Var, sp1 sp1Var) {
        t04Var.m(null);
        Object objS0 = t04Var.s0(sp1Var);
        return objS0 == hr1.U ? objS0 : mm7.a;
    }

    public static final void c(xq1 xq1Var) {
        t04 t04Var = (t04) xq1Var.Q(m7a.d0);
        if (t04Var != null && !t04Var.h()) {
            throw t04Var.U();
        }
    }

    public static final kt3 d() {
        kt3 kt3Var = a;
        if (kt3Var != null) {
            return kt3Var;
        }
        jt3 jt3Var = new jt3("Outlined.BluetoothSearching", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 96);
        int i = as7.a;
        ex6 ex6Var = new ex6(ef1.b);
        bj5 bj5VarW = j33.w(14.24f, 12.01f, 2.32f, 2.32f);
        bj5VarW.e(0.28f, -0.72f, 0.44f, -1.51f, 0.44f, -2.33f);
        bj5VarW.m(-0.16f, -1.59f, -0.43f, -2.31f);
        bj5VarW.i(-2.33f, 2.32f);
        bj5VarW.c();
        bj5VarW.j(19.53f, 6.71f);
        bj5VarW.i(-1.26f, 1.26f);
        bj5VarW.e(0.63f, 1.21f, 0.98f, 2.57f, 0.98f, 4.02f);
        bj5VarW.m(-0.36f, 2.82f, -0.98f, 4.02f);
        bj5VarW.i(1.2f, 1.2f);
        bj5VarW.e(0.97f, -1.54f, 1.54f, -3.36f, 1.54f, -5.31f);
        bj5VarW.e(-0.01f, -1.89f, -0.55f, -3.67f, -1.48f, -5.19f);
        hi0.y(bj5VarW, 15.71f, 7.71f, 10.0f, 2.0f);
        bj5VarW.h(9.0f, 2.0f);
        bj5VarW.o(7.59f);
        bj5VarW.h(4.41f, 5.0f);
        bj5VarW.h(3.0f, 6.41f);
        bj5VarW.h(8.59f, 12.0f);
        bj5VarW.h(3.0f, 17.59f);
        bj5VarW.h(4.41f, 19.0f);
        bj5VarW.h(9.0f, 14.41f);
        bj5VarW.h(9.0f, 22.0f);
        bj5VarW.g(1.0f);
        bj5VarW.i(5.71f, -5.71f);
        j33.t(bj5VarW, -4.3f, -4.29f, 4.3f, -4.29f);
        bj5VarW.j(11.0f, 5.83f);
        bj5VarW.i(1.88f, 1.88f);
        hi0.A(bj5VarW, 11.0f, 9.59f, 11.0f, 5.83f);
        bj5VarW.j(12.88f, 16.29f);
        bj5VarW.h(11.0f, 18.17f);
        bj5VarW.o(-3.76f);
        bj5VarW.i(1.88f, 1.88f);
        bj5VarW.c();
        jt3.a(jt3Var, bj5VarW.a, 0, ex6Var);
        kt3 kt3VarB = jt3Var.b();
        a = kt3VarB;
        return kt3VarB;
    }

    public static final t04 e(xq1 xq1Var) {
        t04 t04Var = (t04) xq1Var.Q(m7a.d0);
        if (t04Var != null) {
            return t04Var;
        }
        ev2.i(xq1Var, "Current context doesn't contain Job in it: ");
        return null;
    }

    public static final mf2 f(t04 t04Var, boolean z, w04 w04Var) {
        if (t04Var instanceof f14) {
            return ((f14) t04Var).a0(z, w04Var);
        }
        return t04Var.v(w04Var.r(), z, new p(1, w04Var, w04.class, "invoke", "invoke(Ljava/lang/Throwable;)V", 0, 0, 4));
    }

    public static final boolean g(xq1 xq1Var) {
        t04 t04Var = (t04) xq1Var.Q(m7a.d0);
        if (t04Var != null) {
            return t04Var.h();
        }
        return true;
    }

    public static String h(d90 d90Var, Charset charset, int i) {
        if ((i & 1) != 0) {
            charset = fa1.a;
        }
        d90Var.getClass();
        charset.getClass();
        for (long j = 1; d90Var.e(j); j *= 2) {
        }
        return f5a.b(d90Var, d90Var.W, charset);
    }

    public static final byte[] i(String str, Charset charset) {
        str.getClass();
        charset.getClass();
        Charset charset2 = fa1.a;
        if (!charset.equals(charset2)) {
            return o58.n(charset.newEncoder(), str, 0, str.length());
        }
        byte[] bytes = str.getBytes(charset2);
        bytes.getClass();
        return bytes;
    }
}
