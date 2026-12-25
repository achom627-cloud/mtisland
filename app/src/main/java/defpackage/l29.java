package defpackage;

import android.content.Context;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public abstract class l29 {
    public static final ij1 a = new ij1(816934389, false, new yj1(4));
    public static kt3 b;

    public static final q05 a(Context context) {
        context.getClass();
        q05 q05Var = new q05(context);
        b05 b05Var = q05Var.b;
        t15 t15Var = b05Var.s;
        t15Var.a(new ck1(t15Var));
        t15 t15Var2 = b05Var.s;
        t15Var2.a(new ek1());
        t15Var2.a(new od2());
        return q05Var;
    }

    public static final int b(ra3 ra3Var) {
        ra3Var.getClass();
        return Long.hashCode(ra3Var.T);
    }

    public static final long c(ra3 ra3Var) {
        return ra3Var.T;
    }

    public static final kt3 d() {
        kt3 kt3Var = b;
        if (kt3Var != null) {
            return kt3Var;
        }
        jt3 jt3Var = new jt3("AutoMirrored.Rounded.VolumeUp", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, true, 96);
        int i = as7.a;
        ex6 ex6Var = new ex6(ef1.b);
        bj5 bj5VarI = kq5.i(3.0f, 10.0f, 4.0f);
        bj5VarI.e(0.0f, 0.55f, 0.45f, 1.0f, 1.0f, 1.0f);
        bj5VarI.g(3.0f);
        bj5VarI.i(3.29f, 3.29f);
        bj5VarI.e(0.63f, 0.63f, 1.71f, 0.18f, 1.71f, -0.71f);
        bj5VarI.h(12.0f, 6.41f);
        bj5VarI.e(0.0f, -0.89f, -1.08f, -1.34f, -1.71f, -0.71f);
        bj5VarI.h(7.0f, 9.0f);
        bj5VarI.h(4.0f, 9.0f);
        bj5VarI.e(-0.55f, 0.0f, -1.0f, 0.45f, -1.0f, 1.0f);
        bj5VarI.c();
        bj5VarI.j(16.5f, 12.0f);
        bj5VarI.e(0.0f, -1.77f, -1.02f, -3.29f, -2.5f, -4.03f);
        bj5VarI.o(8.05f);
        bj5VarI.e(1.48f, -0.73f, 2.5f, -2.25f, 2.5f, -4.02f);
        kq5.u(bj5VarI, 14.0f, 4.45f, 0.2f);
        bj5VarI.e(0.0f, 0.38f, 0.25f, 0.71f, 0.6f, 0.85f);
        bj5VarI.d(17.18f, 6.53f, 19.0f, 9.06f, 19.0f, 12.0f);
        bj5VarI.m(-1.82f, 5.47f, -4.4f, 6.5f);
        bj5VarI.e(-0.36f, 0.14f, -0.6f, 0.47f, -0.6f, 0.85f);
        bj5VarI.o(0.2f);
        bj5VarI.e(0.0f, 0.63f, 0.63f, 1.07f, 1.21f, 0.85f);
        bj5VarI.d(18.6f, 19.11f, 21.0f, 15.84f, 21.0f, 12.0f);
        bj5VarI.m(-2.4f, -7.11f, -5.79f, -8.4f);
        bj5VarI.e(-0.58f, -0.23f, -1.21f, 0.22f, -1.21f, 0.85f);
        bj5VarI.c();
        jt3.a(jt3Var, bj5VarI.a, 0, ex6Var);
        kt3 kt3VarB = jt3Var.b();
        b = kt3VarB;
        return kt3VarB;
    }

    public static final pa3 e(ra3 ra3Var) {
        ra3 ra3Var2;
        ra3Var.X(206, al1.e);
        if (ra3Var.S) {
            mv6.z(ra3Var.I);
        }
        Object objG = ra3Var.G();
        va3 u66Var = objG instanceof va3 ? (va3) objG : null;
        if (u66Var == null) {
            ra3Var2 = ra3Var;
            u66Var = new u66(new oa3(new pa3(ra3Var2, ra3Var.T, ra3Var.q, ra3Var.C, ra3Var.h.n0)), -1);
            ra3Var2.l0(u66Var);
        } else {
            ra3Var2 = ra3Var;
        }
        c36 c36Var = u66Var.a;
        c36Var.getClass();
        pa3 pa3Var = ((oa3) c36Var).U;
        pa3Var.f.setValue(ra3Var2.l());
        ra3Var2.p(false);
        return pa3Var;
    }
}
