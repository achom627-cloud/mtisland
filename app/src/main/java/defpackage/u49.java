package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public abstract class u49 {
    public static final ij1 a = new ij1(1882288282, false, new lj1(29));
    public static kt3 b;
    public static kt3 c;

    public static final void a(final lu4 lu4Var, final int i, final float f, ra3 ra3Var, final int i2) {
        lu4Var.getClass();
        ra3Var.c0(-616883015);
        int i3 = i2 | (ra3Var.f(lu4Var) ? 4 : 2) | (ra3Var.d(i) ? 32 : 16);
        if (ra3Var.R(i3 & 1, (i3 & 147) != 146)) {
            ra3Var.W();
            if ((i2 & 1) != 0 && !ra3Var.A()) {
                ra3Var.U();
            }
            ra3Var.q();
            String strC = p6a.c(i, ra3Var);
            lu4 lu4VarM = ze9.m(lu4Var, 8.0f, 22.0f, 0.0f, f, 4);
            i07 i07Var = jn4.a;
            nc7.b(strC, lu4VarM, ((hn4) ra3Var.j(i07Var)).a.a, null, 0L, null, null, 0L, null, 0L, 0, false, 0, 0, ((hn4) ra3Var.j(i07Var)).b.h, ra3Var, 0, 0, 131064);
        } else {
            ra3Var.U();
        }
        m16 m16VarT = ra3Var.t();
        if (m16VarT != null) {
            m16VarT.d = new n93(i, f, i2) { // from class: e55
                public final /* synthetic */ int V;
                public final /* synthetic */ float W;

                @Override // defpackage.n93
                public final Object k(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int iJ = hv9.j(385);
                    u49.a(this.U, this.V, this.W, (ra3) obj, iJ);
                    return mm7.a;
                }
            };
        }
    }

    public static final kt3 b() {
        kt3 kt3Var = b;
        if (kt3Var != null) {
            return kt3Var;
        }
        jt3 jt3Var = new jt3("Rounded.ContentCut", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 96);
        int i = as7.a;
        ex6 ex6Var = new ex6(ef1.b);
        bj5 bj5VarI = j33.i(9.64f, 7.64f);
        bj5VarI.e(0.29f, -0.62f, 0.42f, -1.33f, 0.34f, -2.09f);
        bj5VarI.e(-0.19f, -1.73f, -1.54f, -3.2f, -3.26f, -3.49f);
        bj5VarI.e(-2.77f, -0.48f, -5.14f, 1.89f, -4.66f, 4.65f);
        bj5VarI.e(0.3f, 1.72f, 1.76f, 3.07f, 3.49f, 3.26f);
        bj5VarI.e(0.76f, 0.08f, 1.46f, -0.05f, 2.09f, -0.34f);
        bj5VarI.h(10.0f, 12.0f);
        bj5VarI.i(-2.36f, 2.36f);
        bj5VarI.e(-0.62f, -0.29f, -1.33f, -0.42f, -2.09f, -0.34f);
        bj5VarI.e(-1.73f, 0.19f, -3.2f, 1.54f, -3.49f, 3.26f);
        bj5VarI.e(-0.48f, 2.77f, 1.89f, 5.13f, 4.65f, 4.65f);
        bj5VarI.e(1.72f, -0.3f, 3.07f, -1.76f, 3.26f, -3.49f);
        bj5VarI.e(0.08f, -0.76f, -0.05f, -1.46f, -0.34f, -2.09f);
        bj5VarI.h(12.0f, 14.0f);
        bj5VarI.i(7.59f, 7.59f);
        bj5VarI.e(0.89f, 0.89f, 2.41f, 0.26f, 2.41f, -1.0f);
        bj5VarI.o(-0.01f);
        bj5VarI.e(0.0f, -0.37f, -0.15f, -0.73f, -0.41f, -1.0f);
        hi0.z(bj5VarI, 9.64f, 7.64f, 6.0f, 8.0f);
        bj5VarI.e(-1.1f, 0.0f, -2.0f, -0.89f, -2.0f, -2.0f);
        bj5VarI.m(0.9f, -2.0f, 2.0f, -2.0f);
        bj5VarI.m(2.0f, 0.89f, 2.0f, 2.0f);
        bj5VarI.m(-0.9f, 2.0f, -2.0f, 2.0f);
        bj5VarI.c();
        bj5VarI.j(6.0f, 20.0f);
        bj5VarI.e(-1.1f, 0.0f, -2.0f, -0.89f, -2.0f, -2.0f);
        bj5VarI.m(0.9f, -2.0f, 2.0f, -2.0f);
        bj5VarI.m(2.0f, 0.89f, 2.0f, 2.0f);
        bj5VarI.m(-0.9f, 2.0f, -2.0f, 2.0f);
        bj5VarI.c();
        bj5VarI.j(12.0f, 12.5f);
        bj5VarI.e(-0.28f, 0.0f, -0.5f, -0.22f, -0.5f, -0.5f);
        bj5VarI.m(0.22f, -0.5f, 0.5f, -0.5f);
        bj5VarI.m(0.5f, 0.22f, 0.5f, 0.5f);
        bj5VarI.m(-0.22f, 0.5f, -0.5f, 0.5f);
        hi0.y(bj5VarI, 19.59f, 2.41f, 13.0f, 9.0f);
        bj5VarI.i(2.0f, 2.0f);
        bj5VarI.i(6.59f, -6.59f);
        bj5VarI.e(0.26f, -0.26f, 0.41f, -0.62f, 0.41f, -1.0f);
        bj5VarI.h(22.0f, 3.4f);
        bj5VarI.e(0.0f, -1.25f, -1.52f, -1.88f, -2.41f, -0.99f);
        bj5VarI.c();
        jt3.a(jt3Var, bj5VarI.a, 0, ex6Var);
        kt3 kt3VarB = jt3Var.b();
        b = kt3VarB;
        return kt3VarB;
    }

    public static final kt3 c() {
        kt3 kt3Var = c;
        if (kt3Var != null) {
            return kt3Var;
        }
        jt3 jt3Var = new jt3("Outlined.Wifi", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 96);
        int i = as7.a;
        ex6 ex6Var = new ex6(ef1.b);
        bj5 bj5VarW = j33.w(1.0f, 9.0f, 2.0f, 2.0f);
        bj5VarW.e(4.97f, -4.97f, 13.03f, -4.97f, 18.0f, 0.0f);
        bj5VarW.i(2.0f, -2.0f);
        bj5VarW.d(16.93f, 2.93f, 7.08f, 2.93f, 1.0f, 9.0f);
        kq5.C(bj5VarW, 9.0f, 17.0f, 3.0f, 3.0f);
        bj5VarW.i(3.0f, -3.0f);
        bj5VarW.e(-1.65f, -1.66f, -4.34f, -1.66f, -6.0f, 0.0f);
        kq5.C(bj5VarW, 5.0f, 13.0f, 2.0f, 2.0f);
        bj5VarW.e(2.76f, -2.76f, 7.24f, -2.76f, 10.0f, 0.0f);
        bj5VarW.i(2.0f, -2.0f);
        bj5VarW.d(15.14f, 9.14f, 8.87f, 9.14f, 5.0f, 13.0f);
        bj5VarW.c();
        jt3.a(jt3Var, bj5VarW.a, 0, ex6Var);
        kt3 kt3VarB = jt3Var.b();
        c = kt3VarB;
        return kt3VarB;
    }
}
