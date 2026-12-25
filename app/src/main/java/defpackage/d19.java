package defpackage;

import android.content.Context;
import android.graphics.Color;
import android.view.View;
import com.pryshedko.mtisland.R;
import java.util.Arrays;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public abstract class d19 {
    public static final ij1 a = new ij1(1238620571, false, new mj1(20));
    public static kt3 b;

    public static final void a(long j, long j2, x83 x83Var, lu4 lu4Var, ra3 ra3Var, int i) {
        ra3 ra3Var2 = ra3Var;
        ra3Var2.c0(-478928101);
        int i2 = i | (ra3Var2.e(j2) ? 32 : 16) | (ra3Var2.h(x83Var) ? 256 : 128) | (ra3Var2.f(lu4Var) ? 2048 : 1024);
        if (ra3Var2.R(i2 & 1, (i2 & 1171) != 1170)) {
            qz6 qz6VarB = at6.b(j2, u2a.e(0.0f, 400.0f, null, 5), "current", ra3Var2, ((i2 >> 3) & 14) | 432, 8);
            i07 i07Var = jn4.a;
            long j3 = ((hn4) ra3Var2.j(i07Var)).a.B;
            s86 s86VarA = t86.a(100);
            lu4 lu4VarE = ln8.e(r48.d(nt6.e(lu4Var, st6.D), ((hn4) ra3Var2.j(i07Var)).a.h, s86VarA), s86VarA);
            f96 f96VarA = e96.a(i18.a, ro3.f0, ra3Var2, 48);
            int iHashCode = Long.hashCode(ra3Var2.T);
            qk5 qk5VarL = ra3Var2.l();
            lu4 lu4VarD = x29.d(ra3Var2, lu4VarE);
            qk1.h.getClass();
            ra3Var2.e0();
            if (ra3Var2.S) {
                ra3Var2.k(u64.M0);
            } else {
                ra3Var2.n0();
            }
            t58.e(m7a.a0, ra3Var2, f96VarA);
            t58.e(m7a.Z, ra3Var2, qk5VarL);
            t58.e(m7a.b0, ra3Var2, Integer.valueOf(iHashCode));
            t58.d(ra3Var2);
            t58.e(m7a.Y, ra3Var2, lu4VarD);
            iu4 iu4Var = iu4.b;
            lu4 lu4VarK = ze9.k(iu4Var, 8.0f, 0.0f, 2);
            float f = st6.C;
            lu4 lu4VarI = nt6.i(lu4VarK, f);
            s86 s86Var = t86.a;
            lu4 lu4VarD2 = r48.d(ln8.e(lu4VarI, s86Var), j, s86Var);
            float f2 = st6.t;
            o70.a(u58.b(s27.d(lu4VarD2, f2, j3, s86Var), false, null, null, x83Var, 15), ra3Var2, 0);
            uq3.a(no8.e(R.drawable.ic_arrow_right, ra3Var2, 6), null, null, ((hn4) ra3Var2.j(i07Var)).a.i, ra3Var2, 48, 4);
            ra3Var2 = ra3Var2;
            o70.a(s27.d(r48.d(nt6.i(ze9.k(iu4Var, 8.0f, 0.0f, 2), f), ((ef1) qz6VarB.getValue()).a, s86Var), f2, j3, s86Var), ra3Var2, 0);
            ra3Var2.p(true);
        } else {
            ra3Var2.U();
        }
        m16 m16VarT = ra3Var2.t();
        if (m16VarT != null) {
            m16VarT.d = new i61(j, j2, x83Var, lu4Var, i);
        }
    }

    public static final void b(cg1 cg1Var, q05 q05Var, ra3 ra3Var, int i) {
        final cg1 cg1Var2;
        int i2;
        q05Var.getClass();
        ra3Var.c0(-1495575745);
        int i3 = 16;
        int i4 = i | 2 | (ra3Var.h(q05Var) ? 32 : 16);
        if (ra3Var.R(i4 & 1, (i4 & 19) != 18)) {
            ra3Var.W();
            if ((i & 1) == 0 || ra3Var.A()) {
                ju7 ju7VarA = if4.a(ra3Var);
                if (ju7VarA == null) {
                    ev2.r("No ViewModelStoreOwner was provided via LocalViewModelStoreOwner");
                    return;
                } else {
                    i2 = i4 & (-15);
                    cg1Var2 = (cg1) fz8.c(m26.a(cg1.class), ju7VarA, o3a.c(iz8.d(ju7VarA), ra3Var), iz8.c(ju7VarA), ra3Var);
                }
            } else {
                ra3Var.U();
                i2 = i4 & (-15);
                cg1Var2 = cg1Var;
            }
            ra3Var.q();
            final dt7 dt7Var = (dt7) ra3Var.j(xq7.f);
            Object objO = ra3Var.O();
            Object obj = wk1.a;
            if (objO == obj) {
                objO = j33.b(hw4.b(cg1Var2.d), ra3Var);
            }
            final long j = ((ef1) objO).a;
            Object objO2 = ra3Var.O();
            Object obj2 = objO2;
            if (objO2 == obj) {
                float[] fArr = new float[3];
                Color.colorToHSV(((Number) cg1Var2.g.U.getValue()).intValue(), fArr);
                ra3Var.k0(fArr);
                obj2 = fArr;
            }
            float[] fArr2 = (float[]) obj2;
            Object objO3 = ra3Var.O();
            if (objO3 == obj) {
                objO3 = j33.g(fArr2[0], ra3Var);
            }
            final fi5 fi5Var = (fi5) objO3;
            Object objO4 = ra3Var.O();
            if (objO4 == obj) {
                objO4 = j33.g(fArr2[1], ra3Var);
            }
            final fi5 fi5Var2 = (fi5) objO4;
            Object objO5 = ra3Var.O();
            if (objO5 == obj) {
                objO5 = j33.g(fArr2[2], ra3Var);
            }
            final fi5 fi5Var3 = (fi5) objO5;
            int i5 = ef1.k;
            final long jC = hu4.C(fi5Var.i(), fi5Var2.i(), fi5Var3.i());
            Object objO6 = ra3Var.O();
            if (objO6 == obj) {
                objO6 = a5a.k(h(jC));
                ra3Var.k0(objO6);
            }
            final oy4 oy4Var = (oy4) objO6;
            Object objO7 = ra3Var.O();
            if (objO7 == obj) {
                objO7 = a5a.k(Boolean.FALSE);
                ra3Var.k0(objO7);
            }
            final oy4 oy4Var2 = (oy4) objO7;
            Object objO8 = ra3Var.O();
            if (objO8 == obj) {
                objO8 = a5a.k(null);
                ra3Var.k0(objO8);
            }
            final oy4 oy4Var3 = (oy4) objO8;
            xl4.b(cg1Var2.c, q05Var, ra3Var, i2 & 112);
            boolean zH = ra3Var.h(q05Var);
            Object objO9 = ra3Var.O();
            if (zH || objO9 == obj) {
                objO9 = new u5(q05Var, 13);
                ra3Var.k0(objO9);
            }
            gb9.a((x83) objO9, 0.0f, false, i29.c(-1433193398, new n93() { // from class: xf1
                /* JADX WARN: Code duplicated, block: B:99:0x06f4  */
                @Override // defpackage.n93
                public final Object k(Object obj3, Object obj4) {
                    long j2;
                    oy4 oy4Var4;
                    cg1 cg1Var3;
                    oy4 oy4Var5;
                    oy4 oy4Var6;
                    fi5 fi5Var4;
                    fi5 fi5Var5;
                    fi5 fi5Var6;
                    final fi5 fi5Var7;
                    final fi5 fi5Var8;
                    long j3;
                    dt7 dt7Var2;
                    oy4 oy4Var7;
                    oy4 oy4Var8;
                    xj1 xj1Var;
                    lo8 lo8Var;
                    final int i6;
                    boolean zH2;
                    Object objO10;
                    xj1 xj1Var2 = m7a.Y;
                    xj1 xj1Var3 = m7a.b0;
                    xj1 xj1Var4 = m7a.Z;
                    xj1 xj1Var5 = m7a.a0;
                    ra3 ra3Var2 = (ra3) obj3;
                    int iIntValue = ((Integer) obj4).intValue();
                    a30 a30Var = ro3.f0;
                    if (ra3Var2.R(iIntValue & 1, (iIntValue & 3) != 2)) {
                        z20 z20Var = ro3.h0;
                        js jsVar = i18.c;
                        hh1 hh1VarA = gh1.a(jsVar, z20Var, ra3Var2, 0);
                        int iHashCode = Long.hashCode(ra3Var2.T);
                        qk5 qk5VarL = ra3Var2.l();
                        iu4 iu4Var = iu4.b;
                        lu4 lu4VarD = x29.d(ra3Var2, iu4Var);
                        qk1.h.getClass();
                        ra3Var2.e0();
                        boolean z = ra3Var2.S;
                        e04 e04Var = u64.M0;
                        if (z) {
                            ra3Var2.k(e04Var);
                        } else {
                            ra3Var2.n0();
                        }
                        t58.e(xj1Var5, ra3Var2, hh1VarA);
                        t58.e(xj1Var4, ra3Var2, qk5VarL);
                        hi0.r(iHashCode, ra3Var2, xj1Var3, ra3Var2);
                        t58.e(xj1Var2, ra3Var2, lu4VarD);
                        float f = et1.d;
                        nc7.b(p6a.c(R.string.add_color_palette_select_color, ra3Var2), nt6.p(ze9.m(nt6.e(iu4Var, f), et1.c + 4.0f, 0.0f, 0.0f, 0.0f, 14), 2), p58.f(ra3Var2).q, null, 0L, null, null, 0L, new z87(5), 0L, 0, false, 0, 0, et1.a(ra3Var2), ra3Var2, 0, 0, 130040);
                        lu4 lu4VarC = nt6.c(iu4Var, 1.0f);
                        float f2 = et1.b;
                        lu4 lu4VarD2 = r48.d(nt6.e(ze9.k(lu4VarC, f2, 0.0f, 2), st6.D + 32.0f), p58.f(ra3Var2).D, sq1.V.U);
                        is isVar = i18.a;
                        f96 f96VarA = e96.a(isVar, a30Var, ra3Var2, 48);
                        int iHashCode2 = Long.hashCode(ra3Var2.T);
                        qk5 qk5VarL2 = ra3Var2.l();
                        lu4 lu4VarD3 = x29.d(ra3Var2, lu4VarD2);
                        ra3Var2.e0();
                        if (ra3Var2.S) {
                            ra3Var2.k(e04Var);
                        } else {
                            ra3Var2.n0();
                        }
                        t58.e(xj1Var5, ra3Var2, f96VarA);
                        t58.e(xj1Var4, ra3Var2, qk5VarL2);
                        hi0.r(iHashCode2, ra3Var2, xj1Var3, ra3Var2);
                        t58.e(xj1Var2, ra3Var2, lu4VarD3);
                        oy4 oy4Var9 = oy4Var;
                        int length = ((String) oy4Var9.getValue()).length();
                        oy4 oy4Var10 = oy4Var2;
                        if (length == 6 || ((Boolean) oy4Var10.getValue()).booleanValue()) {
                            ra3Var2.a0(-726377991);
                            j2 = p58.f(ra3Var2).q;
                            ra3Var2.p(false);
                        } else {
                            ra3Var2.a0(-726376171);
                            j2 = p58.f(ra3Var2).w;
                            ra3Var2.p(false);
                        }
                        long j4 = j2;
                        lu4 lu4VarD4 = x79.d(nt6.b(new k74(1.0f, true), 1.0f));
                        long j5 = jC;
                        boolean zE = ra3Var2.e(j5);
                        Object objO11 = ra3Var2.O();
                        lo8 lo8Var2 = wk1.a;
                        if (zE || objO11 == lo8Var2) {
                            jq0 jq0Var = new jq0(2, j5, oy4Var10, oy4Var9);
                            oy4Var4 = oy4Var9;
                            ra3Var2.k0(jq0Var);
                            objO11 = jq0Var;
                        } else {
                            oy4Var4 = oy4Var9;
                        }
                        lu4 lu4VarJ = x79.j(lu4VarD4, (z83) objO11);
                        String str = (String) oy4Var4.getValue();
                        hd7 hd7VarA = hd7.a(p58.g(ra3Var2).h, j4, 0L, null, null, 0L, 0L, null, null, 0, 16777214);
                        j44 j44Var = new j44(1, 0, 126);
                        long j6 = ef1.i;
                        ma7 ma7VarN = cn2.n(0L, 0L, j6, j6, j6, j6, j6, ra3Var2, 2147469263);
                        cg1 cg1Var4 = cg1Var2;
                        boolean zH3 = ra3Var2.h(cg1Var4);
                        Object objO12 = ra3Var2.O();
                        oy4 oy4Var11 = oy4Var3;
                        fi5 fi5Var9 = fi5Var;
                        fi5 fi5Var10 = fi5Var2;
                        fi5 fi5Var11 = fi5Var3;
                        if (zH3 || objO12 == lo8Var2) {
                            cg1Var3 = cg1Var4;
                            oy4 oy4Var12 = oy4Var4;
                            q70 q70Var = new q70(oy4Var12, oy4Var11, cg1Var3, fi5Var9, fi5Var10, fi5Var11, 4);
                            oy4Var5 = oy4Var12;
                            oy4Var6 = oy4Var11;
                            fi5Var4 = fi5Var9;
                            fi5Var5 = fi5Var10;
                            fi5Var6 = fi5Var11;
                            ra3Var2.k0(q70Var);
                            objO12 = q70Var;
                        } else {
                            cg1Var3 = cg1Var4;
                            oy4Var6 = oy4Var11;
                            fi5Var4 = fi5Var9;
                            fi5Var5 = fi5Var10;
                            fi5Var6 = fi5Var11;
                            oy4Var5 = oy4Var4;
                        }
                        final cg1 cg1Var5 = cg1Var3;
                        n9a.b(str, (z83) objO12, lu4VarJ, false, hd7VarA, null, op8.a, null, j44Var, null, true, 0, 0, null, ma7VarN, ra3Var2, 0, 12779526, 4029400);
                        final dt7 dt7Var3 = dt7Var;
                        boolean zH4 = ra3Var2.h(dt7Var3) | ra3Var2.h(cg1Var5);
                        Object objO13 = ra3Var2.O();
                        final long j7 = j;
                        if (zH4 || objO13 == lo8Var2) {
                            final oy4 oy4Var13 = oy4Var5;
                            final oy4 oy4Var14 = oy4Var6;
                            fi5Var7 = fi5Var4;
                            fi5Var8 = fi5Var5;
                            final fi5 fi5Var12 = fi5Var6;
                            x83 x83Var = new x83() { // from class: yf1
                                @Override // defpackage.x83
                                public final Object c() {
                                    dt7Var3.d();
                                    oy4Var14.setValue(null);
                                    d19.c(cg1Var5, fi5Var7, fi5Var8, fi5Var12, oy4Var13, j7, false);
                                    return mm7.a;
                                }
                            };
                            j3 = j7;
                            dt7Var2 = dt7Var3;
                            oy4Var7 = oy4Var13;
                            ra3Var2.k0(x83Var);
                            objO13 = x83Var;
                        } else {
                            dt7Var2 = dt7Var3;
                            j3 = j7;
                            oy4Var7 = oy4Var5;
                            fi5Var7 = fi5Var4;
                            fi5Var8 = fi5Var5;
                        }
                        d19.a(j3, j5, (x83) objO13, ze9.m(iu4Var, 0.0f, 0.0f, 16.0f, 0.0f, 11), ra3Var2, 6);
                        ra3Var2.p(true);
                        lu4 lu4VarI = ze9.i(r48.d(nt6.c(ze9.m(iu4Var, f2, 2.0f, f2, 0.0f, 8), 1.0f), p58.f(ra3Var2).D, sq1.W.U), 16.0f);
                        hh1 hh1VarA2 = gh1.a(jsVar, z20Var, ra3Var2, 0);
                        int iHashCode3 = Long.hashCode(ra3Var2.T);
                        qk5 qk5VarL3 = ra3Var2.l();
                        lu4 lu4VarD5 = x29.d(ra3Var2, lu4VarI);
                        ra3Var2.e0();
                        if (ra3Var2.S) {
                            ra3Var2.k(e04Var);
                        } else {
                            ra3Var2.n0();
                        }
                        t58.e(xj1Var5, ra3Var2, hh1VarA2);
                        t58.e(xj1Var4, ra3Var2, qk5VarL3);
                        hi0.r(iHashCode3, ra3Var2, xj1Var3, ra3Var2);
                        t58.e(xj1Var2, ra3Var2, lu4VarD5);
                        float fI = fi5Var7.i();
                        float fI2 = fi5Var8.i();
                        float fI3 = fi5Var6.i();
                        lu4 lu4VarE = nt6.e(nt6.c(iu4Var, 1.0f), 176.0f);
                        boolean zH5 = ra3Var2.h(dt7Var2) | ra3Var2.h(cg1Var5);
                        Object objO14 = ra3Var2.O();
                        if (zH5 || objO14 == lo8Var2) {
                            fi5 fi5Var13 = fi5Var7;
                            fi5 fi5Var14 = fi5Var8;
                            objO14 = new si3(cg1Var5, oy4Var6, oy4Var7, fi5Var13, fi5Var14, fi5Var6, dt7Var2);
                            fi5Var7 = fi5Var13;
                            fi5Var8 = fi5Var14;
                            ra3Var2.k0(objO14);
                        }
                        n93 n93Var = (n93) objO14;
                        boolean zH6 = ra3Var2.h(dt7Var2);
                        Object objO15 = ra3Var2.O();
                        if (zH6 || objO15 == lo8Var2) {
                            objO15 = new a51(dt7Var2, 1);
                            ra3Var2.k0(objO15);
                        }
                        vf1.b(fI, fI2, fI3, n93Var, lu4VarE, (x83) objO15, ra3Var2, 24576);
                        float fI4 = fi5Var7.i();
                        xj1 xj1Var6 = xj1Var3;
                        lu4 lu4VarE2 = nt6.e(nt6.c(ze9.m(iu4Var, 0.0f, 16.0f, 0.0f, 0.0f, 13), 1.0f), 40.0f);
                        boolean zH7 = ra3Var2.h(dt7Var2) | ra3Var2.h(cg1Var5);
                        Object objO16 = ra3Var2.O();
                        if (zH7 || objO16 == lo8Var2) {
                            fi5 fi5Var15 = fi5Var8;
                            oy4Var8 = oy4Var6;
                            is0 is0Var = new is0(cg1Var5, oy4Var8, oy4Var7, fi5Var15, fi5Var6, fi5Var7, dt7Var2);
                            fi5Var8 = fi5Var15;
                            ra3Var2.k0(is0Var);
                            objO16 = is0Var;
                        } else {
                            oy4Var8 = oy4Var6;
                        }
                        z83 z83Var = (z83) objO16;
                        boolean zH8 = ra3Var2.h(dt7Var2);
                        Object objO17 = ra3Var2.O();
                        if (zH8 || objO17 == lo8Var2) {
                            objO17 = new a51(dt7Var2, 2);
                            ra3Var2.k0(objO17);
                        }
                        vf1.a(fI4, z83Var, lu4VarE2, 0.0f, (x83) objO17, ra3Var2, 0);
                        ra3Var2.p(true);
                        lu4 lu4VarD6 = r48.d(ze9.m(nt6.c(nt6.e(iu4Var, f), 1.0f), f2, 2.0f, f2, 0.0f, 8), p58.f(ra3Var2).D, sq1.X.U);
                        sn4 sn4VarD = o70.d(ro3.V, false);
                        int iHashCode4 = Long.hashCode(ra3Var2.T);
                        qk5 qk5VarL4 = ra3Var2.l();
                        lu4 lu4VarD7 = x29.d(ra3Var2, lu4VarD6);
                        ra3Var2.e0();
                        if (ra3Var2.S) {
                            ra3Var2.k(e04Var);
                        } else {
                            ra3Var2.n0();
                        }
                        t58.e(xj1Var5, ra3Var2, sn4VarD);
                        t58.e(xj1Var4, ra3Var2, qk5VarL4);
                        hi0.r(iHashCode4, ra3Var2, xj1Var6, ra3Var2);
                        t58.e(xj1Var2, ra3Var2, lu4VarD7);
                        Context context = (Context) ra3Var2.j(id.b);
                        boolean zF = ra3Var2.f(context);
                        Object objO18 = ra3Var2.O();
                        if (zF || objO18 == lo8Var2) {
                            fg1 fg1VarB = sh9.b(context);
                            fg1 fg1VarA = sh9.a(context);
                            pd4 pd4VarG = qz8.g();
                            for (dx2 dx2Var : dx2.B0) {
                                pd4VarG.add(new ef1(dx2Var.U));
                                pd4VarG.add(new ef1(dx2Var.W));
                                pd4VarG.add(new ef1(dx2Var.V));
                                pd4VarG.add(new ef1(dx2Var.X));
                                xj1Var6 = xj1Var6;
                            }
                            xj1Var = xj1Var6;
                            pd4VarG.addAll(qz8.l(new ef1(fg1VarB.a), new ef1(fg1VarA.a), new ef1(fg1VarB.f), new ef1(fg1VarA.f), new ef1(fg1VarB.j), new ef1(fg1VarA.j), new ef1(fg1VarB.F), new ef1(fg1VarA.F), new ef1(fg1VarB.k), new ef1(fg1VarA.k), new ef1(fg1VarB.U), new ef1(fg1VarA.U), new ef1(fg1VarB.J), new ef1(fg1VarB.I), new ef1(fg1VarB.G), new ef1(fg1VarB.H), new ef1(fg1VarA.J), new ef1(fg1VarA.I), new ef1(fg1VarA.G), new ef1(fg1VarA.H)));
                            objO18 = df1.z(qz8.f(pd4VarG));
                            ra3Var2.k0(objO18);
                        } else {
                            xj1Var = xj1Var6;
                        }
                        List list = (List) objO18;
                        lu4 lu4VarE3 = x79.e(nt6.c, 0.0f, 16.0f, 16.0f, ra3Var2, 3);
                        wf5 wf5VarB = ze9.b(2, 16.0f);
                        ls lsVar = new ls(16.0f, true, new ev2(2));
                        boolean zH9 = ra3Var2.h(list) | ra3Var2.h(dt7Var2) | ra3Var2.h(cg1Var5);
                        Object objO19 = ra3Var2.O();
                        if (zH9 || objO19 == lo8Var2) {
                            la1 la1Var = new la1(list, dt7Var2, cg1Var5, oy4Var8, fi5Var7, fi5Var8, fi5Var6, oy4Var7);
                            ra3Var2.k0(la1Var);
                            objO19 = la1Var;
                        }
                        xj1 xj1Var7 = xj1Var;
                        s8a.b(lu4VarE3, null, wf5VarB, lsVar, a30Var, null, false, null, (z83) objO19, ra3Var2, 196608, 458);
                        ra3Var2.p(true);
                        lu4 lu4VarK = ze9.k(nt6.e(iu4Var, et1.e), et1.c, 0.0f, 2);
                        f96 f96VarA2 = e96.a(isVar, a30Var, ra3Var2, 48);
                        int iHashCode5 = Long.hashCode(ra3Var2.T);
                        qk5 qk5VarL5 = ra3Var2.l();
                        lu4 lu4VarD8 = x29.d(ra3Var2, lu4VarK);
                        qk1.h.getClass();
                        ra3Var2.e0();
                        if (ra3Var2.S) {
                            ra3Var2.k(e04Var);
                        } else {
                            ra3Var2.n0();
                        }
                        t58.e(xj1Var5, ra3Var2, f96VarA2);
                        t58.e(xj1Var4, ra3Var2, qk5VarL5);
                        hi0.r(iHashCode5, ra3Var2, xj1Var7, ra3Var2);
                        t58.e(xj1Var2, ra3Var2, lu4VarD8);
                        boolean zH10 = ra3Var2.h(cg1Var5);
                        Object objO20 = ra3Var2.O();
                        if (zH10) {
                            lo8Var = lo8Var2;
                        } else {
                            lo8Var = lo8Var2;
                            if (objO20 == lo8Var) {
                            }
                            x7a.c((x83) objO20, null, false, null, null, null, null, op8.b, ra3Var2, 805306368, 510);
                            i6 = 1;
                            h5a.b(ra3Var2, new k74(1.0f, true));
                            zH2 = ra3Var2.h(cg1Var5);
                            objO10 = ra3Var2.O();
                            if (zH2 || objO10 == lo8Var) {
                                objO10 = new x83() { // from class: wf1
                                    @Override // defpackage.x83
                                    public final Object c() {
                                        int i7 = i6;
                                        mm7 mm7Var = mm7.a;
                                        cg1 cg1Var6 = cg1Var5;
                                        switch (i7) {
                                            case 0:
                                                xq7.I(cg1Var6, new bg1(cg1Var6, null, 0));
                                                break;
                                            default:
                                                xq7.I(cg1Var6, new bg1(cg1Var6, null, 1));
                                                break;
                                        }
                                        return mm7Var;
                                    }
                                };
                                ra3Var2.k0(objO10);
                            }
                            x7a.a((x83) objO10, null, false, null, null, null, null, null, op8.c, ra3Var2, 805306368, 510);
                            ra3Var2.p(true);
                            ra3Var2.p(true);
                        }
                        final int i7 = 0;
                        objO20 = new x83() { // from class: wf1
                            @Override // defpackage.x83
                            public final Object c() {
                                int i8 = i7;
                                mm7 mm7Var = mm7.a;
                                cg1 cg1Var6 = cg1Var5;
                                switch (i8) {
                                    case 0:
                                        xq7.I(cg1Var6, new bg1(cg1Var6, null, 0));
                                        break;
                                    default:
                                        xq7.I(cg1Var6, new bg1(cg1Var6, null, 1));
                                        break;
                                }
                                return mm7Var;
                            }
                        };
                        ra3Var2.k0(objO20);
                        x7a.c((x83) objO20, null, false, null, null, null, null, op8.b, ra3Var2, 805306368, 510);
                        i6 = 1;
                        h5a.b(ra3Var2, new k74(1.0f, true));
                        zH2 = ra3Var2.h(cg1Var5);
                        objO10 = ra3Var2.O();
                        if (zH2) {
                            objO10 = new x83() { // from class: wf1
                                @Override // defpackage.x83
                                public final Object c() {
                                    int i8 = i6;
                                    mm7 mm7Var = mm7.a;
                                    cg1 cg1Var6 = cg1Var5;
                                    switch (i8) {
                                        case 0:
                                            xq7.I(cg1Var6, new bg1(cg1Var6, null, 0));
                                            break;
                                        default:
                                            xq7.I(cg1Var6, new bg1(cg1Var6, null, 1));
                                            break;
                                    }
                                    return mm7Var;
                                }
                            };
                            ra3Var2.k0(objO10);
                        } else {
                            objO10 = new x83() { // from class: wf1
                                @Override // defpackage.x83
                                public final Object c() {
                                    int i8 = i6;
                                    mm7 mm7Var = mm7.a;
                                    cg1 cg1Var6 = cg1Var5;
                                    switch (i8) {
                                        case 0:
                                            xq7.I(cg1Var6, new bg1(cg1Var6, null, 0));
                                            break;
                                        default:
                                            xq7.I(cg1Var6, new bg1(cg1Var6, null, 1));
                                            break;
                                    }
                                    return mm7Var;
                                }
                            };
                            ra3Var2.k0(objO10);
                        }
                        x7a.a((x83) objO10, null, false, null, null, null, null, null, op8.c, ra3Var2, 805306368, 510);
                        ra3Var2.p(true);
                        ra3Var2.p(true);
                    } else {
                        ra3Var2.U();
                    }
                    return mm7.a;
                }
            }, ra3Var), ra3Var, 3072, 6);
        } else {
            ra3Var.U();
            cg1Var2 = cg1Var;
        }
        m16 m16VarT = ra3Var.t();
        if (m16VarT != null) {
            m16VarT.d = new vo0(i, cg1Var2, q05Var, i3);
        }
    }

    public static final void c(cg1 cg1Var, fi5 fi5Var, fi5 fi5Var2, fi5 fi5Var3, oy4 oy4Var, long j, boolean z) {
        float[] fArr = new float[3];
        Color.colorToHSV(hw4.j(j), fArr);
        fi5Var.k((fArr[1] == 0.0f || fArr[2] == 0.0f) ? fi5Var.i() : fArr[0]);
        fi5Var2.k(fArr[1]);
        fi5Var3.k(fArr[2]);
        int iJ = hw4.j(j);
        tz6 tz6Var = cg1Var.f;
        Integer numValueOf = Integer.valueOf(iJ);
        tz6Var.getClass();
        tz6Var.l(null, numValueOf);
        if (z) {
            return;
        }
        oy4Var.setValue(h(j));
    }

    public static void d(dt7 dt7Var, cg1 cg1Var, fi5 fi5Var, fi5 fi5Var2, fi5 fi5Var3, oy4 oy4Var, float f, float f2, float f3) {
        if (((float) Math.floor(f / 30.0f)) != ((float) Math.floor(fi5Var.i() / 30.0f))) {
            dt7Var.d();
        }
        fi5Var.k(f);
        fi5Var2.k(f2);
        fi5Var3.k(f3);
        int i = ef1.k;
        long jC = hu4.C(f, f2, f3);
        int iJ = hw4.j(jC);
        tz6 tz6Var = cg1Var.f;
        Integer numValueOf = Integer.valueOf(iJ);
        tz6Var.getClass();
        tz6Var.l(null, numValueOf);
        oy4Var.setValue(h(jC));
    }

    public static final void e(int i, long j, x83 x83Var, ra3 ra3Var, boolean z) {
        ra3 ra3Var2;
        ra3Var.c0(642141974);
        int i2 = (ra3Var.e(j) ? 4 : 2) | i | (ra3Var.g(z) ? 32 : 16) | (ra3Var.h(x83Var) ? 256 : 128);
        if (ra3Var.R(i2 & 1, (i2 & 147) != 146)) {
            xy6 xy6VarE = u2a.e(0.5f, 1500.0f, null, 4);
            qz6 qz6VarA = wj.a(z ? 5.0f : 0.0f, xy6VarE, "presetInset", ra3Var, 432, 8);
            qz6 qz6VarA2 = wj.a(z ? 2.0f : 0.0f, xy6VarE, "presetRing", ra3Var, 432, 8);
            ra3Var2 = ra3Var;
            lu4 lu4VarI = nt6.i(iu4.b, 40.0f);
            s86 s86Var = t86.a;
            lu4 lu4VarE = ln8.e(lu4VarI, s86Var);
            ch2 ch2Var = new ch2(((ch2) qz6VarA2.getValue()).U);
            ch2 ch2Var2 = new ch2(0.0f);
            if (ch2Var.compareTo(ch2Var2) < 0) {
                ch2Var = ch2Var2;
            }
            i07 i07Var = jn4.a;
            lu4 lu4VarB = u58.b(s27.d(lu4VarE, ch2Var.U, ((hn4) ra3Var2.j(i07Var)).a.a, s86Var), false, null, null, x83Var, 15);
            ch2 ch2Var3 = new ch2(((ch2) qz6VarA.getValue()).U);
            ch2 ch2Var4 = new ch2(0.0f);
            if (ch2Var3.compareTo(ch2Var4) < 0) {
                ch2Var3 = ch2Var4;
            }
            o70.a(s27.d(r48.d(ze9.i(lu4VarB, ch2Var3.U), j, s86Var), st6.t, ((hn4) ra3Var2.j(i07Var)).a.B, s86Var), ra3Var2, 0);
        } else {
            ra3Var2 = ra3Var;
            ra3Var2.U();
        }
        m16 m16VarT = ra3Var2.t();
        if (m16VarT != null) {
            m16VarT.d = new zu(i, j, x83Var, z);
        }
    }

    public static final ab6 f(View view) {
        view.getClass();
        while (view != null) {
            Object tag = view.getTag(R.id.view_tree_saved_state_registry_owner);
            ab6 ab6Var = tag instanceof ab6 ? (ab6) tag : null;
            if (ab6Var != null) {
                return ab6Var;
            }
            Object objB = s09.b(view);
            view = objB instanceof View ? (View) objB : null;
        }
        return null;
    }

    public static final kt3 g() {
        kt3 kt3Var = b;
        if (kt3Var != null) {
            return kt3Var;
        }
        jt3 jt3Var = new jt3("Rounded.MusicNote", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 96);
        int i = as7.a;
        ex6 ex6Var = new ex6(ef1.b);
        bj5 bj5VarI = kq5.i(12.0f, 5.0f, 8.55f);
        bj5VarI.e(-0.94f, -0.54f, -2.1f, -0.75f, -3.33f, -0.32f);
        bj5VarI.e(-1.34f, 0.48f, -2.37f, 1.67f, -2.61f, 3.07f);
        bj5VarI.e(-0.46f, 2.74f, 1.86f, 5.08f, 4.59f, 4.65f);
        bj5VarI.e(1.96f, -0.31f, 3.35f, -2.11f, 3.35f, -4.1f);
        bj5VarI.n(7.0f);
        bj5VarI.g(2.0f);
        bj5VarI.e(1.1f, 0.0f, 2.0f, -0.9f, 2.0f, -2.0f);
        bj5VarI.m(-0.9f, -2.0f, -2.0f, -2.0f);
        bj5VarI.g(-2.0f);
        bj5VarI.e(-1.1f, 0.0f, -2.0f, 0.9f, -2.0f, 2.0f);
        bj5VarI.c();
        jt3.a(jt3Var, bj5VarI.a, 0, ex6Var);
        kt3 kt3VarB = jt3Var.b();
        b = kt3VarB;
        return kt3VarB;
    }

    public static final String h(long j) {
        return String.format("%06X", Arrays.copyOf(new Object[]{Integer.valueOf(hw4.j(j) & 16777215)}, 1));
    }
}
