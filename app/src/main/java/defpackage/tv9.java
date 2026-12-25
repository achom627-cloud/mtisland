package defpackage;

import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public abstract class tv9 {
    public static final f03 a = new f03();
    public static kt3 b;
    public static kt3 c;

    public static final kt3 a() {
        kt3 kt3Var = b;
        if (kt3Var != null) {
            return kt3Var;
        }
        jt3 jt3Var = new jt3("Outlined.ExpandMore", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 96);
        int i = as7.a;
        ex6 ex6Var = new ex6(ef1.b);
        ArrayList arrayList = new ArrayList(32);
        arrayList.add(new lj5(16.59f, 8.59f));
        arrayList.add(new kj5(12.0f, 13.17f));
        arrayList.add(new kj5(7.41f, 8.59f));
        arrayList.add(new kj5(6.0f, 10.0f));
        arrayList.add(new sj5(6.0f, 6.0f));
        arrayList.add(new sj5(6.0f, -6.0f));
        arrayList.add(new sj5(-1.41f, -1.41f));
        arrayList.add(hj5.c);
        jt3.a(jt3Var, arrayList, 0, ex6Var);
        kt3 kt3VarB = jt3Var.b();
        b = kt3VarB;
        return kt3VarB;
    }

    public static final kt3 b() {
        kt3 kt3Var = c;
        if (kt3Var != null) {
            return kt3Var;
        }
        jt3 jt3Var = new jt3("Outlined.Refresh", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 96);
        int i = as7.a;
        ex6 ex6Var = new ex6(ef1.b);
        bj5 bj5VarI = j33.i(17.65f, 6.35f);
        bj5VarI.d(16.2f, 4.9f, 14.21f, 4.0f, 12.0f, 4.0f);
        bj5VarI.e(-4.42f, 0.0f, -7.99f, 3.58f, -7.99f, 8.0f);
        bj5VarI.m(3.57f, 8.0f, 7.99f, 8.0f);
        bj5VarI.e(3.73f, 0.0f, 6.84f, -2.55f, 7.73f, -6.0f);
        bj5VarI.g(-2.08f);
        bj5VarI.e(-0.82f, 2.33f, -3.04f, 4.0f, -5.65f, 4.0f);
        bj5VarI.e(-3.31f, 0.0f, -6.0f, -2.69f, -6.0f, -6.0f);
        bj5VarI.m(2.69f, -6.0f, 6.0f, -6.0f);
        bj5VarI.e(1.66f, 0.0f, 3.14f, 0.69f, 4.22f, 1.78f);
        bj5VarI.h(13.0f, 11.0f);
        bj5VarI.g(7.0f);
        bj5VarI.n(4.0f);
        bj5VarI.i(-2.35f, 2.35f);
        bj5VarI.c();
        jt3.a(jt3Var, bj5VarI.a, 0, ex6Var);
        kt3 kt3VarB = jt3Var.b();
        c = kt3VarB;
        return kt3VarB;
    }
}
