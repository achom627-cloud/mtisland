package defpackage;

import android.os.Build;
import com.pryshedko.mtisland.R;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class hp2 implements o93 {
    public final /* synthetic */ int U = 1;
    public final /* synthetic */ boolean V;
    public final /* synthetic */ long W;
    public final /* synthetic */ long X;
    public final /* synthetic */ pg1 Y;
    public final /* synthetic */ Object Z;
    public final /* synthetic */ Object a0;
    public final /* synthetic */ Object b0;

    public /* synthetic */ hp2(long j, long j2, rt0 rt0Var, pg1 pg1Var, m85 m85Var, qz6 qz6Var, boolean z) {
        this.Z = m85Var;
        this.a0 = rt0Var;
        this.V = z;
        this.W = j;
        this.X = j2;
        this.Y = pg1Var;
        this.b0 = qz6Var;
    }

    @Override // defpackage.o93
    public final Object h(Object obj, Object obj2, Object obj3) {
        int i = this.U;
        mm7 mm7Var = mm7.a;
        iu4 iu4Var = iu4.b;
        Object obj4 = this.b0;
        Object obj5 = this.a0;
        Object obj6 = this.Z;
        switch (i) {
            case 0:
                oy4 oy4Var = (oy4) obj6;
                final nv2 nv2Var = (nv2) obj5;
                final ln2 ln2Var = (ln2) obj4;
                ra3 ra3Var = (ra3) obj2;
                int iIntValue = ((Integer) obj3).intValue();
                ((q74) obj).getClass();
                if (!ra3Var.R(iIntValue & 1, (iIntValue & 17) != 16)) {
                    ra3Var.U();
                } else {
                    Integer numValueOf = Integer.valueOf(((ru2) oy4Var.getValue()).d == null ? ((ru2) oy4Var.getValue()).c + (((ru2) oy4Var.getValue()).b * 10) : 100);
                    lu4 lu4VarP = nt6.p(nt6.c(iu4Var, 1.0f), 3);
                    g1 g1Var = new g1(27);
                    final boolean z = this.V;
                    final pg1 pg1Var = this.Y;
                    final long j = this.W;
                    final long j2 = this.X;
                    ln4.b(numValueOf, lu4VarP, g1Var, null, null, null, i29.c(-1057473878, new p93() { // from class: ip2
                        /* JADX WARN: Multi-variable type inference failed */
                        @Override // defpackage.p93
                        public final Object s(Object obj7, Object obj8, Object obj9, Object obj10) {
                            long j3;
                            boolean z2;
                            int i2;
                            boolean z3;
                            ra3 ra3Var2;
                            int iIntValue2 = ((Integer) obj8).intValue();
                            ra3 ra3Var3 = (ra3) obj9;
                            int iIntValue3 = ((Integer) obj10).intValue();
                            ((lk) obj7).getClass();
                            if ((iIntValue3 & 48) == 0) {
                                iIntValue3 |= ra3Var3.d(iIntValue2) ? 32 : 16;
                            }
                            int i3 = 0;
                            int i4 = 1;
                            if (ra3Var3.R(iIntValue3 & 1, (iIntValue3 & 145) != 144)) {
                                lu4 lu4VarP2 = nt6.p(nt6.c(iu4.b, 1.0f), 3);
                                hh1 hh1VarA = gh1.a(i18.c, ro3.h0, ra3Var3, 0);
                                int iHashCode = Long.hashCode(ra3Var3.T);
                                qk5 qk5VarL = ra3Var3.l();
                                lu4 lu4VarD = x29.d(ra3Var3, lu4VarP2);
                                qk1.h.getClass();
                                ra3Var3.e0();
                                if (ra3Var3.S) {
                                    ra3Var3.k(u64.M0);
                                } else {
                                    ra3Var3.n0();
                                }
                                t58.e(m7a.a0, ra3Var3, hh1VarA);
                                t58.e(m7a.Z, ra3Var3, qk5VarL);
                                t58.e(m7a.b0, ra3Var3, Integer.valueOf(iHashCode));
                                t58.d(ra3Var3);
                                t58.e(m7a.Y, ra3Var3, lu4VarD);
                                boolean z4 = iIntValue2 / 10 == 0;
                                nv2 nv2Var2 = nv2Var;
                                ln2 ln2Var2 = ln2Var;
                                boolean z5 = z;
                                pg1 pg1Var2 = pg1Var;
                                Object obj11 = wk1.a;
                                if (iIntValue2 == 100) {
                                    ra3Var3.a0(1862744289);
                                    Object objO = ra3Var3.O();
                                    if (objO == obj11) {
                                        objO = ro3.f();
                                        ra3Var3.k0(objO);
                                    }
                                    eh6 eh6Var = (eh6) objO;
                                    xr0 xr0Var = nv2Var2.u;
                                    int iOrdinal = xr0Var.ordinal();
                                    boolean zH = ra3Var3.h(ln2Var2);
                                    Object objO2 = ra3Var3.O();
                                    if (zH || objO2 == obj11) {
                                        objO2 = new bp2(ln2Var2, 5);
                                        ra3Var3.k0(objO2);
                                    }
                                    g58.b(eh6Var, iOrdinal, (z83) objO2, ra3Var3, 8);
                                    boolean zF = taa.f(xr0Var);
                                    ij1 ij1VarC = i29.c(-953428040, new kp2(nv2Var2, j, j2, z5, pg1Var2, ln2Var2, 0), ra3Var3);
                                    ih1 ih1Var = ih1.a;
                                    o58.a(ih1Var, zF, null, ij1VarC, ra3Var3, 3078);
                                    o58.a(ih1Var, taa.f(xr0Var) && nv2Var2.v == ur0.W, null, i29.c(1719049185, new ze5(z5, pg1Var2, nv2Var2, ln2Var2), ra3Var3), ra3Var3, 3078);
                                    ra3Var3.p(false);
                                    z3 = 1;
                                    ra3Var2 = ra3Var3;
                                } else {
                                    int i5 = 2;
                                    if (iIntValue2 % 10 == 1) {
                                        ra3Var3.a0(1865179711);
                                        gr3 gr3Var = z4 ? nv2Var2.c : nv2Var2.d;
                                        er3 er3Var = z4 ? nv2Var2.s : nv2Var2.t;
                                        boolean zG = ra3Var3.g(z4) | ra3Var3.h(ln2Var2);
                                        Object objO3 = ra3Var3.O();
                                        if (zG || objO3 == obj11) {
                                            objO3 = new lp2(z4, ln2Var2, i3);
                                            ra3Var3.k0(objO3);
                                        }
                                        z83 z83Var = (z83) objO3;
                                        boolean zG2 = ra3Var3.g(z4) | ra3Var3.h(ln2Var2);
                                        Object objO4 = ra3Var3.O();
                                        if (zG2 || objO4 == obj11) {
                                            objO4 = new lp2(z4, ln2Var2, i4);
                                            ra3Var3.k0(objO4);
                                        }
                                        x4a.a(gr3Var, er3Var, null, z83Var, (z83) objO4, false, false, ra3Var3, 384, 200);
                                        ra3 ra3Var4 = ra3Var3;
                                        Object objO5 = ra3Var4.O();
                                        if (objO5 == obj11) {
                                            objO5 = ro3.g(false);
                                            ra3Var4.k0(objO5);
                                        }
                                        eh6 eh6Var2 = (eh6) objO5;
                                        int iOrdinal2 = (z4 ? nv2Var2.e : nv2Var2.f).ordinal();
                                        boolean zG3 = ra3Var4.g(z4) | ra3Var4.h(ln2Var2);
                                        Object objO6 = ra3Var4.O();
                                        if (zG3 || objO6 == obj11) {
                                            objO6 = new lp2(z4, ln2Var2, i5);
                                            ra3Var4.k0(objO6);
                                        }
                                        g58.b(eh6Var2, iOrdinal2, (z83) objO6, ra3Var4, 8);
                                        boolean z6 = (z4 ? nv2Var2.C : nv2Var2.D) == jq3.V;
                                        boolean zH2 = ra3Var4.h(ln2Var2) | ra3Var4.g(z4);
                                        Object objO7 = ra3Var4.O();
                                        if (zH2 || objO7 == obj11) {
                                            objO7 = new lp2(ln2Var2, z4);
                                            ra3Var4.k0(objO7);
                                        }
                                        h79.a(z6, (z83) objO7, ra3Var4, 0);
                                        ra3Var4.p(false);
                                        z3 = 1;
                                        ra3Var2 = ra3Var4;
                                    } else {
                                        ra3Var3.a0(1866837002);
                                        if (z4) {
                                            j3 = z5 ? nv2Var2.i : nv2Var2.g;
                                        } else {
                                            j3 = z5 ? nv2Var2.j : nv2Var2.h;
                                        }
                                        if (z4) {
                                            z2 = z5 ? nv2Var2.m : nv2Var2.k;
                                        } else {
                                            z2 = z5 ? nv2Var2.n : nv2Var2.l;
                                        }
                                        boolean zG4 = ra3Var3.g(z4) | ra3Var3.h(ln2Var2);
                                        Object objO8 = ra3Var3.O();
                                        if (zG4 || objO8 == obj11) {
                                            i2 = 1;
                                            objO8 = new dp2(z4, ln2Var2, i2);
                                            ra3Var3.k0(objO8);
                                        } else {
                                            i2 = 1;
                                        }
                                        n93 n93Var = (n93) objO8;
                                        boolean zH3 = ra3Var3.h(ln2Var2);
                                        Object objO9 = ra3Var3.O();
                                        if (zH3 || objO9 == obj11) {
                                            objO9 = new ap2(ln2Var2, i5);
                                            ra3Var3.k0(objO9);
                                        }
                                        x83 x83Var = (x83) objO9;
                                        boolean zH4 = ra3Var3.h(ln2Var2);
                                        Object objO10 = ra3Var3.O();
                                        if (zH4 || objO10 == obj11) {
                                            objO10 = new bp2(ln2Var2, 6);
                                            ra3Var3.k0(objO10);
                                        }
                                        z83 z83Var2 = (z83) objO10;
                                        z3 = i2;
                                        f1a.a(true, z5, pg1Var2, j3, z2, 1L, n93Var, x83Var, z83Var2, false, ra3Var3, 1572870, 1024);
                                        ra3 ra3Var5 = ra3Var3;
                                        ra3Var5.p(false);
                                        ra3Var2 = ra3Var5;
                                    }
                                }
                                ra3Var2.p(z3);
                            } else {
                                ra3Var3.U();
                            }
                            return mm7.a;
                        }
                    }, ra3Var), ra3Var, 1572912, 56);
                }
                break;
            default:
                final m85 m85Var = (m85) obj6;
                final rt0 rt0Var = (rt0) obj5;
                final qz6 qz6Var = (qz6) obj4;
                ra3 ra3Var2 = (ra3) obj2;
                int iIntValue2 = ((Integer) obj3).intValue();
                ((q74) obj).getClass();
                if (!ra3Var2.R(iIntValue2 & 1, (iIntValue2 & 17) != 16)) {
                    ra3Var2.U();
                } else {
                    Integer numValueOf2 = Integer.valueOf(((Integer) m85Var.o.getValue()) == null ? m85Var.n.a() + (m85Var.m.a() * 10) : 100);
                    lu4 lu4VarP2 = nt6.p(nt6.c(iu4Var, 1.0f), 3);
                    g1 g1Var2 = new g1(27);
                    final long j3 = this.W;
                    final long j4 = this.X;
                    final pg1 pg1Var2 = this.Y;
                    final boolean z2 = this.V;
                    ln4.b(numValueOf2, lu4VarP2, g1Var2, null, null, null, i29.c(1805791126, new p93() { // from class: vs4
                        @Override // defpackage.p93
                        public final Object s(Object obj7, Object obj8, Object obj9, Object obj10) {
                            boolean z3;
                            boolean z4;
                            final int i2;
                            boolean z5;
                            boolean z6;
                            int iIntValue3 = ((Integer) obj8).intValue();
                            ra3 ra3Var3 = (ra3) obj9;
                            int iIntValue4 = ((Integer) obj10).intValue();
                            ((lk) obj7).getClass();
                            if ((iIntValue4 & 48) == 0) {
                                iIntValue4 |= ra3Var3.d(iIntValue3) ? 32 : 16;
                            }
                            final int i3 = 0;
                            if (ra3Var3.R(iIntValue4 & 1, (iIntValue4 & 145) != 144)) {
                                lu4 lu4VarP3 = nt6.p(nt6.c(iu4.b, 1.0f), 3);
                                hh1 hh1VarA = gh1.a(i18.c, ro3.h0, ra3Var3, 0);
                                int iHashCode = Long.hashCode(ra3Var3.T);
                                qk5 qk5VarL = ra3Var3.l();
                                lu4 lu4VarD = x29.d(ra3Var3, lu4VarP3);
                                qk1.h.getClass();
                                ra3Var3.e0();
                                if (ra3Var3.S) {
                                    ra3Var3.k(u64.M0);
                                } else {
                                    ra3Var3.n0();
                                }
                                t58.e(m7a.a0, ra3Var3, hh1VarA);
                                t58.e(m7a.Z, ra3Var3, qk5VarL);
                                t58.e(m7a.b0, ra3Var3, Integer.valueOf(iHashCode));
                                t58.d(ra3Var3);
                                t58.e(m7a.Y, ra3Var3, lu4VarD);
                                ra3Var3.a0(-155383838);
                                rt0 rt0Var2 = rt0Var;
                                boolean z7 = z2;
                                final m85 m85Var2 = m85Var;
                                qz6 qz6Var2 = qz6Var;
                                if (iIntValue3 == 100) {
                                    ra3Var3.a0(-155570924);
                                    do8.b(rt0Var2, oz3.d((Boolean) qz6Var2.getValue(), Boolean.TRUE), z7, j3, j4, m85Var2, ra3Var3, 2097158);
                                    ra3Var3.p(false);
                                    ra3Var3.p(false);
                                    z3 = true;
                                } else {
                                    ra3Var3.a0(-155384490);
                                    ra3Var3.p(false);
                                    final boolean z8 = iIntValue3 / 10 == 0;
                                    Object objO = ra3Var3.O();
                                    lo8 lo8Var = wk1.a;
                                    if (objO == lo8Var) {
                                        objO = new rt0();
                                        ra3Var3.k0(objO);
                                    }
                                    rt0 rt0Var3 = (rt0) objO;
                                    int i4 = iIntValue3 % 10;
                                    if (i4 != 0) {
                                        if (i4 != 1) {
                                            ra3Var3.a0(-151146635);
                                            boolean z9 = z8 ? rt0Var2.J : rt0Var2.K;
                                            boolean z10 = z8 ? rt0Var3.J : rt0Var3.K;
                                            long jB = hw4.b(-7354470);
                                            pg1 pg1Var3 = pg1Var2;
                                            long jA = rt0Var2.a(z8, z7, pg1Var3);
                                            boolean zH = ra3Var3.h(m85Var2) | ra3Var3.g(z8);
                                            Object objO2 = ra3Var3.O();
                                            if (zH || objO2 == lo8Var) {
                                                final int i5 = 4;
                                                objO2 = new z83() { // from class: ws4
                                                    @Override // defpackage.z83
                                                    public final Object n(Object obj11) {
                                                        int i6 = i5;
                                                        mm7 mm7Var2 = mm7.a;
                                                        switch (i6) {
                                                            case 0:
                                                                m85 m85Var3 = m85Var2;
                                                                xq7.I(m85Var3, new qi(m85Var3, z8, ((Integer) obj11).intValue(), null, 2));
                                                                break;
                                                            case 1:
                                                                gr3 gr3Var = (gr3) obj11;
                                                                gr3Var.getClass();
                                                                m85 m85Var4 = m85Var2;
                                                                xq7.I(m85Var4, new m10(m85Var4, z8, gr3Var, (rp1) null, 11));
                                                                break;
                                                            case 2:
                                                                er3 er3Var = (er3) obj11;
                                                                er3Var.getClass();
                                                                m85 m85Var5 = m85Var2;
                                                                xq7.I(m85Var5, new m10(m85Var5, z8, er3Var, (rp1) null, 12));
                                                                break;
                                                            case 3:
                                                                pq3 pq3Var = (pq3) pq3.f0.get(((Integer) obj11).intValue());
                                                                pq3Var.getClass();
                                                                m85 m85Var6 = m85Var2;
                                                                xq7.I(m85Var6, new m10(m85Var6, z8, pq3Var, (rp1) null, 10));
                                                                break;
                                                            default:
                                                                boolean zBooleanValue = ((Boolean) obj11).booleanValue();
                                                                m85 m85Var7 = m85Var2;
                                                                xq7.I(m85Var7, new l85(m85Var7, z8, zBooleanValue, (rp1) null));
                                                                break;
                                                        }
                                                        return mm7Var2;
                                                    }
                                                };
                                                ra3Var3.k0(objO2);
                                            }
                                            boolean z11 = z9;
                                            boolean z12 = z8;
                                            mt9.h(z11, z10, jB, jA, 0, (z83) objO2, ra3Var3, 384, 16);
                                            Boolean bool = (Boolean) qz6Var2.getValue();
                                            Boolean bool2 = Boolean.TRUE;
                                            boolean zD = oz3.d(bool, bool2);
                                            long jB2 = rt0Var2.b(z12, z7);
                                            boolean zC = rt0Var2.c(z12, z7);
                                            boolean zH2 = ra3Var3.h(m85Var2) | ra3Var3.g(z12);
                                            Object objO3 = ra3Var3.O();
                                            if (zH2 || objO3 == lo8Var) {
                                                objO3 = new ys4(m85Var2, z12);
                                                ra3Var3.k0(objO3);
                                            }
                                            n93 n93Var = (n93) objO3;
                                            boolean zH3 = ra3Var3.h(m85Var2);
                                            Object objO4 = ra3Var3.O();
                                            if (zH3 || objO4 == lo8Var) {
                                                objO4 = new t21(m85Var2, 2);
                                                ra3Var3.k0(objO4);
                                            }
                                            x83 x83Var = (x83) objO4;
                                            boolean zH4 = ra3Var3.h(m85Var2);
                                            Object objO5 = ra3Var3.O();
                                            if (zH4 || objO5 == lo8Var) {
                                                objO5 = new s21(m85Var2, 10);
                                                ra3Var3.k0(objO5);
                                            }
                                            f1a.a(zD, z7, pg1Var3, jB2, zC, 1L, n93Var, x83Var, (z83) objO5, z11, ra3Var3, 1572864, 0);
                                            ra3Var3 = ra3Var3;
                                            if (z11 == (z12 ? rt0Var3.J : rt0Var3.K)) {
                                                List listL = qz8.l(Boolean.FALSE, bool2);
                                                if (!listL.isEmpty()) {
                                                    Iterator it = listL.iterator();
                                                    while (true) {
                                                        if (it.hasNext()) {
                                                            boolean zBooleanValue = ((Boolean) it.next()).booleanValue();
                                                            if (rt0Var2.b(z12, zBooleanValue) != rt0Var3.b(z12, zBooleanValue) || rt0Var2.c(z12, zBooleanValue) != rt0Var3.c(z12, zBooleanValue)) {
                                                                z5 = true;
                                                            }
                                                        }
                                                    }
                                                }
                                                z5 = false;
                                            } else {
                                                z5 = true;
                                            }
                                            boolean zH5 = ra3Var3.h(m85Var2) | ra3Var3.g(z12);
                                            Object objO6 = ra3Var3.O();
                                            if (zH5 || objO6 == lo8Var) {
                                                z6 = false;
                                                objO6 = new xs4(m85Var2, z12, 0);
                                                ra3Var3.k0(objO6);
                                            } else {
                                                z6 = false;
                                            }
                                            ln8.c(R.string.player_reset_colors, z5, (x83) objO6, ra3Var3, 6);
                                            ra3Var3.p(z6);
                                            z4 = z6;
                                        } else {
                                            final boolean z13 = z8;
                                            ra3Var3.a0(-153680544);
                                            er3 er3Var = z13 ? rt0Var2.v : rt0Var2.w;
                                            gr3 gr3Var = z13 ? rt0Var2.x : rt0Var2.y;
                                            pq3 pq3Var = z13 ? rt0Var2.z : rt0Var2.A;
                                            boolean zH6 = ra3Var3.h(m85Var2) | ra3Var3.g(z13);
                                            Object objO7 = ra3Var3.O();
                                            if (zH6 || objO7 == lo8Var) {
                                                i2 = 1;
                                                objO7 = new z83() { // from class: ws4
                                                    @Override // defpackage.z83
                                                    public final Object n(Object obj11) {
                                                        int i6 = i2;
                                                        mm7 mm7Var2 = mm7.a;
                                                        switch (i6) {
                                                            case 0:
                                                                m85 m85Var3 = m85Var2;
                                                                xq7.I(m85Var3, new qi(m85Var3, z13, ((Integer) obj11).intValue(), null, 2));
                                                                break;
                                                            case 1:
                                                                gr3 gr3Var2 = (gr3) obj11;
                                                                gr3Var2.getClass();
                                                                m85 m85Var4 = m85Var2;
                                                                xq7.I(m85Var4, new m10(m85Var4, z13, gr3Var2, (rp1) null, 11));
                                                                break;
                                                            case 2:
                                                                er3 er3Var2 = (er3) obj11;
                                                                er3Var2.getClass();
                                                                m85 m85Var5 = m85Var2;
                                                                xq7.I(m85Var5, new m10(m85Var5, z13, er3Var2, (rp1) null, 12));
                                                                break;
                                                            case 3:
                                                                pq3 pq3Var2 = (pq3) pq3.f0.get(((Integer) obj11).intValue());
                                                                pq3Var2.getClass();
                                                                m85 m85Var6 = m85Var2;
                                                                xq7.I(m85Var6, new m10(m85Var6, z13, pq3Var2, (rp1) null, 10));
                                                                break;
                                                            default:
                                                                boolean zBooleanValue2 = ((Boolean) obj11).booleanValue();
                                                                m85 m85Var7 = m85Var2;
                                                                xq7.I(m85Var7, new l85(m85Var7, z13, zBooleanValue2, (rp1) null));
                                                                break;
                                                        }
                                                        return mm7Var2;
                                                    }
                                                };
                                                ra3Var3.k0(objO7);
                                            } else {
                                                i2 = 1;
                                            }
                                            z83 z83Var = (z83) objO7;
                                            boolean zH7 = ra3Var3.h(m85Var2) | ra3Var3.g(z13);
                                            Object objO8 = ra3Var3.O();
                                            if (zH7 || objO8 == lo8Var) {
                                                final int i6 = 2;
                                                objO8 = new z83() { // from class: ws4
                                                    @Override // defpackage.z83
                                                    public final Object n(Object obj11) {
                                                        int i7 = i6;
                                                        mm7 mm7Var2 = mm7.a;
                                                        switch (i7) {
                                                            case 0:
                                                                m85 m85Var3 = m85Var2;
                                                                xq7.I(m85Var3, new qi(m85Var3, z13, ((Integer) obj11).intValue(), null, 2));
                                                                break;
                                                            case 1:
                                                                gr3 gr3Var2 = (gr3) obj11;
                                                                gr3Var2.getClass();
                                                                m85 m85Var4 = m85Var2;
                                                                xq7.I(m85Var4, new m10(m85Var4, z13, gr3Var2, (rp1) null, 11));
                                                                break;
                                                            case 2:
                                                                er3 er3Var2 = (er3) obj11;
                                                                er3Var2.getClass();
                                                                m85 m85Var5 = m85Var2;
                                                                xq7.I(m85Var5, new m10(m85Var5, z13, er3Var2, (rp1) null, 12));
                                                                break;
                                                            case 3:
                                                                pq3 pq3Var2 = (pq3) pq3.f0.get(((Integer) obj11).intValue());
                                                                pq3Var2.getClass();
                                                                m85 m85Var6 = m85Var2;
                                                                xq7.I(m85Var6, new m10(m85Var6, z13, pq3Var2, (rp1) null, 10));
                                                                break;
                                                            default:
                                                                boolean zBooleanValue2 = ((Boolean) obj11).booleanValue();
                                                                m85 m85Var7 = m85Var2;
                                                                xq7.I(m85Var7, new l85(m85Var7, z13, zBooleanValue2, (rp1) null));
                                                                break;
                                                        }
                                                        return mm7Var2;
                                                    }
                                                };
                                                ra3Var3.k0(objO8);
                                            }
                                            boolean zH8 = taa.h(rt0Var2.f(z13).c);
                                            er3 er3Var2 = er3Var;
                                            gr3 gr3Var2 = gr3Var;
                                            z4 = false;
                                            x4a.a(gr3Var2, er3Var2, null, z83Var, (z83) objO8, zH8, false, ra3Var3, 384, 136);
                                            ra3Var3 = ra3Var3;
                                            int i7 = Build.VERSION.SDK_INT;
                                            if (i7 >= 33) {
                                                ra3Var3.a0(-152733122);
                                                boolean zH9 = taa.h(rt0Var2.f(z13).c);
                                                boolean zG = ra3Var3.g(zH9);
                                                Object objO9 = ra3Var3.O();
                                                if (zG || objO9 == lo8Var) {
                                                    objO9 = ro3.g(zH9);
                                                    ra3Var3.k0(objO9);
                                                }
                                                eh6 eh6Var = (eh6) objO9;
                                                int iOrdinal = pq3Var.ordinal();
                                                boolean zH10 = ra3Var3.h(m85Var2) | ra3Var3.g(z13);
                                                Object objO10 = ra3Var3.O();
                                                if (zH10 || objO10 == lo8Var) {
                                                    final int i8 = 3;
                                                    objO10 = new z83() { // from class: ws4
                                                        @Override // defpackage.z83
                                                        public final Object n(Object obj11) {
                                                            int i9 = i8;
                                                            mm7 mm7Var2 = mm7.a;
                                                            switch (i9) {
                                                                case 0:
                                                                    m85 m85Var3 = m85Var2;
                                                                    xq7.I(m85Var3, new qi(m85Var3, z13, ((Integer) obj11).intValue(), null, 2));
                                                                    break;
                                                                case 1:
                                                                    gr3 gr3Var3 = (gr3) obj11;
                                                                    gr3Var3.getClass();
                                                                    m85 m85Var4 = m85Var2;
                                                                    xq7.I(m85Var4, new m10(m85Var4, z13, gr3Var3, (rp1) null, 11));
                                                                    break;
                                                                case 2:
                                                                    er3 er3Var3 = (er3) obj11;
                                                                    er3Var3.getClass();
                                                                    m85 m85Var5 = m85Var2;
                                                                    xq7.I(m85Var5, new m10(m85Var5, z13, er3Var3, (rp1) null, 12));
                                                                    break;
                                                                case 3:
                                                                    pq3 pq3Var2 = (pq3) pq3.f0.get(((Integer) obj11).intValue());
                                                                    pq3Var2.getClass();
                                                                    m85 m85Var6 = m85Var2;
                                                                    xq7.I(m85Var6, new m10(m85Var6, z13, pq3Var2, (rp1) null, 10));
                                                                    break;
                                                                default:
                                                                    boolean zBooleanValue2 = ((Boolean) obj11).booleanValue();
                                                                    m85 m85Var7 = m85Var2;
                                                                    xq7.I(m85Var7, new l85(m85Var7, z13, zBooleanValue2, (rp1) null));
                                                                    break;
                                                            }
                                                            return mm7Var2;
                                                        }
                                                    };
                                                    ra3Var3.k0(objO10);
                                                }
                                                g58.b(eh6Var, iOrdinal, (z83) objO10, ra3Var3, 8);
                                                ra3Var3.p(false);
                                            } else {
                                                ra3Var3.a0(-152125770);
                                                ra3Var3.p(false);
                                            }
                                            int i9 = i7 >= 33 ? R.string.event_reset_style_effect : R.string.event_reset_style;
                                            boolean z14 = !z13 ? gr3Var2 == rt0Var3.y && er3Var2 == rt0Var3.w && pq3Var == rt0Var3.A : gr3Var2 == rt0Var3.x && er3Var2 == rt0Var3.v && pq3Var == rt0Var3.z;
                                            boolean zH11 = ra3Var3.h(m85Var2) | ra3Var3.g(z13);
                                            Object objO11 = ra3Var3.O();
                                            if (zH11 || objO11 == lo8Var) {
                                                objO11 = new xs4(m85Var2, z13, 2);
                                                ra3Var3.k0(objO11);
                                            }
                                            ln8.c(i9, z14, (x83) objO11, ra3Var3, 6);
                                            ra3Var3.p(false);
                                        }
                                        z3 = true;
                                    } else {
                                        final boolean z15 = z8;
                                        ra3Var3.a0(-155122075);
                                        boolean zG2 = ra3Var3.g(z15);
                                        Object objO12 = ra3Var3.O();
                                        if (zG2 || objO12 == lo8Var) {
                                            objO12 = z15 ? qz8.l(new dm1(0L, R.drawable.ic_android_mini_24, iu0.m0, 0, 0, null, null, 4088), new dm1(1L, R.drawable.ic_capsule_text_app, iu0.H0, 0, 0, null, null, 4088)) : u59.h();
                                            ra3Var3.k0(objO12);
                                        }
                                        List list = (List) objO12;
                                        long j5 = z15 ? rt0Var2.B : rt0Var2.C;
                                        int iL = (int) q39.l(j5, list);
                                        boolean zH12 = ra3Var3.h(m85Var2) | ra3Var3.g(z15);
                                        Object objO13 = ra3Var3.O();
                                        if (zH12 || objO13 == lo8Var) {
                                            objO13 = new z83() { // from class: ws4
                                                @Override // defpackage.z83
                                                public final Object n(Object obj11) {
                                                    int i10 = i3;
                                                    mm7 mm7Var2 = mm7.a;
                                                    switch (i10) {
                                                        case 0:
                                                            m85 m85Var3 = m85Var2;
                                                            xq7.I(m85Var3, new qi(m85Var3, z15, ((Integer) obj11).intValue(), null, 2));
                                                            break;
                                                        case 1:
                                                            gr3 gr3Var3 = (gr3) obj11;
                                                            gr3Var3.getClass();
                                                            m85 m85Var4 = m85Var2;
                                                            xq7.I(m85Var4, new m10(m85Var4, z15, gr3Var3, (rp1) null, 11));
                                                            break;
                                                        case 2:
                                                            er3 er3Var3 = (er3) obj11;
                                                            er3Var3.getClass();
                                                            m85 m85Var5 = m85Var2;
                                                            xq7.I(m85Var5, new m10(m85Var5, z15, er3Var3, (rp1) null, 12));
                                                            break;
                                                        case 3:
                                                            pq3 pq3Var2 = (pq3) pq3.f0.get(((Integer) obj11).intValue());
                                                            pq3Var2.getClass();
                                                            m85 m85Var6 = m85Var2;
                                                            xq7.I(m85Var6, new m10(m85Var6, z15, pq3Var2, (rp1) null, 10));
                                                            break;
                                                        default:
                                                            boolean zBooleanValue2 = ((Boolean) obj11).booleanValue();
                                                            m85 m85Var7 = m85Var2;
                                                            xq7.I(m85Var7, new l85(m85Var7, z15, zBooleanValue2, (rp1) null));
                                                            break;
                                                    }
                                                    return mm7Var2;
                                                }
                                            };
                                            ra3Var3.k0(objO13);
                                        }
                                        tr0.b(list, iL, (z83) objO13, R.string.capsule_demo_notification_app, null, ra3Var3, 0, 16);
                                        z3 = true;
                                        boolean z16 = !q39.h(j5, list);
                                        boolean zH13 = ra3Var3.h(m85Var2) | ra3Var3.g(z15);
                                        Object objO14 = ra3Var3.O();
                                        if (zH13 || objO14 == lo8Var) {
                                            objO14 = new xs4(m85Var2, z15, 1);
                                            ra3Var3.k0(objO14);
                                        }
                                        ln8.c(R.string.event_reset_content, z16, (x83) objO14, ra3Var3, 6);
                                        z4 = false;
                                        ra3Var3.p(false);
                                    }
                                    ra3Var3.p(z4);
                                }
                                ra3Var3.p(z3);
                            } else {
                                ra3Var3.U();
                            }
                            return mm7.a;
                        }
                    }, ra3Var2), ra3Var2, 1572912, 56);
                }
                break;
        }
        return mm7Var;
    }

    public /* synthetic */ hp2(oy4 oy4Var, nv2 nv2Var, ln2 ln2Var, boolean z, pg1 pg1Var, long j, long j2) {
        this.Z = oy4Var;
        this.a0 = nv2Var;
        this.b0 = ln2Var;
        this.V = z;
        this.Y = pg1Var;
        this.W = j;
        this.X = j2;
    }
}
