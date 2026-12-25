package defpackage;

import com.pryshedko.mtisland.R;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public abstract class b49 {
    public static final ij1 a = new ij1(-1848354747, false, new uj1(17));
    public static final ij1 b = new ij1(226339779, false, new uj1(18));
    public static final /* synthetic */ int c = 0;

    public static final void a(int i, k21 k21Var, x83 x83Var, ra3 ra3Var, boolean z) {
        x83Var.getClass();
        k21Var.getClass();
        ra3Var.c0(1737418365);
        int i2 = (ra3Var.g(z) ? 4 : 2) | i | (ra3Var.h(x83Var) ? 32 : 16) | (ra3Var.h(k21Var) ? 256 : 128);
        int i3 = 1;
        if (ra3Var.R(i2 & 1, (i2 & 147) != 146)) {
            Object objO = ra3Var.O();
            if (objO == wk1.a) {
                objO = new ib4(29);
                ra3Var.k0(objO);
            }
            lu4 lu4VarA = pk6.a(iu4.b, (z83) objO);
            int i4 = st6.a;
            int i5 = i2 << 9;
            e49.a(lu4VarA, 124.0f, z, x83Var, i29.c(1608358998, new z91(z, k21Var, i3), ra3Var), ra3Var, (i5 & 7168) | 196656 | (i5 & 57344));
        } else {
            ra3Var.U();
        }
        m16 m16VarT = ra3Var.t();
        if (m16VarT != null) {
            m16VarT.d = new h6(z, x83Var, k21Var, i, 4);
        }
    }

    public static final void b(boolean z, boolean z2, ij1 ij1Var, ra3 ra3Var, int i) {
        int i2;
        ij1 ij1Var2;
        ra3Var.c0(293831703);
        if ((i & 6) == 0) {
            i2 = i | (ra3Var.g(z) ? 4 : 2);
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= ra3Var.g(z2) ? 32 : 16;
        }
        if (ra3Var.R(i2 & 1, (i2 & 147) != 146)) {
            ch5 ch5VarC = c(z, z2, ra3Var);
            String str = (String) ch5VarC.U;
            String str2 = (String) ch5VarC.V;
            hh1 hh1VarA = gh1.a(i18.c, ro3.h0, ra3Var, 0);
            int iHashCode = Long.hashCode(ra3Var.T);
            qk5 qk5VarL = ra3Var.l();
            iu4 iu4Var = iu4.b;
            lu4 lu4VarD = x29.d(ra3Var, iu4Var);
            qk1.h.getClass();
            ra3Var.e0();
            boolean z3 = ra3Var.S;
            e04 e04Var = u64.M0;
            if (z3) {
                ra3Var.k(e04Var);
            } else {
                ra3Var.n0();
            }
            xj1 xj1Var = m7a.a0;
            t58.e(xj1Var, ra3Var, hh1VarA);
            xj1 xj1Var2 = m7a.Z;
            t58.e(xj1Var2, ra3Var, qk5VarL);
            Integer numValueOf = Integer.valueOf(iHashCode);
            xj1 xj1Var3 = m7a.b0;
            t58.e(xj1Var3, ra3Var, numValueOf);
            t58.d(ra3Var);
            xj1 xj1Var4 = m7a.Y;
            t58.e(xj1Var4, ra3Var, lu4VarD);
            d99.a(ze9.m(iu4Var, 20.0f, ((ch2) ra3Var.j(vt5.a)).U, 0.0f, 0.0f, 12), str2, str, false, ra3Var, 0);
            int i3 = st6.a;
            s86 s86VarB = t86.b(32.0f);
            lu4 lu4VarD2 = s27.d(r48.d(nt6.e(ze9.l(nt6.c(iu4Var, 1.0f), 16.0f, 14.0f, 16.0f, 0.0f), 124.0f), ef1.b, s86VarB), st6.t, ((hn4) ra3Var.j(jn4.a)).a.B, s86VarB);
            sn4 sn4VarD = o70.d(ro3.V, false);
            int iHashCode2 = Long.hashCode(ra3Var.T);
            qk5 qk5VarL2 = ra3Var.l();
            lu4 lu4VarD3 = x29.d(ra3Var, lu4VarD2);
            ra3Var.e0();
            if (ra3Var.S) {
                ra3Var.k(e04Var);
            } else {
                ra3Var.n0();
            }
            t58.e(xj1Var, ra3Var, sn4VarD);
            t58.e(xj1Var2, ra3Var, qk5VarL2);
            hi0.r(iHashCode2, ra3Var, xj1Var3, ra3Var);
            t58.e(xj1Var4, ra3Var, lu4VarD3);
            ij1Var2 = ij1Var;
            ij1Var2.k(ra3Var, 6);
            ra3Var.p(true);
            ra3Var.p(true);
        } else {
            ij1Var2 = ij1Var;
            ra3Var.U();
        }
        m16 m16VarT = ra3Var.t();
        if (m16VarT != null) {
            m16VarT.d = new jr0(z, z2, ij1Var2, i, 2);
        }
    }

    public static final ch5 c(boolean z, boolean z2, ra3 ra3Var) {
        String strC = p6a.c(R.string.add_card_preview, ra3Var);
        if (z) {
            ra3Var.a0(-1047237040);
            ch5 ch5Var = new ch5(p6a.c(z2 ? R.string.add_card_preview_night : R.string.add_card_preview_day, ra3Var), hi0.k(" ", strC));
            ra3Var.p(false);
            return ch5Var;
        }
        ra3Var.a0(-2111987675);
        ra3Var.p(false);
        if (strC.length() > 0) {
            strC = ((Object) n58.f(strC.charAt(0))) + strC.substring(1);
        }
        return new ch5("", strC);
    }
}
