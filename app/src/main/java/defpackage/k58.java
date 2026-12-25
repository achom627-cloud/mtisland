package defpackage;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Color;
import android.graphics.drawable.Drawable;
import android.util.TypedValue;
import android.view.View;
import com.pryshedko.mtisland.R;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public abstract class k58 {
    /* JADX WARN: Code duplicated, block: B:25:0x009e  */
    public static final void a(x83 x83Var, ra3 ra3Var, int i) {
        int i2;
        ra3 ra3Var2;
        Object objE;
        int i3;
        Object obj;
        bn0 bn0VarX;
        x83 x83Var2 = x83Var;
        ra3 ra3Var3 = ra3Var;
        x83Var2.getClass();
        ra3Var3.c0(464887664);
        int i4 = i | (ra3Var3.h(x83Var2) ? 4 : 2);
        if (ra3Var3.R(i4 & 1, (i4 & 3) != 2)) {
            qx0 qx0Var = (qx0) ra3Var3.j(xq7.b);
            ed0 ed0Var = (ed0) ra3Var3.j(xq7.c);
            dc2 dc2Var = (dc2) ra3Var3.j(ol1.h);
            final boolean z = ed0Var.Q;
            dp0 dp0Var = (dp0) a5a.c(qx0Var.u, ra3Var3).getValue();
            int i5 = dp0.c;
            hp0 hp0VarD = saa.d(dp0Var, ra3Var3);
            ic1 ic1VarY = f58.y(ra3Var3);
            Object objO = ra3Var3.O();
            lo8 lo8Var = wk1.a;
            Object obj2 = objO;
            if (objO == lo8Var) {
                lj ljVarA = pk4.a(0.0f);
                ra3Var3.k0(ljVarA);
                obj2 = ljVarA;
            }
            final lj ljVar = (lj) obj2;
            Object objO2 = ra3Var3.O();
            Object obj3 = objO2;
            if (objO2 == lo8Var) {
                ji5 ji5VarK = a5a.k(zm5.U);
                ra3Var3.k0(ji5VarK);
                obj3 = ji5VarK;
            }
            final oy4 oy4Var = (oy4) obj3;
            Object objO3 = ra3Var3.O();
            mt0 mt0Var = mt0.V;
            Object obj4 = objO3;
            if (objO3 == lo8Var) {
                bn0 bn0Var = ed0Var.k;
                if (bn0Var.i > 1.0f) {
                    float f = bn0Var.j;
                    bn0VarX = bn0Var;
                    if (f <= 1.0f) {
                        bn0VarX = null;
                    }
                } else {
                    bn0VarX = null;
                }
                if (bn0VarX == null) {
                    Context context = ed0Var.a;
                    float fK = xq7.k(context, 32);
                    float fJ = xq7.j(38.0f, context);
                    vd6 vd6Var = ed0Var.c;
                    float f2 = vd6Var.i;
                    float f3 = ed0Var.b.g - vd6Var.g;
                    int iOrdinal = ed0Var.K.ordinal();
                    if (iOrdinal == 0) {
                        fK = Math.max(f2, Math.max(f3, fJ));
                    } else if (iOrdinal != 1) {
                        if (iOrdinal != 2) {
                            ev2.m();
                            return;
                        } else if (f2 >= fK) {
                            fK = f2;
                        }
                    }
                    bn0VarX = ed0Var.x(ed0Var.e, (2.0f * fK) + ed0Var.t, ed0Var.K == mt0Var ? 16.0f : 8.0f);
                }
                ra3Var3.k0(bn0VarX);
                obj4 = bn0VarX;
            }
            final bn0 bn0Var2 = (bn0) obj4;
            boolean zG = ra3Var3.g(z);
            Object objO4 = ra3Var3.O();
            if (zG || objO4 == lo8Var) {
                objE = a5a.e(new s7(2, ed0Var, bn0Var2, ljVar, z));
                ra3Var3.k0(objE);
            } else {
                objE = objO4;
            }
            final qz6 qz6Var = (qz6) objE;
            bn0 bn0Var3 = ed0Var.m;
            rs1 rs1VarA = o79.a(bn0Var3.e, bn0Var3.f, bn0Var3.i, bn0Var3.j, bn0Var3.g, bn0Var3.h, dc2Var.C(60.0f), z, ra3Var3, 0);
            ns1 ns1Var = mn1.a;
            float fC = dc2Var.C(12.0f);
            oy4 oy4VarN = a5a.n(hp0VarD, ra3Var3);
            boolean z2 = ed0Var.K != mt0Var;
            lu4 lu4VarC = nt6.c(iu4.b, 1.0f);
            boolean zF = ra3Var3.f(qz6Var);
            Object objO5 = ra3Var3.O();
            Object obj5 = objO5;
            if (zF || objO5 == lo8Var) {
                fq0 fq0Var = new fq0(qz6Var, 8);
                ra3Var3.k0(fq0Var);
                obj5 = fq0Var;
            }
            x83 x83Var3 = (x83) obj5;
            boolean zF2 = ra3Var3.f(oy4VarN) | ra3Var3.f(dc2Var) | ra3Var3.c(fC) | ra3Var3.f(qz6Var);
            Object objO6 = ra3Var3.O();
            Object obj6 = objO6;
            if (zF2 || objO6 == lo8Var) {
                vy0 vy0Var = new vy0(qz6Var, dc2Var, fC, oy4VarN);
                ra3Var3.k0(vy0Var);
                obj6 = vy0Var;
            }
            lu4 lu4VarW = f58.w(lu4VarC, x83Var3, (x83) obj6);
            boolean zF3 = ra3Var3.f(qz6Var);
            Object objO7 = ra3Var3.O();
            Object obj7 = objO7;
            if (zF3 || objO7 == lo8Var) {
                fq0 fq0Var2 = new fq0(qz6Var, 9);
                ra3Var3.k0(fq0Var2);
                obj7 = fq0Var2;
            }
            x83 x83Var4 = (x83) obj7;
            boolean zH = ra3Var3.h(rs1VarA);
            Object objO8 = ra3Var3.O();
            Object obj8 = objO8;
            if (zH || objO8 == lo8Var) {
                qs1 qs1Var = new qs1(rs1VarA, 1);
                ra3Var3.k0(qs1Var);
                obj8 = qs1Var;
            }
            x83 x83Var5 = (x83) obj8;
            boolean zH2 = ra3Var3.h(ljVar);
            Object objO9 = ra3Var3.O();
            if (zH2 || objO9 == lo8Var) {
                i3 = 1;
                nz0 nz0Var = new nz0(ljVar, i3);
                ra3Var3.k0(nz0Var);
                obj = nz0Var;
            } else {
                i3 = 1;
                obj = objO9;
            }
            int i6 = i3;
            f58.j(x83Var4, x83Var5, hp0VarD, ic1VarY, z, lu4VarW, false, z2, false, null, (x83) obj, null, null, null, null, i29.c(-879685514, new o93() { // from class: i01
                @Override // defpackage.o93
                public final Object h(Object obj9, Object obj10, Object obj11) {
                    float f4;
                    ra3 ra3Var4 = (ra3) obj10;
                    int iIntValue = ((Integer) obj11).intValue();
                    ((s70) obj9).getClass();
                    if (ra3Var4.R(iIntValue & 1, (iIntValue & 17) != 16)) {
                        qz6 qz6Var2 = qz6Var;
                        boolean zF4 = ra3Var4.f(qz6Var2);
                        Object objO10 = ra3Var4.O();
                        lo8 lo8Var2 = wk1.a;
                        if (zF4 || objO10 == lo8Var2) {
                            objO10 = new fq0(qz6Var2, 10);
                            ra3Var4.k0(objO10);
                        }
                        x83 x83Var6 = (x83) objO10;
                        bn0 bn0Var4 = bn0Var2;
                        boolean zH3 = ra3Var4.h(bn0Var4);
                        Object objO11 = ra3Var4.O();
                        if (zH3 || objO11 == lo8Var2) {
                            objO11 = new o8(16, bn0Var4);
                            ra3Var4.k0(objO11);
                        }
                        x83 x83Var7 = (x83) objO11;
                        lj ljVar2 = ljVar;
                        boolean zH4 = ra3Var4.h(ljVar2);
                        Object objO12 = ra3Var4.O();
                        if (zH4 || objO12 == lo8Var2) {
                            objO12 = new nz0(ljVar2, 2);
                            ra3Var4.k0(objO12);
                        }
                        x83 x83Var8 = (x83) objO12;
                        boolean z3 = z;
                        if (z3) {
                            f4 = 0.0f;
                        } else {
                            ns1 ns1Var2 = mn1.a;
                            f4 = 8.0f;
                        }
                        lu4 lu4VarZ = f58.z(iu4.b, x83Var6, x83Var7, x83Var8, f4);
                        sn4 sn4VarD = o70.d(ro3.V, false);
                        int iHashCode = Long.hashCode(ra3Var4.T);
                        qk5 qk5VarL = ra3Var4.l();
                        lu4 lu4VarD = x29.d(ra3Var4, lu4VarZ);
                        qk1.h.getClass();
                        ra3Var4.e0();
                        if (ra3Var4.S) {
                            ra3Var4.k(u64.M0);
                        } else {
                            ra3Var4.n0();
                        }
                        t58.e(m7a.a0, ra3Var4, sn4VarD);
                        t58.e(m7a.Z, ra3Var4, qk5VarL);
                        t58.e(m7a.b0, ra3Var4, Integer.valueOf(iHashCode));
                        t58.d(ra3Var4);
                        t58.e(m7a.Y, ra3Var4, lu4VarD);
                        k58.f((zm5) oy4Var.getValue(), z3, ra3Var4, 0);
                        ra3Var4.p(true);
                    } else {
                        ra3Var4.U();
                    }
                    return mm7.a;
                }
            }, ra3Var3), ra3Var, 0, 196608, 31552);
            ra3 ra3Var4 = ra3Var;
            int i7 = (ra3Var4.h(ljVar) ? 1 : 0) | (ra3Var4.f(qz6Var) ? 1 : 0) | (ra3Var4.f(ic1VarY) ? 1 : 0) | ((i4 & 14) == 4 ? i6 : 0);
            Object objO10 = ra3Var4.O();
            if (i7 != 0 || objO10 == lo8Var) {
                i2 = 4;
                x83Var2 = x83Var;
                j01 j01Var = new j01(ljVar, ic1VarY, x83Var2, qz6Var, oy4Var, null);
                ra3Var4.k0(j01Var);
                objO10 = j01Var;
            } else {
                x83Var2 = x83Var;
                i2 = 4;
            }
            f79.c((n93) objO10, ra3Var4, mm7.a);
            ra3Var2 = ra3Var4;
        } else {
            i = i;
            i2 = 4;
            ra3Var3.U();
            ra3Var2 = ra3Var3;
        }
        m16 m16VarT = ra3Var2.t();
        if (m16VarT != null) {
            m16VarT.d = new t1(i, i2, x83Var2);
        }
    }

    public static final void b(hs4 hs4Var, a01 a01Var, a01 a01Var2, ht0 ht0Var, int i, ra3 ra3Var, int i2) {
        int i3;
        ht0Var.getClass();
        ra3Var.c0(-1873098367);
        if ((i2 & 6) == 0) {
            i3 = (ra3Var.f(hs4Var) ? 4 : 2) | i2;
        } else {
            i3 = i2;
        }
        if ((i2 & 48) == 0) {
            i3 |= (i2 & 64) == 0 ? ra3Var.f(a01Var) : ra3Var.h(a01Var) ? 32 : 16;
        }
        if ((i2 & 384) == 0) {
            i3 |= (i2 & 512) == 0 ? ra3Var.f(a01Var2) : ra3Var.h(a01Var2) ? 256 : 128;
        }
        if ((i2 & 3072) == 0) {
            i3 |= (i2 & 4096) == 0 ? ra3Var.f(ht0Var) : ra3Var.h(ht0Var) ? 2048 : 1024;
        }
        if ((i2 & 24576) == 0) {
            i3 |= ra3Var.d(i) ? 16384 : 8192;
        }
        if (ra3Var.R(i3 & 1, (i3 & 9363) != 9362)) {
            r19.a(ht0Var, a01Var.e, a01Var2.e, i29.c(-1580811726, new gd0(a01Var, ht0Var, hs4Var), ra3Var), i29.c(1110151697, new y91(hs4Var, i, a01Var2, ht0Var), ra3Var), ra3Var, 27648 | ((i3 >> 9) & 14));
        } else {
            ra3Var.U();
        }
        m16 m16VarT = ra3Var.t();
        if (m16VarT != null) {
            m16VarT.d = new jg(hs4Var, a01Var, a01Var2, ht0Var, i, i2, 1);
        }
    }

    public static final void c(int i, fr0 fr0Var, ht0 ht0Var, ra3 ra3Var, hs4 hs4Var) {
        int i2;
        ht0Var.getClass();
        fr0Var.getClass();
        ra3Var.c0(568437354);
        if ((i & 6) == 0) {
            i2 = (ra3Var.f(hs4Var) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= (i & 64) == 0 ? ra3Var.f(ht0Var) : ra3Var.h(ht0Var) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= (i & 512) == 0 ? ra3Var.f(fr0Var) : ra3Var.h(fr0Var) ? 256 : 128;
        }
        if (ra3Var.R(i2 & 1, (i2 & 147) != 146)) {
            boolean zD = j89.d(ra3Var);
            Context context = (Context) ra3Var.j(id.b);
            pg1 pg1Var = (pg1) ra3Var.j(xq7.a);
            b(hs4Var, fr0Var.b(context, zD, pg1Var), fr0Var.c(context, zD, pg1Var), ht0Var, xu9.c(xq7.P(ra3Var), 0, 100), ra3Var, (i2 & 14) | ((i2 << 6) & 7168));
        } else {
            ra3Var.U();
        }
        m16 m16VarT = ra3Var.t();
        if (m16VarT != null) {
            m16VarT.d = new fd0(hs4Var, ht0Var, fr0Var, i);
        }
    }

    public static final void d(pm7 pm7Var, lu4 lu4Var, ra3 ra3Var, int i) {
        ra3Var.c0(1889247994);
        int i2 = (ra3Var.h(pm7Var) ? 4 : 2) | i | (ra3Var.f(lu4Var) ? 32 : 16);
        if (!ra3Var.R(i2 & 1, (i2 & 19) != 18)) {
            ra3Var.U();
        } else if (pm7Var instanceof tm7) {
            ra3Var.a0(1335666782);
            tm7 tm7Var = (tm7) pm7Var;
            qaa.a(lu4Var, pm7Var.a, pm7Var.b, tm7Var.c, tm7Var.f, ra3Var, (i2 >> 3) & 14);
            ra3Var.p(false);
        } else if (pm7Var instanceof sm7) {
            ra3Var.a0(1335911527);
            sm7 sm7Var = (sm7) pm7Var;
            String strC = sm7Var.d;
            if (strC == null) {
                ra3Var.a0(1336017454);
                int i3 = pm7Var.b;
                Integer numValueOf = Integer.valueOf(i3);
                if (i3 == -1) {
                    numValueOf = null;
                }
                if (numValueOf == null) {
                    ra3Var.a0(1336017453);
                    ra3Var.p(false);
                    strC = null;
                } else {
                    ra3Var.a0(1336017454);
                    strC = p6a.c(numValueOf.intValue(), ra3Var);
                    ra3Var.p(false);
                }
            } else {
                ra3Var.a0(-1203831318);
            }
            ra3Var.p(false);
            paa.e(lu4Var, pm7Var.a, sm7Var.c, strC, sm7Var.e, sm7Var.f, ra3Var, (i2 >> 3) & 14);
            ra3Var.p(false);
        } else if (pm7Var instanceof qm7) {
            ra3Var.a0(1336328136);
            naa.b(lu4Var, pm7Var.a, pm7Var.b, ((qm7) pm7Var).c, ra3Var, (i2 >> 3) & 14);
            ra3Var.p(false);
        } else if (pm7Var instanceof rm7) {
            ra3Var.a0(1336596162);
            rm7 rm7Var = (rm7) pm7Var;
            oaa.a(lu4Var, pm7Var.a, pm7Var.b, rm7Var.f, rm7Var.c, ra3Var, (i2 >> 3) & 14);
            ra3Var.p(false);
        } else {
            ra3Var.a0(1336823144);
            ra3Var.p(false);
        }
        m16 m16VarT = ra3Var.t();
        if (m16VarT != null) {
            m16VarT.d = new ds6(i, pm7Var, lu4Var, 12);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r14v1, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r14v3 */
    /* JADX WARN: Type inference failed for: r14v4 */
    /* JADX WARN: Type inference failed for: r3v11 */
    /* JADX WARN: Type inference failed for: r4v14, types: [int] */
    /* JADX WARN: Type inference failed for: r4v15 */
    /* JADX WARN: Type inference failed for: r4v16 */
    /* JADX WARN: Type inference failed for: r4v31 */
    /* JADX WARN: Type inference failed for: r4v32 */
    /* JADX WARN: Type inference failed for: r6v19 */
    /* JADX WARN: Type inference failed for: r6v20, types: [int] */
    /* JADX WARN: Type inference failed for: r6v29 */
    public static final void e(int i, x83 x83Var, List list, ra3 ra3Var, int i2) {
        ra3 ra3Var2;
        int i3;
        boolean z;
        mo6 mo6Var;
        ra3 ra3Var3 = ra3Var;
        int i4 = i2;
        x83Var.getClass();
        list.getClass();
        ra3Var3.c0(1524670613);
        int i5 = (i4 & 6) == 0 ? (ra3Var3.d(i) ? 4 : 2) | i4 : i4;
        if ((i4 & 48) == 0) {
            i5 |= ra3Var3.h(x83Var) ? 32 : 16;
        }
        if ((i4 & 384) == 0) {
            i5 |= (i4 & 512) == 0 ? ra3Var3.f(list) : ra3Var3.h(list) ? 256 : 128;
        }
        boolean z2 = false;
        if (ra3Var3.R(i5 & 1, (i5 & 147) != 146)) {
            ArrayList arrayList = new ArrayList();
            for (Object obj : list) {
                if (((pm7) obj).a()) {
                    arrayList.add(obj);
                }
            }
            if (arrayList.isEmpty()) {
                z = false;
            } else {
                int size = arrayList.size();
                int i6 = 0;
                while (true) {
                    if (i6 < size) {
                        Object obj2 = arrayList.get(i6);
                        i6++;
                        pm7 pm7Var = (pm7) obj2;
                        if (pm7Var instanceof tm7) {
                            tm7 tm7Var = (tm7) pm7Var;
                            if (tm7Var.c != tm7Var.d) {
                                z = true;
                            }
                        } else if (pm7Var instanceof rm7) {
                            rm7 rm7Var = (rm7) pm7Var;
                            if (rm7Var.e != rm7Var.d) {
                                z = true;
                            }
                        } else {
                            continue;
                        }
                    } else {
                        z = false;
                    }
                }
            }
            hh1 hh1VarA = gh1.a(i18.c, ro3.h0, ra3Var3, 0);
            int iHashCode = Long.hashCode(ra3Var3.T);
            qk5 qk5VarL = ra3Var3.l();
            iu4 iu4Var = iu4.b;
            lu4 lu4VarD = x29.d(ra3Var3, iu4Var);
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
            lu4 lu4VarM = ze9.m(iu4Var, 0.0f, 22.0f, 0.0f, 0.0f, 13);
            boolean z3 = (i5 & 112) == 32;
            Object objO = ra3Var3.O();
            if (z3 || objO == wk1.a) {
                objO = new v07(8, x83Var);
                ra3Var3.k0(objO);
            }
            int i7 = 3;
            wf7.a(lu4VarM, i, hi0.q(z, R.string.edit_screen_btn_reset, (x83) objO, false), null, null, ra3Var3, (i5 << 3) & 112, 24);
            ra3Var3.a0(-2028930028);
            Iterator it = list.iterator();
            ?? r14 = arrayList;
            while (it.hasNext()) {
                pm7 pm7Var2 = (pm7) it.next();
                int size2 = r14.size();
                boolean z4 = z2;
                ?? r6 = z4;
                ?? r4 = z4;
                while (true) {
                    if (r6 >= size2) {
                        r4 = -1;
                        break;
                    }
                    Object obj3 = r14.get(r6);
                    int i8 = r6 + 1;
                    if (((pm7) obj3) == pm7Var2) {
                        break;
                    }
                    r4++;
                    r6 = i8;
                }
                float f = r4 == 0 ? 14.0f : 2.0f;
                if (r4 < 0) {
                    mo6Var = sq1.W.U;
                } else if (r14.size() == 1) {
                    mo6Var = sq1.Y.U;
                } else if (r4 == 0) {
                    mo6Var = sq1.V.U;
                } else {
                    mo6Var = r4 == r14.size() - 1 ? sq1.X.U : sq1.W.U;
                }
                ra3 ra3Var4 = ra3Var3;
                do4.b(ih1.a, pm7Var2.a(), null, ts2.e(null, i7).a(ts2.d()), ts2.g(null, i7).a(ts2.l()), null, i29.c(-847142246, new rn2(pm7Var2, f, mo6Var, 2), ra3Var3), ra3Var4, 1600518, 18);
                i4 = i2;
                r14 = r14;
                i7 = 3;
                z2 = z2;
                ra3Var3 = ra3Var4;
            }
            ra3Var2 = ra3Var3;
            i3 = i4;
            ra3Var2.p(z2);
            ra3Var2.p(true);
        } else {
            ra3Var2 = ra3Var3;
            i3 = i4;
            ra3Var2.U();
        }
        m16 m16VarT = ra3Var2.t();
        if (m16VarT != null) {
            m16VarT.d = new dn6(i, x83Var, list, i3);
        }
    }

    /* JADX WARN: Code duplicated, block: B:42:0x0142  */
    /* JADX WARN: Code duplicated, block: B:46:0x0170  */
    /* JADX WARN: Code duplicated, block: B:47:0x0174  */
    /* JADX WARN: Code duplicated, block: B:51:0x0196 A[LOOP:0: B:49:0x018d->B:51:0x0196, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:54:0x01b7  */
    /* JADX WARN: Code duplicated, block: B:56:0x01c2  */
    /* JADX WARN: Code duplicated, block: B:57:0x01c4  */
    /* JADX WARN: Code duplicated, block: B:60:0x01cb A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:63:0x01dc  */
    /* JADX WARN: Code duplicated, block: B:65:0x022b  */
    /* JADX WARN: Code duplicated, block: B:68:0x0273  */
    /* JADX WARN: Code duplicated, block: B:70:0x0279  */
    /* JADX WARN: Code duplicated, block: B:73:0x02ed  */
    /* JADX WARN: Code duplicated, block: B:75:0x02f3  */
    /* JADX WARN: Code duplicated, block: B:78:0x03f8  */
    /* JADX WARN: Code duplicated, block: B:80:0x0400  */
    /* JADX WARN: Code duplicated, block: B:85:0x043b  */
    /* JADX WARN: Code duplicated, block: B:97:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r15v1 */
    /* JADX WARN: Type inference failed for: r15v10 */
    /* JADX WARN: Type inference failed for: r15v2, types: [int] */
    /* JADX WARN: Type inference failed for: r5v1 */
    /* JADX WARN: Type inference failed for: r5v11 */
    /* JADX WARN: Type inference failed for: r5v13 */
    /* JADX WARN: Type inference failed for: r5v14 */
    /* JADX WARN: Type inference failed for: r5v16 */
    /* JADX WARN: Type inference failed for: r5v2 */
    /* JADX WARN: Type inference failed for: r5v3 */
    /* JADX WARN: Type inference failed for: r5v32 */
    /* JADX WARN: Type inference failed for: r5v33 */
    /* JADX WARN: Type inference failed for: r5v34 */
    /* JADX WARN: Type inference failed for: r5v35 */
    /* JADX WARN: Type inference failed for: r5v36 */
    /* JADX WARN: Type inference failed for: r5v8 */
    /* JADX WARN: Type inference failed for: r8v10 */
    /* JADX WARN: Type inference failed for: r8v2, types: [lo8] */
    /* JADX WARN: Type inference failed for: r8v25 */
    /* JADX WARN: Type inference failed for: r8v3 */
    /* JADX WARN: Type inference failed for: r8v4 */
    /* JADX WARN: Type inference failed for: r8v5 */
    /* JADX WARN: Type inference failed for: r8v6 */
    /* JADX WARN: Type inference failed for: r8v7 */
    /* JADX WARN: Type inference failed for: r9v7 */
    public static final void f(zm5 zm5Var, boolean z, ra3 ra3Var, int i) {
        int i2;
        ra3 ra3Var2;
        m16 m16VarT;
        fg1 fg1Var;
        ?? r5;
        Object g66Var;
        ?? r6;
        boolean z2;
        Object obj;
        Object obj2;
        ?? r7;
        boolean z3;
        e04 e04Var;
        Iterator it;
        xj1 xj1Var;
        xj1 xj1Var2;
        b30 b30Var;
        ?? r15;
        ra3 ra3Var3;
        boolean z4;
        Object objO;
        boolean z5;
        ra3 ra3Var4 = ra3Var;
        xj1 xj1Var3 = m7a.Y;
        xj1 xj1Var4 = m7a.b0;
        xj1 xj1Var5 = m7a.Z;
        xj1 xj1Var6 = m7a.a0;
        b30 b30Var2 = ro3.V;
        ra3Var4.c0(-1873388973);
        int i3 = i | (ra3Var4.d(zm5Var.ordinal()) ? 4 : 2) | (ra3Var4.g(z) ? 32 : 16);
        if (ra3Var4.R(i3 & 1, (i3 & 19) != 18)) {
            fg1 fg1Var2 = ((hn4) ra3Var4.j(jn4.a)).a;
            qx0 qx0Var = (qx0) ra3Var4.j(xq7.b);
            Context context = (Context) ra3Var4.j(id.b);
            int iW = ((dc2) ra3Var4.j(ol1.h)).W(st6.m);
            boolean zD = ra3Var4.d(iW);
            Object objO2 = ra3Var4.O();
            ?? r8 = wk1.a;
            if (zD || objO2 == r8) {
                try {
                    Drawable applicationIcon = context.getPackageManager().getApplicationIcon(context.getPackageName());
                    applicationIcon.getClass();
                    Bitmap bitmapC = gf9.c(applicationIcon, iW, iW, 4);
                    ye yeVar = new ye(xq7.f(bitmapC, iW));
                    ye yeVar2 = new ye(bitmapC);
                    List listL = qz8.l(jr3.U, jr3.V);
                    ArrayList arrayList = new ArrayList(ye1.r(listL, 10));
                    Iterator it2 = listL.iterator();
                    r8 = r8;
                    while (it2.hasNext()) {
                        k21 k21Var = new k21(0, x31.W, null, null, null, (jr3) it2.next(), null, -81925, -1, -1, 32767);
                        Iterator it3 = it2;
                        ye yeVar3 = yeVar2;
                        int i4 = 4;
                        ArrayList arrayList2 = new ArrayList(4);
                        fg1Var = fg1Var2;
                        int i5 = 0;
                        while (i5 < i4) {
                            try {
                                ?? r9 = r8;
                                ye yeVar4 = yeVar;
                                try {
                                    arrayList2.add(new mr6(i5, 0L, nr6.U, null, yeVar4, yeVar3, 54525942));
                                    i5++;
                                    r8 = r9;
                                    yeVar = yeVar4;
                                    i4 = 4;
                                    r9 = 4;
                                } catch (Throwable th) {
                                    th = th;
                                    r5 = r9;
                                    r6 = r5;
                                    g66Var = new g66(th);
                                    z2 = g66Var instanceof g66;
                                    obj = g66Var;
                                    if (z2) {
                                        obj = kr2.U;
                                    }
                                    obj2 = (List) obj;
                                    ra3Var4.k0(obj2);
                                    r7 = r6;
                                    List list = (List) obj2;
                                    xz2 xz2Var = nt6.c;
                                    sn4 sn4VarD = o70.d(b30Var2, false);
                                    ?? r10 = r7;
                                    int iHashCode = Long.hashCode(ra3Var4.T);
                                    qk5 qk5VarL = ra3Var4.l();
                                    lu4 lu4VarD = x29.d(ra3Var4, xz2Var);
                                    qk1.h.getClass();
                                    ra3Var4.e0();
                                    z3 = ra3Var4.S;
                                    e04Var = u64.M0;
                                    if (z3) {
                                        ra3Var4.k(e04Var);
                                    } else {
                                        ra3Var4.n0();
                                    }
                                    t58.e(xj1Var6, ra3Var4, sn4VarD);
                                    t58.e(xj1Var5, ra3Var4, qk5VarL);
                                    hi0.r(iHashCode, ra3Var4, xj1Var4, ra3Var4);
                                    t58.e(xj1Var3, ra3Var4, lu4VarD);
                                    ra3Var4.a0(-781991225);
                                    it = list.iterator();
                                    while (it.hasNext()) {
                                        gs9.j(qx0Var, ze9.k(nt6.c, 16.0f, 0.0f, 2), (y31) it.next(), ra3Var4, (y31.c << 6) | 56);
                                    }
                                    ra3Var4.p(false);
                                    if (zm5Var != zm5.U) {
                                        ra3Var4.a0(1528268189);
                                        if ((i3 & 14) == 4) {
                                            z4 = true;
                                        } else {
                                            z4 = false;
                                        }
                                        objO = ra3Var4.O();
                                        if (z4) {
                                            xj1Var = xj1Var5;
                                            xj1Var2 = xj1Var6;
                                            b30Var = b30Var2;
                                            z5 = false;
                                            k21 k21Var2 = new k21(0, null, null, null, null, null, zm5Var, -1, -16777217, -7, 32767);
                                            ra3Var4.k0(k21Var2);
                                            objO = k21Var2;
                                        } else {
                                            xj1Var = xj1Var5;
                                            xj1Var2 = xj1Var6;
                                            b30Var = b30Var2;
                                            z5 = false;
                                            k21 k21Var3 = new k21(0, null, null, null, null, null, zm5Var, -1, -16777217, -7, 32767);
                                            ra3Var4.k0(k21Var3);
                                            objO = k21Var3;
                                        }
                                        xz2 xz2Var2 = nt6.c;
                                        long j = fg1Var.a;
                                        g77 g77Var = k21.h1;
                                        hd9.a(xz2Var2, z, 0.0f, (k21) objO, true, j, null, 300, ra3Var4, (i3 & 112) | 14184838);
                                        ra3Var4.p(z5);
                                        r15 = z5;
                                    } else {
                                        xj1Var = xj1Var5;
                                        xj1Var2 = xj1Var6;
                                        b30Var = b30Var2;
                                        xj1Var3 = xj1Var3;
                                        xj1Var4 = xj1Var4;
                                        fg1Var = fg1Var;
                                        r15 = 0;
                                        ra3Var4.a0(1528906293);
                                        ra3Var4.p(false);
                                    }
                                    iu4 iu4Var = iu4.b;
                                    lu4 lu4VarI = ze9.i(nt6.c(iu4Var, 1.0f), 16.0f);
                                    f96 f96VarA = e96.a(i18.a, ro3.f0, ra3Var4, 48);
                                    int iHashCode2 = Long.hashCode(ra3Var4.T);
                                    qk5 qk5VarL2 = ra3Var4.l();
                                    lu4 lu4VarD2 = x29.d(ra3Var4, lu4VarI);
                                    qk1.h.getClass();
                                    ra3Var4.e0();
                                    if (ra3Var4.S) {
                                        ra3Var4.k(e04Var);
                                    } else {
                                        ra3Var4.n0();
                                    }
                                    xj1 xj1Var7 = xj1Var2;
                                    t58.e(xj1Var7, ra3Var4, f96VarA);
                                    t58.e(xj1Var, ra3Var4, qk5VarL2);
                                    hi0.r(iHashCode2, ra3Var4, xj1Var4, ra3Var4);
                                    t58.e(xj1Var3, ra3Var4, lu4VarD2);
                                    xj1 xj1Var8 = xj1Var4;
                                    xj1 xj1Var9 = xj1Var;
                                    xj1 xj1Var10 = xj1Var3;
                                    e5a.b(r89.b(R.drawable.ic_cover_preview, ra3Var4, r15), null, ln8.e(nt6.i(iu4Var, 56.0f), t86.b(12.0f)), null, yo1.a, 0.0f, null, ra3Var4, 24632, 104);
                                    lu4 lu4VarK = ze9.k(new k74(1.0f, true), 12.0f, 0.0f, 2);
                                    hh1 hh1VarA = gh1.a(i18.c, ro3.h0, ra3Var4, 0);
                                    int iHashCode3 = Long.hashCode(ra3Var4.T);
                                    qk5 qk5VarL3 = ra3Var4.l();
                                    lu4 lu4VarD3 = x29.d(ra3Var4, lu4VarK);
                                    ra3Var4.e0();
                                    if (ra3Var4.S) {
                                        ra3Var4.k(e04Var);
                                    } else {
                                        ra3Var4.n0();
                                    }
                                    t58.e(xj1Var7, ra3Var4, hh1VarA);
                                    t58.e(xj1Var9, ra3Var4, qk5VarL3);
                                    hi0.r(iHashCode3, ra3Var4, xj1Var8, ra3Var4);
                                    t58.e(xj1Var10, ra3Var4, lu4VarD3);
                                    i07 i07Var = jn4.a;
                                    fg1 fg1Var3 = fg1Var;
                                    nc7.b("Aa 0:00", null, fg1Var.q, null, 0L, null, null, 0L, null, 0L, 0, false, 1, 0, ((hn4) ra3Var4.j(i07Var)).b.h, ra3Var, 6, 24576, 114682);
                                    nc7.b("Aa 0:00", null, fg1Var3.s, null, 0L, null, null, 0L, null, 0L, 0, false, 1, 0, ((hn4) ra3Var.j(i07Var)).b.k, ra3Var, 6, 24576, 114682);
                                    ra3Var3 = ra3Var;
                                    i2 = 1;
                                    ra3Var3.p(true);
                                    uq3.b(r89.b(R.drawable.ic_shortcut_notes_foreground, ra3Var3, 0), null, nt6.i(iu4Var, 32.0f), fg1Var3.q, ra3Var3, 440, 0);
                                    ra3Var3.p(true);
                                    lu4 lu4VarE = ln8.e(nt6.e(nt6.c(ze9.i(t70.a.a(iu4Var, ro3.c0), 16.0f), 1.0f), 4.0f), t86.a);
                                    long jB = ef1.b(0.2f, fg1Var3.q);
                                    il3 il3Var = ej9.a;
                                    lu4 lu4VarD4 = r48.d(lu4VarE, jB, il3Var);
                                    sn4 sn4VarD2 = o70.d(b30Var, false);
                                    int iHashCode4 = Long.hashCode(ra3Var3.T);
                                    qk5 qk5VarL4 = ra3Var3.l();
                                    lu4 lu4VarD5 = x29.d(ra3Var3, lu4VarD4);
                                    ra3Var3.e0();
                                    if (ra3Var3.S) {
                                        ra3Var3.k(e04Var);
                                    } else {
                                        ra3Var3.n0();
                                    }
                                    t58.e(xj1Var7, ra3Var3, sn4VarD2);
                                    t58.e(xj1Var9, ra3Var3, qk5VarL4);
                                    hi0.r(iHashCode4, ra3Var3, xj1Var8, ra3Var3);
                                    t58.e(xj1Var10, ra3Var3, lu4VarD5);
                                    o70.a(r48.d(nt6.b(nt6.c(iu4Var, 0.4f), 1.0f), fg1Var3.a, il3Var), ra3Var3, 0);
                                    ra3Var3.p(true);
                                    ra3Var3.p(true);
                                    ra3Var2 = ra3Var3;
                                    m16VarT = ra3Var2.t();
                                    if (m16VarT != null) {
                                        m16VarT.d = new fn(zm5Var, z, i, i2);
                                    }
                                }
                            } catch (Throwable th2) {
                                th = th2;
                                r5 = r8;
                                r6 = r5;
                                g66Var = new g66(th);
                                z2 = g66Var instanceof g66;
                                obj = g66Var;
                                if (z2) {
                                    obj = kr2.U;
                                }
                                obj2 = (List) obj;
                                ra3Var4.k0(obj2);
                                r7 = r6;
                                List list2 = (List) obj2;
                                xz2 xz2Var3 = nt6.c;
                                sn4 sn4VarD3 = o70.d(b30Var2, false);
                                ?? r11 = r7;
                                int iHashCode5 = Long.hashCode(ra3Var4.T);
                                qk5 qk5VarL5 = ra3Var4.l();
                                lu4 lu4VarD6 = x29.d(ra3Var4, xz2Var3);
                                qk1.h.getClass();
                                ra3Var4.e0();
                                z3 = ra3Var4.S;
                                e04Var = u64.M0;
                                if (z3) {
                                    ra3Var4.k(e04Var);
                                } else {
                                    ra3Var4.n0();
                                }
                                t58.e(xj1Var6, ra3Var4, sn4VarD3);
                                t58.e(xj1Var5, ra3Var4, qk5VarL5);
                                hi0.r(iHashCode5, ra3Var4, xj1Var4, ra3Var4);
                                t58.e(xj1Var3, ra3Var4, lu4VarD6);
                                ra3Var4.a0(-781991225);
                                it = list2.iterator();
                                while (it.hasNext()) {
                                    gs9.j(qx0Var, ze9.k(nt6.c, 16.0f, 0.0f, 2), (y31) it.next(), ra3Var4, (y31.c << 6) | 56);
                                }
                                ra3Var4.p(false);
                                if (zm5Var != zm5.U) {
                                    ra3Var4.a0(1528268189);
                                    if ((i3 & 14) == 4) {
                                        z4 = true;
                                    } else {
                                        z4 = false;
                                    }
                                    objO = ra3Var4.O();
                                    if (z4) {
                                        xj1Var = xj1Var5;
                                        xj1Var2 = xj1Var6;
                                        b30Var = b30Var2;
                                        z5 = false;
                                        k21 k21Var4 = new k21(0, null, null, null, null, null, zm5Var, -1, -16777217, -7, 32767);
                                        ra3Var4.k0(k21Var4);
                                        objO = k21Var4;
                                    } else {
                                        xj1Var = xj1Var5;
                                        xj1Var2 = xj1Var6;
                                        b30Var = b30Var2;
                                        z5 = false;
                                        k21 k21Var5 = new k21(0, null, null, null, null, null, zm5Var, -1, -16777217, -7, 32767);
                                        ra3Var4.k0(k21Var5);
                                        objO = k21Var5;
                                    }
                                    xz2 xz2Var4 = nt6.c;
                                    long j2 = fg1Var.a;
                                    g77 g77Var2 = k21.h1;
                                    hd9.a(xz2Var4, z, 0.0f, (k21) objO, true, j2, null, 300, ra3Var4, (i3 & 112) | 14184838);
                                    ra3Var4.p(z5);
                                    r15 = z5;
                                } else {
                                    xj1Var = xj1Var5;
                                    xj1Var2 = xj1Var6;
                                    b30Var = b30Var2;
                                    xj1Var3 = xj1Var3;
                                    xj1Var4 = xj1Var4;
                                    fg1Var = fg1Var;
                                    r15 = 0;
                                    ra3Var4.a0(1528906293);
                                    ra3Var4.p(false);
                                }
                                iu4 iu4Var2 = iu4.b;
                                lu4 lu4VarI2 = ze9.i(nt6.c(iu4Var2, 1.0f), 16.0f);
                                f96 f96VarA2 = e96.a(i18.a, ro3.f0, ra3Var4, 48);
                                int iHashCode6 = Long.hashCode(ra3Var4.T);
                                qk5 qk5VarL6 = ra3Var4.l();
                                lu4 lu4VarD7 = x29.d(ra3Var4, lu4VarI2);
                                qk1.h.getClass();
                                ra3Var4.e0();
                                if (ra3Var4.S) {
                                    ra3Var4.k(e04Var);
                                } else {
                                    ra3Var4.n0();
                                }
                                xj1 xj1Var11 = xj1Var2;
                                t58.e(xj1Var11, ra3Var4, f96VarA2);
                                t58.e(xj1Var, ra3Var4, qk5VarL6);
                                hi0.r(iHashCode6, ra3Var4, xj1Var4, ra3Var4);
                                t58.e(xj1Var3, ra3Var4, lu4VarD7);
                                xj1 xj1Var12 = xj1Var4;
                                xj1 xj1Var13 = xj1Var;
                                xj1 xj1Var14 = xj1Var3;
                                e5a.b(r89.b(R.drawable.ic_cover_preview, ra3Var4, r15), null, ln8.e(nt6.i(iu4Var2, 56.0f), t86.b(12.0f)), null, yo1.a, 0.0f, null, ra3Var4, 24632, 104);
                                lu4 lu4VarK2 = ze9.k(new k74(1.0f, true), 12.0f, 0.0f, 2);
                                hh1 hh1VarA2 = gh1.a(i18.c, ro3.h0, ra3Var4, 0);
                                int iHashCode7 = Long.hashCode(ra3Var4.T);
                                qk5 qk5VarL7 = ra3Var4.l();
                                lu4 lu4VarD8 = x29.d(ra3Var4, lu4VarK2);
                                ra3Var4.e0();
                                if (ra3Var4.S) {
                                    ra3Var4.k(e04Var);
                                } else {
                                    ra3Var4.n0();
                                }
                                t58.e(xj1Var11, ra3Var4, hh1VarA2);
                                t58.e(xj1Var13, ra3Var4, qk5VarL7);
                                hi0.r(iHashCode7, ra3Var4, xj1Var12, ra3Var4);
                                t58.e(xj1Var14, ra3Var4, lu4VarD8);
                                i07 i07Var2 = jn4.a;
                                fg1 fg1Var4 = fg1Var;
                                nc7.b("Aa 0:00", null, fg1Var.q, null, 0L, null, null, 0L, null, 0L, 0, false, 1, 0, ((hn4) ra3Var4.j(i07Var2)).b.h, ra3Var, 6, 24576, 114682);
                                nc7.b("Aa 0:00", null, fg1Var4.s, null, 0L, null, null, 0L, null, 0L, 0, false, 1, 0, ((hn4) ra3Var.j(i07Var2)).b.k, ra3Var, 6, 24576, 114682);
                                ra3Var3 = ra3Var;
                                i2 = 1;
                                ra3Var3.p(true);
                                uq3.b(r89.b(R.drawable.ic_shortcut_notes_foreground, ra3Var3, 0), null, nt6.i(iu4Var2, 32.0f), fg1Var4.q, ra3Var3, 440, 0);
                                ra3Var3.p(true);
                                lu4 lu4VarE2 = ln8.e(nt6.e(nt6.c(ze9.i(t70.a.a(iu4Var2, ro3.c0), 16.0f), 1.0f), 4.0f), t86.a);
                                long jB2 = ef1.b(0.2f, fg1Var4.q);
                                il3 il3Var2 = ej9.a;
                                lu4 lu4VarD9 = r48.d(lu4VarE2, jB2, il3Var2);
                                sn4 sn4VarD4 = o70.d(b30Var, false);
                                int iHashCode8 = Long.hashCode(ra3Var3.T);
                                qk5 qk5VarL8 = ra3Var3.l();
                                lu4 lu4VarD10 = x29.d(ra3Var3, lu4VarD9);
                                ra3Var3.e0();
                                if (ra3Var3.S) {
                                    ra3Var3.k(e04Var);
                                } else {
                                    ra3Var3.n0();
                                }
                                t58.e(xj1Var11, ra3Var3, sn4VarD4);
                                t58.e(xj1Var13, ra3Var3, qk5VarL8);
                                hi0.r(iHashCode8, ra3Var3, xj1Var12, ra3Var3);
                                t58.e(xj1Var14, ra3Var3, lu4VarD10);
                                o70.a(r48.d(nt6.b(nt6.c(iu4Var2, 0.4f), 1.0f), fg1Var4.a, il3Var2), ra3Var3, 0);
                                ra3Var3.p(true);
                                ra3Var3.p(true);
                                ra3Var2 = ra3Var3;
                                m16VarT = ra3Var2.t();
                                if (m16VarT != null) {
                                    m16VarT.d = new fn(zm5Var, z, i, i2);
                                }
                            }
                        }
                        ?? r12 = r8;
                        ye yeVar5 = yeVar;
                        arrayList.add(new y31(k21Var, arrayList2));
                        r8 = r12;
                        yeVar = yeVar5;
                        yeVar2 = yeVar3;
                        it2 = it3;
                        fg1Var2 = fg1Var;
                    }
                    fg1Var = fg1Var2;
                    r6 = r8;
                    g66Var = arrayList;
                } catch (Throwable th3) {
                    th = th3;
                    fg1Var = fg1Var2;
                }
                z2 = g66Var instanceof g66;
                obj = g66Var;
                if (z2) {
                    obj = kr2.U;
                }
                obj2 = (List) obj;
                ra3Var4.k0(obj2);
                r7 = r6;
            } else {
                obj2 = objO2;
                fg1Var = fg1Var2;
                r7 = r8;
            }
            List list3 = (List) obj2;
            xz2 xz2Var5 = nt6.c;
            sn4 sn4VarD5 = o70.d(b30Var2, false);
            ?? r13 = r7;
            int iHashCode9 = Long.hashCode(ra3Var4.T);
            qk5 qk5VarL9 = ra3Var4.l();
            lu4 lu4VarD11 = x29.d(ra3Var4, xz2Var5);
            qk1.h.getClass();
            ra3Var4.e0();
            z3 = ra3Var4.S;
            e04Var = u64.M0;
            if (z3) {
                ra3Var4.k(e04Var);
            } else {
                ra3Var4.n0();
            }
            t58.e(xj1Var6, ra3Var4, sn4VarD5);
            t58.e(xj1Var5, ra3Var4, qk5VarL9);
            hi0.r(iHashCode9, ra3Var4, xj1Var4, ra3Var4);
            t58.e(xj1Var3, ra3Var4, lu4VarD11);
            ra3Var4.a0(-781991225);
            it = list3.iterator();
            while (it.hasNext()) {
                gs9.j(qx0Var, ze9.k(nt6.c, 16.0f, 0.0f, 2), (y31) it.next(), ra3Var4, (y31.c << 6) | 56);
            }
            ra3Var4.p(false);
            if (zm5Var != zm5.U) {
                ra3Var4.a0(1528268189);
                if ((i3 & 14) == 4) {
                    z4 = true;
                } else {
                    z4 = false;
                }
                objO = ra3Var4.O();
                if (z4 || objO == r13) {
                    xj1Var = xj1Var5;
                    xj1Var2 = xj1Var6;
                    b30Var = b30Var2;
                    z5 = false;
                    k21 k21Var6 = new k21(0, null, null, null, null, null, zm5Var, -1, -16777217, -7, 32767);
                    ra3Var4.k0(k21Var6);
                    objO = k21Var6;
                } else {
                    xj1Var = xj1Var5;
                    xj1Var2 = xj1Var6;
                    b30Var = b30Var2;
                    z5 = false;
                }
                xz2 xz2Var6 = nt6.c;
                long j3 = fg1Var.a;
                g77 g77Var3 = k21.h1;
                hd9.a(xz2Var6, z, 0.0f, (k21) objO, true, j3, null, 300, ra3Var4, (i3 & 112) | 14184838);
                ra3Var4.p(z5);
                r15 = z5;
            } else {
                xj1Var = xj1Var5;
                xj1Var2 = xj1Var6;
                b30Var = b30Var2;
                xj1Var3 = xj1Var3;
                xj1Var4 = xj1Var4;
                fg1Var = fg1Var;
                r15 = 0;
                ra3Var4.a0(1528906293);
                ra3Var4.p(false);
            }
            iu4 iu4Var3 = iu4.b;
            lu4 lu4VarI3 = ze9.i(nt6.c(iu4Var3, 1.0f), 16.0f);
            f96 f96VarA3 = e96.a(i18.a, ro3.f0, ra3Var4, 48);
            int iHashCode10 = Long.hashCode(ra3Var4.T);
            qk5 qk5VarL10 = ra3Var4.l();
            lu4 lu4VarD12 = x29.d(ra3Var4, lu4VarI3);
            qk1.h.getClass();
            ra3Var4.e0();
            if (ra3Var4.S) {
                ra3Var4.k(e04Var);
            } else {
                ra3Var4.n0();
            }
            xj1 xj1Var15 = xj1Var2;
            t58.e(xj1Var15, ra3Var4, f96VarA3);
            t58.e(xj1Var, ra3Var4, qk5VarL10);
            hi0.r(iHashCode10, ra3Var4, xj1Var4, ra3Var4);
            t58.e(xj1Var3, ra3Var4, lu4VarD12);
            xj1 xj1Var16 = xj1Var4;
            xj1 xj1Var17 = xj1Var;
            xj1 xj1Var18 = xj1Var3;
            e5a.b(r89.b(R.drawable.ic_cover_preview, ra3Var4, r15), null, ln8.e(nt6.i(iu4Var3, 56.0f), t86.b(12.0f)), null, yo1.a, 0.0f, null, ra3Var4, 24632, 104);
            lu4 lu4VarK3 = ze9.k(new k74(1.0f, true), 12.0f, 0.0f, 2);
            hh1 hh1VarA3 = gh1.a(i18.c, ro3.h0, ra3Var4, 0);
            int iHashCode11 = Long.hashCode(ra3Var4.T);
            qk5 qk5VarL11 = ra3Var4.l();
            lu4 lu4VarD13 = x29.d(ra3Var4, lu4VarK3);
            ra3Var4.e0();
            if (ra3Var4.S) {
                ra3Var4.k(e04Var);
            } else {
                ra3Var4.n0();
            }
            t58.e(xj1Var15, ra3Var4, hh1VarA3);
            t58.e(xj1Var17, ra3Var4, qk5VarL11);
            hi0.r(iHashCode11, ra3Var4, xj1Var16, ra3Var4);
            t58.e(xj1Var18, ra3Var4, lu4VarD13);
            i07 i07Var3 = jn4.a;
            fg1 fg1Var5 = fg1Var;
            nc7.b("Aa 0:00", null, fg1Var.q, null, 0L, null, null, 0L, null, 0L, 0, false, 1, 0, ((hn4) ra3Var4.j(i07Var3)).b.h, ra3Var, 6, 24576, 114682);
            nc7.b("Aa 0:00", null, fg1Var5.s, null, 0L, null, null, 0L, null, 0L, 0, false, 1, 0, ((hn4) ra3Var.j(i07Var3)).b.k, ra3Var, 6, 24576, 114682);
            ra3Var3 = ra3Var;
            i2 = 1;
            ra3Var3.p(true);
            uq3.b(r89.b(R.drawable.ic_shortcut_notes_foreground, ra3Var3, 0), null, nt6.i(iu4Var3, 32.0f), fg1Var5.q, ra3Var3, 440, 0);
            ra3Var3.p(true);
            lu4 lu4VarE3 = ln8.e(nt6.e(nt6.c(ze9.i(t70.a.a(iu4Var3, ro3.c0), 16.0f), 1.0f), 4.0f), t86.a);
            long jB3 = ef1.b(0.2f, fg1Var5.q);
            il3 il3Var3 = ej9.a;
            lu4 lu4VarD14 = r48.d(lu4VarE3, jB3, il3Var3);
            sn4 sn4VarD6 = o70.d(b30Var, false);
            int iHashCode12 = Long.hashCode(ra3Var3.T);
            qk5 qk5VarL12 = ra3Var3.l();
            lu4 lu4VarD15 = x29.d(ra3Var3, lu4VarD14);
            ra3Var3.e0();
            if (ra3Var3.S) {
                ra3Var3.k(e04Var);
            } else {
                ra3Var3.n0();
            }
            t58.e(xj1Var15, ra3Var3, sn4VarD6);
            t58.e(xj1Var17, ra3Var3, qk5VarL12);
            hi0.r(iHashCode12, ra3Var3, xj1Var16, ra3Var3);
            t58.e(xj1Var18, ra3Var3, lu4VarD15);
            o70.a(r48.d(nt6.b(nt6.c(iu4Var3, 0.4f), 1.0f), fg1Var5.a, il3Var3), ra3Var3, 0);
            ra3Var3.p(true);
            ra3Var3.p(true);
            ra3Var2 = ra3Var3;
        } else {
            i2 = 1;
            ra3Var4.U();
            ra3Var2 = ra3Var4;
        }
        m16VarT = ra3Var2.t();
        if (m16VarT != null) {
            m16VarT.d = new fn(zm5Var, z, i, i2);
        }
    }

    public static int g(Context context, int i) {
        Integer numValueOf;
        TypedValue typedValueC = g58.c(context.getTheme(), i);
        if (typedValueC != null) {
            int i2 = typedValueC.resourceId;
            numValueOf = Integer.valueOf(i2 != 0 ? context.getColor(i2) : typedValueC.data);
        } else {
            numValueOf = null;
        }
        if (numValueOf != null) {
            return numValueOf.intValue();
        }
        return 0;
    }

    public static int h(View view, int i) {
        Context context = view.getContext();
        Context context2 = view.getContext();
        String canonicalName = view.getClass().getCanonicalName();
        TypedValue typedValueC = g58.c(context2.getTheme(), i);
        if (typedValueC == null) {
            throw new IllegalArgumentException(String.format("%1$s requires a value for the %2$s attribute to be set in your app theme. You can either set the attribute in your theme or update your theme to inherit from Theme.MaterialComponents (or a descendant).", canonicalName, context2.getResources().getResourceName(i)));
        }
        int i2 = typedValueC.resourceId;
        return i2 != 0 ? context.getColor(i2) : typedValueC.data;
    }

    public static int i(float f, int i, int i2) {
        return ng1.g(ng1.j(i2, Math.round(Color.alpha(i2) * f)), i);
    }
}
