package defpackage;

import com.pryshedko.mtisland.R;
import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public abstract class h0a {
    public static kt3 a;
    public static kt3 b;

    public static final void a(j6 j6Var, q05 q05Var, ra3 ra3Var, int i) {
        j6 j6Var2;
        int i2;
        ra3Var.c0(769094848);
        int i3 = i | 2 | (ra3Var.h(q05Var) ? 32 : 16);
        int i4 = 0;
        int i5 = 1;
        if (ra3Var.R(i3 & 1, (i3 & 19) != 18)) {
            ra3Var.W();
            if ((i & 1) == 0 || ra3Var.A()) {
                ju7 ju7VarA = if4.a(ra3Var);
                if (ju7VarA == null) {
                    ev2.r("No ViewModelStoreOwner was provided via LocalViewModelStoreOwner");
                    return;
                } else {
                    j6Var2 = (j6) fz8.c(m26.a(j6.class), ju7VarA, o3a.c(iz8.d(ju7VarA), ra3Var), iz8.c(ju7VarA), ra3Var);
                    i2 = i3 & (-15);
                }
            } else {
                ra3Var.U();
                i2 = i3 & (-15);
                j6Var2 = j6Var;
            }
            ra3Var.q();
            r67 r67Var = r67.V;
            cs9.d(qz8.l(new tl2(new p67(null, null, null, r67Var, null, null, 72, 439), i29.c(2138702588, new f6(j6Var2, i4), ra3Var)), new tl2(new p67(null, null, null, r67Var, null, null, 73, 439), i29.c(-1562776037, new f6(j6Var2, i5), ra3Var)), new tl2(new p67(null, null, null, r67Var, null, null, 74, 311), i29.c(-969287366, new f6(j6Var2, 2), ra3Var))), j6Var2, q05Var, ra3Var, 72 | ((i2 << 3) & 896));
        } else {
            ra3Var.U();
            j6Var2 = j6Var;
        }
        m16 m16VarT = ra3Var.t();
        if (m16VarT != null) {
            m16VarT.d = new ud0(i, j6Var2, q05Var, 8);
        }
    }

    public static final void b(int i, k21 k21Var, x83 x83Var, ra3 ra3Var, boolean z) {
        x83Var.getClass();
        k21Var.getClass();
        ra3Var.c0(-1725398951);
        int i2 = (ra3Var.g(z) ? 32 : 16) | i | (ra3Var.h(x83Var) ? 256 : 128) | (ra3Var.h(k21Var) ? 2048 : 1024);
        if (ra3Var.R(i2 & 1, (i2 & 1171) != 1170)) {
            String strC = p6a.c(R.string.test_notification_title, ra3Var);
            String strC2 = p6a.c(R.string.test_call_button_1, ra3Var);
            String strC3 = p6a.c(R.string.test_call_button_2, ra3Var);
            lu4 lu4VarP = nt6.p(iu4.b, 3);
            Object objO = ra3Var.O();
            if (objO == wk1.a) {
                objO = new g1(7);
                ra3Var.k0(objO);
            }
            e49.b(pk6.a(lu4VarP, (z83) objO), z, x83Var, false, false, false, i29.c(145331827, new g6(z, k21Var, strC, strC2, strC3, 0), ra3Var), ra3Var, (i2 & 112) | 1572864 | (i2 & 896), 56);
        } else {
            ra3Var.U();
        }
        m16 m16VarT = ra3Var.t();
        if (m16VarT != null) {
            m16VarT.d = new h6(z, x83Var, k21Var, i, 0);
        }
    }

    public static final kt3 c() {
        kt3 kt3Var = a;
        if (kt3Var != null) {
            return kt3Var;
        }
        jt3 jt3Var = new jt3("Outlined.Fluorescent", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 96);
        int i = as7.a;
        long j = ef1.b;
        ex6 ex6Var = new ex6(j);
        bj5 bj5Var = new bj5(0);
        bj5Var.j(5.0f, 15.0f);
        bj5Var.g(14.0f);
        bj5Var.n(9.0f);
        bj5Var.f(5.0f);
        bj5Var.n(15.0f);
        bj5Var.c();
        bj5Var.j(7.0f, 11.0f);
        bj5Var.g(10.0f);
        bj5Var.o(2.0f);
        bj5Var.f(7.0f);
        bj5Var.n(11.0f);
        bj5Var.c();
        jt3.a(jt3Var, bj5Var.a, 0, ex6Var);
        ex6 ex6Var2 = new ex6(j);
        ArrayList arrayList = new ArrayList(32);
        arrayList.add(new lj5(11.0f, 2.0f));
        arrayList.add(new rj5(2.0f));
        arrayList.add(new xj5(3.0f));
        arrayList.add(new rj5(-2.0f));
        hj5 hj5Var = hj5.c;
        arrayList.add(hj5Var);
        jt3.a(jt3Var, arrayList, 0, ex6Var2);
        ex6 ex6Var3 = new ex6(j);
        ArrayList arrayList2 = new ArrayList(32);
        arrayList2.add(new lj5(17.286f, 6.399f));
        arrayList2.add(new sj5(1.79f, -1.802f));
        arrayList2.add(new sj5(1.419f, 1.409f));
        arrayList2.add(new sj5(-1.79f, 1.802f));
        arrayList2.add(hj5Var);
        jt3.a(jt3Var, arrayList2, 0, ex6Var3);
        ex6 ex6Var4 = new ex6(j);
        ArrayList arrayList3 = new ArrayList(32);
        arrayList3.add(new lj5(11.0f, 19.0f));
        arrayList3.add(new rj5(2.0f));
        arrayList3.add(new xj5(3.0f));
        arrayList3.add(new rj5(-2.0f));
        arrayList3.add(hj5Var);
        jt3.a(jt3Var, arrayList3, 0, ex6Var4);
        ex6 ex6Var5 = new ex6(j);
        ArrayList arrayList4 = new ArrayList(32);
        arrayList4.add(new lj5(17.29f, 17.71f));
        arrayList4.add(new sj5(1.79f, 1.8f));
        arrayList4.add(new sj5(1.42f, -1.42f));
        arrayList4.add(new sj5(-1.8f, -1.79f));
        arrayList4.add(hj5Var);
        jt3.a(jt3Var, arrayList4, 0, ex6Var5);
        ex6 ex6Var6 = new ex6(j);
        ArrayList arrayList5 = new ArrayList(32);
        arrayList5.add(new lj5(3.495f, 6.009f));
        arrayList5.add(new sj5(1.407f, -1.407f));
        arrayList5.add(new sj5(1.789f, 1.789f));
        arrayList5.add(new sj5(-1.407f, 1.407f));
        arrayList5.add(hj5Var);
        jt3.a(jt3Var, arrayList5, 0, ex6Var6);
        ex6 ex6Var7 = new ex6(j);
        ArrayList arrayList6 = new ArrayList(32);
        arrayList6.add(new lj5(3.492f, 18.076f));
        arrayList6.add(new sj5(1.802f, -1.79f));
        arrayList6.add(new sj5(1.409f, 1.419f));
        arrayList6.add(new sj5(-1.802f, 1.79f));
        arrayList6.add(hj5Var);
        jt3.a(jt3Var, arrayList6, 0, ex6Var7);
        kt3 kt3VarB = jt3Var.b();
        a = kt3VarB;
        return kt3VarB;
    }

    public static final kt3 d() {
        kt3 kt3Var = b;
        if (kt3Var != null) {
            return kt3Var;
        }
        jt3 jt3Var = new jt3("Rounded.Schedule", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 96);
        int i = as7.a;
        ex6 ex6Var = new ex6(ef1.b);
        bj5 bj5VarI = j33.i(11.99f, 2.0f);
        bj5VarI.d(6.47f, 2.0f, 2.0f, 6.48f, 2.0f, 12.0f);
        bj5VarI.m(4.47f, 10.0f, 9.99f, 10.0f);
        bj5VarI.d(17.52f, 22.0f, 22.0f, 17.52f, 22.0f, 12.0f);
        bj5VarI.l(17.52f, 2.0f, 11.99f, 2.0f);
        bj5VarI.c();
        bj5VarI.j(12.0f, 20.0f);
        bj5VarI.e(-4.42f, 0.0f, -8.0f, -3.58f, -8.0f, -8.0f);
        bj5VarI.m(3.58f, -8.0f, 8.0f, -8.0f);
        bj5VarI.m(8.0f, 3.58f, 8.0f, 8.0f);
        bj5VarI.m(-3.58f, 8.0f, -8.0f, 8.0f);
        hi0.t(bj5VarI, 11.78f, 7.0f, -0.06f);
        bj5VarI.e(-0.4f, 0.0f, -0.72f, 0.32f, -0.72f, 0.72f);
        bj5VarI.o(4.72f);
        bj5VarI.e(0.0f, 0.35f, 0.18f, 0.68f, 0.49f, 0.86f);
        bj5VarI.i(4.15f, 2.49f);
        bj5VarI.e(0.34f, 0.2f, 0.78f, 0.1f, 0.98f, -0.24f);
        bj5VarI.e(0.21f, -0.34f, 0.1f, -0.79f, -0.25f, -0.99f);
        bj5VarI.i(-3.87f, -2.3f);
        bj5VarI.h(12.5f, 7.72f);
        bj5VarI.e(0.0f, -0.4f, -0.32f, -0.72f, -0.72f, -0.72f);
        bj5VarI.c();
        jt3.a(jt3Var, bj5VarI.a, 0, ex6Var);
        kt3 kt3VarB = jt3Var.b();
        b = kt3VarB;
        return kt3VarB;
    }
}
