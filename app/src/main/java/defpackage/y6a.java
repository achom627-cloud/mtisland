package defpackage;

import androidx.compose.ui.input.pointer.PointerInputEventHandler;
import java.util.WeakHashMap;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public abstract class y6a {
    public static kt3 a;

    public static final void a(ij1 ij1Var, ra3 ra3Var, int i) {
        ij1 ij1Var2;
        Object f60Var;
        lo8 lo8Var;
        ra3 ra3Var2 = ra3Var;
        ra3Var2.c0(-671240546);
        if (ra3Var2.R(i & 1, (i & 3) != 2)) {
            sd6 sd6Var = (sd6) ra3Var2.j(xq7.d);
            dc2 dc2Var = (dc2) ra3Var2.j(ol1.h);
            WeakHashMap weakHashMap = cz7.w;
            int i2 = g68.f(ra3Var2).f.e().b;
            Object objO = ra3Var2.O();
            lo8 lo8Var2 = wk1.a;
            if (objO == lo8Var2) {
                objO = a5a.k(Boolean.FALSE);
                ra3Var2.k0(objO);
            }
            oy4 oy4Var = (oy4) objO;
            Object objO2 = ra3Var2.O();
            if (objO2 == lo8Var2) {
                objO2 = a5a.k(Boolean.FALSE);
                ra3Var2.k0(objO2);
            }
            oy4 oy4Var2 = (oy4) objO2;
            Object objO3 = ra3Var2.O();
            if (objO3 == lo8Var2) {
                objO3 = a5a.k(Boolean.FALSE);
                ra3Var2.k0(objO3);
            }
            oy4 oy4Var3 = (oy4) objO3;
            float f = f70.b;
            int i3 = ln4.i(dc2Var.C(f));
            boolean zC = o69.c(ra3Var2);
            qz6 qz6VarA = wj.a(((Boolean) oy4Var.getValue()).booleanValue() ? sd6Var.h : f, null, "bottom_sheet_top_padding", ra3Var2, 384, 10);
            if (((Boolean) oy4Var2.getValue()).booleanValue()) {
                f = ((ch2) qz6VarA.getValue()).U;
            } else if (((Boolean) oy4Var.getValue()).booleanValue()) {
                f = sd6Var.h;
            }
            qz6 qz6VarA2 = wj.a(zC ? 0.0f : sd6Var.j, null, "bottom_sheet_bottom_padding", ra3Var, 384, 10);
            float fFloatValue = ((Boolean) oy4Var2.getValue()).booleanValue() ? ((Number) wj.b(((Boolean) oy4Var.getValue()).booleanValue() ? 0.0f : 1.0f, null, "bottom_sheet_divider_alpha", ra3Var, 3072, 22).getValue()).floatValue() : 1.0f;
            boolean zD = ra3Var.d(i2) | ra3Var.d(i3);
            Object objO4 = ra3Var.O();
            if (zD || objO4 == lo8Var2) {
                lo8Var = lo8Var2;
                f60Var = new f60(i2, i3, oy4Var2, oy4Var, oy4Var3);
                ra3Var.k0(f60Var);
            } else {
                f60Var = objO4;
                lo8Var = lo8Var2;
            }
            iu4 iu4Var = iu4.b;
            lu4 lu4VarC = ed9.c(iu4Var, (z83) f60Var);
            Object objO5 = ra3Var.O();
            if (objO5 == lo8Var) {
                objO5 = new i60(oy4Var3, 0);
                ra3Var.k0(objO5);
            }
            lu4 lu4VarA = h67.a(lu4VarC, mm7.a, (PointerInputEventHandler) objO5);
            b30 b30Var = ro3.V;
            sn4 sn4VarD = o70.d(b30Var, false);
            int iHashCode = Long.hashCode(ra3Var.T);
            qk5 qk5VarL = ra3Var.l();
            lu4 lu4VarD = x29.d(ra3Var, lu4VarA);
            qk1.h.getClass();
            ra3Var.e0();
            boolean z = ra3Var.S;
            e04 e04Var = u64.M0;
            if (z) {
                ra3Var.k(e04Var);
            } else {
                ra3Var.n0();
            }
            xj1 xj1Var = m7a.a0;
            t58.e(xj1Var, ra3Var, sn4VarD);
            xj1 xj1Var2 = m7a.Z;
            t58.e(xj1Var2, ra3Var, qk5VarL);
            Integer numValueOf = Integer.valueOf(iHashCode);
            xj1 xj1Var3 = m7a.b0;
            t58.e(xj1Var3, ra3Var, numValueOf);
            t58.d(ra3Var);
            xj1 xj1Var4 = m7a.Y;
            t58.e(xj1Var4, ra3Var, lu4VarD);
            lu4 lu4VarA2 = rv4.a(iu4Var, null, 3);
            i07 i07Var = jn4.a;
            lu4 lu4VarM = ze9.m(hw9.c(r48.d(lu4VarA2, ((hn4) ra3Var.j(i07Var)).a.F, f70.a), new sc4(g68.f(ra3Var).e, 15)), 0.0f, 0.0f, 0.0f, ((ch2) qz6VarA2.getValue()).U, 7);
            hh1 hh1VarA = gh1.a(i18.c, ro3.h0, ra3Var, 0);
            int iHashCode2 = Long.hashCode(ra3Var.T);
            qk5 qk5VarL2 = ra3Var.l();
            lu4 lu4VarD2 = x29.d(ra3Var, lu4VarM);
            ra3Var.e0();
            if (ra3Var.S) {
                ra3Var.k(e04Var);
            } else {
                ra3Var.n0();
            }
            t58.e(xj1Var, ra3Var, hh1VarA);
            t58.e(xj1Var2, ra3Var, qk5VarL2);
            hi0.r(iHashCode2, ra3Var, xj1Var3, ra3Var);
            t58.e(xj1Var4, ra3Var, lu4VarD2);
            lu4 lu4VarE = nt6.e(nt6.c(iu4Var, 1.0f), f);
            sn4 sn4VarD2 = o70.d(b30Var, false);
            int iHashCode3 = Long.hashCode(ra3Var.T);
            qk5 qk5VarL3 = ra3Var.l();
            lu4 lu4VarD3 = x29.d(ra3Var, lu4VarE);
            ra3Var.e0();
            if (ra3Var.S) {
                ra3Var.k(e04Var);
            } else {
                ra3Var.n0();
            }
            t58.e(xj1Var, ra3Var, sn4VarD2);
            t58.e(xj1Var2, ra3Var, qk5VarL3);
            hi0.r(iHashCode3, ra3Var, xj1Var3, ra3Var);
            t58.e(xj1Var4, ra3Var, lu4VarD3);
            uc9.a(0.0f, 0, 14, 0L, ra3Var, t70.a.a(r48.d(ln8.e(s1a.a(nt6.e(nt6.n(iu4Var, f70.c), f70.d), fFloatValue), t86.a(100)), ((hn4) ra3Var.j(i07Var)).a.A, ej9.a), ro3.Z));
            ra3Var2 = ra3Var;
            ra3Var2.p(true);
            ij1Var2 = ij1Var;
            ij1Var2.h(ih1.a, ra3Var2, 54);
            ra3Var2.p(true);
            ra3Var2.p(true);
        } else {
            ij1Var2 = ij1Var;
            ra3Var2.U();
        }
        m16 m16VarT = ra3Var2.t();
        if (m16VarT != null) {
            m16VarT.d = new g60(i, 0, ij1Var2);
        }
    }

    public static final void b(ij1 ij1Var, ij1 ij1Var2, ij1 ij1Var3, ra3 ra3Var, int i) {
        ij1 ij1Var4;
        ij1 ij1Var5;
        ij1 ij1Var6;
        ra3Var.c0(-440859954);
        if (ra3Var.R(i & 1, (i & 147) != 146)) {
            f96 f96VarA = e96.a(i18.a, ro3.e0, ra3Var, 0);
            int iHashCode = Long.hashCode(ra3Var.T);
            qk5 qk5VarL = ra3Var.l();
            iu4 iu4Var = iu4.b;
            lu4 lu4VarD = x29.d(ra3Var, iu4Var);
            qk1.h.getClass();
            ra3Var.e0();
            boolean z = ra3Var.S;
            e04 e04Var = u64.M0;
            if (z) {
                ra3Var.k(e04Var);
            } else {
                ra3Var.n0();
            }
            xj1 xj1Var = m7a.a0;
            t58.e(xj1Var, ra3Var, f96VarA);
            xj1 xj1Var2 = m7a.Z;
            t58.e(xj1Var2, ra3Var, qk5VarL);
            Integer numValueOf = Integer.valueOf(iHashCode);
            xj1 xj1Var3 = m7a.b0;
            t58.e(xj1Var3, ra3Var, numValueOf);
            t58.d(ra3Var);
            xj1 xj1Var4 = m7a.Y;
            t58.e(xj1Var4, ra3Var, lu4VarD);
            lu4 lu4VarF = x79.f(g96.b(iu4Var, 1.0f), 22.0f, 0.0f, 0.0f, 14);
            sn4 sn4VarD = o70.d(ro3.V, false);
            int iHashCode2 = Long.hashCode(ra3Var.T);
            qk5 qk5VarL2 = ra3Var.l();
            lu4 lu4VarD2 = x29.d(ra3Var, lu4VarF);
            ra3Var.e0();
            if (ra3Var.S) {
                ra3Var.k(e04Var);
            } else {
                ra3Var.n0();
            }
            t58.e(xj1Var, ra3Var, sn4VarD);
            t58.e(xj1Var2, ra3Var, qk5VarL2);
            hi0.r(iHashCode2, ra3Var, xj1Var3, ra3Var);
            t58.e(xj1Var4, ra3Var, lu4VarD2);
            ij1Var4 = ij1Var;
            ij1Var4.k(ra3Var, 6);
            ra3Var.p(true);
            lu4 lu4VarB = g96.b(iu4Var, 1.0f);
            z20 z20Var = ro3.h0;
            js jsVar = i18.c;
            hh1 hh1VarA = gh1.a(jsVar, z20Var, ra3Var, 0);
            int iHashCode3 = Long.hashCode(ra3Var.T);
            qk5 qk5VarL3 = ra3Var.l();
            lu4 lu4VarD3 = x29.d(ra3Var, lu4VarB);
            ra3Var.e0();
            if (ra3Var.S) {
                ra3Var.k(e04Var);
            } else {
                ra3Var.n0();
            }
            t58.e(xj1Var, ra3Var, hh1VarA);
            t58.e(xj1Var2, ra3Var, qk5VarL3);
            hi0.r(iHashCode3, ra3Var, xj1Var3, ra3Var);
            lu4 lu4VarD4 = ak9.d(x79.f(j33.e(ra3Var, lu4VarD3, xj1Var4, 1.0f, false), 22.0f, 0.0f, 0.0f, 14), ak9.c(ra3Var));
            hh1 hh1VarA2 = gh1.a(jsVar, z20Var, ra3Var, 0);
            int iHashCode4 = Long.hashCode(ra3Var.T);
            qk5 qk5VarL4 = ra3Var.l();
            lu4 lu4VarD5 = x29.d(ra3Var, lu4VarD4);
            ra3Var.e0();
            if (ra3Var.S) {
                ra3Var.k(e04Var);
            } else {
                ra3Var.n0();
            }
            t58.e(xj1Var, ra3Var, hh1VarA2);
            t58.e(xj1Var2, ra3Var, qk5VarL4);
            hi0.r(iHashCode4, ra3Var, xj1Var3, ra3Var);
            t58.e(xj1Var4, ra3Var, lu4VarD5);
            ij1Var5 = ij1Var2;
            ij1Var5.k(ra3Var, 6);
            ra3Var.p(true);
            ij1Var6 = ij1Var3;
            ij1Var6.k(ra3Var, 6);
            ra3Var.p(true);
            ra3Var.p(true);
        } else {
            ij1Var4 = ij1Var;
            ij1Var5 = ij1Var2;
            ij1Var6 = ij1Var3;
            ra3Var.U();
        }
        m16 m16VarT = ra3Var.t();
        if (m16VarT != null) {
            m16VarT.d = new e8(i, 4, ij1Var4, ij1Var5, ij1Var6);
        }
    }

    public static f24 c(z83 z83Var) {
        h14 h14Var = i14.d;
        h14Var.getClass();
        o14 o14Var = new o14();
        q14 q14Var = h14Var.a;
        o14Var.a = q14Var.a;
        boolean z = q14Var.e;
        o14Var.b = q14Var.b;
        o14Var.c = q14Var.c;
        String str = q14Var.f;
        String str2 = q14Var.g;
        ob1 ob1Var = q14Var.j;
        boolean z2 = q14Var.i;
        o14Var.d = q14Var.h;
        o14Var.e = q14Var.d;
        sv4 sv4Var = h14Var.b;
        boolean z3 = q14Var.k;
        z83Var.n(o14Var);
        if (!oz3.d(str, "    ")) {
            ev2.o("Indent should not be specified when default printing mode is used");
            return null;
        }
        q14 q14Var2 = new q14(o14Var.a, o14Var.b, o14Var.c, o14Var.e, z, str, str2, o14Var.d, z2, ob1Var, z3);
        sv4Var.getClass();
        return new f24(q14Var2, sv4Var);
    }

    public static final kt3 d() {
        kt3 kt3Var = a;
        if (kt3Var != null) {
            return kt3Var;
        }
        jt3 jt3Var = new jt3("Rounded.SubdirectoryArrowLeft", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 96);
        int i = as7.a;
        ex6 ex6Var = new ex6(ef1.b);
        bj5 bj5VarW = j33.w(5.71f, 15.71f, 4.58f, 4.58f);
        bj5VarW.e(0.39f, 0.39f, 1.03f, 0.39f, 1.42f, 0.0f);
        bj5VarW.e(0.39f, -0.39f, 0.39f, -1.03f, 0.0f, -1.42f);
        bj5VarW.h(8.83f, 16.0f);
        bj5VarW.f(19.0f);
        bj5VarW.e(0.55f, 0.0f, 1.0f, -0.45f, 1.0f, -1.0f);
        bj5VarW.n(5.0f);
        bj5VarW.e(0.0f, -0.55f, -0.45f, -1.0f, -1.0f, -1.0f);
        bj5VarW.m(-1.0f, 0.45f, -1.0f, 1.0f);
        bj5VarW.o(9.0f);
        bj5VarW.f(8.83f);
        bj5VarW.i(2.88f, -2.87f);
        bj5VarW.e(0.39f, -0.39f, 0.39f, -1.03f, 0.0f, -1.42f);
        bj5VarW.e(-0.39f, -0.39f, -1.03f, -0.39f, -1.42f, 0.0f);
        bj5VarW.i(-4.58f, 4.58f);
        bj5VarW.e(-0.39f, 0.39f, -0.39f, 1.03f, 0.0f, 1.42f);
        bj5VarW.c();
        jt3.a(jt3Var, bj5VarW.a, 0, ex6Var);
        kt3 kt3VarB = jt3Var.b();
        a = kt3VarB;
        return kt3VarB;
    }

    public static final boolean e(ra3 ra3Var) {
        long jA = ((ab4) ((dy7) ra3Var.j(ol1.u))).a();
        dc2 dc2Var = (dc2) ra3Var.j(ol1.h);
        return gf5.i(dc2Var.A0((int) (jA >> 32)), dc2Var.A0((int) (jA & 4294967295L)));
    }
}
