package defpackage;

import android.content.res.Configuration;
import androidx.compose.ui.input.pointer.PointerInputEventHandler;
import com.pryshedko.mtisland.R;
import com.pryshedko.mtisland.utils.shizuku.ShadeBlockUserService;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public abstract class df9 {
    public static final void a(lu4 lu4Var, ra3 ra3Var, int i) {
        ra3Var.c0(-1238596505);
        int i2 = (ra3Var.f(lu4Var) ? 4 : 2) | i;
        int i3 = 1;
        if (ra3Var.R(i2 & 1, (i2 & 3) != 2)) {
            lu4 lu4VarI = nt6.i(ze9.m(lu4Var, 0.0f, 2.0f, 6.0f, 0.0f, 9), 28.0f);
            i07 i07Var = jn4.a;
            lu4 lu4VarD = r48.d(lu4VarI, ((hn4) ra3Var.j(i07Var)).a.f, t86.a);
            sn4 sn4VarD = o70.d(ro3.Z, false);
            int iHashCode = Long.hashCode(ra3Var.T);
            qk5 qk5VarL = ra3Var.l();
            lu4 lu4VarD2 = x29.d(ra3Var, lu4VarD);
            qk1.h.getClass();
            ra3Var.e0();
            if (ra3Var.S) {
                ra3Var.k(u64.M0);
            } else {
                ra3Var.n0();
            }
            t58.e(m7a.a0, ra3Var, sn4VarD);
            t58.e(m7a.Z, ra3Var, qk5VarL);
            t58.e(m7a.b0, ra3Var, Integer.valueOf(iHashCode));
            t58.d(ra3Var);
            t58.e(m7a.Y, ra3Var, lu4VarD2);
            uq3.b(r89.b(R.drawable.ic_crown_2, ra3Var, 0), null, g0a.b(iu4.b, 0.8f, 0.8f), ((hn4) ra3Var.j(i07Var)).a.g, ra3Var, 440, 0);
            ra3Var.p(true);
        } else {
            ra3Var.U();
        }
        m16 m16VarT = ra3Var.t();
        if (m16VarT != null) {
            m16VarT.d = new w65(i, i3, lu4Var);
        }
    }

    public static final void b(final String str, final Object obj, final boolean z, final int i, final n93 n93Var, final z83 z83Var, final z83 z83Var2, final z83 z83Var3, final x83 x83Var, final z83 z83Var4, final x83 x83Var2, final ij1 ij1Var, ra3 ra3Var, final int i2, final int i3) {
        Object gfVar;
        oy4 oy4Var;
        v92 v92Var;
        str.getClass();
        n93Var.getClass();
        z83Var2.getClass();
        z83Var3.getClass();
        x83Var.getClass();
        z83Var4.getClass();
        x83Var2.getClass();
        ra3Var.c0(715766219);
        int i4 = (i2 & 6) == 0 ? (ra3Var.f(str) ? 4 : 2) | i2 : i2;
        if ((i2 & 48) == 0) {
            i4 |= (i2 & 64) == 0 ? ra3Var.f(obj) : ra3Var.h(obj) ? 32 : 16;
        }
        if ((i2 & 384) == 0) {
            i4 |= ra3Var.g(z) ? 256 : 128;
        }
        if ((i2 & 3072) == 0) {
            i4 |= ra3Var.d(i) ? 2048 : 1024;
        }
        if ((i2 & 24576) == 0) {
            i4 |= ra3Var.h(n93Var) ? 16384 : 8192;
        }
        if ((196608 & i2) == 0) {
            i4 |= ra3Var.h(z83Var) ? 131072 : ShadeBlockUserService.DISABLE_EXPAND;
        }
        if ((1572864 & i2) == 0) {
            i4 |= ra3Var.h(z83Var2) ? 1048576 : 524288;
        }
        if ((12582912 & i2) == 0) {
            i4 |= ra3Var.h(z83Var3) ? 8388608 : 4194304;
        }
        if ((i2 & 100663296) == 0) {
            i4 |= ra3Var.h(x83Var) ? 67108864 : 33554432;
        }
        if ((i2 & 805306368) == 0) {
            i4 |= ra3Var.h(z83Var4) ? 536870912 : 268435456;
        }
        final int i5 = i4;
        int i6 = (i3 & 6) == 0 ? i3 | (ra3Var.h(x83Var2) ? 4 : 2) : i3;
        if ((i3 & 48) == 0) {
            i6 |= ra3Var.h(ij1Var) ? 32 : 16;
        }
        int i7 = i6;
        if (ra3Var.R(i5 & 1, ((i5 & 306783379) == 306783378 && (i7 & 19) == 18) ? false : true)) {
            Object objO = ra3Var.O();
            Object obj2 = wk1.a;
            if (objO == obj2) {
                objO = new ib4(12);
                ra3Var.k0(objO);
            }
            final sq6 sq6VarB = pq6.b(bt.K(new tq6[]{tq6.U, tq6.V}), (z83) objO, ra3Var, 196992, 24);
            Object objO2 = ra3Var.O();
            if (objO2 == obj2) {
                objO2 = f79.j(ra3Var);
                ra3Var.k0(objO2);
            }
            final gr1 gr1Var = (gr1) objO2;
            final dt7 dt7Var = (dt7) ra3Var.j(xq7.f);
            int i8 = i5 & 112;
            boolean z2 = i8 == 32 || ((i5 & 64) != 0 && ra3Var.f(obj));
            Object objO3 = ra3Var.O();
            Object obj3 = objO3;
            if (z2 || objO3 == obj2) {
                ArrayList arrayList = new ArrayList(i);
                for (int i9 = 0; i9 < i; i9++) {
                    arrayList.add(new bt2(i9, n93Var.k(Integer.valueOf(i9), obj)));
                }
                ra3Var.k0(arrayList);
                obj3 = arrayList;
            }
            final List list = (List) obj3;
            boolean z3 = i8 == 32 || ((i5 & 64) != 0 && ra3Var.f(obj));
            Object objO4 = ra3Var.O();
            if (z3 || objO4 == obj2) {
                objO4 = j33.h(1000, ra3Var);
            }
            final gi5 gi5Var = (gi5) objO4;
            boolean z4 = i8 == 32 || ((i5 & 64) != 0 && ra3Var.f(obj));
            Object objO5 = ra3Var.O();
            Object obj4 = objO5;
            if (z4 || objO5 == obj2) {
                tw6 tw6Var = new tw6();
                bt2 bt2VarF = f(z83Var, obj, gi5Var);
                if (bt2VarF != null) {
                    tw6Var.add(bt2VarF);
                }
                ra3Var.k0(tw6Var);
                obj4 = tw6Var;
            }
            final tw6 tw6Var2 = (tw6) obj4;
            boolean z5 = i8 == 32 || ((i5 & 64) != 0 && ra3Var.f(obj));
            Object objO6 = ra3Var.O();
            if (z5 || objO6 == obj2) {
                objO6 = a5a.k(f(z83Var, obj, gi5Var));
                ra3Var.k0(objO6);
            }
            oy4 oy4Var2 = (oy4) objO6;
            boolean z6 = i8 == 32 || ((i5 & 64) != 0 && ra3Var.f(obj));
            Object objO7 = ra3Var.O();
            if (z6 || objO7 == obj2) {
                objO7 = a5a.k(null);
                ra3Var.k0(objO7);
            }
            final oy4 oy4Var3 = (oy4) objO7;
            boolean z7 = i8 == 32 || ((i5 & 64) != 0 && ra3Var.f(obj));
            Object objO8 = ra3Var.O();
            if (z7 || objO8 == obj2) {
                objO8 = (List) z83Var2.n(obj);
                ra3Var.k0(objO8);
            }
            final List list2 = (List) objO8;
            final int size = tw6Var2.size() + list.size();
            boolean zH = ra3Var.h(list) | ra3Var.f(tw6Var2);
            Object objO9 = ra3Var.O();
            if (zH || objO9 == obj2) {
                objO9 = new ga5(2, list, tw6Var2);
                ra3Var.k0(objO9);
            }
            v92 v92VarB = wg5.b(0, (x83) objO9, ra3Var, 3);
            Object objO10 = ra3Var.O();
            if (objO10 == obj2) {
                objO10 = a5a.k(null);
                ra3Var.k0(objO10);
            }
            final oy4 oy4Var4 = (oy4) objO10;
            bt2 bt2Var = (bt2) oy4Var2.getValue();
            boolean zF = ra3Var.f(oy4Var2) | ((i5 & 458752) == 131072) | ra3Var.f(v92VarB) | ra3Var.f(gi5Var) | (i8 == 32 || ((i5 & 64) != 0 && ra3Var.h(obj)));
            Object objO11 = ra3Var.O();
            if (zF || objO11 == obj2) {
                oy4Var = oy4Var2;
                v92Var = v92VarB;
                gfVar = new gf(z83Var, oy4Var, v92Var, obj, gi5Var, (rp1) null);
                ra3Var.k0(gfVar);
            } else {
                gfVar = objO11;
                oy4Var = oy4Var2;
                v92Var = v92VarB;
            }
            f79.c((n93) gfVar, ra3Var, bt2Var);
            final oy4 oy4Var5 = oy4Var;
            final v92 v92Var2 = v92Var;
            bp8.a(x83Var2, null, sq6VarB, 0.0f, false, null, ((hn4) ra3Var.j(jn4.a)).a.F, 0L, 0L, null, null, null, i29.c(-1119560535, new o93() { // from class: rp5
                @Override // defpackage.o93
                public final Object h(Object obj5, Object obj6, Object obj7) {
                    Object obj8;
                    final ug5 ug5Var;
                    tw6 tw6Var3;
                    String strD;
                    final boolean z8;
                    gr1 gr1Var2;
                    lo8 lo8Var;
                    gr1 gr1Var3;
                    sq6 sq6Var;
                    x83 x83Var3;
                    ra3 ra3Var2 = (ra3) obj6;
                    int iIntValue = ((Integer) obj7).intValue();
                    ((ih1) obj5).getClass();
                    if (ra3Var2.R(iIntValue & 1, (iIntValue & 17) != 16)) {
                        iu4 iu4Var = iu4.b;
                        lu4 lu4VarF = iw9.f(nt6.c(iu4Var, 1.0f), iw9.d);
                        hh1 hh1VarA = gh1.a(i18.c, ro3.h0, ra3Var2, 0);
                        int iHashCode = Long.hashCode(ra3Var2.T);
                        qk5 qk5VarL = ra3Var2.l();
                        lu4 lu4VarD = x29.d(ra3Var2, lu4VarF);
                        qk1.h.getClass();
                        ra3Var2.e0();
                        boolean z9 = ra3Var2.S;
                        e04 e04Var = u64.M0;
                        if (z9) {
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
                        lu4 lu4VarK = ze9.k(iu4Var, 24.0f, 0.0f, 2);
                        i07 i07Var = jn4.a;
                        nc7.b(str, lu4VarK, ((hn4) ra3Var2.j(i07Var)).a.q, null, 0L, n63.d0, null, 0L, null, 0L, 0, false, 0, 0, ((hn4) ra3Var2.j(i07Var)).b.g, ra3Var2, 1572864, 0, 131000);
                        final float f = ((Configuration) ra3Var2.j(id.a)).screenWidthDp;
                        final Object obj9 = obj;
                        boolean zF2 = ra3Var2.f(obj9);
                        final boolean z10 = z;
                        boolean zG = zF2 | ra3Var2.g(z10) | ra3Var2.c(f);
                        Object objO12 = ra3Var2.O();
                        lo8 lo8Var2 = wk1.a;
                        if (zG || objO12 == lo8Var2) {
                            objO12 = new HashMap();
                            ra3Var2.k0(objO12);
                        }
                        final HashMap map = (HashMap) objO12;
                        lu4 lu4VarM = ze9.m(nt6.c(iu4Var, 1.0f), 0.0f, 22.0f, 0.0f, 0.0f, 13);
                        boolean zC = ra3Var2.c(f) | ra3Var2.h(map);
                        final ij1 ij1Var2 = ij1Var;
                        boolean zF3 = zC | ra3Var2.f(ij1Var2) | ra3Var2.g(z10);
                        final int i10 = size;
                        boolean zD = zF3 | ra3Var2.d(i10);
                        final List list3 = list;
                        boolean zH2 = zD | ra3Var2.h(list3);
                        final tw6 tw6Var4 = tw6Var2;
                        boolean zF4 = zH2 | ra3Var2.f(tw6Var4);
                        oy4 oy4Var6 = oy4Var5;
                        boolean zF5 = zF4 | ra3Var2.f(oy4Var6);
                        final oy4 oy4Var7 = oy4Var6;
                        final List list4 = list2;
                        boolean zH3 = zF5 | ra3Var2.h(list4);
                        ug5 ug5Var2 = v92Var2;
                        boolean zF6 = zH3 | ra3Var2.f(ug5Var2);
                        final oy4 oy4Var8 = oy4Var3;
                        boolean zF7 = zF6 | ra3Var2.f(oy4Var8);
                        final z83 z83Var5 = z83Var3;
                        boolean zF8 = zF7 | ra3Var2.f(z83Var5);
                        Object objO13 = ra3Var2.O();
                        if (zF8 || objO13 == lo8Var2) {
                            final int i11 = i5;
                            ug5Var = ug5Var2;
                            obj8 = new n93() { // from class: vp5
                                @Override // defpackage.n93
                                public final Object k(Object obj10, Object obj11) {
                                    Integer numValueOf2;
                                    float f2;
                                    List list5;
                                    n37 n37Var = (n37) obj10;
                                    in1 in1Var = (in1) obj11;
                                    n37Var.getClass();
                                    float f3 = f;
                                    int iW = n37Var.W(f3);
                                    float fH = (in1.h(in1Var.a) - n37Var.W(64.0f)) / iW;
                                    float f4 = fH > 1.0f ? 1.0f : fH;
                                    Iterator it = xu9.i(0, i10).iterator();
                                    nx3 nx3Var = (nx3) it;
                                    boolean z11 = nx3Var.X;
                                    List list6 = list3;
                                    final tw6 tw6Var5 = tw6Var4;
                                    HashMap map2 = map;
                                    final ij1 ij1Var3 = ij1Var2;
                                    final boolean z12 = z10;
                                    final int i12 = i11;
                                    Integer num = null;
                                    if (z11) {
                                        m91 m91Var = (m91) it;
                                        bt2 bt2VarD = df9.d(list6, tw6Var5, m91Var.nextInt());
                                        numValueOf2 = Integer.valueOf(df9.e(map2, n37Var, iW, ij1Var3, z12, i12, kq5.n("page_", bt2VarD.a), bt2VarD.b));
                                        while (nx3Var.X) {
                                            bt2 bt2VarD2 = df9.d(list6, tw6Var5, m91Var.nextInt());
                                            float f5 = f3;
                                            Integer num2 = numValueOf2;
                                            map2 = map2;
                                            numValueOf2 = Integer.valueOf(df9.e(map2, n37Var, iW, ij1Var3, z12, i12, kq5.n("page_", bt2VarD2.a), bt2VarD2.b));
                                            if (num2.compareTo(numValueOf2) >= 0) {
                                                numValueOf2 = num2;
                                            }
                                            f3 = f5;
                                        }
                                        f2 = f3;
                                    } else {
                                        f2 = f3;
                                        numValueOf2 = null;
                                    }
                                    int iIntValue2 = numValueOf2 != null ? numValueOf2.intValue() : 0;
                                    bt2 bt2Var2 = (bt2) oy4Var7.getValue();
                                    int iE = bt2Var2 != null ? df9.e(map2, n37Var, iW, ij1Var3, z12, i12, kq5.n("page_", bt2Var2.a), bt2Var2.b) : 0;
                                    List list7 = list4;
                                    Iterator it2 = qz8.h(list7).iterator();
                                    nx3 nx3Var2 = (nx3) it2;
                                    HashMap map3 = map2;
                                    if (nx3Var2.X) {
                                        m91 m91Var2 = (m91) it2;
                                        int iNextInt = m91Var2.nextInt();
                                        n37Var = n37Var;
                                        list5 = list6;
                                        nx3 nx3Var3 = nx3Var2;
                                        Integer numValueOf3 = Integer.valueOf(df9.e(map3, n37Var, iW, ij1Var3, z12, i12, kq5.n("reserve_", iNextInt), list7.get(iNextInt)));
                                        while (nx3Var3.X) {
                                            int iNextInt2 = m91Var2.nextInt();
                                            Integer num3 = numValueOf3;
                                            nx3 nx3Var4 = nx3Var3;
                                            numValueOf3 = Integer.valueOf(df9.e(map3, n37Var, iW, ij1Var3, z12, i12, kq5.n("reserve_", iNextInt2), list7.get(iNextInt2)));
                                            if (num3.compareTo(numValueOf3) >= 0) {
                                                numValueOf3 = num3;
                                            }
                                            nx3Var3 = nx3Var4;
                                        }
                                        num = numValueOf3;
                                    } else {
                                        list5 = list6;
                                    }
                                    final int i13 = ln4.i(Math.max(iIntValue2, Math.max(iE, num != null ? num.intValue() : 0)) * f4);
                                    final ug5 ug5Var3 = ug5Var;
                                    final oy4 oy4Var9 = oy4Var8;
                                    final z83 z83Var6 = z83Var5;
                                    final n37 n37Var2 = n37Var;
                                    final List list8 = list5;
                                    final float f6 = f2;
                                    final float f7 = f4;
                                    tl5 tl5VarE = ((nn4) df1.F(n37Var2.M(new ij1(1705253322, true, new n93() { // from class: np5
                                        @Override // defpackage.n93
                                        public final Object k(Object obj12, Object obj13) {
                                            ra3 ra3Var3 = (ra3) obj12;
                                            int iIntValue3 = ((Integer) obj13).intValue();
                                            int i14 = 0;
                                            if (ra3Var3.R(iIntValue3 & 1, (iIntValue3 & 3) != 2)) {
                                                lu4 lu4VarE = nt6.e(iu4.b, n37Var2.A0(i13));
                                                wf5 wf5VarB = ze9.b(2, 32.0f);
                                                a30 a30Var = ro3.f0;
                                                final List list9 = list8;
                                                boolean zH4 = ra3Var3.h(list9);
                                                final tw6 tw6Var6 = tw6Var5;
                                                boolean zF9 = zH4 | ra3Var3.f(tw6Var6);
                                                Object objO14 = ra3Var3.O();
                                                if (zF9 || objO14 == wk1.a) {
                                                    objO14 = new qp5(i14, list9, tw6Var6);
                                                    ra3Var3.k0(objO14);
                                                }
                                                final oy4 oy4Var10 = oy4Var9;
                                                final float f8 = f6;
                                                final float f9 = f7;
                                                final z83 z83Var7 = z83Var6;
                                                final ij1 ij1Var4 = ij1Var3;
                                                final boolean z13 = z12;
                                                final int i15 = i12;
                                                g89.d(ug5Var3, lu4VarE, wf5VarB, null, 8.0f, a30Var, null, false, (z83) objO14, null, null, null, i29.c(1071599849, new p93() { // from class: sp5
                                                    /* JADX WARN: Type inference fix 'apply assigned field type' failed
                                                    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
                                                    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
                                                    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
                                                    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
                                                    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
                                                    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
                                                    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
                                                    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
                                                     */
                                                    @Override // defpackage.p93
                                                    public final Object s(Object obj14, Object obj15, Object obj16, Object obj17) {
                                                        boolean z14;
                                                        int iIntValue4 = ((Integer) obj15).intValue();
                                                        ra3 ra3Var4 = (ra3) obj16;
                                                        int iIntValue5 = ((Integer) obj17).intValue();
                                                        ((mg5) obj14).getClass();
                                                        if ((iIntValue5 & 48) == 0) {
                                                            iIntValue5 |= ra3Var4.d(iIntValue4) ? 32 : 16;
                                                        }
                                                        boolean zR = ra3Var4.R(iIntValue5 & 1, (iIntValue5 & 145) != 144);
                                                        mm7 mm7Var = mm7.a;
                                                        if (!zR) {
                                                            ra3Var4.U();
                                                            return mm7Var;
                                                        }
                                                        bt2 bt2VarD3 = df9.d(list9, tw6Var6, iIntValue4);
                                                        int i16 = bt2VarD3.a;
                                                        Object obj18 = bt2VarD3.b;
                                                        boolean zD2 = ra3Var4.d(i16);
                                                        Object objO15 = ra3Var4.O();
                                                        oy4 oy4Var11 = oy4Var10;
                                                        lo8 lo8Var3 = wk1.a;
                                                        if (zD2 || objO15 == lo8Var3) {
                                                            Integer num4 = (Integer) oy4Var11.getValue();
                                                            objO15 = pk4.a((num4 != null && i16 == num4.intValue()) ? 0.0f : 1.0f);
                                                            ra3Var4.k0(objO15);
                                                        }
                                                        lj ljVar = (lj) objO15;
                                                        Integer numValueOf4 = Integer.valueOf(i16);
                                                        boolean zH5 = ra3Var4.h(ljVar) | ra3Var4.f(oy4Var11) | ra3Var4.h(bt2VarD3);
                                                        Object objO16 = ra3Var4.O();
                                                        if (zH5 || objO16 == lo8Var3) {
                                                            objO16 = new cz1(ljVar, bt2VarD3, oy4Var11, (rp1) null, 28);
                                                            ra3Var4.k0(objO16);
                                                        }
                                                        f79.c((n93) objO16, ra3Var4, numValueOf4);
                                                        iu4 iu4Var2 = iu4.b;
                                                        lu4 lu4VarC = nt6.c(iu4Var2, 1.0f);
                                                        sn4 sn4VarD = o70.d(ro3.Z, false);
                                                        int iHashCode2 = Long.hashCode(ra3Var4.T);
                                                        qk5 qk5VarL2 = ra3Var4.l();
                                                        lu4 lu4VarD2 = x29.d(ra3Var4, lu4VarC);
                                                        qk1.h.getClass();
                                                        ra3Var4.e0();
                                                        boolean z15 = ra3Var4.S;
                                                        e04 e04Var2 = u64.M0;
                                                        if (z15) {
                                                            ra3Var4.k(e04Var2);
                                                        } else {
                                                            ra3Var4.n0();
                                                        }
                                                        xj1 xj1Var5 = m7a.a0;
                                                        t58.e(xj1Var5, ra3Var4, sn4VarD);
                                                        xj1 xj1Var6 = m7a.Z;
                                                        t58.e(xj1Var6, ra3Var4, qk5VarL2);
                                                        Integer numValueOf5 = Integer.valueOf(iHashCode2);
                                                        xj1 xj1Var7 = m7a.b0;
                                                        t58.e(xj1Var7, ra3Var4, numValueOf5);
                                                        t58.d(ra3Var4);
                                                        xj1 xj1Var8 = m7a.Y;
                                                        t58.e(xj1Var8, ra3Var4, lu4VarD2);
                                                        boolean zH6 = ra3Var4.h(ljVar);
                                                        Object objO17 = ra3Var4.O();
                                                        if (zH6 || objO17 == lo8Var3) {
                                                            objO17 = new wq(ljVar, 5);
                                                            ra3Var4.k0(objO17);
                                                        }
                                                        lu4 lu4VarB = j89.b(iu4Var2, (z83) objO17);
                                                        b30 b30Var = ro3.V;
                                                        sn4 sn4VarD2 = o70.d(b30Var, false);
                                                        int iHashCode3 = Long.hashCode(ra3Var4.T);
                                                        qk5 qk5VarL3 = ra3Var4.l();
                                                        lu4 lu4VarD3 = x29.d(ra3Var4, lu4VarB);
                                                        ra3Var4.e0();
                                                        if (ra3Var4.S) {
                                                            ra3Var4.k(e04Var2);
                                                        } else {
                                                            ra3Var4.n0();
                                                        }
                                                        t58.e(xj1Var5, ra3Var4, sn4VarD2);
                                                        t58.e(xj1Var6, ra3Var4, qk5VarL3);
                                                        hi0.r(iHashCode3, ra3Var4, xj1Var7, ra3Var4);
                                                        t58.e(xj1Var8, ra3Var4, lu4VarD3);
                                                        lu4 lu4VarD4 = ia9.d(iu4Var2, new tp5(f8, f9, 0));
                                                        sn4 sn4VarD3 = o70.d(b30Var, false);
                                                        int iHashCode4 = Long.hashCode(ra3Var4.T);
                                                        qk5 qk5VarL4 = ra3Var4.l();
                                                        lu4 lu4VarD5 = x29.d(ra3Var4, lu4VarD4);
                                                        ra3Var4.e0();
                                                        if (ra3Var4.S) {
                                                            ra3Var4.k(e04Var2);
                                                        } else {
                                                            ra3Var4.n0();
                                                        }
                                                        t58.e(xj1Var5, ra3Var4, sn4VarD3);
                                                        t58.e(xj1Var6, ra3Var4, qk5VarL4);
                                                        hi0.r(iHashCode4, ra3Var4, xj1Var7, ra3Var4);
                                                        t58.e(xj1Var8, ra3Var4, lu4VarD5);
                                                        ij1Var4.s(obj18, Boolean.valueOf(z13), ra3Var4, Integer.valueOf((i15 >> 3) & 8));
                                                        ra3Var4.p(true);
                                                        boolean zBooleanValue = ((Boolean) z83Var7.n(obj18)).booleanValue();
                                                        t70 t70Var = t70.a;
                                                        if (zBooleanValue) {
                                                            ra3Var4.a0(-1598148535);
                                                            z14 = false;
                                                            df9.a(t70Var.a(iu4Var2, ro3.X), ra3Var4, 0);
                                                        } else {
                                                            z14 = false;
                                                            ra3Var4.a0(1997045253);
                                                        }
                                                        ra3Var4.p(z14);
                                                        ra3Var4.p(true);
                                                        lu4 lu4VarB2 = t70Var.b(iu4Var2);
                                                        Object objO18 = ra3Var4.O();
                                                        if (objO18 == lo8Var3) {
                                                            objO18 = q15.c;
                                                            ra3Var4.k0(objO18);
                                                        }
                                                        o70.a(h67.a(lu4VarB2, mm7Var, (PointerInputEventHandler) objO18), ra3Var4, 0);
                                                        ra3Var4.p(true);
                                                        return mm7Var;
                                                    }
                                                }, ra3Var3), ra3Var3, 1769856, 27648, 7064);
                                            } else {
                                                ra3Var3.U();
                                            }
                                            return mm7.a;
                                        }
                                    }), "pager"))).e(in1.a(in1Var.a, 0, 0, 0, 0, 11));
                                    return n37Var2.p0(tl5VarE.U, tl5VarE.V, lr2.U, new d0(tl5VarE, 15));
                                }
                            };
                            tw6Var3 = tw6Var4;
                            oy4Var7 = oy4Var7;
                            ra3Var2.k0(obj8);
                        } else {
                            ug5Var = ug5Var2;
                            tw6Var3 = tw6Var4;
                            obj8 = objO13;
                        }
                        at9.a(lu4VarM, (n93) obj8, ra3Var2, 0, 0);
                        int iC = xu9.c(ug5Var.k(), 0, i10 - 1);
                        boolean z11 = iC >= list3.size();
                        Object obj10 = df9.d(list3, tw6Var3, iC).b;
                        boolean zBooleanValue = ((Boolean) z83Var5.n(obj10)).booleanValue();
                        lu4 lu4VarM2 = ze9.m(nt6.c(iu4Var, 1.0f), 0.0f, 14.0f, 0.0f, 0.0f, 13);
                        if (z11) {
                            ra3Var2.a0(1070803586);
                            strD = p6a.c(R.string.player_template_random, ra3Var2);
                            ra3Var2.p(false);
                        } else {
                            ra3Var2.a0(1070805820);
                            strD = p6a.d(R.string.player_template_number, new Object[]{Integer.valueOf(iC + 1), Integer.valueOf(list3.size())}, ra3Var2);
                            ra3Var2.p(false);
                        }
                        boolean z12 = z11;
                        final tw6 tw6Var5 = tw6Var3;
                        final oy4 oy4Var9 = oy4Var7;
                        final ug5 ug5Var3 = ug5Var;
                        nc7.b(strD, lu4VarM2, ((hn4) ra3Var2.j(i07Var)).a.s, null, 0L, null, null, 0L, new z87(3), 0L, 0, false, 1, 0, ((hn4) ra3Var2.j(i07Var)).b.m, ra3Var2, 0, 24576, 113656);
                        lu4 lu4VarJ = ze9.j(nt6.c(iu4Var, 1.0f), 16.0f, 22.0f);
                        f96 f96VarA = e96.a(new ls(14.0f, true, new ev2(1)), ro3.f0, ra3Var2, 48);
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
                        final z83 z83Var6 = z83Var;
                        final dt7 dt7Var2 = dt7Var;
                        final gr1 gr1Var4 = gr1Var;
                        sq6 sq6Var2 = sq6VarB;
                        x83 x83Var4 = x83Var2;
                        x83 x83Var5 = x83Var;
                        if (z83Var6 == null) {
                            ra3Var2.a0(109275979);
                            boolean zH4 = ra3Var2.h(dt7Var2) | ra3Var2.h(gr1Var4) | ra3Var2.f(sq6Var2) | ra3Var2.f(x83Var4) | ra3Var2.f(x83Var5);
                            Object objO14 = ra3Var2.O();
                            if (zH4 || objO14 == lo8Var2) {
                                objO14 = new hg(dt7Var2, x83Var5, gr1Var4, sq6Var2, x83Var4, 7);
                                ra3Var2.k0(objO14);
                            }
                            x7a.b((x83) objO14, null, false, null, null, null, null, k39.a, ra3Var2, 805306368, 510);
                            ra3Var2.p(false);
                            lo8Var = lo8Var2;
                            gr1Var3 = gr1Var4;
                            sq6Var = sq6Var2;
                            x83Var3 = x83Var4;
                        } else {
                            x83Var5 = x83Var5;
                            ra3Var2.a0(110000449);
                            boolean zH5 = ra3Var2.h(dt7Var2) | ra3Var2.g(z12) | ra3Var2.f(oy4Var9) | ra3Var2.f(z83Var6);
                            final gi5 gi5Var2 = gi5Var;
                            boolean zF9 = zH5 | ra3Var2.f(gi5Var2) | ra3Var2.h(obj9) | ra3Var2.f(oy4Var8) | ra3Var2.f(tw6Var5) | ra3Var2.h(list3) | ra3Var2.h(gr1Var4) | ra3Var2.f(ug5Var3);
                            Object objO15 = ra3Var2.O();
                            if (zF9 || objO15 == lo8Var2) {
                                final oy4 oy4Var10 = oy4Var4;
                                z8 = z12;
                                objO15 = new x83() { // from class: wp5
                                    @Override // defpackage.x83
                                    public final Object c() {
                                        dt7Var2.d();
                                        boolean z13 = z8;
                                        tw6 tw6Var6 = tw6Var5;
                                        rp1 rp1Var = null;
                                        if (z13) {
                                            oy4 oy4Var11 = oy4Var9;
                                            bt2 bt2VarF2 = (bt2) oy4Var11.getValue();
                                            if (bt2VarF2 == null) {
                                                bt2VarF2 = df9.f(z83Var6, obj9, gi5Var2);
                                            }
                                            if (bt2VarF2 != null) {
                                                oy4Var11.setValue(null);
                                                oy4Var8.setValue(Integer.valueOf(bt2VarF2.a));
                                                tw6Var6.add(bt2VarF2);
                                            }
                                        }
                                        int size2 = (tw6Var6.size() - 1) + list3.size();
                                        oy4 oy4Var12 = oy4Var10;
                                        t04 t04Var = (t04) oy4Var12.getValue();
                                        if (t04Var != null) {
                                            t04Var.m(null);
                                        }
                                        oy4Var12.setValue(t7a.e(gr1Var4, null, null, new tg5(ug5Var3, size2, rp1Var, 2), 3));
                                        return mm7.a;
                                    }
                                };
                                gr1Var2 = gr1Var4;
                                ra3Var2.k0(objO15);
                            } else {
                                gr1Var2 = gr1Var4;
                                z8 = z12;
                            }
                            x83 x83Var6 = (x83) objO15;
                            ij1 ij1VarC = i29.c(-261314983, new ch3(4, z8), ra3Var2);
                            lo8Var = lo8Var2;
                            gr1Var3 = gr1Var2;
                            sq6Var = sq6Var2;
                            x83Var3 = x83Var4;
                            x7a.b(x83Var6, null, false, null, null, null, null, ij1VarC, ra3Var2, 805306368, 510);
                            ra3Var2.p(false);
                        }
                        x83 x83Var7 = x83Var5;
                        boolean zH6 = ra3Var2.h(dt7Var2) | ra3Var2.g(zBooleanValue) | ra3Var2.h(gr1Var3) | ra3Var2.f(sq6Var) | ra3Var2.f(x83Var3) | ra3Var2.f(x83Var7);
                        z83 z83Var7 = z83Var4;
                        boolean zF10 = zH6 | ra3Var2.f(z83Var7) | ra3Var2.h(obj10);
                        Object objO16 = ra3Var2.O();
                        if (zF10 || objO16 == lo8Var) {
                            objO16 = new xp5(dt7Var2, zBooleanValue, x83Var7, gr1Var3, sq6Var, x83Var3, z83Var7, obj10);
                            ra3Var2.k0(objO16);
                        }
                        x7a.a((x83) objO16, null, false, null, null, null, null, null, i29.c(165935647, new ch3(5, zBooleanValue), ra3Var2), ra3Var2, 805306368, 510);
                        ra3Var2.p(true);
                        ra3Var2.p(true);
                    } else {
                        ra3Var2.U();
                    }
                    return mm7.a;
                }
            }, ra3Var), ra3Var, i7 & 14);
        } else {
            ra3Var.U();
        }
        m16 m16VarT = ra3Var.t();
        if (m16VarT != null) {
            m16VarT.d = new n93() { // from class: up5
                @Override // defpackage.n93
                public final Object k(Object obj5, Object obj6) {
                    ((Integer) obj6).getClass();
                    int iJ = hv9.j(i2 | 1);
                    int iJ2 = hv9.j(i3);
                    df9.b(str, obj, z, i, n93Var, z83Var, z83Var2, z83Var3, x83Var, z83Var4, x83Var2, ij1Var, (ra3) obj5, iJ, iJ2);
                    return mm7.a;
                }
            };
        }
    }

    public static final void c(gr1 gr1Var, sq6 sq6Var, x83 x83Var, x83 x83Var2) {
        t7a.e(gr1Var, null, null, new w60(sq6Var, null, 11), 3).b0(new pp5(x83Var, x83Var2, 0));
    }

    public static final bt2 d(List list, tw6 tw6Var, int i) {
        return (bt2) (i < list.size() ? list.get(i) : tw6Var.get(i - list.size()));
    }

    public static final int e(HashMap map, n37 n37Var, int i, ij1 ij1Var, boolean z, int i2, String str, Object obj) {
        Object objValueOf = map.get(str);
        if (objValueOf == null) {
            nn4 nn4Var = (nn4) df1.H(n37Var.M(new ij1(-1127011429, true, new fl(ij1Var, obj, z, i2)), str));
            objValueOf = Integer.valueOf(nn4Var != null ? nn4Var.e(jn1.b(i, i, 0, 0, 12)).V : 0);
            map.put(str, objValueOf);
        }
        return ((Number) objValueOf).intValue();
    }

    public static final bt2 f(z83 z83Var, Object obj, gi5 gi5Var) {
        if (z83Var == null) {
            return null;
        }
        int iA = gi5Var.a();
        gi5Var.i(iA + 1);
        return new bt2(iA, z83Var.n(obj));
    }

    public static final void g(final k21 k21Var, final boolean z, final boolean z2, final n93 n93Var, final z83 z83Var, final z83 z83Var2, final x83 x83Var, final z83 z83Var3, final x83 x83Var2, ra3 ra3Var, final int i) {
        k21Var.getClass();
        n93Var.getClass();
        z83Var.getClass();
        z83Var2.getClass();
        x83Var.getClass();
        z83Var3.getClass();
        x83Var2.getClass();
        ra3Var.c0(755375741);
        int i2 = i | (ra3Var.h(k21Var) ? 4 : 2) | (ra3Var.g(z) ? 32 : 16) | (ra3Var.g(z2) ? 256 : 128) | (ra3Var.h(n93Var) ? 2048 : 1024) | (ra3Var.h(z83Var) ? 16384 : 8192) | (ra3Var.h(z83Var2) ? 131072 : ShadeBlockUserService.DISABLE_EXPAND) | (ra3Var.h(x83Var) ? 1048576 : 524288) | (ra3Var.h(z83Var3) ? 8388608 : 4194304) | (ra3Var.h(x83Var2) ? 67108864 : 33554432);
        if (ra3Var.R(i2 & 1, (38347923 & i2) != 38347922)) {
            String strC = p6a.c(R.string.player_card_templates_title, ra3Var);
            int size = qo5.a.size();
            boolean z3 = (i2 & 896) == 256;
            Object objO = ra3Var.O();
            if (z3 || objO == wk1.a) {
                objO = new j81(6, z2);
                ra3Var.k0(objO);
            }
            g77 g77Var = k21.h1;
            int i3 = i2 << 3;
            int i4 = (i3 & 896) | 64 | (i3 & 112) | (57344 & i3) | (458752 & i3) | (i3 & 3670016);
            int i5 = i2 << 6;
            b(strC, k21Var, z, size, n93Var, z83Var, z83Var2, (z83) objO, x83Var, z83Var3, x83Var2, k39.b, ra3Var, i4 | (234881024 & i5) | (i5 & 1879048192), ((i2 >> 24) & 14) | 48);
        } else {
            ra3Var.U();
        }
        m16 m16VarT = ra3Var.t();
        if (m16VarT != null) {
            m16VarT.d = new n93(z, z2, n93Var, z83Var, z83Var2, x83Var, z83Var3, x83Var2, i) { // from class: mp5
                public final /* synthetic */ boolean V;
                public final /* synthetic */ boolean W;
                public final /* synthetic */ n93 X;
                public final /* synthetic */ z83 Y;
                public final /* synthetic */ z83 Z;
                public final /* synthetic */ x83 a0;
                public final /* synthetic */ z83 b0;
                public final /* synthetic */ x83 c0;

                @Override // defpackage.n93
                public final Object k(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int iJ = hv9.j(9);
                    df9.g(this.U, this.V, this.W, this.X, this.Y, this.Z, this.a0, this.b0, this.c0, (ra3) obj, iJ);
                    return mm7.a;
                }
            };
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final void h(kj2 kj2Var) {
        if (((ku4) kj2Var).U.h0) {
            x99.f(kj2Var, 1).n1();
        }
    }

    public static lu4 i(lu4 lu4Var, zg5 zg5Var, o9 o9Var, zo1 zo1Var, float f, o40 o40Var, int i) {
        if ((i & 4) != 0) {
            o9Var = ro3.Z;
        }
        o9 o9Var2 = o9Var;
        if ((i & 16) != 0) {
            f = 1.0f;
        }
        return lu4Var.c(new ah5(zg5Var, o9Var2, zo1Var, f, o40Var));
    }
}
