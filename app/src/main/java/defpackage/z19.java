package defpackage;

import java.util.Iterator;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public abstract class z19 {
    public static final ij1 a = new ij1(1121996006, false, new lj1(22));
    public static kt3 b;

    public static final ei1 a(Object obj) {
        ei1 ei1Var = new ei1();
        ei1Var.e0(obj);
        return ei1Var;
    }

    public static j05 b(m05 m05Var) {
        Iterator it = nl6.d(m05Var, new ib4(26)).iterator();
        if (!it.hasNext()) {
            b66.l("Sequence is empty.");
            return null;
        }
        Object next = it.next();
        while (it.hasNext()) {
            next = it.next();
        }
        return (j05) next;
    }

    public static final kt3 c() {
        kt3 kt3Var = b;
        if (kt3Var != null) {
            return kt3Var;
        }
        jt3 jt3Var = new jt3("AutoMirrored.Rounded.VolumeMute", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, true, 96);
        int i = as7.a;
        ex6 ex6Var = new ex6(ef1.b);
        bj5 bj5VarI = kq5.i(7.0f, 10.0f, 4.0f);
        bj5VarI.e(0.0f, 0.55f, 0.45f, 1.0f, 1.0f, 1.0f);
        bj5VarI.g(3.0f);
        bj5VarI.i(3.29f, 3.29f);
        bj5VarI.e(0.63f, 0.63f, 1.71f, 0.18f, 1.71f, -0.71f);
        bj5VarI.n(6.41f);
        bj5VarI.e(0.0f, -0.89f, -1.08f, -1.34f, -1.71f, -0.71f);
        bj5VarI.h(11.0f, 9.0f);
        bj5VarI.f(8.0f);
        bj5VarI.e(-0.55f, 0.0f, -1.0f, 0.45f, -1.0f, 1.0f);
        bj5VarI.c();
        jt3.a(jt3Var, bj5VarI.a, 0, ex6Var);
        kt3 kt3VarB = jt3Var.b();
        b = kt3VarB;
        return kt3VarB;
    }
}
