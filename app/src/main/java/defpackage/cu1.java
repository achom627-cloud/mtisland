package defpackage;

import android.os.SystemClock;
import com.pryshedko.mtisland.R;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public abstract class cu1 {
    public static kt3 a;

    public static final void a(l8 l8Var, q05 q05Var, ra3 ra3Var, int i) {
        l8 l8Var2;
        int i2;
        ra3Var.c0(1599315132);
        int i3 = 16;
        int i4 = i | 2 | (ra3Var.h(q05Var) ? 32 : 16);
        int i5 = 0;
        if (ra3Var.R(i4 & 1, (i4 & 19) != 18)) {
            ra3Var.W();
            if ((i & 1) == 0 || ra3Var.A()) {
                ju7 ju7VarA = if4.a(ra3Var);
                if (ju7VarA == null) {
                    ev2.r("No ViewModelStoreOwner was provided via LocalViewModelStoreOwner");
                    return;
                } else {
                    l8Var2 = (l8) fz8.c(m26.a(l8.class), ju7VarA, o3a.c(iz8.d(ju7VarA), ra3Var), iz8.c(ju7VarA), ra3Var);
                    i2 = i4 & (-15);
                }
            } else {
                ra3Var.U();
                i2 = i4 & (-15);
                l8Var2 = l8Var;
            }
            ra3Var.q();
            r67 r67Var = r67.V;
            cs9.d(qz8.l(new tl2(new p67(null, null, null, r67Var, null, null, 72, 439), i29.c(625511680, new c8(l8Var2, i5), ra3Var)), new tl2(new p67(null, null, null, r67Var, null, null, 73, 439), i29.c(1273739137, new c8(l8Var2, 4), ra3Var)), new tl2(new p67(null, null, null, r67Var, null, null, 74, 311), i29.c(1921966594, new c8(l8Var2, 6), ra3Var))), l8Var2, q05Var, ra3Var, 72 | ((i2 << 3) & 896));
        } else {
            ra3Var.U();
            l8Var2 = l8Var;
        }
        m16 m16VarT = ra3Var.t();
        if (m16VarT != null) {
            m16VarT.d = new ud0(i, l8Var2, q05Var, i3);
        }
    }

    public static final void b(lu4 lu4Var, mo6 mo6Var, u11 u11Var, i21 i21Var, w50 w50Var, ij1 ij1Var, ra3 ra3Var, int i) {
        i21 i21Var2;
        int i2;
        i21 i21Var3;
        ra3Var.c0(1359693790);
        int i3 = i | (ra3Var.f(lu4Var) ? 4 : 2) | (ra3Var.f(mo6Var) ? 32 : 16) | (ra3Var.f(u11Var) ? 256 : 128) | 1024 | (ra3Var.f(w50Var) ? 16384 : 8192);
        if (ra3Var.R(i3 & 1, (74899 & i3) != 74898)) {
            ra3Var.W();
            if ((i & 1) == 0 || ra3Var.A()) {
                i2 = i3 & (-7169);
                i21Var3 = new i21();
            } else {
                ra3Var.U();
                i2 = i3 & (-7169);
                i21Var3 = i21Var;
            }
            ra3Var.q();
            long j = u11Var.a;
            long j2 = u11Var.b;
            i21Var3.getClass();
            ra3Var.a0(-1763481333);
            ra3Var.a0(167726411);
            Object objO = ra3Var.O();
            if (objO == wk1.a) {
                objO = a5a.k(new ch2(0.0f));
                ra3Var.k0(objO);
            }
            ra3Var.p(false);
            ra3Var.p(false);
            l57.a(lu4Var, mo6Var, j, j2, 0.0f, ((ch2) ((oy4) objO).getValue()).U, w50Var, i29.c(-97109725, new g60(ij1Var, 3), ra3Var), ra3Var, (i2 & 14) | 12582912 | (i2 & 112) | ((i2 << 6) & 3670016), 16);
            i21Var2 = i21Var3;
        } else {
            ra3Var.U();
            i21Var2 = i21Var;
        }
        m16 m16VarT = ra3Var.t();
        if (m16VarT != null) {
            m16VarT.d = new l21(lu4Var, mo6Var, u11Var, i21Var2, w50Var, ij1Var, i, 0);
        }
    }

    public static final void c(l8 l8Var, ra3 ra3Var, int i) {
        int i2;
        l8 l8Var2 = l8Var;
        ra3Var.c0(-637930965);
        int i3 = 2;
        int i4 = (ra3Var.h(l8Var2) ? 4 : 2) | i;
        int i5 = 1;
        int i6 = 0;
        if (ra3Var.R(i4 & 1, (i4 & 3) != 2)) {
            oy4 oy4VarC = a5a.c(l8Var2.l, ra3Var);
            oy4 oy4VarC2 = a5a.c(l8Var2.o, ra3Var);
            oy4 oy4VarC3 = a5a.c(l8Var2.p, ra3Var);
            pg1 pg1Var = (pg1) ra3Var.j(xq7.a);
            Object obj = ((y31) oy4VarC3.getValue()).a;
            boolean z = ((n31) oy4VarC2.getValue()).e;
            Object obj2 = wk1.a;
            if (z) {
                ra3Var.a0(1128677941);
                int i7 = i4 & 14;
                boolean z2 = i7 == 4 || ra3Var.h(l8Var2);
                Object objO = ra3Var.O();
                Object obj3 = objO;
                if (z2 || objO == obj2) {
                    Object d8Var = new d8(l8Var2, i6);
                    ra3Var.k0(d8Var);
                    obj3 = d8Var;
                }
                x83 x83Var = (x83) obj3;
                boolean z3 = i7 == 4 || ra3Var.h(l8Var2);
                Object objO2 = ra3Var.O();
                Object obj4 = objO2;
                if (z3 || objO2 == obj2) {
                    Object d8Var2 = new d8(l8Var2, i5);
                    ra3Var.k0(d8Var2);
                    obj4 = d8Var2;
                }
                n04 n04VarC = lb9.c(x83Var, (x83) obj4);
                boolean z4 = i7 == 4 || ra3Var.h(l8Var2);
                Object objO3 = ra3Var.O();
                Object obj5 = objO3;
                if (z4 || objO3 == obj2) {
                    Object d8Var3 = new d8(l8Var2, i3);
                    ra3Var.k0(d8Var3);
                    obj5 = d8Var3;
                }
                i2 = 0;
                s6a.b(n04VarC, (x83) obj5, ra3Var, 0);
                ra3Var.p(false);
            } else {
                i2 = 0;
                ra3Var.a0(629502679);
                ra3Var.p(false);
            }
            xz2 xz2Var = nt6.c;
            float f = gn1.a;
            ij1 ij1VarC = i29.c(220230609, new e8(i2, (Object) oy4VarC2, (Object) l8Var2, obj), ra3Var);
            int i8 = (ra3Var.f(oy4VarC) ? 1 : 0) | (ra3Var.h(obj) ? 1 : 0) | (ra3Var.h(pg1Var) ? 1 : 0);
            if ((i4 & 14) != 4 && !ra3Var.h(l8Var2)) {
                i5 = i2;
            }
            int i9 = i8 | i5;
            Object objO4 = ra3Var.O();
            if (i9 != 0 || objO4 == obj2) {
                Object n7Var = new n7(oy4VarC, obj, pg1Var, (u10) l8Var2, 1);
                ra3Var.k0(n7Var);
                objO4 = n7Var;
            }
            gf5.c(xz2Var, tg8.a, ij1VarC, (z83) objO4, false, null, null, null, ra3Var, 3462, 480);
        } else {
            l8Var2 = l8Var2;
            ra3Var.U();
        }
        m16 m16VarT = ra3Var.t();
        if (m16VarT != null) {
            m16VarT.d = new c8(l8Var2, i, i3);
        }
    }

    public static final void d(l8 l8Var, ra3 ra3Var, int i) {
        ra3Var.c0(-729950459);
        int i2 = (ra3Var.h(l8Var) ? 4 : 2) | i;
        int i3 = 0;
        int i4 = 1;
        if (ra3Var.R(i2 & 1, (i2 & 3) != 2)) {
            oy4 oy4VarC = a5a.c(l8Var.p, ra3Var);
            oy4 oy4VarC2 = a5a.c(l8Var.o, ra3Var);
            boolean zBooleanValue = ((Boolean) a5a.c(l8Var.l, ra3Var).getValue()).booleanValue();
            xz2 xz2Var = nt6.c;
            ij1 ij1VarC = i29.c(2139382784, new ud0(17, l8Var, oy4VarC2), ra3Var);
            ij1 ij1VarC2 = i29.c(-444306145, new c8(l8Var, 9), ra3Var);
            int i5 = i2 & 14;
            boolean z = i5 == 4 || ra3Var.h(l8Var);
            Object objO = ra3Var.O();
            lo8 lo8Var = wk1.a;
            if (z || objO == lo8Var) {
                objO = new h8(l8Var, 7);
                ra3Var.k0(objO);
            }
            z83 z83Var = (z83) objO;
            boolean z2 = ((y31) oy4VarC.getValue()).a.w0;
            boolean z3 = i5 == 4 || ra3Var.h(l8Var);
            Object objO2 = ra3Var.O();
            if (z3 || objO2 == lo8Var) {
                objO2 = new d8(l8Var, 8);
                ra3Var.k0(objO2);
            }
            gf5.c(xz2Var, ij1VarC, ij1VarC2, z83Var, z2, (x83) objO2, i29.c(2105840027, new c8(l8Var, 10), ra3Var), i29.c(-477848902, new j8(zBooleanValue, l8Var, oy4VarC, i3), ra3Var), ra3Var, 113249718, 0);
        } else {
            ra3Var.U();
        }
        m16 m16VarT = ra3Var.t();
        if (m16VarT != null) {
            m16VarT.d = new c8(l8Var, i, i4);
        }
    }

    public static final void e(l8 l8Var, ra3 ra3Var, int i) {
        ra3Var.c0(-935416177);
        int i2 = i | (ra3Var.h(l8Var) ? 4 : 2);
        int i3 = 3;
        if (ra3Var.R(i2 & 1, (i2 & 3) != 2)) {
            oy4 oy4VarC = a5a.c(l8Var.p, ra3Var);
            lu4 lu4VarE = x79.e(nt6.c, 22.0f, 0.0f, 0.0f, ra3Var, 14);
            int i4 = st6.a;
            wf5 wf5VarD = ze9.d(0.0f, 0.0f, 0.0f, x79.h(ra3Var) + 98.0f, 7);
            boolean zF = ra3Var.f(oy4VarC) | ((i2 & 14) == 4 || ra3Var.h(l8Var));
            Object objO = ra3Var.O();
            if (zF || objO == wk1.a) {
                objO = new n(i3, l8Var, oy4VarC);
                ra3Var.k0(objO);
            }
            s8a.a(lu4VarE, null, wf5VarD, null, null, null, false, null, (z83) objO, ra3Var, 0, 506);
        } else {
            ra3Var.U();
        }
        m16 m16VarT = ra3Var.t();
        if (m16VarT != null) {
            m16VarT.d = new c8(l8Var, i, i3);
        }
    }

    public static final void f(final lu4 lu4Var, final of7 of7Var, final boolean z, final z83 z83Var, ra3 ra3Var, final int i) {
        int i2;
        m16 m16VarT;
        n93 n93Var;
        boolean z2;
        ra3 ra3Var2 = ra3Var;
        a30 a30Var = ro3.f0;
        lu4Var.getClass();
        of7Var.getClass();
        Integer num = of7Var.b;
        z83Var.getClass();
        ra3Var2.c0(-239493815);
        if ((i & 6) == 0) {
            i2 = (ra3Var2.f(lu4Var) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= (i & 64) == 0 ? ra3Var2.f(of7Var) : ra3Var2.h(of7Var) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= ra3Var2.g(z) ? 256 : 128;
        }
        if (ra3Var2.R(i2 & 1, (i2 & 147) != 146)) {
            if (z) {
                ra3Var2.a0(-819416509);
                h(lu4Var, of7Var, ra3Var2, i2 & 126);
                ra3Var2.p(false);
                m16VarT = ra3Var2.t();
                if (m16VarT == null) {
                    return;
                }
                final int i3 = 0;
                n93Var = new n93() { // from class: rf7
                    @Override // defpackage.n93
                    public final Object k(Object obj, Object obj2) {
                        int i4 = i3;
                        mm7 mm7Var = mm7.a;
                        int i5 = i;
                        switch (i4) {
                            case 0:
                                ((Integer) obj2).getClass();
                                int iJ = hv9.j(i5 | 1);
                                cu1.f(lu4Var, of7Var, z, z83Var, (ra3) obj, iJ);
                                break;
                            default:
                                ((Integer) obj2).getClass();
                                int iJ2 = hv9.j(i5 | 1);
                                cu1.f(lu4Var, of7Var, z, z83Var, (ra3) obj, iJ2);
                                break;
                        }
                        return mm7Var;
                    }
                };
            } else {
                ra3Var2.a0(-819364615);
                ra3Var2.p(false);
                mo6 mo6Var = sq1.Y.U;
                int i4 = of7Var.a;
                lu4 lu4VarF = nt6.f(j99.c(ln8.e(lu4Var, mo6Var)), 32.0f + st6.x, Float.NaN);
                v76 v76VarA = k76.a(0L, null, 255);
                Object objO = ra3Var2.O();
                lo8 lo8Var = wk1.a;
                if (objO == lo8Var) {
                    objO = hi0.e(ra3Var2);
                }
                nx4 nx4Var = (nx4) objO;
                Object objO2 = ra3Var2.O();
                if (objO2 == lo8Var) {
                    objO2 = new gg1(2);
                    ra3Var2.k0(objO2);
                }
                lu4 lu4VarA = u58.a(lu4VarF, nx4Var, v76VarA, false, null, (x83) objO2, 28);
                i07 i07Var = jn4.a;
                lu4 lu4VarK = ze9.k(r48.d(lu4VarA, ((hn4) ra3Var2.j(i07Var)).a.D, mo6Var), 16.0f, 0.0f, 2);
                f96 f96VarA = e96.a(i18.a, a30Var, ra3Var2, 48);
                int iHashCode = Long.hashCode(ra3Var2.T);
                qk5 qk5VarL = ra3Var2.l();
                lu4 lu4VarD = x29.d(ra3Var2, lu4VarK);
                qk1.h.getClass();
                ra3Var2.e0();
                boolean z3 = ra3Var2.S;
                e04 e04Var = u64.M0;
                if (z3) {
                    ra3Var2.k(e04Var);
                } else {
                    ra3Var2.n0();
                }
                xj1 xj1Var = m7a.a0;
                t58.e(xj1Var, ra3Var2, f96VarA);
                xj1 xj1Var2 = m7a.Z;
                t58.e(xj1Var2, ra3Var2, qk5VarL);
                Integer numValueOf = Integer.valueOf(iHashCode);
                xj1 xj1Var3 = m7a.b0;
                t58.e(xj1Var3, ra3Var2, numValueOf);
                t58.d(ra3Var2);
                xj1 xj1Var4 = m7a.Y;
                t58.e(xj1Var4, ra3Var2, lu4VarD);
                pf7 pf7Var = of7Var.c;
                ra3Var2.a0(905588248);
                long j = pf7Var.b;
                long j2 = pf7Var.c;
                int i5 = pf7Var.a;
                iu4 iu4Var = iu4.b;
                s4a.b(iu4Var, j, j2, i5, ra3Var2, 6);
                ra3Var2.p(false);
                lu4 lu4VarC = hi0.c(1.0f, nt6.p(ze9.m(iu4Var, 16.0f, 16.0f, 0.0f, 16.0f, 4), 3), true);
                hh1 hh1VarA = gh1.a(i18.c, ro3.h0, ra3Var2, 0);
                int iHashCode2 = Long.hashCode(ra3Var2.T);
                qk5 qk5VarL2 = ra3Var2.l();
                lu4 lu4VarD2 = x29.d(ra3Var2, lu4VarC);
                ra3Var2.e0();
                if (ra3Var2.S) {
                    ra3Var2.k(e04Var);
                } else {
                    ra3Var2.n0();
                }
                t58.e(xj1Var, ra3Var2, hh1VarA);
                t58.e(xj1Var2, ra3Var2, qk5VarL2);
                hi0.r(iHashCode2, ra3Var2, xj1Var3, ra3Var2);
                t58.e(xj1Var4, ra3Var2, lu4VarD2);
                nc7.b(p6a.c(i4, ra3Var2), nt6.p(iu4Var, 2), ((hn4) ra3Var2.j(i07Var)).a.q, null, 0L, null, null, 0L, null, 0L, 0, false, 0, 0, ((hn4) ra3Var2.j(i07Var)).b.k, ra3Var, 48, 0, 131064);
                ra3Var2 = ra3Var;
                if (num == null) {
                    ra3Var2.a0(1800950947);
                    z2 = false;
                    ra3Var2.p(false);
                } else {
                    ra3Var2.a0(1800950948);
                    nc7.b(p6a.c(num.intValue(), ra3Var2), nt6.p(ze9.m(iu4Var, 0.0f, 4.0f, 0.0f, 0.0f, 13), 2), ((hn4) ra3Var2.j(i07Var)).a.s, null, 0L, n63.a0, null, 0L, null, 0L, 0, false, 0, 0, hd7.a(((hn4) ra3Var2.j(i07Var)).b.k, 0L, jaa.f(14), null, null, 0L, 0L, null, null, 0, 16777213), ra3Var, 1572864, 0, 131000);
                    ra3Var2 = ra3Var;
                    z2 = false;
                    ra3Var2.p(false);
                }
                List list = of7Var.d;
                if (list == null || list.isEmpty()) {
                    list = null;
                }
                if (list == null) {
                    ra3Var2.a0(1801533313);
                    ra3Var2.p(z2);
                } else {
                    ra3Var2.a0(1801533314);
                    ra3Var2.a0(-1881547415);
                    ArrayList arrayList = new ArrayList(ye1.r(list, 10));
                    Iterator it = list.iterator();
                    while (it.hasNext()) {
                        arrayList.add(p6a.c(((Number) it.next()).intValue(), ra3Var2));
                    }
                    ra3Var2.p(z2);
                    String strO = df1.O(arrayList, " → ", null, null, null, 62);
                    lu4 lu4VarP = nt6.p(ze9.m(iu4Var, 0.0f, 4.0f, 0.0f, 0.0f, 13), 2);
                    i07 i07Var2 = jn4.a;
                    nc7.b(strO, lu4VarP, ((hn4) ra3Var2.j(i07Var2)).a.q, null, 0L, n63.b0, null, 0L, null, 0L, 0, false, 0, 0, hd7.a(((hn4) ra3Var2.j(i07Var2)).b.k, 0L, jaa.f(14), null, null, 0L, 0L, null, null, 0, 16777213), ra3Var, 1572864, 0, 131000);
                    ra3Var2 = ra3Var;
                    ra3Var2.p(false);
                }
                ra3Var2.p(true);
                ra3Var2.p(true);
            }
            m16VarT.d = n93Var;
        }
        ra3Var2.U();
        m16VarT = ra3Var2.t();
        if (m16VarT != null) {
            final int i6 = 1;
            n93Var = new n93() { // from class: rf7
                @Override // defpackage.n93
                public final Object k(Object obj, Object obj2) {
                    int i7 = i6;
                    mm7 mm7Var = mm7.a;
                    int i8 = i;
                    switch (i7) {
                        case 0:
                            ((Integer) obj2).getClass();
                            int iJ = hv9.j(i8 | 1);
                            cu1.f(lu4Var, of7Var, z, z83Var, (ra3) obj, iJ);
                            break;
                        default:
                            ((Integer) obj2).getClass();
                            int iJ2 = hv9.j(i8 | 1);
                            cu1.f(lu4Var, of7Var, z, z83Var, (ra3) obj, iJ2);
                            break;
                    }
                    return mm7Var;
                }
            };
            m16VarT.d = n93Var;
        }
    }

    public static final void g(uf7 uf7Var, final q05 q05Var, ra3 ra3Var, int i) {
        final uf7 uf7Var2;
        int i2;
        dx2 dx2Var;
        int i3;
        Map map;
        uj6 uj6Var;
        ra3Var.c0(231244519);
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
                    uf7Var2 = (uf7) fz8.c(m26.a(uf7.class), ju7VarA, o3a.c(iz8.d(ju7VarA), ra3Var), iz8.c(ju7VarA), ra3Var);
                }
            } else {
                ra3Var.U();
                i2 = i4 & (-15);
                uf7Var2 = uf7Var;
            }
            ra3Var.q();
            xl4.b(uf7Var2.f, q05Var, ra3Var, i2 & 112);
            boolean zBooleanValue = ((Boolean) ra3Var.j(xq7.g)).booleanValue();
            final oy4 oy4VarC = a5a.c(uf7Var2.h, ra3Var);
            boolean zG = ra3Var.g(zBooleanValue);
            Object objO = ra3Var.O();
            lo8 lo8Var = wk1.a;
            if (zG || objO == lo8Var) {
                Integer numValueOf = Integer.valueOf(R.string.profile_settings_title);
                Integer numValueOf2 = Integer.valueOf(R.string.settings_capsule_settings_title);
                ft2<lq> ft2Var = lq.i0;
                ArrayList arrayList = new ArrayList(ye1.r(ft2Var, 10));
                for (lq lqVar : ft2Var) {
                    int iOrdinal = lqVar.ordinal();
                    List listL = null;
                    int i5 = R.string.main_screen_gestures;
                    switch (iOrdinal) {
                        case 0:
                            dx2Var = dx2.INDIGO;
                            i5 = R.string.tip_capsule_basics_title;
                            i3 = R.string.tip_hint_main;
                            break;
                        case 1:
                            dx2Var = dx2.AMBER;
                            i5 = R.string.main_screen_mini_capsule_events;
                            i3 = R.string.tip_hint_events;
                            break;
                        case 2:
                            dx2Var = dx2.PURPLE;
                            i5 = R.string.main_screen_dynamic_card_title;
                            i3 = R.string.tip_hint_dynamic_cards;
                            break;
                        case 3:
                            dx2Var = dx2.MAUVE;
                            i3 = R.string.tip_hint_gestures;
                            break;
                        case 4:
                            dx2Var = dx2.TEAL;
                            i5 = R.string.notifications_title;
                            listL = qz8.l(Integer.valueOf(R.string.notifications_title), Integer.valueOf(R.string.set_up_applications_title));
                            i3 = R.string.tip_hint_notifications;
                            break;
                        case 5:
                            dx2Var = dx2.LAVENDER;
                            i5 = R.string.tip_capsule_sides_title;
                            i3 = R.string.tip_hint_mini_capsule_sides;
                            break;
                        case 6:
                            dx2Var = dx2.TEAL;
                            listL = qz8.k(Integer.valueOf(R.string.main_screen_gestures));
                            i5 = R.string.card_type_barcode;
                            i3 = R.string.hint_barcode;
                            break;
                        case 7:
                            dx2Var = dx2.PINK;
                            listL = qz8.k(Integer.valueOf(R.string.vibration_settings));
                            i5 = R.string.haptic_cards_tip_title;
                            i3 = R.string.haptic_cards_tip_text;
                            break;
                        case 8:
                            dx2Var = dx2.CORAL;
                            i5 = R.string.gesture_action_capsule_notes;
                            listL = qz8.k(Integer.valueOf(R.string.gesture_action_capsule_notes));
                            i3 = R.string.hint_notes_gestures;
                            break;
                        default:
                            ev2.m();
                            return;
                    }
                    arrayList.add(new of7(i5, Integer.valueOf(i3), new pf7(lqVar.V, dx2Var.c(zBooleanValue), dx2Var.a(zBooleanValue)), listL, 16));
                }
                Integer numValueOf3 = Integer.valueOf(R.string.tip_expanded_dark_theme_description);
                dx2 dx2Var2 = dx2.INDIGO;
                of7 of7Var = new of7(R.string.tip_expanded_dark_theme_title, numValueOf3, new pf7(R.drawable.ic_night_theme, dx2Var2.c(zBooleanValue), dx2Var2.a(zBooleanValue)), null, 16);
                Integer numValueOf4 = Integer.valueOf(R.string.tip_always_on_capsule_description);
                dx2 dx2Var3 = dx2.TERRACOTTA;
                of7 of7Var2 = new of7(R.string.tip_always_on_capsule_title, numValueOf4, new pf7(R.drawable.ic_eye, dx2Var3.c(zBooleanValue), dx2Var3.a(zBooleanValue)), qz8.l(numValueOf2, numValueOf, Integer.valueOf(R.string.collapsed_capsule_alpha_title)), 16);
                Integer numValueOf5 = Integer.valueOf(R.string.tip_minimized_capsule_size_description);
                dx2 dx2Var4 = dx2.GOLD;
                of7 of7Var3 = new of7(R.string.tip_minimized_capsule_size, numValueOf5, new pf7(R.drawable.ic_capsule_scale, dx2Var4.c(zBooleanValue), dx2Var4.a(zBooleanValue)), qz8.l(numValueOf2, numValueOf, Integer.valueOf(R.string.mini_capsule_scale_title)), 16);
                Integer numValueOf6 = Integer.valueOf(R.string.tip_dynamic_behavior_description);
                dx2 dx2Var5 = dx2.PINK;
                of7 of7Var4 = new of7(R.string.tip_dynamic_behavior_title, numValueOf6, new pf7(R.drawable.ic_reduce_animations, dx2Var5.c(zBooleanValue), dx2Var5.a(zBooleanValue)), null, 24);
                Integer numValueOf7 = Integer.valueOf(R.string.tip_day_night_colors_description);
                dx2 dx2Var6 = dx2.PISTACHIO;
                of7 of7Var5 = new of7(R.string.tip_day_night_colors_title, numValueOf7, new pf7(R.drawable.ic_event_theme, dx2Var6.c(zBooleanValue), dx2Var6.a(zBooleanValue)), null, 24);
                Integer numValueOf8 = Integer.valueOf(R.string.tip_swipe_to_collapse_description);
                dx2 dx2Var7 = dx2.CYAN;
                of7 of7Var6 = new of7(R.string.tip_swipe_to_collapse_title, numValueOf8, new pf7(R.drawable.ic_swipe_down, dx2Var7.c(zBooleanValue), dx2Var7.a(zBooleanValue)), null, 24);
                Integer numValueOf9 = Integer.valueOf(R.string.tip_player_gestures_description);
                dx2 dx2Var8 = dx2.RASPBERRY;
                of7 of7Var7 = new of7(R.string.tip_player_gestures_title, numValueOf9, new pf7(R.drawable.ic_player, dx2Var8.c(zBooleanValue), dx2Var8.a(zBooleanValue)), null, 24);
                Integer numValueOf10 = Integer.valueOf(R.string.tip_widgets_description);
                dx2 dx2Var9 = dx2.SKY;
                of7 of7Var8 = new of7(R.string.tip_widgets_title, numValueOf10, new pf7(R.drawable.ic_widget, dx2Var9.c(zBooleanValue), dx2Var9.a(zBooleanValue)), null, 24);
                Integer numValueOf11 = Integer.valueOf(R.string.tip_accessibility_service_description);
                dx2 dx2Var10 = dx2.RED;
                of7 of7Var9 = new of7(R.string.tip_accessibility_service_title, numValueOf11, new pf7(R.drawable.ic_accessibility, dx2Var10.c(zBooleanValue), dx2Var10.a(zBooleanValue)), null, 24);
                dx2 dx2Var11 = dx2.GREEN;
                objO = df1.U(arrayList, qz8.l(of7Var, of7Var2, of7Var3, of7Var4, of7Var5, of7Var6, of7Var7, of7Var8, of7Var9, new of7(R.string.tips_contact, null, new pf7(R.drawable.ic_round_help, dx2Var11.c(zBooleanValue), dx2Var11.a(zBooleanValue)), qz8.l(Integer.valueOf(R.string.app_settings_title), Integer.valueOf(R.string.app_settings_app_report_bug)), 16)));
                ra3Var.k0(objO);
            }
            final List list = (List) objO;
            final vj6 vj6Var = (vj6) ra3Var.j(dj6.a);
            Object objO2 = ra3Var.O();
            if (objO2 == lo8Var) {
                objO2 = a5a.k(Boolean.FALSE);
                ra3Var.k0(objO2);
            }
            final oy4 oy4Var = (oy4) objO2;
            final boolean zBooleanValue2 = (vj6Var == null || (map = vj6Var.a) == null || (uj6Var = (uj6) map.get("helpful_tips_screen")) == null) ? ((Boolean) oy4Var.getValue()).booleanValue() : uj6Var == uj6.W;
            final int iB = (zBooleanValue2 ? 2 : 1) * ym1.b(ra3Var);
            g69.b(i29.c(1769593647, new o93() { // from class: qf7
                @Override // defpackage.o93
                public final Object h(Object obj, Object obj2, Object obj3) {
                    final ih1 ih1Var = (ih1) obj;
                    ra3 ra3Var2 = (ra3) obj2;
                    int iIntValue = ((Integer) obj3).intValue();
                    ih1Var.getClass();
                    if ((iIntValue & 6) == 0) {
                        iIntValue |= ra3Var2.f(ih1Var) ? 4 : 2;
                    }
                    if (ra3Var2.R(iIntValue & 1, (iIntValue & 19) != 18)) {
                        q05 q05Var2 = q05Var;
                        boolean zH = ra3Var2.h(q05Var2);
                        Object objO3 = ra3Var2.O();
                        lo8 lo8Var2 = wk1.a;
                        if (zH || objO3 == lo8Var2) {
                            objO3 = new ak4(q05Var2, 25);
                            ra3Var2.k0(objO3);
                        }
                        x83 x83Var = (x83) objO3;
                        Object objO4 = ra3Var2.O();
                        if (objO4 == lo8Var2) {
                            objO4 = new gg1(2);
                            ra3Var2.k0(objO4);
                        }
                        final boolean z = zBooleanValue2;
                        k49.a(R.string.helpful_tips_title, false, x83Var, (x83) objO4, i29.c(88671740, new kr0(z, vj6Var, oy4Var, 7), ra3Var2), ra3Var2, 221232, 0);
                        lu4 lu4VarO = x79.o(nt6.c, st6.d / 2.0f);
                        wf5 wf5VarD = ze9.d(0.0f, 0.0f, 0.0f, x79.h(ra3Var2) + 22.0f, 7);
                        boolean z2 = (iIntValue & 14) == 4;
                        final qz6 qz6Var = oy4VarC;
                        boolean zF = ra3Var2.f(qz6Var) | z2;
                        final uf7 uf7Var3 = uf7Var2;
                        boolean zH2 = zF | ra3Var2.h(uf7Var3);
                        final List list2 = list;
                        boolean zH3 = zH2 | ra3Var2.h(list2);
                        final int i6 = iB;
                        boolean zD = zH3 | ra3Var2.d(i6) | ra3Var2.g(z);
                        Object objO5 = ra3Var2.O();
                        if (zD || objO5 == lo8Var2) {
                            z83 z83Var = new z83() { // from class: sf7
                                @Override // defpackage.z83
                                public final Object n(Object obj4) {
                                    j94 j94Var = (j94) obj4;
                                    j94Var.getClass();
                                    j94.g(j94Var, "hide_tips", new ij1(-987025222, true, new v21(16, ih1Var, qz6Var, uf7Var3)), 2);
                                    List listK = qz8.k(list2);
                                    final boolean z3 = z;
                                    ym1.c(j94Var, listK, i6, null, new ij1(1960123035, true, new q93() { // from class: tf7
                                        @Override // defpackage.q93
                                        public final Object o(Object obj5, Object obj6, Object obj7, Object obj8, Object obj9) {
                                            int i7;
                                            lu4 lu4Var = (lu4) obj6;
                                            of7 of7Var10 = (of7) obj7;
                                            ra3 ra3Var3 = (ra3) obj8;
                                            int iIntValue2 = ((Integer) obj9).intValue();
                                            ((q74) obj5).getClass();
                                            lu4Var.getClass();
                                            of7Var10.getClass();
                                            if ((iIntValue2 & 48) == 0) {
                                                i7 = (ra3Var3.f(lu4Var) ? 32 : 16) | iIntValue2;
                                            } else {
                                                i7 = iIntValue2;
                                            }
                                            if ((iIntValue2 & 384) == 0) {
                                                i7 |= (iIntValue2 & 512) == 0 ? ra3Var3.f(of7Var10) : ra3Var3.h(of7Var10) ? 256 : 128;
                                            }
                                            if (ra3Var3.R(i7 & 1, (i7 & 1169) != 1168)) {
                                                Object objO6 = ra3Var3.O();
                                                if (objO6 == wk1.a) {
                                                    objO6 = new wa7(2);
                                                    ra3Var3.k0(objO6);
                                                }
                                                int i8 = i7 >> 3;
                                                cu1.f(lu4Var, of7Var10, z3, (z83) objO6, ra3Var3, (i8 & 14) | 3072 | (i8 & 112));
                                            } else {
                                                ra3Var3.U();
                                            }
                                            return mm7.a;
                                        }
                                    }));
                                    return mm7.a;
                                }
                            };
                            ra3Var2.k0(z83Var);
                            objO5 = z83Var;
                        }
                        s8a.a(lu4VarO, null, wf5VarD, null, null, null, false, null, (z83) objO5, ra3Var2, 0, 506);
                    } else {
                        ra3Var2.U();
                    }
                    return mm7.a;
                }
            }, ra3Var), ra3Var, 6);
        } else {
            ra3Var.U();
            uf7Var2 = uf7Var;
        }
        m16 m16VarT = ra3Var.t();
        if (m16VarT != null) {
            m16VarT.d = new ds6(i, uf7Var2, q05Var, 9);
        }
    }

    public static final void h(lu4 lu4Var, of7 of7Var, ra3 ra3Var, int i) {
        int i2;
        ra3 ra3Var2 = ra3Var;
        ra3Var2.c0(-644845127);
        if ((i & 6) == 0) {
            i2 = i | (ra3Var2.f(lu4Var) ? 4 : 2);
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= (i & 64) == 0 ? ra3Var2.f(of7Var) : ra3Var2.h(of7Var) ? 32 : 16;
        }
        if (ra3Var2.R(i2 & 1, (i2 & 19) != 18)) {
            mo6 mo6Var = sq1.Y.U;
            lu4 lu4VarE = ln8.e(lu4Var, mo6Var);
            v76 v76VarA = k76.a(0L, null, 255);
            Object objO = ra3Var2.O();
            lo8 lo8Var = wk1.a;
            if (objO == lo8Var) {
                objO = hi0.e(ra3Var2);
            }
            nx4 nx4Var = (nx4) objO;
            Object objO2 = ra3Var2.O();
            if (objO2 == lo8Var) {
                objO2 = new gg1(2);
                ra3Var2.k0(objO2);
            }
            lu4 lu4VarA = u58.a(lu4VarE, nx4Var, v76VarA, false, null, (x83) objO2, 28);
            i07 i07Var = jn4.a;
            lu4 lu4VarI = ze9.i(r48.d(lu4VarA, ((hn4) ra3Var2.j(i07Var)).a.D, mo6Var), 16.0f);
            hh1 hh1VarA = gh1.a(i18.c, ro3.h0, ra3Var2, 0);
            int iHashCode = Long.hashCode(ra3Var2.T);
            qk5 qk5VarL = ra3Var2.l();
            lu4 lu4VarD = x29.d(ra3Var2, lu4VarI);
            qk1.h.getClass();
            ra3Var2.e0();
            if (ra3Var2.S) {
                ra3Var2.k(u64.M0);
            } else {
                ra3Var2.n0();
            }
            t58.e(m7a.a0, ra3Var2, hh1VarA);
            t58.e(m7a.Z, ra3Var2, qk5VarL);
            t58.e(m7a.b0, ra3Var2, Integer.valueOf(iHashCode));
            t58.d(ra3Var2);
            t58.e(m7a.Y, ra3Var2, lu4VarD);
            pf7 pf7Var = of7Var.c;
            ra3Var2.a0(1136956334);
            long j = pf7Var.b;
            long j2 = pf7Var.c;
            int i3 = pf7Var.a;
            iu4 iu4Var = iu4.b;
            s4a.b(iu4Var, j, j2, i3, ra3Var2, 6);
            ra3Var2.p(false);
            nc7.b(p6a.c(of7Var.a, ra3Var2), ze9.m(iu4Var, 0.0f, 14.0f, 0.0f, 0.0f, 13), ((hn4) ra3Var2.j(i07Var)).a.q, null, 0L, null, null, 0L, null, 0L, 0, false, 0, 0, ((hn4) ra3Var2.j(i07Var)).b.k, ra3Var, 0, 0, 131064);
            ra3Var2 = ra3Var;
            Integer num = of7Var.b;
            if (num == null) {
                ra3Var2.a0(1137379266);
                ra3Var2.p(false);
            } else {
                ra3Var2.a0(1137379267);
                int iIntValue = num.intValue();
                nc7.b(p6a.c(iIntValue, ra3Var2), ze9.m(iu4Var, 0.0f, 4.0f, 0.0f, 0.0f, 13), ((hn4) ra3Var2.j(i07Var)).a.s, null, 0L, n63.a0, null, 0L, null, 0L, 0, false, 0, 0, hd7.a(((hn4) ra3Var2.j(i07Var)).b.k, 0L, jaa.f(14), null, null, 0L, 0L, null, null, 0, 16777213), ra3Var, 1572864, 0, 131000);
                ra3Var2 = ra3Var;
                ra3Var2.p(false);
            }
            List list = of7Var.d;
            if (list == null || list.isEmpty()) {
                list = null;
            }
            if (list == null) {
                ra3Var2.a0(1137797487);
                ra3Var2.p(false);
            } else {
                ra3Var2.a0(1137797488);
                lu4 lu4VarM = ze9.m(iu4Var, 0.0f, 4.0f, 0.0f, 0.0f, 13);
                ra3Var2.a0(1422180649);
                ArrayList arrayList = new ArrayList(ye1.r(list, 10));
                Iterator it = list.iterator();
                while (it.hasNext()) {
                    arrayList.add(p6a.c(((Number) it.next()).intValue(), ra3Var2));
                }
                ra3Var2.p(false);
                String strO = df1.O(arrayList, " → ", null, null, null, 62);
                i07 i07Var2 = jn4.a;
                nc7.b(strO, lu4VarM, ((hn4) ra3Var2.j(i07Var2)).a.q, null, 0L, n63.b0, null, 0L, null, 0L, 0, false, 0, 0, hd7.a(((hn4) ra3Var2.j(i07Var2)).b.k, 0L, jaa.f(14), null, null, 0L, 0L, null, null, 0, 16777213), ra3Var, 1572864, 0, 131000);
                ra3Var2 = ra3Var;
                ra3Var2.p(false);
            }
            ra3Var2.p(true);
        } else {
            ra3Var2.U();
        }
        m16 m16VarT = ra3Var2.t();
        if (m16VarT != null) {
            m16VarT.d = new xq(lu4Var, of7Var, i, 17);
        }
    }

    public static final void i(int i, x83 x83Var, ra3 ra3Var, lu4 lu4Var, boolean z) {
        ra3Var.c0(-310131695);
        int i2 = (ra3Var.f(lu4Var) ? 4 : 2) | i | (ra3Var.g(z) ? 32 : 16) | (ra3Var.h(x83Var) ? 256 : 128);
        if (ra3Var.R(i2 & 1, (i2 & 147) != 146)) {
            String strC = p6a.c(z ? R.string.view_mode_grid : R.string.view_mode_list, ra3Var);
            dx5 dx5Var = jn4.a;
            lq3 lq3VarD = q4a.d(((hn4) ra3Var.j(dx5Var)).a.H, ((hn4) ra3Var.j(dx5Var)).a.s, ra3Var);
            s86 s86Var = t86.a;
            int i3 = st6.a;
            lu4 lu4VarE = ln8.e(nt6.i(lu4Var, 40.0f), s86Var);
            boolean zF = ra3Var.f(strC);
            Object objO = ra3Var.O();
            if (zF || objO == wk1.a) {
                objO = new bq5(strC, 8);
                ra3Var.k0(objO);
            }
            r4a.b(x83Var, pk6.b(lu4VarE, false, (z83) objO), false, lq3VarD, null, s86Var, i29.c(-1586926285, new io2(9, z), ra3Var), ra3Var, ((i2 >> 6) & 14) | 1572864, 20);
        } else {
            ra3Var.U();
        }
        m16 m16VarT = ra3Var.t();
        if (m16VarT != null) {
            m16VarT.d = new j8(lu4Var, z, x83Var, i, 12);
        }
    }

    public static final void j(int i, k21 k21Var, x83 x83Var, ra3 ra3Var, boolean z) {
        gi5 gi5Var;
        long j;
        ra3Var.c0(-1970813636);
        int i2 = (ra3Var.g(z) ? 4 : 2) | i | (ra3Var.h(x83Var) ? 32 : 16) | (ra3Var.h(k21Var) ? 256 : 128);
        if (ra3Var.R(i2 & 1, (i2 & 147) != 146)) {
            Object objO = ra3Var.O();
            lo8 lo8Var = wk1.a;
            if (objO == lo8Var) {
                objO = Long.valueOf(SystemClock.elapsedRealtime());
                ra3Var.k0(objO);
            }
            long jLongValue = ((Number) objO).longValue();
            Object objO2 = ra3Var.O();
            if (objO2 == lo8Var) {
                objO2 = j33.h(0, ra3Var);
            }
            gi5 gi5Var2 = (gi5) objO2;
            Object objO3 = ra3Var.O();
            if (objO3 == lo8Var) {
                gi5Var = gi5Var2;
                j = jLongValue;
                k8 k8Var = new k8(j, gi5Var, (rp1) null, 0);
                ra3Var.k0(k8Var);
                objO3 = k8Var;
            } else {
                gi5Var = gi5Var2;
                j = jLongValue;
            }
            f79.c((n93) objO3, ra3Var, mm7.a);
            long jA = (((long) gi5Var.a()) * 80) % 3540000;
            Object objO4 = ra3Var.O();
            int i3 = 9;
            if (objO4 == lo8Var) {
                objO4 = new g1(i3);
                ra3Var.k0(objO4);
            }
            lu4 lu4VarA = pk6.a(iu4.b, (z83) objO4);
            int i4 = st6.a;
            int i5 = i2 << 9;
            e49.a(lu4VarA, 124.0f, z, x83Var, i29.c(-496120061, new i8(z, k21Var, jA, gi5Var, j), ra3Var), ra3Var, (i5 & 7168) | 196656 | (i5 & 57344));
        } else {
            ra3Var.U();
        }
        m16 m16VarT = ra3Var.t();
        if (m16VarT != null) {
            m16VarT.d = new h6(z, x83Var, k21Var, i, 1);
        }
    }

    public static final kt3 k() {
        kt3 kt3Var = a;
        if (kt3Var != null) {
            return kt3Var;
        }
        jt3 jt3Var = new jt3("Rounded.Looks3", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 96);
        int i = as7.a;
        ex6 ex6Var = new ex6(ef1.b);
        bj5 bj5VarK = j33.k(19.0f, 3.0f, 5.01f, 3.0f);
        bj5VarK.e(-1.1f, 0.0f, -2.0f, 0.9f, -2.0f, 2.0f);
        bj5VarK.o(14.0f);
        bj5VarK.e(0.0f, 1.1f, 0.9f, 2.0f, 2.0f, 2.0f);
        bj5VarK.h(19.0f, 21.0f);
        bj5VarK.e(1.1f, 0.0f, 2.0f, -0.9f, 2.0f, -2.0f);
        bj5VarK.h(21.0f, 5.0f);
        bj5VarK.e(0.0f, -1.1f, -0.9f, -2.0f, -2.0f, -2.0f);
        bj5VarK.c();
        bj5VarK.j(15.01f, 10.5f);
        bj5VarK.e(0.0f, 0.83f, -0.67f, 1.5f, -1.5f, 1.5f);
        bj5VarK.e(0.83f, 0.0f, 1.5f, 0.67f, 1.5f, 1.5f);
        bj5VarK.h(15.01f, 15.0f);
        bj5VarK.e(0.0f, 1.11f, -0.9f, 2.0f, -2.0f, 2.0f);
        bj5VarK.h(10.0f, 17.0f);
        bj5VarK.e(-0.55f, 0.0f, -1.0f, -0.45f, -1.0f, -1.0f);
        bj5VarK.m(0.45f, -1.0f, 1.0f, -1.0f);
        uq1.C(bj5VarK, 3.01f, 13.0f, 13.0f, -1.0f);
        bj5VarK.e(-0.55f, 0.0f, -1.0f, -0.45f, -1.0f, -1.0f);
        bj5VarK.m(0.45f, -1.0f, 1.0f, -1.0f);
        bj5VarK.g(1.0f);
        bj5VarK.i(0.01f, -2.0f);
        bj5VarK.h(10.0f, 9.0f);
        bj5VarK.e(-0.55f, 0.0f, -0.99f, -0.45f, -0.99f, -1.0f);
        bj5VarK.m(0.44f, -1.0f, 0.99f, -1.0f);
        bj5VarK.g(3.01f);
        bj5VarK.e(1.1f, 0.0f, 2.0f, 0.9f, 2.0f, 2.0f);
        bj5VarK.o(1.5f);
        bj5VarK.c();
        jt3.a(jt3Var, bj5VarK.a, 0, ex6Var);
        kt3 kt3VarB = jt3Var.b();
        a = kt3VarB;
        return kt3VarB;
    }
}
