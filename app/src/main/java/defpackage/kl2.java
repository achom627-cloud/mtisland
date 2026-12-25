package defpackage;

import android.content.Context;
import android.content.res.Configuration;
import com.pryshedko.mtisland.R;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class kl2 implements o93 {
    public final /* synthetic */ int U = 2;
    public final /* synthetic */ q05 V;
    public final /* synthetic */ qz6 W;
    public final /* synthetic */ qz6 X;
    public final /* synthetic */ qz6 Y;
    public final /* synthetic */ qz6 Z;
    public final /* synthetic */ cu7 a0;
    public final /* synthetic */ Object b0;
    public final /* synthetic */ Object c0;

    public /* synthetic */ kl2(q05 q05Var, p51 p51Var, oy4 oy4Var, oy4 oy4Var2, oy4 oy4Var3, oy4 oy4Var4, oy4 oy4Var5, oy4 oy4Var6) {
        this.V = q05Var;
        this.a0 = p51Var;
        this.W = oy4Var;
        this.X = oy4Var2;
        this.Y = oy4Var3;
        this.Z = oy4Var4;
        this.b0 = oy4Var5;
        this.c0 = oy4Var6;
    }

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
    @Override // defpackage.o93
    public final Object h(Object obj, Object obj2, Object obj3) {
        xj1 xj1Var;
        xj1 xj1Var2;
        Object obj4;
        xj1 xj1Var3;
        Object obj5;
        ze6 ze6Var;
        iu4 iu4Var;
        Context context;
        ra3 ra3Var;
        int i;
        int i2;
        w41 w41Var;
        String str;
        final String str2;
        final sl2 sl2Var;
        final List list;
        q05 q05Var;
        Context context2;
        y31 y31Var;
        int i3 = this.U;
        int i4 = 5;
        qz6 qz6Var = this.Y;
        qz6 qz6Var2 = this.X;
        qz6 qz6Var3 = this.W;
        mm7 mm7Var = mm7.a;
        lo8 lo8Var = wk1.a;
        Object obj6 = this.c0;
        Object obj7 = this.b0;
        cu7 cu7Var = this.a0;
        int i5 = 2;
        int i6 = 1;
        switch (i3) {
            case 0:
                xj1 xj1Var4 = m7a.Y;
                xj1 xj1Var5 = m7a.b0;
                xj1 xj1Var6 = m7a.Z;
                xj1 xj1Var7 = m7a.a0;
                sl2 sl2Var2 = (sl2) cu7Var;
                final sd6 sd6Var = (sd6) obj7;
                Context context3 = (Context) obj6;
                ra3 ra3Var2 = (ra3) obj2;
                int iIntValue = ((Integer) obj3).intValue();
                ((ih1) obj).getClass();
                if (!ra3Var2.R(iIntValue & 1, (iIntValue & 17) != 16)) {
                    ra3Var2.U();
                } else {
                    q05 q05Var2 = this.V;
                    boolean zH = ra3Var2.h(q05Var2);
                    Object objO = ra3Var2.O();
                    if (zH || objO == lo8Var) {
                        objO = new u5(q05Var2, 15);
                        ra3Var2.k0(objO);
                    }
                    x83 x83Var = (x83) objO;
                    boolean zH2 = ra3Var2.h(sl2Var2);
                    Object objO2 = ra3Var2.O();
                    if (zH2 || objO2 == lo8Var) {
                        objO2 = new dl2(sl2Var2, 0);
                        ra3Var2.k0(objO2);
                    }
                    k49.a(R.string.main_screen_dynamic_card_title, true, x83Var, (x83) objO2, null, ra3Var2, 48, 32);
                    Object objO3 = ra3Var2.O();
                    if (objO3 == lo8Var) {
                        objO3 = a5a.k(new ch2(0.0f));
                        ra3Var2.k0(objO3);
                    }
                    oy4 oy4Var = (oy4) objO3;
                    xz2 xz2Var = nt6.c;
                    sn4 sn4VarD = o70.d(ro3.V, false);
                    q05 q05Var3 = q05Var2;
                    int iHashCode = Long.hashCode(ra3Var2.T);
                    qk5 qk5VarL = ra3Var2.l();
                    lu4 lu4VarD = x29.d(ra3Var2, xz2Var);
                    qk1.h.getClass();
                    ra3Var2.e0();
                    boolean z = ra3Var2.S;
                    e04 e04Var = u64.M0;
                    if (z) {
                        ra3Var2.k(e04Var);
                    } else {
                        ra3Var2.n0();
                    }
                    t58.e(xj1Var7, ra3Var2, sn4VarD);
                    t58.e(xj1Var6, ra3Var2, qk5VarL);
                    hi0.r(iHashCode, ra3Var2, xj1Var5, ra3Var2);
                    t58.e(xj1Var4, ra3Var2, lu4VarD);
                    qz6 qz6VarA = wj.a(ch2.b(((ch2) oy4Var.getValue()).U, 0.0f) ? sd6Var.j : ((ch2) oy4Var.getValue()).U, null, null, ra3Var2, 0, 14);
                    ra3 ra3Var3 = ra3Var2;
                    int iB = ym1.b(ra3Var3);
                    ze6 ze6VarC = ak9.c(ra3Var3);
                    dt7 dt7Var = (dt7) ra3Var3.j(xq7.f);
                    List list2 = (List) qz6Var3.getValue();
                    boolean zF = ra3Var3.f(list2);
                    Object objO4 = ra3Var3.O();
                    if (zF || objO4 == lo8Var) {
                        ArrayList arrayList = new ArrayList(ye1.r(list2, 10));
                        Iterator it = list2.iterator();
                        while (it.hasNext()) {
                            arrayList.add(Long.valueOf(((y31) it.next()).a.a));
                            xj1Var5 = xj1Var5;
                            xj1Var6 = xj1Var6;
                        }
                        xj1Var = xj1Var6;
                        xj1Var2 = xj1Var5;
                        ra3Var3.k0(arrayList);
                        obj4 = arrayList;
                    } else {
                        xj1Var = xj1Var6;
                        xj1Var2 = xj1Var5;
                        obj4 = objO4;
                    }
                    List list3 = (List) obj4;
                    boolean zF2 = ra3Var3.f(list2);
                    Object objO5 = ra3Var3.O();
                    if (zF2 || objO5 == lo8Var) {
                        int iD = xl4.d(ye1.r(list2, 10));
                        if (iD < 16) {
                            iD = 16;
                        }
                        LinkedHashMap linkedHashMap = new LinkedHashMap(iD);
                        Iterator it2 = list2.iterator();
                        while (it2.hasNext()) {
                            Object next = it2.next();
                            linkedHashMap.put(Long.valueOf(((y31) next).a.a), next);
                            it2 = it2;
                            xj1Var7 = xj1Var7;
                        }
                        xj1Var3 = xj1Var7;
                        ra3Var3.k0(linkedHashMap);
                        obj5 = linkedHashMap;
                    } else {
                        xj1Var3 = xj1Var7;
                        obj5 = objO5;
                    }
                    Map map = (Map) obj5;
                    Object objO6 = ra3Var3.O();
                    if (objO6 == lo8Var) {
                        objO6 = new tw6();
                        ra3Var3.k0(objO6);
                    }
                    tw6 tw6Var = (tw6) objO6;
                    boolean zF3 = ra3Var3.f(qz6VarA);
                    Object objO7 = ra3Var3.O();
                    if (zF3 || objO7 == lo8Var) {
                        objO7 = new fq0(qz6VarA, 12);
                        ra3Var3.k0(objO7);
                    }
                    x83 x83Var2 = (x83) objO7;
                    Object objO8 = ra3Var3.O();
                    if (objO8 == lo8Var) {
                        objO8 = new o8(29, tw6Var);
                        ra3Var3.k0(objO8);
                    }
                    x83 x83Var3 = (x83) objO8;
                    Object objO9 = ra3Var3.O();
                    if (objO9 == lo8Var) {
                        objO9 = new a0(20, tw6Var);
                        ra3Var3.k0(objO9);
                    }
                    n93 n93Var = (n93) objO9;
                    boolean zH3 = ra3Var3.h(dt7Var);
                    Object objO10 = ra3Var3.O();
                    if (zH3 || objO10 == lo8Var) {
                        objO10 = new a51(dt7Var, 4);
                        ra3Var3.k0(objO10);
                    }
                    x83 x83Var4 = (x83) objO10;
                    boolean zH4 = ra3Var3.h(list3) | ra3Var3.h(sl2Var2);
                    Object objO11 = ra3Var3.O();
                    if (zH4 || objO11 == lo8Var) {
                        objO11 = new e5(16, tw6Var, list3, sl2Var2);
                        ra3Var3.k0(objO11);
                    }
                    x83 x83Var5 = (x83) objO11;
                    xy6 xy6Var = bl2.b;
                    ze6VarC.getClass();
                    x83Var2.getClass();
                    x83Var3.getClass();
                    n93Var.getClass();
                    x83Var4.getClass();
                    x83Var5.getClass();
                    Object objO12 = ra3Var3.O();
                    if (objO12 == lo8Var) {
                        objO12 = f79.j(ra3Var3);
                        ra3Var3.k0(objO12);
                    }
                    gr1 gr1Var = (gr1) objO12;
                    dc2 dc2Var = (dc2) ra3Var3.j(ol1.h);
                    oy4 oy4VarN = a5a.n(x83Var2, ra3Var3);
                    oy4 oy4VarN2 = a5a.n(x83Var3, ra3Var3);
                    oy4 oy4VarN3 = a5a.n(n93Var, ra3Var3);
                    oy4 oy4VarN4 = a5a.n(x83Var4, ra3Var3);
                    oy4 oy4VarN5 = a5a.n(x83Var5, ra3Var3);
                    boolean zF4 = ra3Var3.f(ze6VarC) | ra3Var3.f(dc2Var);
                    Object objO13 = ra3Var3.O();
                    if (zF4 || objO13 == lo8Var) {
                        objO13 = new w41(ze6VarC, gr1Var, dc2Var.C(bl2.e), new up0(20, dc2Var, oy4VarN), new rh(oy4VarN2, 17), new vd(oy4VarN3, 2), new rh(oy4VarN4, 18), new rh(oy4VarN5, 19));
                        ze6Var = ze6VarC;
                        ra3Var3.k0(objO13);
                    } else {
                        ze6Var = ze6VarC;
                    }
                    final w41 w41Var2 = (w41) objO13;
                    boolean zF5 = ra3Var3.f(w41Var2) | ra3Var3.h(list3);
                    Object objO14 = ra3Var3.O();
                    if (zF5 || objO14 == lo8Var) {
                        objO14 = new cs(w41Var2, tw6Var, list3, null, 29);
                        ra3Var3.k0(objO14);
                    }
                    f79.c((n93) objO14, ra3Var3, list3);
                    List list4 = (tw6Var.size() == list3.size() && df1.r0(tw6Var).equals(df1.r0(list3))) ? os9.e(tw6Var).c : list3;
                    mo6 mo6Var = sq1.Y.U;
                    String strC = p6a.c(R.string.card_control_dialog_move_up, ra3Var3);
                    String strC2 = p6a.c(R.string.card_control_dialog_move_down, ra3Var3);
                    iu4 iu4Var2 = iu4.b;
                    if (iB <= 1) {
                        ra3Var3.a0(-2127160851);
                        xz2 xz2Var2 = nt6.c;
                        float f = st6.d / 2.0f;
                        xz2Var2.getClass();
                        String str3 = strC2;
                        sl2 sl2Var3 = sl2Var2;
                        lu4 lu4VarE = ln8.e(xz2Var2, new ah7(f, true));
                        boolean zF6 = ra3Var3.f(w41Var2);
                        Object objO15 = ra3Var3.O();
                        if (zF6 || objO15 == lo8Var) {
                            final int i7 = 0;
                            objO15 = new z83() { // from class: el2
                                @Override // defpackage.z83
                                public final Object n(Object obj8) {
                                    int i8 = i7;
                                    mm7 mm7Var2 = mm7.a;
                                    w41 w41Var3 = w41Var2;
                                    switch (i8) {
                                        case 0:
                                            w41Var3.l = (int) (4294967295L & ((tx3) obj8).a);
                                            break;
                                        default:
                                            c64 c64Var = (c64) obj8;
                                            c64Var.getClass();
                                            c64 c64VarM = c64Var.m();
                                            w41Var3.m = Float.intBitsToFloat((int) (4294967295L & (c64VarM != null ? c64VarM.u(c64Var, 0L) : 0L)));
                                            break;
                                    }
                                    return mm7Var2;
                                }
                            };
                            ra3Var3.k0(objO15);
                        }
                        lu4 lu4VarC = ld9.c(lu4VarE, (z83) objO15);
                        lu4VarC.getClass();
                        w41Var2.getClass();
                        lu4 lu4VarD2 = ak9.d(h67.a(lu4VarC, w41Var2, new he(3, w41Var2)), ze6Var);
                        hh1 hh1VarA = gh1.a(i18.c, ro3.h0, ra3Var3, 0);
                        int iHashCode2 = Long.hashCode(ra3Var3.T);
                        qk5 qk5VarL2 = ra3Var3.l();
                        lu4 lu4VarD3 = x29.d(ra3Var3, lu4VarD2);
                        qk1.h.getClass();
                        ra3Var3.e0();
                        if (ra3Var3.S) {
                            ra3Var3.k(e04Var);
                        } else {
                            ra3Var3.n0();
                        }
                        xj1 xj1Var8 = xj1Var3;
                        t58.e(xj1Var8, ra3Var3, hh1VarA);
                        xj1 xj1Var9 = xj1Var;
                        t58.e(xj1Var9, ra3Var3, qk5VarL2);
                        xj1 xj1Var10 = xj1Var2;
                        hi0.r(iHashCode2, ra3Var3, xj1Var10, ra3Var3);
                        t58.e(xj1Var4, ra3Var3, lu4VarD3);
                        nq.a(lq.DYNAMIC_CARDS, null, null, ra3Var3, 6, 6);
                        boolean zF7 = ra3Var3.f(list3);
                        Object objO16 = ra3Var3.O();
                        if (zF7 || objO16 == lo8Var) {
                            objO16 = df1.f0(list3);
                            ra3Var3.k0(objO16);
                        }
                        List list5 = (List) objO16;
                        lu4 lu4VarC2 = nt6.c(iu4Var2, 1.0f);
                        boolean zF8 = ra3Var3.f(w41Var2);
                        Object objO17 = ra3Var3.O();
                        if (zF8 || objO17 == lo8Var) {
                            final int i8 = 1;
                            objO17 = new z83() { // from class: el2
                                @Override // defpackage.z83
                                public final Object n(Object obj8) {
                                    int i9 = i8;
                                    mm7 mm7Var2 = mm7.a;
                                    w41 w41Var3 = w41Var2;
                                    switch (i9) {
                                        case 0:
                                            w41Var3.l = (int) (4294967295L & ((tx3) obj8).a);
                                            break;
                                        default:
                                            c64 c64Var = (c64) obj8;
                                            c64Var.getClass();
                                            c64 c64VarM = c64Var.m();
                                            w41Var3.m = Float.intBitsToFloat((int) (4294967295L & (c64VarM != null ? c64VarM.u(c64Var, 0L) : 0L)));
                                            break;
                                    }
                                    return mm7Var2;
                                }
                            };
                            ra3Var3.k0(objO17);
                        }
                        lu4 lu4VarC3 = hd9.c(lu4VarC2, (z83) objO17);
                        boolean zH5 = ra3Var3.h(list4);
                        Object objO18 = ra3Var3.O();
                        if (zH5 || objO18 == lo8Var) {
                            objO18 = new nu6(2, list4);
                            ra3Var3.k0(objO18);
                        }
                        sn4 sn4Var = (sn4) objO18;
                        w41 w41Var3 = w41Var2;
                        int iHashCode3 = Long.hashCode(ra3Var3.T);
                        qk5 qk5VarL3 = ra3Var3.l();
                        lu4 lu4VarD4 = x29.d(ra3Var3, lu4VarC3);
                        ra3Var3.e0();
                        String str4 = strC;
                        if (ra3Var3.S) {
                            ra3Var3.k(e04Var);
                        } else {
                            ra3Var3.n0();
                        }
                        t58.e(xj1Var8, ra3Var3, sn4Var);
                        t58.e(xj1Var9, ra3Var3, qk5VarL3);
                        hi0.r(iHashCode3, ra3Var3, xj1Var10, ra3Var3);
                        t58.e(xj1Var4, ra3Var3, lu4VarD4);
                        ra3Var3.a0(1950751034);
                        Iterator it3 = list5.iterator();
                        ra3 ra3Var4 = ra3Var3;
                        while (it3.hasNext()) {
                            final long jLongValue = ((Number) it3.next()).longValue();
                            y31 y31Var2 = (y31) map.get(Long.valueOf(jLongValue));
                            if (y31Var2 == null) {
                                list = list4;
                                str2 = str4;
                                q05Var = q05Var3;
                                context2 = context3;
                                w41Var = w41Var3;
                                sl2Var = sl2Var3;
                            } else {
                                final int iIndexOf = list4.indexOf(Long.valueOf(jLongValue));
                                String str5 = "dyn_card_" + jLongValue;
                                ra3Var4.Y(-1025399630, str5);
                                lu4 lu4VarC4 = z99.c(iu4Var2, Long.valueOf(jLongValue));
                                wf5 wf5VarD = ze9.d(16.0f, 16.0f, 16.0f, 0.0f, 8);
                                lu4VarC4.getClass();
                                Object objO19 = ra3Var4.O();
                                if (objO19 == lo8Var) {
                                    objO19 = f79.j(ra3Var4);
                                    ra3Var4.k0(objO19);
                                }
                                gr1 gr1Var2 = (gr1) objO19;
                                Object objO20 = ra3Var4.O();
                                if (objO20 == lo8Var) {
                                    objO20 = j33.g(0.0f, ra3Var4);
                                }
                                fi5 fi5Var = (fi5) objO20;
                                Object objO21 = ra3Var4.O();
                                if (objO21 == lo8Var) {
                                    objO21 = new t04[1];
                                    ra3Var4.k0(objO21);
                                }
                                t04[] t04VarArr = (t04[]) objO21;
                                w41Var = w41Var3;
                                boolean zD = oz3.d(w41Var.i.getValue(), str5);
                                ra3 ra3Var5 = ra3Var4;
                                boolean z2 = zD && ((Boolean) w41Var.j.getValue()).booleanValue();
                                qz6 qz6VarB = wj.b(z2 ? 1.0f : 0.0f, z2 ? bl2.b : bl2.c, "cardLift", ra3Var5, 3072, 20);
                                boolean zF9 = ra3Var5.f(w41Var) | ra3Var5.h(str5);
                                Object objO22 = ra3Var5.O();
                                if (zF9 || objO22 == lo8Var) {
                                    objO22 = new s61(12, w41Var, str5);
                                    ra3Var5.k0(objO22);
                                }
                                f79.a(str5, (z83) objO22, ra3Var5);
                                boolean zF10 = ra3Var5.f(w41Var) | ra3Var5.h(str5) | ra3Var5.h(t04VarArr) | ra3Var5.h(gr1Var2);
                                Object objO23 = ra3Var5.O();
                                if (zF10 || objO23 == lo8Var) {
                                    objO23 = new i4(w41Var, str5, fi5Var, t04VarArr, gr1Var2);
                                    str = str5;
                                    ra3Var5.k0(objO23);
                                } else {
                                    str = str5;
                                }
                                lu4 lu4VarC5 = hd9.c(lu4VarC4, (z83) objO23).c(new s08(zD ? 2.0f : ((Number) qz6VarB.getValue()).floatValue() > 0.0f ? 1.0f : 0.0f));
                                boolean zG = ra3Var5.g(zD) | ra3Var5.f(w41Var);
                                Object objO24 = ra3Var5.O();
                                if (zG || objO24 == lo8Var) {
                                    objO24 = new y41(fi5Var, zD, w41Var);
                                    ra3Var5.k0(objO24);
                                }
                                lu4 lu4VarH = ze9.h(j89.b(lu4VarC5, (z83) objO24), wf5VarD);
                                boolean zF11 = ra3Var5.f(qz6VarB) | ra3Var5.f(mo6Var);
                                Object objO25 = ra3Var5.O();
                                if (zF11 || objO25 == lo8Var) {
                                    objO25 = new s61(13, mo6Var, qz6VarB);
                                    ra3Var5.k0(objO25);
                                }
                                lu4 lu4VarP = nt6.p(nt6.c(j89.b(lu4VarH, (z83) objO25), 1.0f), 3);
                                str2 = str4;
                                sl2Var = sl2Var3;
                                final String str6 = str3;
                                list = list4;
                                boolean zF12 = ra3Var5.f(str2) | ra3Var5.h(sl2Var) | ra3Var5.e(jLongValue) | ra3Var5.d(iIndexOf) | ra3Var5.f(str6) | ra3Var5.h(list);
                                Object objO26 = ra3Var5.O();
                                if (zF12 || objO26 == lo8Var) {
                                    objO26 = new z83() { // from class: fl2
                                        @Override // defpackage.z83
                                        public final Object n(Object obj8) {
                                            zk6 zk6Var = (zk6) obj8;
                                            zk6Var.getClass();
                                            sl2 sl2Var4 = sl2Var;
                                            long j = jLongValue;
                                            us1 us1Var = new us1(str2, new hl2(sl2Var4, j, 1));
                                            int i9 = iIndexOf;
                                            if (i9 <= 0) {
                                                us1Var = null;
                                            }
                                            List listW = bt.w(new us1[]{us1Var, i9 < list.size() - 1 ? new us1(str6, new hl2(sl2Var4, j, 2)) : null});
                                            o34[] o34VarArr = xk6.a;
                                            yk6 yk6Var = mk6.x;
                                            o34 o34Var = xk6.a[31];
                                            yk6Var.getClass();
                                            zk6Var.b(yk6Var, listW);
                                            return mm7.a;
                                        }
                                    };
                                    str3 = str6;
                                    ra3Var5.k0(objO26);
                                } else {
                                    str3 = str6;
                                }
                                byte b = 0;
                                lu4 lu4VarB = pk6.b(lu4VarP, false, (z83) objO26);
                                q05Var = q05Var3;
                                boolean zH6 = ra3Var5.h(q05Var);
                                Object objO27 = ra3Var5.O();
                                if (zH6 || objO27 == lo8Var) {
                                    objO27 = new hn(q05Var, 4, b);
                                    ra3Var5.k0(objO27);
                                }
                                n93 n93Var2 = (n93) objO27;
                                context2 = context3;
                                boolean zH7 = ra3Var5.h(context2) | ra3Var5.h(q05Var) | ra3Var5.h(sl2Var) | ra3Var5.h(y31Var2);
                                Object objO28 = ra3Var5.O();
                                if (zH7 || objO28 == lo8Var) {
                                    objO28 = new jl2(y31Var2, context2, q05Var, sl2Var, 1);
                                    y31Var = y31Var2;
                                    ra3Var5.k0(objO28);
                                } else {
                                    y31Var = y31Var2;
                                }
                                z83 z83Var = (z83) objO28;
                                boolean zF13 = ra3Var5.f(w41Var) | ra3Var5.f(str);
                                Object objO29 = ra3Var5.O();
                                if (zF13 || objO29 == lo8Var) {
                                    objO29 = new up0(21, w41Var, str);
                                    ra3Var5.k0(objO29);
                                }
                                lg9.b(lu4VarB, y31Var, n93Var2, z83Var, (x83) objO29, ra3Var5, y31.c << 3);
                                ra3Var4 = ra3Var5;
                                ra3Var4.p(false);
                            }
                            q05Var3 = q05Var;
                            context3 = context2;
                            str4 = str2;
                            list4 = list;
                            sl2Var3 = sl2Var;
                            w41Var3 = w41Var;
                            it3 = it3;
                            map = map;
                            iu4Var2 = iu4Var2;
                            ra3Var4 = ra3Var4;
                        }
                        context = context3;
                        sl2Var2 = sl2Var3;
                        ra3Var4.p(false);
                        ra3Var4.p(true);
                        iu4Var = iu4Var2;
                        iz8.a.h(iu4Var, ra3Var4, 54);
                        h5a.b(ra3Var4, nt6.e(iu4Var, 22.0f + ((ch2) qz6VarA.getValue()).U));
                        ra3Var4.p(true);
                        ra3Var4.p(false);
                        ra3Var = ra3Var4;
                    } else {
                        iu4Var = iu4Var2;
                        context = context3;
                        ra3Var3.a0(1039909015);
                        lu4 lu4VarO = x79.o(iu4Var, st6.d / 2.0f);
                        wf5 wf5VarD2 = ze9.d(0.0f, 0.0f, 0.0f, 22.0f + ((ch2) qz6VarA.getValue()).U, 7);
                        boolean zH8 = ra3Var3.h(list2) | ra3Var3.d(iB) | ra3Var3.h(q05Var3) | ra3Var3.h(context) | ra3Var3.h(sl2Var2);
                        Object objO30 = ra3Var3.O();
                        if (zH8 || objO30 == lo8Var) {
                            objO30 = new d5(list2, iB, q05Var3, context, sl2Var2);
                            ra3Var3.k0(objO30);
                        }
                        s8a.a(lu4VarO, null, wf5VarD2, null, null, null, false, null, (z83) objO30, ra3Var3, 0, 506);
                        ra3Var3.p(false);
                        ra3Var = ra3Var3;
                    }
                    j21 j21Var = (j21) qz6Var2.getValue();
                    int i9 = j21Var == null ? -1 : ll2.a[j21Var.ordinal()];
                    if (i9 == 2) {
                        i = R.string.gesture_double_tap_title;
                    } else if (i9 == 3) {
                        i = R.string.gesture_long_press_title;
                    } else if (i9 != 4) {
                        i = i9 != 5 ? R.string.gesture_tap_title : R.string.gesture_swipe_right_title;
                    } else {
                        i = R.string.gesture_swipe_left_title;
                    }
                    final int i10 = i;
                    j21 j21Var2 = (j21) qz6Var2.getValue();
                    int i11 = j21Var2 != null ? ll2.a[j21Var2.ordinal()] : -1;
                    if (i11 == 2) {
                        i2 = R.drawable.ic_gesture_test_2;
                    } else if (i11 == 3) {
                        i2 = R.drawable.ic_gesture_test_4;
                    } else if (i11 != 4) {
                        i2 = i11 != 5 ? R.drawable.ic_tap_gesture : R.drawable.ic_swipe_right_2;
                    } else {
                        i2 = R.drawable.ic_swipe_left_2;
                    }
                    final int i12 = i2;
                    if (qz6Var.getValue() != null) {
                        ra3Var.a0(1039994234);
                        Boolean bool = (Boolean) qz6Var.getValue();
                        Boolean boolValueOf = Boolean.valueOf(bool != null ? bool.booleanValue() : true);
                        lu4 lu4VarC6 = nt6.c(nt6.p(iu4Var, 3), 1.0f);
                        boolean zH9 = ra3Var.h(context);
                        Object objO31 = ra3Var.O();
                        if (zH9 || objO31 == lo8Var) {
                            objO31 = new mz(oy4Var, context, 1);
                            ra3Var.k0(objO31);
                        }
                        lu4 lu4VarA = t70.a.a(ld9.c(lu4VarC6, (z83) objO31), ro3.c0);
                        Object objO32 = ra3Var.O();
                        if (objO32 == lo8Var) {
                            objO32 = new sd2(7);
                            ra3Var.k0(objO32);
                        }
                        final qz6 qz6Var4 = this.Z;
                        final sl2 sl2Var4 = sl2Var2;
                        ln4.b(boolValueOf, lu4VarA, (z83) objO32, null, "animatedContent", null, i29.c(-1727054724, new p93() { // from class: cl2
                            @Override // defpackage.p93
                            public final Object s(Object obj8, Object obj9, Object obj10, Object obj11) {
                                int i13;
                                float fH;
                                xj1 xj1Var11 = m7a.Y;
                                xj1 xj1Var12 = m7a.b0;
                                xj1 xj1Var13 = m7a.Z;
                                xj1 xj1Var14 = m7a.a0;
                                boolean zBooleanValue = ((Boolean) obj9).booleanValue();
                                ra3 ra3Var6 = (ra3) obj10;
                                int iIntValue2 = ((Integer) obj11).intValue();
                                ((lk) obj8).getClass();
                                if ((iIntValue2 & 48) == 0) {
                                    iIntValue2 |= ra3Var6.g(zBooleanValue) ? 32 : 16;
                                }
                                if (ra3Var6.R(iIntValue2 & 1, (iIntValue2 & 145) != 144)) {
                                    iu4 iu4Var3 = iu4.b;
                                    sl2 sl2Var5 = sl2Var4;
                                    int i14 = i12;
                                    int i15 = i10;
                                    e04 e04Var2 = u64.M0;
                                    lo8 lo8Var2 = wk1.a;
                                    if (zBooleanValue) {
                                        ra3Var6.a0(-1273884062);
                                        lu4 lu4VarC7 = nt6.c(iu4Var3, 1.0f);
                                        sn4 sn4VarD2 = o70.d(ro3.Z, false);
                                        int iHashCode4 = Long.hashCode(ra3Var6.T);
                                        qk5 qk5VarL4 = ra3Var6.l();
                                        lu4 lu4VarD5 = x29.d(ra3Var6, lu4VarC7);
                                        qk1.h.getClass();
                                        ra3Var6.e0();
                                        if (ra3Var6.S) {
                                            ra3Var6.k(e04Var2);
                                        } else {
                                            ra3Var6.n0();
                                        }
                                        t58.e(xj1Var14, ra3Var6, sn4VarD2);
                                        t58.e(xj1Var13, ra3Var6, qk5VarL4);
                                        hi0.r(iHashCode4, ra3Var6, xj1Var12, ra3Var6);
                                        t58.e(xj1Var11, ra3Var6, lu4VarD5);
                                        lu4 lu4VarR = nt6.r(nt6.p(iu4Var3, 3));
                                        if (((Configuration) ra3Var6.j(id.a)).orientation == 1) {
                                            ra3Var6.a0(282243056);
                                            fH = x79.h(ra3Var6);
                                            i13 = 0;
                                            ra3Var6.p(false);
                                        } else {
                                            i13 = 0;
                                            ra3Var6.a0(282243903);
                                            ra3Var6.p(false);
                                            fH = 0.0f;
                                        }
                                        lu4 lu4VarM = ze9.m(lu4VarR, 16.0f, 0.0f, 16.0f, 20.0f + fH, 2);
                                        f96 f96VarA = e96.a(i18.a, ro3.e0, ra3Var6, i13);
                                        int iHashCode5 = Long.hashCode(ra3Var6.T);
                                        qk5 qk5VarL5 = ra3Var6.l();
                                        lu4 lu4VarD6 = x29.d(ra3Var6, lu4VarM);
                                        ra3Var6.e0();
                                        if (ra3Var6.S) {
                                            ra3Var6.k(e04Var2);
                                        } else {
                                            ra3Var6.n0();
                                        }
                                        t58.e(xj1Var14, ra3Var6, f96VarA);
                                        t58.e(xj1Var13, ra3Var6, qk5VarL5);
                                        hi0.r(iHashCode5, ra3Var6, xj1Var12, ra3Var6);
                                        t58.e(xj1Var11, ra3Var6, lu4VarD6);
                                        qz6 qz6Var5 = qz6Var4;
                                        qz6 qz6VarA2 = wj.a(!((Boolean) qz6Var5.getValue()).booleanValue() ? 30.0f : 8.0f, u2a.e(0.5f, 1500.0f, null, 4), null, ra3Var6, 48, 12);
                                        qz6 qz6VarA3 = wj.a(((Boolean) qz6Var5.getValue()).booleanValue() ? 8.0f : 30.0f, u2a.e(0.5f, 1500.0f, null, 4), null, ra3Var6, 48, 12);
                                        t2a.a(((Boolean) qz6Var5.getValue()).booleanValue(), x79.f(iu4Var3, 0.0f, 0.0f, 2.0f, 7), i29.c(-895339941, new d71(16, sl2Var5, qz6VarA2), ra3Var6), ra3Var6, 3456);
                                        lu4 lu4VarN = x79.n(new k74(1.0f, false));
                                        Integer numValueOf = Integer.valueOf(R.drawable.ic_paint_big);
                                        i07 i07Var = jn4.a;
                                        long j = ((hn4) ra3Var6.j(i07Var)).a.a;
                                        long j2 = ((hn4) ra3Var6.j(i07Var)).a.b;
                                        s86 s86VarC = t86.c(((ch2) qz6VarA3.getValue()).U, 30.0f, 30.0f, ((ch2) qz6VarA3.getValue()).U);
                                        boolean zH10 = ra3Var6.h(sl2Var5);
                                        Object objO33 = ra3Var6.O();
                                        if (zH10 || objO33 == lo8Var2) {
                                            objO33 = new dl2(sl2Var5, 2);
                                            ra3Var6.k0(objO33);
                                        }
                                        z5a.b(lu4VarN, numValueOf, R.string.events_edit_all, j, j2, s86VarC, (x83) objO33, ra3Var6, 0);
                                        lu4 lu4VarM2 = ze9.m(iu4Var3, 16.0f, 0.0f, 0.0f, 0.0f, 14);
                                        String strC3 = p6a.c(i15, ra3Var6);
                                        boolean zH11 = ra3Var6.h(sl2Var5);
                                        Object objO34 = ra3Var6.O();
                                        if (zH11 || objO34 == lo8Var2) {
                                            objO34 = new dl2(sl2Var5, 3);
                                            ra3Var6.k0(objO34);
                                        }
                                        lg9.f(lu4VarM2, i14, strC3, (x83) objO34, ra3Var6, 0);
                                        uq1.s(ra3Var6, true, true, false);
                                    } else {
                                        ra3Var6.a0(-1269968111);
                                        lu4 lu4VarP2 = nt6.p(rv4.a(nt6.c(iu4Var3, 1.0f), null, 3), 3);
                                        hh1 hh1VarA2 = gh1.a(i18.c, ro3.j0, ra3Var6, 48);
                                        int iHashCode6 = Long.hashCode(ra3Var6.T);
                                        qk5 qk5VarL6 = ra3Var6.l();
                                        lu4 lu4VarD7 = x29.d(ra3Var6, lu4VarP2);
                                        qk1.h.getClass();
                                        ra3Var6.e0();
                                        if (ra3Var6.S) {
                                            ra3Var6.k(e04Var2);
                                        } else {
                                            ra3Var6.n0();
                                        }
                                        t58.e(xj1Var14, ra3Var6, hh1VarA2);
                                        t58.e(xj1Var13, ra3Var6, qk5VarL6);
                                        hi0.r(iHashCode6, ra3Var6, xj1Var12, ra3Var6);
                                        t58.e(xj1Var11, ra3Var6, lu4VarD7);
                                        lu4 lu4VarA2 = rv4.a(x79.n(nt6.r(ze9.i(nt6.p(iu4Var3, 3), 16.0f))), null, 3);
                                        Integer numValueOf2 = Integer.valueOf(i14);
                                        boolean zH12 = ra3Var6.h(sl2Var5);
                                        Object objO35 = ra3Var6.O();
                                        if (zH12 || objO35 == lo8Var2) {
                                            objO35 = new dl2(sl2Var5, 4);
                                            ra3Var6.k0(objO35);
                                        }
                                        z5a.a(lu4VarA2, numValueOf2, i15, (x83) objO35, null, ra3Var6, 0, 16);
                                        b7a.a(r48.d(ln8.e(ze9.m(nt6.p(nt6.c(iu4Var3, 1.0f), 3), 16.0f, 0.0f, 16.0f, 20.0f + sd6Var.j, 2), t86.b(20.0f)), ((hn4) ra3Var6.j(jn4.a)).a.H, ej9.a), null, i29.c(1422786796, new g8(9, sl2Var5), ra3Var6), ra3Var6, 3072, 6);
                                        ra3Var6.p(true);
                                        ra3Var6.p(false);
                                    }
                                } else {
                                    ra3Var6.U();
                                }
                                return mm7.a;
                            }
                        }, ra3Var), ra3Var, 1597824, 40);
                        ra3Var.p(false);
                    } else {
                        ra3Var.a0(-2111543919);
                        ra3Var.p(false);
                    }
                    ra3Var.p(true);
                }
                break;
            case 1:
                final p51 p51Var = (p51) cu7Var;
                final qz6 qz6Var5 = (qz6) obj7;
                final qz6 qz6Var6 = (qz6) obj6;
                ra3 ra3Var6 = (ra3) obj2;
                int iIntValue2 = ((Integer) obj3).intValue();
                ((ih1) obj).getClass();
                if (!ra3Var6.R(iIntValue2 & 1, (iIntValue2 & 17) != 16)) {
                    ra3Var6.U();
                } else {
                    final q05 q05Var4 = this.V;
                    boolean zH10 = ra3Var6.h(q05Var4);
                    Object objO33 = ra3Var6.O();
                    if (zH10 || objO33 == lo8Var) {
                        objO33 = new u5(q05Var4, 8);
                        ra3Var6.k0(objO33);
                    }
                    x83 x83Var6 = (x83) objO33;
                    boolean zH11 = ra3Var6.h(p51Var);
                    Object objO34 = ra3Var6.O();
                    if (zH11 || objO34 == lo8Var) {
                        objO34 = new x41(p51Var, 3);
                        ra3Var6.k0(objO34);
                    }
                    k49.a(R.string.main_screen_cards_title, true, x83Var6, (x83) objO34, null, ra3Var6, 48, 32);
                    final qz6 qz6Var7 = this.W;
                    if (qz6Var7.getValue() == null) {
                        ra3Var6.a0(-1091791631);
                        ra3Var6.p(false);
                    } else {
                        ra3Var6.a0(2042965725);
                        List list6 = (List) qz6Var7.getValue();
                        Boolean boolValueOf2 = Boolean.valueOf(list6 != null ? list6.isEmpty() : true);
                        Object objO35 = ra3Var6.O();
                        if (objO35 == lo8Var) {
                            objO35 = new c60(25);
                            ra3Var6.k0(objO35);
                        }
                        final qz6 qz6Var8 = this.X;
                        final qz6 qz6Var9 = this.Y;
                        final qz6 qz6Var10 = this.Z;
                        ln4.b(boolValueOf2, null, (z83) objO35, null, null, null, i29.c(-1884726285, new p93() { // from class: c51
                            @Override // defpackage.p93
                            public final Object s(Object obj8, Object obj9, Object obj10, Object obj11) {
                                boolean zBooleanValue = ((Boolean) obj9).booleanValue();
                                ra3 ra3Var7 = (ra3) obj10;
                                int iIntValue3 = ((Integer) obj11).intValue();
                                ((lk) obj8).getClass();
                                if ((iIntValue3 & 48) == 0) {
                                    iIntValue3 |= ra3Var7.g(zBooleanValue) ? 32 : 16;
                                }
                                if (ra3Var7.R(iIntValue3 & 1, (iIntValue3 & 145) != 144)) {
                                    p51 p51Var2 = p51Var;
                                    if (zBooleanValue) {
                                        ra3Var7.a0(226749466);
                                        r58.f(p51Var2, ra3Var7, 8);
                                        ra3Var7.p(false);
                                    } else {
                                        ra3Var7.a0(226881650);
                                        boolean zBooleanValue2 = ((Boolean) qz6Var8.getValue()).booleanValue();
                                        boolean zBooleanValue3 = ((Boolean) qz6Var9.getValue()).booleanValue();
                                        boolean zBooleanValue4 = ((Boolean) qz6Var10.getValue()).booleanValue();
                                        pg1 pg1Var = (pg1) qz6Var5.getValue();
                                        List list7 = (List) qz6Var6.getValue();
                                        List list8 = (List) qz6Var7.getValue();
                                        if (list8 == null) {
                                            list8 = kr2.U;
                                        }
                                        r58.e(p51Var2, q05Var4, zBooleanValue2, zBooleanValue3, zBooleanValue4, pg1Var, list7, list8, ra3Var7, 8);
                                        ra3Var7.p(false);
                                    }
                                } else {
                                    ra3Var7.U();
                                }
                                return mm7.a;
                            }
                        }, ra3Var6), ra3Var6, 1573248, 58);
                        ra3Var6.p(false);
                    }
                }
                break;
            default:
                bx4 bx4Var = (bx4) cu7Var;
                x83 x83Var7 = (x83) obj7;
                qz6 qz6Var11 = (qz6) obj6;
                ra3 ra3Var7 = (ra3) obj2;
                int iIntValue3 = ((Integer) obj3).intValue();
                ((q74) obj).getClass();
                if (!ra3Var7.R(iIntValue3 & 1, (iIntValue3 & 17) != 16)) {
                    ra3Var7.U();
                } else {
                    List list7 = (List) qz6Var3.getValue();
                    boolean zBooleanValue = ((Boolean) qz6Var2.getValue()).booleanValue();
                    boolean zBooleanValue2 = ((Boolean) qz6Var.getValue()).booleanValue();
                    qz6 qz6Var12 = this.Z;
                    boolean z3 = ((ls6) qz6Var12.getValue()) == ls6.W;
                    q05 q05Var5 = this.V;
                    boolean zH12 = ra3Var7.h(q05Var5);
                    Object objO36 = ra3Var7.O();
                    if (zH12 || objO36 == lo8Var) {
                        objO36 = new ak4(q05Var5, i4);
                        ra3Var7.k0(objO36);
                    }
                    x83 x83Var8 = (x83) objO36;
                    boolean zH13 = ra3Var7.h(bx4Var);
                    Object objO37 = ra3Var7.O();
                    if (zH13 || objO37 == lo8Var) {
                        objO37 = new nw4(bx4Var, i6);
                        ra3Var7.k0(objO37);
                    }
                    z83 z83Var2 = (z83) objO37;
                    boolean zH14 = ra3Var7.h(bx4Var);
                    Object objO38 = ra3Var7.O();
                    if (zH14 || objO38 == lo8Var) {
                        objO38 = new nw4(bx4Var, i5);
                        ra3Var7.k0(objO38);
                    }
                    p09.a(list7, zBooleanValue, zBooleanValue2, z3, x83Var8, z83Var2, (z83) objO38, ((ls6) qz6Var12.getValue()) == ls6.X && !((Boolean) qz6Var11.getValue()).booleanValue(), x83Var7, ra3Var7, 0);
                }
                break;
        }
        return mm7Var;
    }

    public /* synthetic */ kl2(q05 q05Var, sl2 sl2Var, sd6 sd6Var, oy4 oy4Var, Context context, oy4 oy4Var2, oy4 oy4Var3, oy4 oy4Var4) {
        this.V = q05Var;
        this.a0 = sl2Var;
        this.b0 = sd6Var;
        this.W = oy4Var;
        this.c0 = context;
        this.X = oy4Var2;
        this.Y = oy4Var3;
        this.Z = oy4Var4;
    }

    public /* synthetic */ kl2(q05 q05Var, bx4 bx4Var, x83 x83Var, qz6 qz6Var, qz6 qz6Var2, qz6 qz6Var3, qz6 qz6Var4, qz6 qz6Var5) {
        this.V = q05Var;
        this.a0 = bx4Var;
        this.b0 = x83Var;
        this.W = qz6Var;
        this.X = qz6Var2;
        this.Y = qz6Var3;
        this.Z = qz6Var4;
        this.c0 = qz6Var5;
    }
}
