package defpackage;

import android.appwidget.AppWidgetHost;
import android.appwidget.AppWidgetManager;
import com.pryshedko.mtisland.model.room.MIRepository;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class qx0 {
    public final g06 A;
    public final g06 A0;
    public final g06 B;
    public final g06 B0;
    public final g06 C;
    public final g06 C0;
    public final g06 D;
    public final tz6 D0;
    public final g06 E;
    public final g06 E0;
    public final g06 F;
    public final tz6 F0;
    public final dq6 G;
    public final g06 G0;
    public final tz6 H;
    public dz6 H0;
    public final g06 I;
    public dz6 I0;
    public final dq6 J;
    public final rf2 J0;
    public final g06 K;
    public final dz6 K0;
    public final e06 L;
    public final tz6 L0;
    public final g06 M;
    public final g06 M0;
    public final g06 N;
    public final g06 N0;
    public final tz6 O;
    public final g06 O0;
    public final tz6 P;
    public final g06 P0;
    public final g06 Q;
    public final g06 Q0;
    public final g06 R;
    public final g06 R0;
    public final g06 S;
    public t04 S0;
    public final g06 T;
    public final tz6 T0;
    public final g06 U;
    public final tz6 U0;
    public final g06 V;
    public final g06 V0;
    public final g06 W;
    public final tz6 W0;
    public final g06 X;
    public final g06 X0;
    public final g06 Y;
    public final g06 Y0;
    public final tz6 Z;
    public final gr1 a;
    public final tz6 a0;
    public final pp4 b;
    public volatile List b0;
    public final n03 c;
    public List c0;
    public final xv7 d;
    public final Object d0;
    public final z70 e;
    public final tz6 e0;
    public final sy1 f;
    public final tz6 f0;
    public final g32 g;
    public final g06 g0;
    public final MIRepository h;
    public final g06 h0;
    public final es i;
    public final g06 i0;
    public final w80 j;
    public final g06 j0;
    public final AppWidgetHost k;
    public final g06 k0;
    public final AppWidgetManager l;
    public final g06 l0;
    public final fx7 m;
    public final g06 m0;
    public volatile boolean n;
    public final g06 n0;
    public final g06 o;
    public final g06 o0;
    public final tz6 p;
    public final g06 p0;
    public final g06 q;
    public final g06 q0;
    public volatile boolean r;
    public final g06 r0;
    public final g06 s;
    public final o90 s0;
    public final g06 t;
    public final o90 t0;
    public final g06 u;
    public final o90 u0;
    public final g06 v;
    public final float v0;
    public final g06 w;
    public final tz6 w0;
    public final g06 x;
    public final tz6 x0;
    public final g06 y;
    public final tz6 y0;
    public final g06 z;
    public final tz6 z0;

    /* JADX WARN: Multi-variable type inference failed */
    public qx0(gr1 gr1Var, pp4 pp4Var, n03 n03Var, xv7 xv7Var, z70 z70Var, sy1 sy1Var, h72 h72Var, b52 b52Var, g32 g32Var, d12 d12Var, MIRepository mIRepository, es esVar, w80 w80Var, pw5 pw5Var, vd1 vd1Var, ce0 ce0Var, f85 f85Var, fh1 fh1Var, be6 be6Var, AppWidgetHost appWidgetHost, AppWidgetManager appWidgetManager, fx7 fx7Var) {
        Float fValueOf = Float.valueOf(0.0f);
        this.a = gr1Var;
        this.b = pp4Var;
        this.c = n03Var;
        this.d = xv7Var;
        this.e = z70Var;
        this.f = sy1Var;
        this.g = g32Var;
        this.h = mIRepository;
        this.i = esVar;
        this.j = w80Var;
        this.k = appWidgetHost;
        this.l = appWidgetManager;
        this.m = fx7Var;
        lz6 lz6Var = new lz6(10000L, Long.MAX_VALUE);
        k6a k6aVar = jq6.a;
        g06 g06Var = be6Var.j;
        this.o = g06Var;
        tz6 tz6Var = be6Var.h;
        t13 t13VarC = sy1Var.c();
        e06 e06Var = w80Var.n;
        Boolean bool = Boolean.FALSE;
        tz6 tz6VarA = ws9.a(bool);
        this.p = tz6VarA;
        this.q = pz9.b(tz6VarA);
        this.s = pz9.s(new su0(7, new t13[]{g06Var, tz6Var, t13VarC, tz6VarA}, new aw0(5, 0, null)), gr1Var, k6aVar, null);
        this.t = pz9.s(new vv1(sy1Var.a.v(), sy1Var, 17), gr1Var, k6aVar, bool);
        this.u = pz9.s(b52Var.d(), gr1Var, k6aVar, new dp0());
        this.v = pz9.s(sy1Var.d(), gr1Var, k6aVar, null);
        g06 g06VarS = pz9.s(pz9.i(new vv1(sy1Var.a.v(), sy1Var, 19)), gr1Var, k6aVar, bool);
        this.w = g06VarS;
        g06 g06VarS2 = pz9.s(pz9.i(new xv0(g06Var, 2)), gr1Var, k6aVar, bool);
        this.x = pz9.s(pz9.i(new xv0(g06Var, 3)), gr1Var, k6aVar, bool);
        g06 g06VarS3 = pz9.s(pz9.i(new x72(g06VarS, g32Var.d(), new kw0(3, null), 2)), gr1Var, k6aVar, bool);
        this.y = g06VarS3;
        this.z = pz9.s(pz9.i(new vv1(sy1Var.a.v(), sy1Var, 20)), gr1Var, k6aVar, ks6.V);
        g06 g06VarS4 = pz9.s(pz9.i(new vv1(sy1Var.a.v(), sy1Var, 21)), gr1Var, k6aVar, bool);
        this.A = g06VarS4;
        g06 g06VarS5 = pz9.s(pz9.i(new vv1(sy1Var.a.v(), sy1Var, 22)), gr1Var, k6aVar, 2);
        g06 g06VarS6 = pz9.s(pz9.i(new vv1(sy1Var.a.v(), sy1Var, 24)), gr1Var, k6aVar, ls6.W);
        this.B = g06VarS6;
        this.C = pz9.s(pz9.i(new vv1(sy1Var.a.v(), sy1Var, 14)), gr1Var, k6aVar, 0);
        g06 g06VarS7 = pz9.s(pw5Var.a, gr1Var, lz6Var, null);
        this.D = g06VarS7;
        sf sfVarA = b0a.a(f85Var.a, 0);
        dq6 dq6VarA = es9.a(0, sfVarA.b, (f90) sfVarA.d);
        e06 e06Var2 = new e06(dq6VarA, t7a.d(gr1Var, (xq1) sfVarA.e, oz3.d(lz6Var, k6aVar) ? jr1.U : jr1.X, new hf(lz6Var, (t13) sfVarA.c, dq6VarA, es9.a, (rp1) null)));
        g06 g06VarS8 = pz9.s(vd1Var.c, gr1Var, lz6Var, null);
        this.E = g06VarS8;
        g06 g06VarS9 = pz9.s(ce0Var.c, gr1Var, lz6Var, null);
        this.F = g06VarS9;
        this.G = es9.b(0, 7, null);
        tz6 tz6VarA2 = ws9.a(wz0.a);
        this.H = tz6VarA2;
        g06 g06VarB = pz9.b(tz6VarA2);
        this.I = g06VarB;
        dq6 dq6VarB = es9.b(0, 7, null);
        this.J = dq6VarB;
        this.K = pz9.s(pz9.i(new l32(b52Var.a.v(), b52Var, 0)), gr1Var, lz6Var, 0);
        this.L = pz9.a(dq6VarB);
        this.M = pz9.s(fh1Var.k, gr1Var, k6aVar, new pg1());
        this.N = pz9.s(pz9.i(new l32(b52Var.a.v(), b52Var, 5)), gr1Var, lz6Var, hf5.U);
        kr2 kr2Var = kr2.U;
        tz6 tz6VarA3 = ws9.a(kr2Var);
        this.O = tz6VarA3;
        tz6 tz6Var2 = w80Var.f;
        this.P = tz6Var2;
        pz9.s(pz9.i(new l32(b52Var.a.v(), b52Var, 6)), gr1Var, lz6Var, fValueOf);
        t13 t13VarI = pz9.i(new l32(b52Var.a.v(), b52Var, 10));
        Boolean bool2 = Boolean.TRUE;
        pz9.s(t13VarI, gr1Var, lz6Var, bool2);
        pz9.s(pz9.i(new l32(b52Var.a.v(), b52Var, 11)), gr1Var, lz6Var, bool);
        pz9.s(pz9.i(new l32(b52Var.a.v(), b52Var, 12)), gr1Var, lz6Var, bool);
        pz9.s(pz9.i(new l32(b52Var.a.v(), b52Var, 13)), gr1Var, lz6Var, bool);
        pz9.s(pz9.i(new l32(b52Var.a.v(), b52Var, 8)), gr1Var, lz6Var, bool);
        pz9.s(pz9.i(new l32(b52Var.a.v(), b52Var, 9)), gr1Var, lz6Var, bool);
        j21 j21Var = j21.U;
        String str = null;
        this.Q = pz9.s(h72Var.d(j21Var), gr1Var, k6aVar, new xc3(false, null, 0, null, null, null, str, 67108863));
        j21 j21Var2 = j21.W;
        String str2 = null;
        int i = 67108863;
        String str3 = null;
        this.R = pz9.s(h72Var.d(j21Var2), gr1Var, k6aVar, new xc3(null == true ? 1 : 0, null == true ? 1 : 0, 0, null == true ? 1 : 0, str, str3, str2, i));
        j21 j21Var3 = j21.V;
        this.S = pz9.s(h72Var.d(j21Var3), gr1Var, k6aVar, new xc3(null == true ? 1 : 0, null == true ? 1 : 0, null == true ? 1 : 0, null == true ? 1 : 0, str, str3, str2, i));
        j21 j21Var4 = j21.Y;
        String str4 = null;
        int i2 = 67108863;
        int i3 = 0;
        String str5 = null;
        this.T = pz9.s(h72Var.d(j21Var4), gr1Var, k6aVar, new xc3(null == true ? 1 : 0, null == true ? 1 : 0, i3, str3, str2, str5, str4, i2));
        j21 j21Var5 = j21.Z;
        this.U = pz9.s(h72Var.d(j21Var5), gr1Var, k6aVar, new xc3(null == true ? 1 : 0, null == true ? 1 : 0, i3, str3, str2, str5, str4, i2));
        pz9.s(pz9.i(new l32(b52Var.a.v(), b52Var, 4)), gr1Var, lz6Var, new kp0(true, true, 0L, 0L, 0.0f, 0.0f));
        this.V = pz9.s(pz9.i(new vv1(sy1Var.a.v(), sy1Var, 8)), gr1Var, k6aVar, bool2);
        this.W = pz9.s(pz9.i(new vv1(sy1Var.a.v(), sy1Var, 11)), gr1Var, k6aVar, bool2);
        g06 g06VarS10 = pz9.s(pz9.i(new vv1(sy1Var.a.v(), sy1Var, 18)), gr1Var, lz6Var, bool);
        this.X = g06VarS10;
        g06 g06VarS11 = pz9.s(w80Var.e, gr1Var, lz6Var, bool2);
        this.Y = g06VarS11;
        tz6 tz6VarA4 = ws9.a(kr2Var);
        this.Z = tz6VarA4;
        this.a0 = tz6VarA4;
        this.b0 = kr2Var;
        this.c0 = kr2Var;
        this.d0 = new Object();
        tz6 tz6VarA5 = ws9.a(0);
        this.e0 = tz6VarA5;
        tz6 tz6VarA6 = ws9.a("");
        this.f0 = tz6VarA6;
        this.g0 = pz9.b(tz6VarA6);
        this.h0 = pz9.s(w80Var.d, gr1Var, lz6Var, bool);
        rp1 rp1Var = null;
        this.i0 = pz9.s(pz9.t(g06VarS11, new db(3, 2, rp1Var)), gr1Var, new lz6(3000L, Long.MAX_VALUE), null);
        this.j0 = pz9.s(pz9.c(pz9.i(pz9.d(new wv7(xv7Var, rp1Var, 0))), -1), gr1Var, lz6Var, fValueOf);
        this.k0 = pz9.s(pz9.i(pz9.d(new wv7(xv7Var, rp1Var, 1))), gr1Var, lz6Var, 0);
        this.l0 = pz9.s(pz9.c(pz9.i(pz9.d(new jn2(n03Var, rp1Var, 13))), -1), gr1Var, lz6Var, fValueOf);
        this.m0 = pz9.s(pz9.c(pz9.i(pz9.d(new y70(z70Var, rp1Var, 1))), -1), gr1Var, lz6Var, fValueOf);
        int i4 = 0;
        this.n0 = pz9.s(pz9.i(pz9.d(new y70(z70Var, rp1Var, i4))), gr1Var, lz6Var, bool);
        g06 g06VarS12 = pz9.s(pz9.i(new xv0(pz9.i(pz9.c(pz9.d(new cp4(pp4Var, rp1Var, i4)), -1)), 4)), gr1Var, lz6Var, null);
        this.o0 = g06VarS12;
        t41 t41VarM = mIRepository.m();
        x31 x31Var = x31.W;
        t41VarM.getClass();
        this.p0 = pz9.s(f0a.a(t41VarM.a, false, new String[]{"carditem"}, new c60(t41VarM, 24)), gr1Var, lz6Var, bool);
        rp1 rp1Var2 = null;
        g06 g06VarS13 = pz9.s(pz9.i(pz9.c(pz9.d(new cp4(pp4Var, rp1Var2, 1)), -1)), gr1Var, lz6Var, null);
        this.q0 = g06VarS13;
        this.r0 = pz9.s(pz9.i(new vz1(d12Var.a.v(), d12Var, 2)), gr1Var, k6aVar, new rt0());
        this.s0 = d58.a(-1, null, null, 6);
        this.t0 = d58.a(-1, null, null, 6);
        this.u0 = d58.a(-1, null, null, 6);
        this.v0 = -1.0f;
        tz6 tz6VarA7 = ws9.a(null);
        this.w0 = tz6VarA7;
        tz6 tz6VarA8 = ws9.a(null);
        this.x0 = tz6VarA8;
        this.y0 = ws9.a(null);
        tz6 tz6VarA9 = ws9.a(kr2Var);
        this.z0 = tz6VarA9;
        g06 g06VarS14 = pz9.s(pz9.i(new su0(7, new t13[]{g06VarS3, tz6VarA9, tz6VarA7, g06VarB}, new aw0(5, 1, rp1Var2))), gr1Var, k6aVar, kr2Var);
        this.A0 = g06VarS14;
        rp1 rp1Var3 = null;
        int i5 = 4;
        g06 g06VarS15 = pz9.s(pz9.i(pz9.g(g06VarS14, g06VarS6, g06VarS5, new jw0(i5, 1, rp1Var3))), gr1Var, k6aVar, kr2Var);
        this.B0 = g06VarS15;
        this.C0 = pz9.s(pz9.i(pz9.g(g06VarS14, g06VarS6, tz6VarA5, new jw0(i5, 0, rp1Var3))), gr1Var, k6aVar, new zr6(false, false));
        tz6 tz6VarA10 = ws9.a(null);
        this.D0 = tz6VarA10;
        this.E0 = pz9.b(tz6VarA10);
        dz6 dz6Var = this.K0;
        if (dz6Var != null) {
            dz6Var.m(null);
        }
        int i6 = 1;
        int i7 = 7;
        this.K0 = pz9.p(new e23(new su0(5, new g23(pz9.t(pz9.i(new su0(i7, new t13[]{g06VarS11, g06Var, tz6Var2, g06VarS10}, new ox0(this, null))), new wu0(i6, this, rp1Var3)), new ku0(i7, this, rp1Var3), 3), new nx0(4, null)), new i50(this, rp1Var3, i6), 1), gr1Var);
        ww0 ww0Var = new ww0(g06VarS8, i6);
        int i8 = 2;
        ww0 ww0Var2 = new ww0(g06VarS9, i8);
        int i9 = 0;
        rp1 rp1Var4 = null;
        g23 g23Var = new g23(new lx0(i8, i6, rp1Var4), new tw0(i9, new ww0(g06VarS12, 3)));
        int i10 = 2;
        g23 g23Var2 = new g23(new lx0(i10, i10, rp1Var4), new tw0(i6, new ww0(g06VarS13, i9)));
        int i11 = 0;
        int i12 = 1;
        pz9.p(new su0(8, new t13[]{tz6VarA4, tz6VarA7, pz9.i(new su0(8, new t13[]{ww0Var, ww0Var2, g23Var, g23Var2, pz9.i(new g23(new lx0(i10, i11, rp1Var4), new tw0(i10, new xv0(g06VarS7, 18))))}, new mx0(i11, rp1Var4))), pz9.g(g06VarS3, g06VarS4, g06VarS2, new kx0(4, null)), tz6VarA9}, new jx0(this, null)), gr1Var);
        pz9.p(new su0(i12, tz6VarA8, this), gr1Var);
        da2 da2Var = af2.a;
        o92 o92Var = o92.W;
        rp1 rp1Var5 = null;
        t7a.e(gr1Var, o92Var, null, new px0(0, this, rp1Var5), 2);
        t7a.e(gr1Var, o92Var, null, new px0(i12, this, rp1Var5), 2);
        t7a.e(gr1Var, o92Var, null, new px0(2, this, rp1Var5), 2);
        int i13 = 3;
        t7a.e(gr1Var, null, null, new ju0(i12, this, rp1Var5), 3);
        pz9.p(new g23(g06VarS3, new mu0(0, this, rp1Var5), i13), gr1Var);
        pz9.p(new g23(g06VarS15, new mu0(i12, this, rp1Var5), i13), gr1Var);
        int i14 = 2;
        n(new ju0(i14, this, rp1Var5));
        pz9.p(new g23(e06Var, new ku0(i14, this, rp1Var5), i13), gr1Var);
        pz9.p(new g23(w80Var.l, new ku0(i13, this, rp1Var5), i13), gr1Var);
        pz9.p(new g23(w80Var.h, new ku0(4, this, rp1Var5), i13), gr1Var);
        pz9.p(new g23(w80Var.j, new ku0(5, this, rp1Var5), i13), gr1Var);
        pz9.p(new g23(e06Var2, new ku0(6, this, rp1Var5), i13), gr1Var);
        pz9.p(new g23(f85Var.b, new ku0(0, this, rp1Var5), i13), gr1Var);
        pp4Var.d = new zq(this, 4);
        rp1 rp1Var6 = null;
        x72 x72Var = new x72(mIRepository.m().Z(), pz9.h(esVar.e, 1000L), new lu0(3, 0, null), 2);
        o oVar = new o(this, rp1Var6, 28);
        int i15 = u23.a;
        pz9.p(new g23(pz9.t(x72Var, new t23(oVar, rp1Var6, 0)), new ku0(1, this, rp1Var6), 3), gr1Var);
        tz6 tz6VarA11 = ws9.a(bool);
        this.F0 = tz6VarA11;
        this.G0 = pz9.b(tz6VarA11);
        this.J0 = v79.b(tz6VarA3, new c60(9));
        tz6 tz6VarA12 = ws9.a(bool);
        this.L0 = tz6VarA12;
        this.M0 = pz9.b(tz6VarA12);
        this.N0 = d(j21Var);
        this.O0 = d(j21Var2);
        this.P0 = d(j21Var3);
        this.Q0 = d(j21Var4);
        this.R0 = d(j21Var5);
        this.T0 = ws9.a(kr2Var);
        tz6 tz6VarA13 = ws9.a("");
        this.U0 = tz6VarA13;
        this.V0 = pz9.b(tz6VarA13);
        tz6 tz6VarA14 = ws9.a(new xc3(false, null, 0, null, null, null, null, 67108863));
        this.W0 = tz6VarA14;
        this.X0 = pz9.b(tz6VarA14);
        this.Y0 = pz9.s(pz9.g(tz6VarA13, esVar.e, tz6VarA14, new vu0(4, 0, null)), gr1Var, lz6Var, kr2Var);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0015  */
    public static final Object a(qx0 qx0Var, gr0 gr0Var, sp1 sp1Var) {
        iw0 iw0Var;
        tz6 tz6Var = qx0Var.w0;
        if (sp1Var instanceof iw0) {
            iw0Var = (iw0) sp1Var;
            int i = iw0Var.a0;
            if ((i & Integer.MIN_VALUE) != 0) {
                iw0Var.a0 = i - Integer.MIN_VALUE;
            } else {
                iw0Var = new iw0(qx0Var, sp1Var);
            }
        } else {
            iw0Var = new iw0(qx0Var, sp1Var);
        }
        Object obj = iw0Var.Y;
        int i2 = iw0Var.a0;
        if (i2 == 0) {
            fy9.e(obj);
            tz6Var.k(gr0Var);
            long j = gr0Var.a.b == rv2.f0 ? 1500L : 2500L;
            if (j != -1) {
                wd1 wd1Var = rk2.V;
                long jK = ag9.k(j, wk2.MILLISECONDS);
                iw0Var.X = gr0Var;
                iw0Var.a0 = 1;
                Object objC = u99.c(jK, iw0Var);
                hr1 hr1Var = hr1.U;
                if (objC == hr1Var) {
                    return hr1Var;
                }
            }
            return mm7.a;
        }
        if (i2 != 1) {
            ev2.r("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        gr0Var = iw0Var.X;
        fy9.e(obj);
        tz6Var.j(gr0Var, null);
        return mm7.a;
    }

    public static void q(qx0 qx0Var, us6 us6Var) {
        us6Var.getClass();
        qx0Var.n(new gw0(qx0Var, us6Var, false, 3000L, null));
    }

    public final void b(tm0 tm0Var) {
        tm0Var.getClass();
        n(new o(this, tm0Var, null, 29));
    }

    public final void c(ob6 ob6Var) {
        ob6Var.getClass();
        n(new ou0(this, ob6Var, (rp1) null, 0));
    }

    public final g06 d(j21 j21Var) {
        t41 t41VarM = this.h.m();
        t41VarM.getClass();
        return pz9.s(new su0(0, f0a.a(t41VarM.a, true, new String[]{"Shortcut", "carditem"}, new n(26, t41VarM, j21Var)), this), this.a, new lz6(10000L, Long.MAX_VALUE), null);
    }

    public final g06 e() {
        return this.X0;
    }

    public final g06 f() {
        return this.u;
    }

    public final g06 g() {
        return this.I;
    }

    public final g06 h() {
        return this.o0;
    }

    public final g06 i() {
        return this.Y0;
    }

    public final g06 j() {
        return this.M0;
    }

    public final g06 k() {
        return this.s;
    }

    public final g06 l() {
        return this.W;
    }

    public final g06 m() {
        return this.p0;
    }

    public final t04 n(n93 n93Var) {
        return t7a.e(this.a, af2.a, null, new po0(n93Var, null, 1), 2);
    }

    public final void o() {
        n(new ju0(5, this, null));
    }

    public final void p() {
        zz0 zz0Var = (zz0) this.I.U.getValue();
        if (zz0Var instanceof xz0) {
            xz0 xz0Var = (xz0) zz0Var;
            if (xz0Var.b) {
                g21 g21Var = xz0Var.a;
                if (!(g21Var instanceof z11) || ((z11) g21Var).b.r == null) {
                    return;
                }
            }
        }
        o();
    }

    public final String r() {
        us6 us6Var;
        Object value = this.I.U.getValue();
        xz0 xz0Var = value instanceof xz0 ? (xz0) value : null;
        g21 g21Var = xz0Var != null ? xz0Var.a : null;
        z11 z11Var = g21Var instanceof z11 ? (z11) g21Var : null;
        if (z11Var == null || (us6Var = z11Var.b) == null) {
            return null;
        }
        return us6Var.a;
    }

    /* JADX WARN: Code duplicated, block: B:51:0x013a  */
    public final void s() {
        int iIndexOf;
        os6 ms6Var;
        synchronized (this.d0) {
            try {
                List list = this.b0;
                ArrayList arrayList = new ArrayList(ye1.r(list, 10));
                Iterator it = list.iterator();
                while (it.hasNext()) {
                    arrayList.add(Long.valueOf(((y31) it.next()).a.a));
                }
                hr0 hr0Var = (hr0) this.y0.getValue();
                ArrayList arrayListU = u();
                List list2 = this.c0;
                ArrayList arrayList2 = new ArrayList();
                for (Object obj : list2) {
                    if (((Number) obj).longValue() != Long.MIN_VALUE) {
                        arrayList2.add(obj);
                    }
                }
                if (df1.r0(arrayList).equals(df1.r0(arrayList2))) {
                    arrayList = arrayList2;
                }
                ArrayList arrayList3 = new ArrayList(arrayList);
                int i = 0;
                if (hr0Var != null) {
                    int iIndexOf2 = this.c0.indexOf(Long.MIN_VALUE);
                    if (iIndexOf2 < 0) {
                        iIndexOf2 = 0;
                    } else {
                        int size = arrayList3.size();
                        if (iIndexOf2 > size) {
                            iIndexOf2 = size;
                        }
                    }
                    arrayList3.add(iIndexOf2, Long.MIN_VALUE);
                }
                this.c0 = arrayList3;
                tz6 tz6Var = this.e0;
                Long l = (Long) df1.H(arrayList3);
                if (l == null || (iIndexOf = arrayListU.indexOf(Long.valueOf(l.longValue()))) < 0) {
                    iIndexOf = 0;
                }
                Integer numValueOf = Integer.valueOf(iIndexOf);
                tz6Var.getClass();
                tz6Var.l(null, numValueOf);
                int iD = xl4.d(ye1.r(list, 10));
                if (iD < 16) {
                    iD = 16;
                }
                LinkedHashMap linkedHashMap = new LinkedHashMap(iD);
                for (Object obj2 : list) {
                    linkedHashMap.put(Long.valueOf(((y31) obj2).a.a), obj2);
                }
                tz6 tz6Var2 = this.Z;
                ArrayList arrayList4 = new ArrayList();
                int size2 = arrayList3.size();
                int i2 = 0;
                while (i2 < size2) {
                    Object obj3 = arrayList3.get(i2);
                    i2++;
                    y31 y31Var = (y31) linkedHashMap.get(Long.valueOf(((Number) obj3).longValue()));
                    if (y31Var != null) {
                        arrayList4.add(y31Var);
                    }
                }
                tz6Var2.getClass();
                tz6Var2.l(null, arrayList4);
                tz6 tz6Var3 = this.z0;
                ArrayList arrayList5 = new ArrayList();
                int size3 = arrayList3.size();
                while (i < size3) {
                    Object obj4 = arrayList3.get(i);
                    i++;
                    long jLongValue = ((Number) obj4).longValue();
                    if (jLongValue != Long.MIN_VALUE) {
                        y31 y31Var2 = (y31) linkedHashMap.get(Long.valueOf(jLongValue));
                        if (y31Var2 != null) {
                            ms6Var = new ms6(y31Var2.a);
                        } else {
                            ms6Var = null;
                        }
                    } else if (hr0Var != null) {
                        ms6Var = new ns6(hr0Var);
                    } else {
                        ms6Var = null;
                    }
                    if (ms6Var != null) {
                        arrayList5.add(ms6Var);
                    }
                }
                tz6Var3.getClass();
                tz6Var3.l(null, arrayList5);
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void t(String str) {
        tz6 tz6Var = this.y0;
        hr0 hr0Var = (hr0) tz6Var.getValue();
        if (hr0Var == null) {
            return;
        }
        if (str == null || oz3.d(hr0Var.b.a, str)) {
            tz6Var.k(null);
            s();
        }
    }

    public final ArrayList u() {
        Collection collectionK = this.y0.getValue() != null ? qz8.k(Long.MIN_VALUE) : kr2.U;
        List list = this.b0;
        ArrayList arrayList = new ArrayList(ye1.r(list, 10));
        Iterator it = list.iterator();
        while (it.hasNext()) {
            arrayList.add(Long.valueOf(((y31) it.next()).a.a));
        }
        return df1.U(collectionK, arrayList);
    }

    public final void v(boolean z) {
        Boolean boolValueOf = Boolean.valueOf(z);
        tz6 tz6Var = this.F0;
        tz6Var.getClass();
        tz6Var.l(null, boolValueOf);
    }

    public final void w(boolean z) {
        ArrayList arrayListU;
        synchronized (this.d0) {
            try {
                ArrayList arrayListU2 = u();
                if (arrayListU2.size() < 2) {
                    return;
                }
                List list = df1.r0(arrayListU2).equals(df1.r0(this.c0)) ? this.c0 : arrayListU2;
                if (((Boolean) this.y.U.getValue()).booleanValue() && this.B.U.getValue() == ls6.X) {
                    int iIndexOf = arrayListU2.indexOf(df1.F(list));
                    if (iIndexOf < 0) {
                        iIndexOf = 0;
                    }
                    int i = iIndexOf + (z ? -1 : 1);
                    if (i < 0 || i >= arrayListU2.size()) {
                        return;
                    } else {
                        arrayListU = df1.U(df1.A(arrayListU2, i), df1.h0(arrayListU2, i));
                    }
                } else {
                    arrayListU = z ? df1.U(qz8.k(df1.P(list)), df1.B(list)) : df1.V(df1.A(list, 1), df1.F(list));
                }
                this.c0 = arrayListU;
                s();
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
