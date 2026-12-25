package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public abstract class ix9 {
    public static final Object a = new Object();
    public static boolean b;
    public static int c;
    public static kt3 d;

    /* JADX WARN: Multi-variable type inference failed */
    public static final void a(q74 q74Var, b46 b46Var, String str, lu4 lu4Var, boolean z, lu4 lu4Var2, ij1 ij1Var, ra3 ra3Var, int i) {
        int i2;
        ij1 ij1Var2;
        int i3;
        lu4 lu4VarA;
        lu4 lu4Var3;
        boolean z2;
        lu4 lu4VarC;
        boolean z3;
        lu4 lu4VarB;
        boolean z4;
        lu4 lu4Var4;
        lu4 lu4Var5;
        boolean z5;
        lu4 lu4VarB2;
        q74Var.getClass();
        b46Var.getClass();
        ra3Var.c0(346306449);
        int i4 = 4;
        if ((i & 6) == 0) {
            i2 = (ra3Var.f(q74Var) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= ra3Var.f(b46Var) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= ra3Var.h(str) ? 256 : 128;
        }
        int i5 = i2 | 27648;
        if ((196608 & i) == 0) {
            i5 = 93184 | i2;
        }
        if ((1572864 & i) == 0) {
            ij1Var2 = ij1Var;
            i5 |= ra3Var.h(ij1Var2) ? 1048576 : 524288;
        } else {
            ij1Var2 = ij1Var;
        }
        if ((599187 & i5) == 599186 && ra3Var.D()) {
            ra3Var.U();
            lu4Var4 = lu4Var;
            z4 = z;
            lu4Var5 = lu4Var2;
        } else {
            ra3Var.W();
            int i6 = i & 1;
            iu4 iu4Var = iu4.b;
            if (i6 == 0 || ra3Var.A()) {
                i3 = i5 & (-458753);
                lu4VarA = q74.a(q74Var, iu4Var);
                lu4Var3 = iu4Var;
                z2 = true;
            } else {
                ra3Var.U();
                lu4Var3 = lu4Var;
                lu4VarA = lu4Var2;
                i3 = i5 & (-458753);
                z2 = z;
            }
            ra3Var.q();
            ra3Var.a0(-1662944388);
            int i7 = i3 & 112;
            boolean z6 = i7 == 32;
            Object objO = ra3Var.O();
            lo8 lo8Var = wk1.a;
            if (z6 || objO == lo8Var) {
                objO = new r36(b46Var, i4);
                ra3Var.k0(objO);
            }
            ra3Var.p(false);
            mc2 mc2VarE = a5a.e((x83) objO);
            mc2 mc2VarE2 = a5a.e(new n36(1, str, b46Var));
            if (((Boolean) mc2VarE2.getValue()).booleanValue()) {
                ra3Var.a0(-11550209);
                s08 s08Var = new s08(1.0f);
                int iOrdinal = ((vd5) mc2VarE.getValue()).ordinal();
                if (iOrdinal == 0) {
                    ra3Var.a0(-1662936154);
                    ra3Var.a0(-1662935720);
                    boolean z7 = i7 == 32;
                    Object objO2 = ra3Var.O();
                    if (z7 || objO2 == lo8Var) {
                        z5 = false;
                        objO2 = new y36(b46Var, 0 == true ? 1 : 0);
                        ra3Var.k0(objO2);
                    } else {
                        z5 = false;
                    }
                    ra3Var.p(z5);
                    lu4VarB2 = j89.b(iu4Var, (z83) objO2);
                    ra3Var.p(z5);
                } else {
                    if (iOrdinal != 1) {
                        throw j33.c(-1663429177, ra3Var, false);
                    }
                    ra3Var.a0(-1662931418);
                    ra3Var.a0(-1662930984);
                    boolean z8 = i7 == 32;
                    Object objO3 = ra3Var.O();
                    if (z8 || objO3 == lo8Var) {
                        objO3 = new y36(b46Var, 1);
                        ra3Var.k0(objO3);
                    }
                    ra3Var.p(false);
                    lu4 lu4VarB3 = j89.b(iu4Var, (z83) objO3);
                    ra3Var.p(false);
                    z5 = false;
                    lu4VarB2 = lu4VarB3;
                }
                lu4VarC = s08Var.c(lu4VarB2);
                ra3Var.p(z5);
            } else if (str.equals(b46Var.s.getValue())) {
                ra3Var.a0(-11093021);
                s08 s08Var2 = new s08(1.0f);
                int iOrdinal2 = ((vd5) mc2VarE.getValue()).ordinal();
                if (iOrdinal2 != 0) {
                    if (iOrdinal2 != 1) {
                        throw j33.c(-1663429177, ra3Var, false);
                    }
                    ra3Var.a0(-1662916236);
                    ra3Var.a0(-1662915802);
                    boolean z9 = i7 == 32;
                    Object objO4 = ra3Var.O();
                    if (z9 || objO4 == lo8Var) {
                        objO4 = new y36(b46Var, 3);
                        ra3Var.k0(objO4);
                    }
                    z3 = false;
                    ra3Var.p(false);
                    lu4VarB = j89.b(iu4Var, (z83) objO4);
                    ra3Var.p(false);
                } else {
                    ra3Var.a0(-1662921420);
                    ra3Var.a0(-1662920986);
                    boolean z10 = i7 == 32;
                    Object objO5 = ra3Var.O();
                    if (z10 || objO5 == lo8Var) {
                        objO5 = new y36(b46Var, 2);
                        ra3Var.k0(objO5);
                    }
                    z3 = false;
                    ra3Var.p(false);
                    lu4VarB = j89.b(iu4Var, (z83) objO5);
                    ra3Var.p(false);
                }
                lu4VarC = s08Var2.c(lu4VarB);
                ra3Var.p(z3);
            } else {
                ra3Var.a0(-10663144);
                ra3Var.p(false);
                lu4VarC = lu4VarA;
            }
            z4 = z2;
            gx9.a(b46Var, str, lu4Var3.c(lu4VarC), z4, ((Boolean) mc2VarE2.getValue()).booleanValue(), ij1Var2, ra3Var, 466046 & (i3 >> 3));
            lu4Var4 = lu4Var3;
            lu4Var5 = lu4VarA;
        }
        m16 m16VarT = ra3Var.t();
        if (m16VarT != null) {
            m16VarT.d = new x36(q74Var, b46Var, str, lu4Var4, z4, lu4Var5, ij1Var, i);
        }
    }

    public static final kt3 b() {
        kt3 kt3Var = d;
        if (kt3Var != null) {
            return kt3Var;
        }
        jt3 jt3Var = new jt3("Rounded.FactCheck", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 96);
        ex6 ex6Var = new ex6(ef1.b);
        bj5 bj5VarJ = j33.j(20.0f, 3.0f, 4.0f);
        bj5VarJ.d(2.9f, 3.0f, 2.0f, 3.9f, 2.0f, 5.0f);
        bj5VarJ.o(14.0f);
        bj5VarJ.e(0.0f, 1.1f, 0.9f, 2.0f, 2.0f, 2.0f);
        bj5VarJ.g(16.0f);
        bj5VarJ.e(1.1f, 0.0f, 2.0f, -0.9f, 2.0f, -2.0f);
        bj5VarJ.n(5.0f);
        bj5VarJ.d(22.0f, 3.9f, 21.1f, 3.0f, 20.0f, 3.0f);
        bj5VarJ.c();
        bj5VarJ.j(9.0f, 17.0f);
        bj5VarJ.f(6.0f);
        bj5VarJ.e(-0.55f, 0.0f, -1.0f, -0.45f, -1.0f, -1.0f);
        bj5VarJ.e(0.0f, -0.55f, 0.45f, -1.0f, 1.0f, -1.0f);
        bj5VarJ.g(3.0f);
        bj5VarJ.e(0.55f, 0.0f, 1.0f, 0.45f, 1.0f, 1.0f);
        bj5VarJ.d(10.0f, 16.55f, 9.55f, 17.0f, 9.0f, 17.0f);
        bj5VarJ.c();
        bj5VarJ.j(9.0f, 13.0f);
        bj5VarJ.f(6.0f);
        bj5VarJ.e(-0.55f, 0.0f, -1.0f, -0.45f, -1.0f, -1.0f);
        bj5VarJ.e(0.0f, -0.55f, 0.45f, -1.0f, 1.0f, -1.0f);
        bj5VarJ.g(3.0f);
        bj5VarJ.e(0.55f, 0.0f, 1.0f, 0.45f, 1.0f, 1.0f);
        bj5VarJ.d(10.0f, 12.55f, 9.55f, 13.0f, 9.0f, 13.0f);
        bj5VarJ.c();
        bj5VarJ.j(9.0f, 9.0f);
        bj5VarJ.f(6.0f);
        bj5VarJ.d(5.45f, 9.0f, 5.0f, 8.55f, 5.0f, 8.0f);
        bj5VarJ.e(0.0f, -0.55f, 0.45f, -1.0f, 1.0f, -1.0f);
        bj5VarJ.g(3.0f);
        bj5VarJ.e(0.55f, 0.0f, 1.0f, 0.45f, 1.0f, 1.0f);
        bj5VarJ.d(10.0f, 8.55f, 9.55f, 9.0f, 9.0f, 9.0f);
        kq5.C(bj5VarJ, 18.7f, 11.12f, -3.17f, 3.17f);
        bj5VarJ.e(-0.39f, 0.39f, -1.03f, 0.39f, -1.42f, 0.0f);
        bj5VarJ.i(-1.41f, -1.42f);
        bj5VarJ.e(-0.39f, -0.39f, -0.39f, -1.02f, 0.0f, -1.41f);
        bj5VarJ.e(0.39f, -0.39f, 1.02f, -0.39f, 1.41f, 0.0f);
        bj5VarJ.i(0.71f, 0.71f);
        bj5VarJ.i(2.47f, -2.47f);
        bj5VarJ.e(0.39f, -0.39f, 1.02f, -0.39f, 1.41f, 0.0f);
        bj5VarJ.i(0.01f, 0.01f);
        bj5VarJ.d(19.09f, 10.1f, 19.09f, 10.74f, 18.7f, 11.12f);
        bj5VarJ.c();
        jt3.a(jt3Var, bj5VarJ.a, 1, ex6Var);
        kt3 kt3VarB = jt3Var.b();
        d = kt3VarB;
        return kt3VarB;
    }
}
