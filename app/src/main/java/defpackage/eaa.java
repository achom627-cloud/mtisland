package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public abstract class eaa {
    public static kt3 a;

    public static final void a(i36 i36Var, sc7 sc7Var) {
        if (!sc7Var.d() || sc7Var.a.f == 3) {
            return;
        }
        long j = sc7Var.c;
        i36.G(i36Var, (int) (j >> 32), (int) (j & 4294967295L), 16);
    }

    public static void b(lj2 lj2Var, sc7 sc7Var, long j, long j2) {
        vv4 vv4Var = sc7Var.b;
        rc7 rc7Var = sc7Var.a;
        px6 px6Var = rc7Var.b.a;
        io6 io6Var = px6Var.n;
        ga7 ga7Var = px6Var.m;
        mj2 mj2Var = px6Var.p;
        ic1 ic1VarJ = lj2Var.J();
        long jY = ic1VarJ.y();
        ic1VarJ.q().m();
        try {
            i36 i36Var = (i36) ic1VarJ.V;
            i36Var.U(Float.intBitsToFloat((int) (j2 >> 32)), Float.intBitsToFloat((int) (j2 & 4294967295L)));
            a(i36Var, sc7Var);
            hd7 hd7Var = rc7Var.b;
            x80 x80VarB = hd7Var.a.a.b();
            if (x80VarB == null || j != 16) {
                vv4Var.i(lj2Var.J().q(), j9a.b(Float.NaN, j != 16 ? j : hd7Var.b()), io6Var, ga7Var, mj2Var, 3);
            } else {
                vv4Var.k(lj2Var.J().q(), x80VarB, Float.isNaN(Float.NaN) ? hd7Var.a.a.c() : Float.NaN, io6Var, ga7Var, mj2Var);
            }
        } finally {
            uq1.r(ic1VarJ, jY);
        }
    }

    public static final kt3 c() {
        kt3 kt3Var = a;
        if (kt3Var != null) {
            return kt3Var;
        }
        jt3 jt3Var = new jt3("Rounded.LightMode", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 96);
        int i = as7.a;
        ex6 ex6Var = new ex6(ef1.b);
        bj5 bj5VarI = j33.i(12.0f, 7.0f);
        bj5VarI.e(-2.76f, 0.0f, -5.0f, 2.24f, -5.0f, 5.0f);
        bj5VarI.m(2.24f, 5.0f, 5.0f, 5.0f);
        bj5VarI.m(5.0f, -2.24f, 5.0f, -5.0f);
        bj5VarI.l(14.76f, 7.0f, 12.0f, 7.0f);
        hi0.z(bj5VarI, 12.0f, 7.0f, 2.0f, 13.0f);
        bj5VarI.i(2.0f, 0.0f);
        bj5VarI.e(0.55f, 0.0f, 1.0f, -0.45f, 1.0f, -1.0f);
        bj5VarI.m(-0.45f, -1.0f, -1.0f, -1.0f);
        bj5VarI.i(-2.0f, 0.0f);
        bj5VarI.e(-0.55f, 0.0f, -1.0f, 0.45f, -1.0f, 1.0f);
        bj5VarI.l(1.45f, 13.0f, 2.0f, 13.0f);
        kq5.C(bj5VarI, 20.0f, 13.0f, 2.0f, 0.0f);
        bj5VarI.e(0.55f, 0.0f, 1.0f, -0.45f, 1.0f, -1.0f);
        bj5VarI.m(-0.45f, -1.0f, -1.0f, -1.0f);
        bj5VarI.i(-2.0f, 0.0f);
        bj5VarI.e(-0.55f, 0.0f, -1.0f, 0.45f, -1.0f, 1.0f);
        bj5VarI.l(19.45f, 13.0f, 20.0f, 13.0f);
        kq5.u(bj5VarI, 11.0f, 2.0f, 2.0f);
        bj5VarI.e(0.0f, 0.55f, 0.45f, 1.0f, 1.0f, 1.0f);
        bj5VarI.m(1.0f, -0.45f, 1.0f, -1.0f);
        bj5VarI.n(2.0f);
        bj5VarI.e(0.0f, -0.55f, -0.45f, -1.0f, -1.0f, -1.0f);
        bj5VarI.l(11.0f, 1.45f, 11.0f, 2.0f);
        kq5.u(bj5VarI, 11.0f, 20.0f, 2.0f);
        bj5VarI.e(0.0f, 0.55f, 0.45f, 1.0f, 1.0f, 1.0f);
        bj5VarI.m(1.0f, -0.45f, 1.0f, -1.0f);
        bj5VarI.o(-2.0f);
        bj5VarI.e(0.0f, -0.55f, -0.45f, -1.0f, -1.0f, -1.0f);
        bj5VarI.d(11.45f, 19.0f, 11.0f, 19.45f, 11.0f, 20.0f);
        bj5VarI.c();
        bj5VarI.j(5.99f, 4.58f);
        bj5VarI.e(-0.39f, -0.39f, -1.03f, -0.39f, -1.41f, 0.0f);
        bj5VarI.e(-0.39f, 0.39f, -0.39f, 1.03f, 0.0f, 1.41f);
        bj5VarI.i(1.06f, 1.06f);
        bj5VarI.e(0.39f, 0.39f, 1.03f, 0.39f, 1.41f, 0.0f);
        bj5VarI.m(0.39f, -1.03f, 0.0f, -1.41f);
        hi0.z(bj5VarI, 5.99f, 4.58f, 18.36f, 16.95f);
        bj5VarI.e(-0.39f, -0.39f, -1.03f, -0.39f, -1.41f, 0.0f);
        bj5VarI.e(-0.39f, 0.39f, -0.39f, 1.03f, 0.0f, 1.41f);
        bj5VarI.i(1.06f, 1.06f);
        bj5VarI.e(0.39f, 0.39f, 1.03f, 0.39f, 1.41f, 0.0f);
        bj5VarI.e(0.39f, -0.39f, 0.39f, -1.03f, 0.0f, -1.41f);
        hi0.z(bj5VarI, 18.36f, 16.95f, 19.42f, 5.99f);
        bj5VarI.e(0.39f, -0.39f, 0.39f, -1.03f, 0.0f, -1.41f);
        bj5VarI.e(-0.39f, -0.39f, -1.03f, -0.39f, -1.41f, 0.0f);
        bj5VarI.i(-1.06f, 1.06f);
        bj5VarI.e(-0.39f, 0.39f, -0.39f, 1.03f, 0.0f, 1.41f);
        bj5VarI.m(1.03f, 0.39f, 1.41f, 0.0f);
        hi0.z(bj5VarI, 19.42f, 5.99f, 7.05f, 18.36f);
        bj5VarI.e(0.39f, -0.39f, 0.39f, -1.03f, 0.0f, -1.41f);
        bj5VarI.e(-0.39f, -0.39f, -1.03f, -0.39f, -1.41f, 0.0f);
        bj5VarI.i(-1.06f, 1.06f);
        bj5VarI.e(-0.39f, 0.39f, -0.39f, 1.03f, 0.0f, 1.41f);
        bj5VarI.m(1.03f, 0.39f, 1.41f, 0.0f);
        bj5VarI.h(7.05f, 18.36f);
        bj5VarI.c();
        jt3.a(jt3Var, bj5VarI.a, 0, ex6Var);
        kt3 kt3VarB = jt3Var.b();
        a = kt3VarB;
        return kt3VarB;
    }

    public static boolean d(int i) {
        return i == 6 || i == 1 || i == 2 || i == 4;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0008  */
    /* JADX WARN: Code duplicated, block: B:9:0x000c A[PHI: r1
      0x000c: PHI (r1v7 int) = (r1v0 int), (r1v1 int), (r1v2 int) binds: [B:8:0x000a, B:11:0x0010, B:30:0x002f] A[DONT_GENERATE, DONT_INLINE]] */
    public static bw e(int i) {
        int i2 = 6;
        if (i != 0) {
            int i3 = 1;
            if (i == 1) {
                i2 = 2;
            } else if (i == 2) {
                i2 = i3;
            } else {
                i3 = 5;
                if (i == 3) {
                    i2 = i3;
                } else if (i == 4) {
                    i2 = 3;
                } else if (i != 5) {
                    if (i == 6) {
                        i2 = 2;
                    } else {
                        i3 = 7;
                        if (i != 7 && i != 8) {
                            if (i == 9) {
                                i2 = 4;
                            } else if (i == 10) {
                                i2 = i3;
                            } else if (i != 11 && i != 12 && i != 13) {
                                throw new IllegalArgumentException("Unexpected CameraError: " + ((Object) ph0.a(i)));
                            }
                        }
                    }
                }
            }
        }
        return new bw(i2);
    }
}
