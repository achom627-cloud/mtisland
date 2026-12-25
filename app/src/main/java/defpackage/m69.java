package defpackage;

import com.pryshedko.mtisland.R;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public abstract class m69 {
    public static final hr1 a = hr1.U;

    public static final void a(lu4 lu4Var, oq3 oq3Var, ra3 ra3Var, int i) {
        ra3 ra3Var2 = ra3Var;
        lu4Var.getClass();
        oq3Var.getClass();
        String str = oq3Var.a;
        ra3Var2.c0(764653423);
        int i2 = i | (ra3Var2.f(lu4Var) ? 4 : 2) | (ra3Var2.h(oq3Var) ? 32 : 16);
        if (ra3Var2.R(i2 & 1, (i2 & 19) != 18)) {
            int iW = ((dc2) ra3Var2.j(ol1.h)).W(40.0f);
            boolean zF = ra3Var2.f(oq3Var.b) | ra3Var2.d(iW);
            Object objO = ra3Var2.O();
            if (zF || objO == wk1.a) {
                objO = new ye(oq3Var.b(iW));
                ra3Var2.k0(objO);
            }
            ye yeVar = (ye) objO;
            hh1 hh1VarA = gh1.a(i18.c, ro3.h0, ra3Var2, 0);
            int iHashCode = Long.hashCode(ra3Var2.T);
            qk5 qk5VarL = ra3Var2.l();
            lu4 lu4VarD = x29.d(ra3Var2, lu4Var);
            qk1.h.getClass();
            ra3Var2.e0();
            boolean z = ra3Var2.S;
            e04 e04Var = u64.M0;
            if (z) {
                ra3Var2.k(e04Var);
            } else {
                ra3Var2.n0();
            }
            xj1 xj1Var = m7a.a0;
            t58.e(xj1Var, ra3Var2, hh1VarA);
            xj1 xj1Var2 = m7a.Z;
            t58.e(xj1Var2, ra3Var2, qk5VarL);
            Integer numValueOf = Integer.valueOf(iHashCode);
            xj1 xj1Var3 = m7a.b0;
            t58.e(xj1Var3, ra3Var2, numValueOf);
            t58.d(ra3Var2);
            xj1 xj1Var4 = m7a.Y;
            t58.e(xj1Var4, ra3Var2, lu4VarD);
            iu4 iu4Var = iu4.b;
            lu4 lu4VarJ = ze9.j(nt6.e(iu4Var, 72.0f), 16.0f, 4.0f);
            f96 f96VarA = e96.a(i18.a, ro3.f0, ra3Var2, 48);
            int iHashCode2 = Long.hashCode(ra3Var2.T);
            qk5 qk5VarL2 = ra3Var2.l();
            lu4 lu4VarD2 = x29.d(ra3Var2, lu4VarJ);
            ra3Var2.e0();
            if (ra3Var2.S) {
                ra3Var2.k(e04Var);
            } else {
                ra3Var2.n0();
            }
            t58.e(xj1Var, ra3Var2, f96VarA);
            t58.e(xj1Var2, ra3Var2, qk5VarL2);
            hi0.r(iHashCode2, ra3Var2, xj1Var3, ra3Var2);
            t58.e(xj1Var4, ra3Var2, lu4VarD2);
            ra3Var2.a0(498260549);
            lu4 lu4VarB = g0a.b(ln8.e(nt6.i(iu4Var, 40.0f), t86.a), 1.2f, 1.2f);
            i07 i07Var = jn4.a;
            e5a.c(yeVar, str, r48.d(lu4VarB, ((hn4) ra3Var2.j(i07Var)).a.g, ej9.a), null, null, ra3Var2, 0, 248);
            ra3Var2.p(false);
            nc7.b(str, nt6.p(nt6.p(ze9.m(iu4Var, 16.0f, 0.0f, 0.0f, 0.0f, 14).c(new k74(1.0f, true)), 3), 2), ((hn4) ra3Var2.j(i07Var)).a.q, null, 0L, null, null, 0L, null, 0L, 0, false, 0, 0, ((hn4) ra3Var2.j(i07Var)).b.k, ra3Var, 0, 0, 131064);
            ra3Var2 = ra3Var;
            uq3.a(no8.e(R.drawable.ic_move_right, ra3Var2, 6), null, null, ((hn4) ra3Var2.j(i07Var)).a.A, ra3Var2, 48, 4);
            ra3Var2.p(true);
            ra3Var2.p(true);
        } else {
            ra3Var2.U();
        }
        m16 m16VarT = ra3Var2.t();
        if (m16VarT != null) {
            m16VarT.d = new ow4(i, lu4Var, oq3Var, 11);
        }
    }

    public static final void b(int i, ra3 ra3Var, q05 q05Var, m85 m85Var) {
        ra3 ra3Var2;
        q05 q05Var2;
        m85 m85Var2;
        m85 m85Var3;
        float f;
        ra3Var.c0(1365561971);
        int i2 = i | 2 | (ra3Var.h(q05Var) ? 32 : 16);
        int i3 = 0;
        if (ra3Var.R(i2 & 1, (i2 & 19) != 18)) {
            ra3Var.W();
            if ((i & 1) == 0 || ra3Var.A()) {
                ju7 ju7VarA = if4.a(ra3Var);
                if (ju7VarA == null) {
                    ev2.r("No ViewModelStoreOwner was provided via LocalViewModelStoreOwner");
                    return;
                }
                m85Var3 = (m85) fz8.c(m26.a(m85.class), ju7VarA, o3a.c(iz8.d(ju7VarA), ra3Var), iz8.c(ju7VarA), ra3Var);
            } else {
                ra3Var.U();
                m85Var3 = m85Var;
            }
            ra3Var.q();
            oy4 oy4VarC = a5a.c(m85Var3.p, ra3Var);
            rt0 rt0Var = (rt0) oy4VarC.getValue();
            if (rt0Var != null ? rt0Var.a : false) {
                float f2 = gn1.a;
                f = 1.0f;
            } else {
                float f3 = gn1.a;
                f = 0.5f;
            }
            qz6 qz6VarB = wj.b(f, null, null, ra3Var, 0, 30);
            ra3Var2 = ra3Var;
            boolean zBooleanValue = ((Boolean) ra3Var2.j(xq7.g)).booleanValue();
            boolean zH = ra3Var2.h(m85Var3) | ra3Var2.g(zBooleanValue);
            Object objO = ra3Var2.O();
            lo8 lo8Var = wk1.a;
            if (zH || objO == lo8Var) {
                objO = new e85(m85Var3, zBooleanValue, null, i3);
                ra3Var2.k0(objO);
            }
            f79.c((n93) objO, ra3Var2, mm7.a);
            boolean zF = ra3Var2.f(m85Var3) | ra3Var.f(q05Var);
            Object objO2 = ra3Var2.O();
            if (zF || objO2 == lo8Var) {
                r67 r67Var = r67.V;
                objO2 = qz8.l(new tl2(new p67(null, null, null, r67Var, null, null, 72, 439), new ij1(233704114, true, new r21(m85Var3, 5))), new tl2(new p67(null, null, null, r67Var, null, null, 73, 439), new ij1(62864657, true, new us4(m85Var3, q05Var))), new tl2(new p67(null, null, null, r67Var, null, null, 74, 311), new ij1(-107974800, true, new r21(m85Var3, 6))));
                ra3Var2.k0(objO2);
            }
            List list = (List) objO2;
            q05Var2 = q05Var;
            m85Var2 = m85Var3;
            i69.a(((rt0) oy4VarC.getValue()) != null, 0, i29.c(-71676315, new c7(m85Var2, qz6VarB, oy4VarC, list, q05Var2), ra3Var2), ra3Var2, 384);
        } else {
            ra3Var2 = ra3Var;
            q05Var2 = q05Var;
            ra3Var2.U();
            m85Var2 = m85Var;
        }
        m16 m16VarT = ra3Var2.t();
        if (m16VarT != null) {
            m16VarT.d = new us4(m85Var2, q05Var2, i, 4);
        }
    }

    public static final boolean c(k21 k21Var) {
        k21Var.getClass();
        return (k21Var.v0 == pr1.U || k21Var.M == er3.U) ? false : true;
    }

    public static void d(int i, Object[] objArr) {
        for (int i2 = 0; i2 < i; i2++) {
            if (objArr[i2] == null) {
                b66.d(kq5.l(i2, "at index ", new StringBuilder(String.valueOf(i2).length() + 9)));
                return;
            }
        }
    }
}
