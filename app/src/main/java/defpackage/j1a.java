package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public abstract class j1a {
    public static final /* synthetic */ int a = 0;
    public static kt3 b;

    public static final ak6 a(x8a x8aVar, k70 k70Var) {
        ks1 ks1VarP = x8aVar.p();
        vz vzVar = (vz) x8aVar.X;
        boolean z = ks1VarP == ks1.U;
        return new ak6(c(vzVar, z, true, k70Var), c(vzVar, z, false, k70Var), z);
    }

    public static final zj6 b(x8a x8aVar, vz vzVar, zj6 zj6Var) {
        ks1 ks1Var;
        int i = vzVar.c;
        int i2 = vzVar.b;
        boolean z = x8aVar.V;
        int i3 = z ? i2 : i;
        sc7 sc7Var = (sc7) vzVar.e;
        int i4 = vzVar.d;
        ht1 ht1Var = new ht1(vzVar, i3, 4);
        ya4 ya4Var = ya4.V;
        m74 m74VarD = u8a.d(ya4Var, ht1Var);
        m74 m74VarD2 = u8a.d(ya4Var, new z71(vzVar, i3, z ? i : i2, x8aVar, m74VarD));
        if (1 != zj6Var.c) {
            return (zj6) m74VarD2.getValue();
        }
        if (i3 == i4) {
            return zj6Var;
        }
        if (((Number) m74VarD.getValue()).intValue() != sc7Var.b.d(i4)) {
            return (zj6) m74VarD2.getValue();
        }
        int i5 = zj6Var.b;
        long j = sc7Var.j(i5);
        if (i4 != -1) {
            if (i3 != i4) {
                ks1 ks1Var2 = ks1.U;
                if (i2 < i) {
                    ks1Var = ks1.V;
                } else {
                    ks1Var = i2 > i ? ks1Var2 : ks1.W;
                }
                if (!((ks1Var == ks1Var2) ^ z)) {
                }
            }
            return vzVar.a(i3);
        }
        int i6 = ad7.c;
        return (i5 == ((int) (j >> 32)) || i5 == ((int) (4294967295L & j))) ? (zj6) m74VarD2.getValue() : vzVar.a(i3);
    }

    public static final zj6 c(vz vzVar, boolean z, boolean z2, k70 k70Var) {
        long j;
        long jC = k70Var.c(vzVar, z2 ? vzVar.b : vzVar.c);
        if (z ^ z2) {
            int i = ad7.c;
            j = jC >> 32;
        } else {
            int i2 = ad7.c;
            j = 4294967295L & jC;
        }
        return vzVar.a((int) j);
    }

    public static final zj6 d(zj6 zj6Var, vz vzVar, int i) {
        return new zj6(((sc7) vzVar.e).a(i), i, zj6Var.c);
    }

    public static final kt3 e() {
        kt3 kt3Var = b;
        if (kt3Var != null) {
            return kt3Var;
        }
        jt3 jt3Var = new jt3("Outlined.Gamepad", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 96);
        int i = as7.a;
        ex6 ex6Var = new ex6(ef1.b);
        bj5 bj5Var = new bj5(0);
        bj5Var.j(13.0f, 4.0f);
        bj5Var.o(2.67f);
        bj5Var.i(-1.0f, 1.0f);
        bj5Var.i(-1.0f, -1.0f);
        bj5Var.h(11.0f, 4.0f);
        bj5Var.g(2.0f);
        bj5Var.k(7.0f, 7.0f);
        bj5Var.o(2.0f);
        bj5Var.g(-2.67f);
        bj5Var.i(-1.0f, -1.0f);
        bj5Var.i(1.0f, -1.0f);
        bj5Var.h(20.0f, 11.0f);
        bj5Var.j(6.67f, 11.0f);
        bj5Var.i(1.0f, 1.0f);
        bj5Var.i(-1.0f, 1.0f);
        kq5.B(bj5Var, 4.0f, 13.0f, -2.0f, 2.67f);
        bj5Var.j(12.0f, 16.33f);
        bj5Var.i(1.0f, 1.0f);
        uq1.B(bj5Var, 13.0f, 20.0f, -2.0f, -2.67f);
        bj5Var.i(1.0f, -1.0f);
        bj5Var.j(15.0f, 2.0f);
        bj5Var.h(9.0f, 2.0f);
        bj5Var.o(5.5f);
        bj5Var.i(3.0f, 3.0f);
        j33.x(bj5Var, 3.0f, -3.0f, 15.0f, 2.0f);
        bj5Var.j(22.0f, 9.0f);
        bj5Var.g(-5.5f);
        bj5Var.i(-3.0f, 3.0f);
        bj5Var.i(3.0f, 3.0f);
        hi0.A(bj5Var, 22.0f, 15.0f, 22.0f, 9.0f);
        bj5Var.j(7.5f, 9.0f);
        kq5.B(bj5Var, 2.0f, 9.0f, 6.0f, 5.5f);
        j33.t(bj5Var, 3.0f, -3.0f, -3.0f, -3.0f);
        bj5Var.j(12.0f, 13.5f);
        bj5Var.i(-3.0f, 3.0f);
        uq1.B(bj5Var, 9.0f, 22.0f, 6.0f, -5.5f);
        bj5Var.i(-3.0f, -3.0f);
        bj5Var.c();
        jt3.a(jt3Var, bj5Var.a, 0, ex6Var);
        kt3 kt3VarB = jt3Var.b();
        b = kt3VarB;
        return kt3VarB;
    }
}
