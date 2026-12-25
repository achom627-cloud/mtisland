package defpackage;

import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public abstract class zy9 {
    public static kt3 a;
    public static kt3 b;

    public static final void a(x83 x83Var, ra3 ra3Var, int i) {
        ra3 ra3Var2;
        ra3Var.c0(1196033034);
        int i2 = 0;
        int i3 = 1;
        if (ra3Var.R(i & 1, (i & 3) != 2)) {
            Object objO = ra3Var.O();
            if (objO == wk1.a) {
                objO = new s1(0, x83Var);
                ra3Var.k0(objO);
            }
            ra3Var2 = ra3Var;
            gb9.a((x83) objO, 0.0f, false, i29.c(1881139615, new t1(i2, x83Var), ra3Var), ra3Var2, 3072, 6);
        } else {
            ra3Var2 = ra3Var;
            ra3Var2.U();
        }
        m16 m16VarT = ra3Var2.t();
        if (m16VarT != null) {
            m16VarT.d = new t1(i, i3, x83Var);
        }
    }

    public static final kt3 b() {
        kt3 kt3Var = a;
        if (kt3Var != null) {
            return kt3Var;
        }
        jt3 jt3Var = new jt3("Rounded.FlashlightOff", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 96);
        int i = as7.a;
        long j = ef1.b;
        ex6 ex6Var = new ex6(j);
        ArrayList arrayList = new ArrayList(32);
        arrayList.add(new lj5(18.0f, 5.0f));
        arrayList.add(new yj5(4.0f));
        arrayList.add(new qj5(0.0f, -1.1f, -0.9f, -2.0f, -2.0f, -2.0f));
        arrayList.add(new jj5(8.0f));
        arrayList.add(new ij5(7.14f, 2.0f, 6.42f, 2.54f, 6.13f, 3.3f));
        arrayList.add(new kj5(7.83f, 5.0f));
        arrayList.add(new jj5(18.0f));
        hj5 hj5Var = hj5.c;
        arrayList.add(hj5Var);
        jt3.a(jt3Var, arrayList, 0, ex6Var);
        ex6 ex6Var2 = new ex6(j);
        ArrayList arrayList2 = new ArrayList(32);
        arrayList2.add(new lj5(16.0f, 11.0f));
        arrayList2.add(new sj5(2.0f, -3.0f));
        arrayList2.add(new sj5(0.0f, -1.0f));
        arrayList2.add(new sj5(-8.17f, 0.0f));
        arrayList2.add(new sj5(6.17f, 6.17f));
        arrayList2.add(hj5Var);
        jt3.a(jt3Var, arrayList2, 0, ex6Var2);
        ex6 ex6Var3 = new ex6(j);
        bj5 bj5VarK = j33.k(2.1f, 3.51f, 2.1f, 3.51f);
        bj5VarK.e(-0.39f, 0.39f, -0.39f, 1.02f, 0.0f, 1.41f);
        bj5VarK.i(5.9f, 5.9f);
        bj5VarK.h(8.0f, 20.0f);
        bj5VarK.e(0.0f, 1.1f, 0.9f, 2.0f, 2.0f, 2.0f);
        bj5VarK.g(4.0f);
        bj5VarK.e(1.1f, 0.0f, 2.0f, -0.9f, 2.0f, -2.0f);
        bj5VarK.o(-1.17f);
        bj5VarK.i(3.07f, 3.07f);
        bj5VarK.e(0.39f, 0.39f, 1.02f, 0.39f, 1.41f, 0.0f);
        bj5VarK.i(0.0f, 0.0f);
        bj5VarK.e(0.39f, -0.39f, 0.39f, -1.02f, 0.0f, -1.41f);
        bj5VarK.h(3.51f, 3.51f);
        bj5VarK.d(3.12f, 3.12f, 2.49f, 3.12f, 2.1f, 3.51f);
        bj5VarK.c();
        jt3.a(jt3Var, bj5VarK.a, 0, ex6Var3);
        kt3 kt3VarB = jt3Var.b();
        a = kt3VarB;
        return kt3VarB;
    }

    public static final kt3 c() {
        kt3 kt3Var = b;
        if (kt3Var != null) {
            return kt3Var;
        }
        jt3 jt3Var = new jt3("Outlined.RuleFolder", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 96);
        int i = as7.a;
        ex6 ex6Var = new ex6(ef1.b);
        bj5 bj5VarK = j33.k(7.83f, 16.0f, 5.0f, 13.17f);
        bj5VarK.i(1.41f, -1.41f);
        bj5VarK.i(1.41f, 1.41f);
        bj5VarK.i(3.54f, -3.54f);
        j33.x(bj5VarK, 1.41f, 1.41f, 7.83f, 16.0f);
        bj5VarK.j(17.41f, 13.0f);
        bj5VarK.h(19.0f, 14.59f);
        bj5VarK.h(17.59f, 16.0f);
        bj5VarK.h(16.0f, 14.41f);
        bj5VarK.h(14.41f, 16.0f);
        bj5VarK.h(13.0f, 14.59f);
        bj5VarK.h(14.59f, 13.0f);
        bj5VarK.h(13.0f, 11.41f);
        bj5VarK.h(14.41f, 10.0f);
        bj5VarK.h(16.0f, 11.59f);
        bj5VarK.h(17.59f, 10.0f);
        hi0.A(bj5VarK, 19.0f, 11.41f, 17.41f, 13.0f);
        bj5VarK.j(20.0f, 6.0f);
        bj5VarK.g(-8.0f);
        bj5VarK.i(-2.0f, -2.0f);
        bj5VarK.f(4.0f);
        bj5VarK.d(2.9f, 4.0f, 2.01f, 4.9f, 2.01f, 6.0f);
        bj5VarK.h(2.0f, 18.0f);
        bj5VarK.e(0.0f, 1.1f, 0.9f, 2.0f, 2.0f, 2.0f);
        bj5VarK.g(16.0f);
        bj5VarK.e(1.1f, 0.0f, 2.0f, -0.9f, 2.0f, -2.0f);
        bj5VarK.n(8.0f);
        bj5VarK.d(22.0f, 6.9f, 21.1f, 6.0f, 20.0f, 6.0f);
        hi0.y(bj5VarK, 20.0f, 18.0f, 4.0f, 18.0f);
        bj5VarK.n(6.0f);
        bj5VarK.g(5.17f);
        bj5VarK.i(2.0f, 2.0f);
        bj5VarK.f(20.0f);
        bj5VarK.n(18.0f);
        bj5VarK.c();
        jt3.a(jt3Var, bj5VarK.a, 0, ex6Var);
        kt3 kt3VarB = jt3Var.b();
        b = kt3VarB;
        return kt3VarB;
    }
}
