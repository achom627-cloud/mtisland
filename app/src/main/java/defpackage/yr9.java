package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public abstract class yr9 {
    public static final yk6 a = new yk6("TestTagsAsResourceId", false, new nj6(17));
    public static final yk6 b = new yk6("AccessibilityClassName", true, new nj6(9));
    public static final yk6 c = new yk6("CredentialRequest", false, new nj6(18));
    public static kt3 d;

    public static final void a(qc3 qc3Var, ra3 ra3Var, int i) {
        ra3 ra3Var2;
        ra3Var.c0(849767663);
        int i2 = (ra3Var.h(qc3Var) ? 4 : 2) | i;
        if (ra3Var.R(i2 & 1, (i2 & 3) != 2)) {
            ra3Var2 = ra3Var;
            b7a.a(r48.d(ln8.e(ze9.m(nt6.p(nt6.c(iu4.b, 1.0f), 3), 16.0f, 22.0f, 16.0f, 0.0f, 8), t86.b(20.0f)), ((hn4) ra3Var.j(jn4.a)).a.H, ej9.a), null, i29.c(-1184846247, new o1(qc3Var, 9), ra3Var), ra3Var2, 3072, 6);
        } else {
            ra3Var2 = ra3Var;
            ra3Var2.U();
        }
        m16 m16VarT = ra3Var2.t();
        if (m16VarT != null) {
            m16VarT.d = new aw4(qc3Var, i, 8);
        }
    }

    public static final kt3 b() {
        kt3 kt3Var = d;
        if (kt3Var != null) {
            return kt3Var;
        }
        jt3 jt3Var = new jt3("Rounded.Email", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 96);
        int i = as7.a;
        ex6 ex6Var = new ex6(ef1.b);
        bj5 bj5VarK = j33.k(20.0f, 4.0f, 4.0f, 4.0f);
        bj5VarK.e(-1.1f, 0.0f, -1.99f, 0.9f, -1.99f, 2.0f);
        bj5VarK.h(2.0f, 18.0f);
        bj5VarK.e(0.0f, 1.1f, 0.9f, 2.0f, 2.0f, 2.0f);
        bj5VarK.g(16.0f);
        bj5VarK.e(1.1f, 0.0f, 2.0f, -0.9f, 2.0f, -2.0f);
        bj5VarK.h(22.0f, 6.0f);
        bj5VarK.e(0.0f, -1.1f, -0.9f, -2.0f, -2.0f, -2.0f);
        kq5.C(bj5VarK, 19.6f, 8.25f, -7.07f, 4.42f);
        bj5VarK.e(-0.32f, 0.2f, -0.74f, 0.2f, -1.06f, 0.0f);
        bj5VarK.h(4.4f, 8.25f);
        bj5VarK.e(-0.25f, -0.16f, -0.4f, -0.43f, -0.4f, -0.72f);
        bj5VarK.e(0.0f, -0.67f, 0.73f, -1.07f, 1.3f, -0.72f);
        bj5VarK.h(12.0f, 11.0f);
        bj5VarK.i(6.7f, -4.19f);
        bj5VarK.e(0.57f, -0.35f, 1.3f, 0.05f, 1.3f, 0.72f);
        bj5VarK.e(0.0f, 0.29f, -0.15f, 0.56f, -0.4f, 0.72f);
        bj5VarK.c();
        jt3.a(jt3Var, bj5VarK.a, 0, ex6Var);
        kt3 kt3VarB = jt3Var.b();
        d = kt3VarB;
        return kt3VarB;
    }
}
