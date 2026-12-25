package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public abstract class ej9 {
    public static final il3 a = new il3(3);
    public static final /* synthetic */ int b = 0;

    public static final void a(boolean z, n93 n93Var, ra3 ra3Var, int i) {
        int i2;
        ra3Var.c0(-642000585);
        int i3 = 2;
        int i4 = 4;
        if ((i & 6) == 0) {
            i2 = (ra3Var.g(z) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= ra3Var.h(n93Var) ? 32 : 16;
        }
        if (ra3Var.R(i2 & 1, (i2 & 19) != 18)) {
            Object objA = ef4.a(ra3Var);
            if (objA == null) {
                ra3Var.a0(1512740606);
                objA = ff4.a(ra3Var);
            } else {
                ra3Var.a0(1512737723);
            }
            ra3Var.p(false);
            if (objA == null) {
                ev2.r("No NavigationEventDispatcherOwner was provided via LocalNavigationEventDispatcherOwner and no OnBackPressedDispatcherOwner was provided via LocalOnBackPressedDispatcherOwner. Please provide one of the two.");
                return;
            }
            boolean zF = ra3Var.f(objA);
            Object objO = ra3Var.O();
            lo8 lo8Var = wk1.a;
            if (zF || objO == lo8Var) {
                h15 h15Var = objA instanceof h15 ? (h15) objA : null;
                gh5 gh5VarA = h15Var != null ? h15Var.a() : null;
                fb5 fb5Var = objA instanceof fb5 ? (fb5) objA : null;
                objO = new hy(gh5VarA, fb5Var != null ? fb5Var.b() : null);
                ra3Var.k0(objO);
            }
            hy hyVar = (hy) objO;
            Object objO2 = ra3Var.O();
            if (objO2 == lo8Var) {
                objO2 = f79.j(ra3Var);
                ra3Var.k0(objO2);
            }
            gr1 gr1Var = (gr1) objO2;
            long j = ra3Var.T;
            boolean zF2 = ra3Var.f(hyVar) | ra3Var.e(j);
            Object objO3 = ra3Var.O();
            if (zF2 || objO3 == lo8Var) {
                objO3 = new ik1(gr1Var, new zr5(j, objA));
                ra3Var.k0(objO3);
            }
            ik1 ik1Var = (ik1) objO3;
            ra3Var.a0(-348514256);
            boolean zH = ra3Var.h(ik1Var) | ra3Var.h(n93Var);
            Object objO4 = ra3Var.O();
            if (zH || objO4 == lo8Var) {
                objO4 = new ga5(3, ik1Var, n93Var);
                ra3Var.k0(objO4);
            }
            f79.g((x83) objO4, ra3Var);
            int i5 = i2;
            Boolean boolValueOf = Boolean.valueOf(z);
            int i6 = i5 & 14;
            boolean zH2 = ra3Var.h(ik1Var) | (i6 == 4);
            Object objO5 = ra3Var.O();
            if (zH2 || objO5 == lo8Var) {
                objO5 = new jy(ik1Var, z, i4);
                ra3Var.k0(objO5);
            }
            aaa.b(boolValueOf, ik1Var, null, (z83) objO5, ra3Var, i6);
            boolean zH3 = ra3Var.h(hyVar) | ra3Var.h(ik1Var);
            Object objO6 = ra3Var.O();
            if (zH3 || objO6 == lo8Var) {
                objO6 = new qp5(i3, hyVar, ik1Var);
                ra3Var.k0(objO6);
            }
            f79.b(hyVar, ik1Var, (z83) objO6, ra3Var);
            ra3Var.p(false);
        } else {
            ra3Var.U();
        }
        m16 m16VarT = ra3Var.t();
        if (m16VarT != null) {
            m16VarT.d = new tq(z, n93Var, i);
        }
    }
}
