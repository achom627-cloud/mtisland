package defpackage;

import android.graphics.Typeface;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public abstract class v0a {
    public static final /* synthetic */ int a = 0;
    public static kt3 b;

    public static final kt3 a() {
        kt3 kt3Var = b;
        if (kt3Var != null) {
            return kt3Var;
        }
        jt3 jt3Var = new jt3("Outlined.Search", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 96);
        int i = as7.a;
        ex6 ex6Var = new ex6(ef1.b);
        bj5 bj5Var = new bj5(0);
        bj5Var.j(15.5f, 14.0f);
        bj5Var.g(-0.79f);
        bj5Var.i(-0.28f, -0.27f);
        bj5Var.d(15.41f, 12.59f, 16.0f, 11.11f, 16.0f, 9.5f);
        bj5Var.d(16.0f, 5.91f, 13.09f, 3.0f, 9.5f, 3.0f);
        bj5Var.l(3.0f, 5.91f, 3.0f, 9.5f);
        bj5Var.l(5.91f, 16.0f, 9.5f, 16.0f);
        bj5Var.e(1.61f, 0.0f, 3.09f, -0.59f, 4.23f, -1.57f);
        bj5Var.i(0.27f, 0.28f);
        bj5Var.o(0.79f);
        bj5Var.i(5.0f, 4.99f);
        bj5Var.h(20.49f, 19.0f);
        bj5Var.i(-4.99f, -5.0f);
        bj5Var.c();
        bj5Var.j(9.5f, 14.0f);
        bj5Var.d(7.01f, 14.0f, 5.0f, 11.99f, 5.0f, 9.5f);
        bj5Var.l(7.01f, 5.0f, 9.5f, 5.0f);
        bj5Var.l(14.0f, 7.01f, 14.0f, 9.5f);
        bj5Var.l(11.99f, 14.0f, 9.5f, 14.0f);
        bj5Var.c();
        jt3.a(jt3Var, bj5Var.a, 0, ex6Var);
        kt3 kt3VarB = jt3Var.b();
        b = kt3VarB;
        return kt3VarB;
    }

    /* JADX WARN: Code duplicated, block: B:14:0x0027  */
    public static final Object b(int i, Object obj, m56 m56Var, n63 n63Var, int i2) {
        boolean z;
        if (!(obj instanceof Typeface)) {
            return obj;
        }
        boolean z2 = false;
        if ((i & 1) == 0 || oz3.d(m56Var.b, n63Var)) {
            z = false;
        } else {
            n63 n63Var2 = n63.V;
            n63 n63Var3 = n63.X;
            if (n63Var.compareTo(n63Var3) < 0 || m56Var.b.compareTo(n63Var3) >= 0) {
                z = false;
            } else {
                z = true;
            }
        }
        boolean z3 = ((i & 2) == 0 || i2 == m56Var.c) ? false : true;
        if (!z3 && !z) {
            return obj;
        }
        int i3 = z ? n63Var.U : m56Var.b.U;
        if (!z3 ? m56Var.c == 1 : i2 == 1) {
            z2 = true;
        }
        return Typeface.create((Typeface) obj, i3, z2);
    }
}
