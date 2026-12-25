package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public abstract class h9a {
    public static kt3 a;

    public static final void a(x83 x83Var, lu4 lu4Var, w84 w84Var, m84 m84Var, ra3 ra3Var, int i) {
        ra3Var.c0(1055276397);
        int i2 = (ra3Var.h(x83Var) ? 4 : 2) | i | (ra3Var.f(lu4Var) ? 32 : 16) | (ra3Var.f(w84Var) ? 256 : 128) | (ra3Var.f(m84Var) ? 2048 : 1024);
        if (ra3Var.R(i2 & 1, (i2 & 1171) != 1170)) {
            n9a.a(i29.c(-933153643, new e01(w84Var, lu4Var, m84Var, a5a.n(x83Var, ra3Var), 1), ra3Var), ra3Var, 6);
        } else {
            ra3Var.U();
        }
        m16 m16VarT = ra3Var.t();
        if (m16VarT != null) {
            m16VarT.d = new vq3(x83Var, lu4Var, w84Var, m84Var, i, 13);
        }
    }

    public static final p97 b(ob2 ob2Var) {
        ba7 ba7Var;
        n97 n97Var = new n97();
        int i = 0;
        i18.f(ob2Var, r97.a, new y97(new y97(i, n97Var), new p(1, n97Var, n97.class, "addFilter", "addFilter$foundation(Lkotlin/jvm/functions/Function1;)V", 0, 0, 10)));
        yx4 yx4Var = new yx4();
        yx4 yx4Var2 = n97Var.a;
        Object[] objArr = yx4Var2.a;
        int i2 = yx4Var2.b;
        int i3 = 0;
        boolean z = true;
        o97 o97Var = null;
        while (true) {
            ba7Var = ba7.b;
            if (i3 >= i2) {
                break;
            }
            o97 o97Var2 = (o97) objArr[i3];
            if (!z || o97Var2 != ba7Var) {
                if (o97Var2 == ba7Var && o97Var == ba7Var) {
                    z = false;
                } else {
                    if (o97Var2 != ba7Var) {
                        yx4 yx4Var3 = n97Var.b;
                        Object[] objArr2 = yx4Var3.a;
                        int i4 = yx4Var3.b;
                        int i5 = 0;
                        while (true) {
                            if (i5 < i4) {
                                if (((Boolean) ((z83) objArr2[i5]).n(o97Var2)).booleanValue()) {
                                    i5++;
                                } else {
                                    z = false;
                                }
                            }
                        }
                    }
                    yx4Var.a(o97Var2);
                    z = false;
                    o97Var = o97Var2;
                }
            }
            i3++;
        }
        if (((o97) (yx4Var.i() ? null : yx4Var.a[yx4Var.b - 1])) == ba7Var) {
            yx4Var.l(yx4Var.b - 1);
        }
        wx4 wx4Var = yx4Var.c;
        if (wx4Var == null) {
            wx4Var = new wx4(i, yx4Var);
            yx4Var.c = wx4Var;
        }
        return new p97(wx4Var);
    }

    public static final kt3 c() {
        kt3 kt3Var = a;
        if (kt3Var != null) {
            return kt3Var;
        }
        jt3 jt3Var = new jt3("Rounded.Call", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 96);
        int i = as7.a;
        ex6 ex6Var = new ex6(ef1.b);
        bj5 bj5VarW = j33.w(19.23f, 15.26f, -2.54f, -0.29f);
        bj5VarW.e(-0.61f, -0.07f, -1.21f, 0.14f, -1.64f, 0.57f);
        bj5VarW.i(-1.84f, 1.84f);
        bj5VarW.e(-2.83f, -1.44f, -5.15f, -3.75f, -6.59f, -6.59f);
        bj5VarW.i(1.85f, -1.85f);
        bj5VarW.e(0.43f, -0.43f, 0.64f, -1.03f, 0.57f, -1.64f);
        bj5VarW.i(-0.29f, -2.52f);
        bj5VarW.e(-0.12f, -1.01f, -0.97f, -1.77f, -1.99f, -1.77f);
        bj5VarW.f(5.03f);
        bj5VarW.e(-1.13f, 0.0f, -2.07f, 0.94f, -2.0f, 2.07f);
        bj5VarW.e(0.53f, 8.54f, 7.36f, 15.36f, 15.89f, 15.89f);
        bj5VarW.e(1.13f, 0.07f, 2.07f, -0.87f, 2.07f, -2.0f);
        bj5VarW.o(-1.73f);
        bj5VarW.e(0.01f, -1.01f, -0.75f, -1.86f, -1.76f, -1.98f);
        bj5VarW.c();
        jt3.a(jt3Var, bj5VarW.a, 0, ex6Var);
        kt3 kt3VarB = jt3Var.b();
        a = kt3VarB;
        return kt3VarB;
    }
}
