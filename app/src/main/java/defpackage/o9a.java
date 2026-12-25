package defpackage;

import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public abstract class o9a {
    public static kt3 a;

    public static final void a(bz6 bz6Var, lu4 lu4Var, va4 va4Var, wf5 wf5Var, ks ksVar, v03 v03Var, boolean z, ie ieVar, z83 z83Var, ra3 ra3Var, int i) {
        va4 va4Var2;
        v03 v03Var2;
        boolean z2;
        ie ieVar2;
        ie ieVarB;
        int i2;
        va4 va4Var3;
        ra3Var.c0(-578931208);
        int i3 = i | (ra3Var.f(bz6Var) ? 4 : 2) | (ra3Var.f(lu4Var) ? 32 : 16) | 128 | (ra3Var.f(wf5Var) ? 2048 : 1024) | 221184 | (ra3Var.f(ksVar) ? 1048576 : 524288) | 373293056;
        int i4 = ra3Var.h(z83Var) ? 4 : 2;
        if (ra3Var.R(i3 & 1, ((306783379 & i3) == 306783378 && (i4 & 3) == 2) ? false : true)) {
            ra3Var.W();
            int i5 = i & 1;
            Object obj = wk1.a;
            if (i5 == 0 || ra3Var.A()) {
                Object[] objArr = new Object[0];
                e26 e26Var = va4.x;
                boolean zD = ra3Var.d(0) | ra3Var.d(0);
                Object objO = ra3Var.O();
                if (zD || objO == obj) {
                    objO = new e04(8);
                    ra3Var.k0(objO);
                }
                va4 va4Var4 = (va4) iw9.d(objArr, e26Var, (x83) objO, ra3Var, 0);
                q82 q82VarA = sy6.a(ra3Var);
                boolean zF = ra3Var.f(q82VarA);
                Object objO2 = ra3Var.O();
                if (zF || objO2 == obj) {
                    objO2 = new g92(q82VarA);
                    ra3Var.k0(objO2);
                }
                ieVarB = kf5.b(ra3Var);
                i2 = i3 & (-1908409217);
                va4Var3 = va4Var4;
                v03Var2 = (g92) objO2;
                z2 = true;
            } else {
                ra3Var.U();
                v03Var2 = v03Var;
                ieVarB = ieVar;
                i2 = i3 & (-1908409217);
                va4Var3 = va4Var;
                z2 = z;
            }
            ra3Var.q();
            float fB = ksVar.b();
            int i6 = ((i2 >> 3) & 896) | (i2 & 14) | ((i2 >> 15) & 112);
            boolean z3 = ((((i6 & 14) ^ 6) > 4 && ra3Var.f(bz6Var)) || (i6 & 6) == 4) | ((((i6 & 112) ^ 48) > 32 && ra3Var.f(ksVar)) || (i6 & 48) == 32) | ((((i6 & 896) ^ 384) > 256 && ra3Var.f(wf5Var)) || (i6 & 384) == 256);
            Object objO3 = ra3Var.O();
            if (z3 || objO3 == obj) {
                objO3 = new ta4(new e8(24, wf5Var, bz6Var, ksVar));
                ra3Var.k0(objO3);
            }
            ieVar2 = ieVarB;
            q9a.a(va4Var3, (ta4) objO3, lu4Var, wf5Var, v03Var2, z2, ieVar2, fB, z83Var, ra3Var, ((i2 << 3) & 57344) | 48 | ((i2 << 6) & 7168) | 818085888, (i4 << 3) & 112);
            va4Var2 = va4Var3;
        } else {
            ra3Var.U();
            va4Var2 = va4Var;
            v03Var2 = v03Var;
            z2 = z;
            ieVar2 = ieVar;
        }
        m16 m16VarT = ra3Var.t();
        if (m16VarT != null) {
            m16VarT.d = new jn(bz6Var, lu4Var, va4Var2, wf5Var, ksVar, v03Var2, z2, ieVar2, z83Var, i);
        }
    }

    public static final x16 b(sl5 sl5Var, int i, vh7 vh7Var, sc7 sc7Var, boolean z, int i2) {
        x16 x16VarC = sc7Var != null ? sc7Var.c(vh7Var.b.l(i)) : x16.e;
        float f = x16VarC.a;
        int iW = sl5Var.W(2.0f);
        return x16.b(x16VarC, z ? (i2 - f) - iW : f, z ? i2 - f : iW + f, 10);
    }

    public static final kt3 c() {
        kt3 kt3Var = a;
        if (kt3Var != null) {
            return kt3Var;
        }
        jt3 jt3Var = new jt3("Rounded.CameraAlt", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 96);
        int i = as7.a;
        long j = ef1.b;
        ex6 ex6Var = new ex6(j);
        ArrayList arrayList = new ArrayList(32);
        arrayList.add(new lj5(12.0f, 12.0f));
        arrayList.add(new tj5(-3.0f, 0.0f));
        arrayList.add(new pj5(3.0f, 3.0f, 0.0f, true, true, 6.0f, 0.0f));
        arrayList.add(new pj5(3.0f, 3.0f, 0.0f, true, true, -6.0f, 0.0f));
        jt3.a(jt3Var, arrayList, 0, ex6Var);
        ex6 ex6Var2 = new ex6(j);
        bj5 bj5Var = new bj5(0);
        bj5Var.j(20.0f, 4.0f);
        bj5Var.g(-3.17f);
        bj5Var.i(-1.24f, -1.35f);
        bj5Var.e(-0.37f, -0.41f, -0.91f, -0.65f, -1.47f, -0.65f);
        bj5Var.h(9.88f, 2.0f);
        bj5Var.e(-0.56f, 0.0f, -1.1f, 0.24f, -1.48f, 0.65f);
        bj5Var.h(7.17f, 4.0f);
        bj5Var.h(4.0f, 4.0f);
        bj5Var.e(-1.1f, 0.0f, -2.0f, 0.9f, -2.0f, 2.0f);
        bj5Var.o(12.0f);
        bj5Var.e(0.0f, 1.1f, 0.9f, 2.0f, 2.0f, 2.0f);
        bj5Var.g(16.0f);
        bj5Var.e(1.1f, 0.0f, 2.0f, -0.9f, 2.0f, -2.0f);
        bj5Var.h(22.0f, 6.0f);
        bj5Var.e(0.0f, -1.1f, -0.9f, -2.0f, -2.0f, -2.0f);
        bj5Var.c();
        bj5Var.j(12.0f, 17.0f);
        bj5Var.e(-2.76f, 0.0f, -5.0f, -2.24f, -5.0f, -5.0f);
        bj5Var.m(2.24f, -5.0f, 5.0f, -5.0f);
        bj5Var.m(5.0f, 2.24f, 5.0f, 5.0f);
        bj5Var.m(-2.24f, 5.0f, -5.0f, 5.0f);
        bj5Var.c();
        jt3.a(jt3Var, bj5Var.a, 0, ex6Var2);
        kt3 kt3VarB = jt3Var.b();
        a = kt3VarB;
        return kt3VarB;
    }
}
