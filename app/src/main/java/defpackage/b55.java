package defpackage;

import com.pryshedko.mtisland.R;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class b55 implements n93 {
    public final /* synthetic */ int U = 1;
    public final /* synthetic */ List V;
    public final /* synthetic */ z83 W;

    public /* synthetic */ b55(List list, z83 z83Var) {
        this.V = list;
        this.W = z83Var;
    }

    /* JADX WARN: Code duplicated, block: B:45:0x01f6  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r5v4, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r5v5 */
    /* JADX WARN: Type inference failed for: r5v8 */
    @Override // defpackage.n93
    public final Object k(Object obj, Object obj2) {
        lo8 lo8Var;
        boolean z;
        Object obj3;
        ch5 ch5Var;
        ?? r5;
        final int i;
        Object objO;
        Object obj4;
        int i2 = this.U;
        mm7 mm7Var = mm7.a;
        z83 z83Var = this.W;
        List list = this.V;
        switch (i2) {
            case 0:
                ((Integer) obj2).getClass();
                d55.b(list, z83Var, (ra3) obj, hv9.j(391));
                break;
            default:
                xj1 xj1Var = m7a.Y;
                xj1 xj1Var2 = m7a.b0;
                xj1 xj1Var3 = m7a.Z;
                xj1 xj1Var4 = m7a.a0;
                ra3 ra3Var = (ra3) obj;
                int iIntValue = ((Integer) obj2).intValue();
                if (ra3Var.R(iIntValue & 1, (iIntValue & 3) != 2)) {
                    hh1 hh1VarA = gh1.a(i18.c, ro3.h0, ra3Var, 0);
                    int iHashCode = Long.hashCode(ra3Var.T);
                    qk5 qk5VarL = ra3Var.l();
                    iu4 iu4Var = iu4.b;
                    lu4 lu4VarD = x29.d(ra3Var, iu4Var);
                    qk1.h.getClass();
                    ra3Var.e0();
                    boolean z2 = ra3Var.S;
                    e04 e04Var = u64.M0;
                    if (z2) {
                        ra3Var.k(e04Var);
                    } else {
                        ra3Var.n0();
                    }
                    t58.e(xj1Var4, ra3Var, hh1VarA);
                    t58.e(xj1Var3, ra3Var, qk5VarL);
                    hi0.r(iHashCode, ra3Var, xj1Var2, ra3Var);
                    t58.e(xj1Var, ra3Var, lu4VarD);
                    nc7.b(p6a.c(R.string.events_edit_selected, ra3Var), ze9.j(nt6.p(nt6.f(iu4Var, et1.d, Float.NaN), 2), et1.c + 4.0f, 10.0f), ((hn4) ra3Var.j(jn4.a)).a.q, null, 0L, null, null, 0L, new z87(5), 0L, 2, false, 2, 0, et1.a(ra3Var), ra3Var, 0, 24960, 109560);
                    Object objO2 = ra3Var.O();
                    lo8 lo8Var2 = wk1.a;
                    Object obj5 = objO2;
                    if (objO2 == lo8Var2) {
                        vw6 vw6Var = new vw6();
                        for (rv2 rv2Var : sv2.a) {
                            vw6Var.put(rv2Var, Boolean.valueOf(list.contains(rv2Var)));
                        }
                        ra3Var.k0(vw6Var);
                        obj5 = vw6Var;
                    }
                    final vw6 vw6Var2 = (vw6) obj5;
                    lu4 lu4VarC = hi0.c(1.0f, x79.o(iu4Var, st6.d / 2.0f), false);
                    Object objO3 = ra3Var.O();
                    Object obj6 = objO3;
                    if (objO3 == lo8Var2) {
                        wv5 wv5Var = new wv5(18, vw6Var2);
                        ra3Var.k0(wv5Var);
                        obj6 = wv5Var;
                    }
                    s8a.a(lu4VarC, null, null, null, null, null, false, null, (z83) obj6, ra3Var, 805306368, 510);
                    lu4 lu4VarJ = ze9.j(iu4Var, 20.0f, 16.0f);
                    f96 f96VarA = e96.a(i18.a, ro3.e0, ra3Var, 0);
                    int iHashCode2 = Long.hashCode(ra3Var.T);
                    qk5 qk5VarL2 = ra3Var.l();
                    lu4 lu4VarD2 = x29.d(ra3Var, lu4VarJ);
                    qk1.h.getClass();
                    ra3Var.e0();
                    if (ra3Var.S) {
                        ra3Var.k(e04Var);
                    } else {
                        ra3Var.n0();
                    }
                    t58.e(xj1Var4, ra3Var, f96VarA);
                    t58.e(xj1Var3, ra3Var, qk5VarL2);
                    hi0.r(iHashCode2, ra3Var, xj1Var2, ra3Var);
                    t58.e(xj1Var, ra3Var, lu4VarD2);
                    jw6 jw6Var = vw6Var2.X;
                    if (jw6Var == null || !jw6Var.U.isEmpty()) {
                        Object it = jw6Var.iterator();
                        while (true) {
                            if (!((h0) it).hasNext()) {
                                lo8Var = lo8Var2;
                                r5 = 1;
                                i = 0;
                                ra3Var.a0(174216268);
                                Integer numValueOf = Integer.valueOf(R.string.events_disable_all);
                                objO = ra3Var.O();
                                obj4 = objO;
                                if (objO == lo8Var) {
                                    x83 x83Var = new x83() { // from class: xg6
                                        @Override // defpackage.x83
                                        public final Object c() {
                                            int i3 = i;
                                            mm7 mm7Var2 = mm7.a;
                                            vw6 vw6Var3 = vw6Var2;
                                            switch (i3) {
                                                case 0:
                                                    Object it2 = vw6Var3.W.iterator();
                                                    while (((h0) it2).hasNext()) {
                                                        vw6Var3.put((rv2) ((yz6) it2).next(), Boolean.FALSE);
                                                    }
                                                    break;
                                                default:
                                                    Object it3 = vw6Var3.W.iterator();
                                                    while (((h0) it3).hasNext()) {
                                                        vw6Var3.put((rv2) ((yz6) it3).next(), Boolean.TRUE);
                                                    }
                                                    break;
                                            }
                                            return mm7Var2;
                                        }
                                    };
                                    ra3Var.k0(x83Var);
                                    obj4 = x83Var;
                                }
                                ch5Var = new ch5(numValueOf, (x83) obj4);
                                ra3Var.p(false);
                            } else if (!((Boolean) ((yz6) it).next()).booleanValue()) {
                                ra3Var.a0(174461230);
                                Integer numValueOf2 = Integer.valueOf(R.string.events_enable_all);
                                Object objO4 = ra3Var.O();
                                lo8Var = lo8Var2;
                                if (objO4 == lo8Var) {
                                    z = true;
                                    final boolean z3 = true ? 1 : 0;
                                    x83 x83Var2 = new x83() { // from class: xg6
                                        @Override // defpackage.x83
                                        public final Object c() {
                                            int i3 = z3;
                                            mm7 mm7Var2 = mm7.a;
                                            vw6 vw6Var3 = vw6Var2;
                                            switch (i3) {
                                                case 0:
                                                    Object it2 = vw6Var3.W.iterator();
                                                    while (((h0) it2).hasNext()) {
                                                        vw6Var3.put((rv2) ((yz6) it2).next(), Boolean.FALSE);
                                                    }
                                                    break;
                                                default:
                                                    Object it3 = vw6Var3.W.iterator();
                                                    while (((h0) it3).hasNext()) {
                                                        vw6Var3.put((rv2) ((yz6) it3).next(), Boolean.TRUE);
                                                    }
                                                    break;
                                            }
                                            return mm7Var2;
                                        }
                                    };
                                    ra3Var.k0(x83Var2);
                                    obj3 = x83Var2;
                                } else {
                                    z = true;
                                    obj3 = objO4;
                                }
                                ch5Var = new ch5(numValueOf2, (x83) obj3);
                                ra3Var.p(false);
                                r5 = z;
                            }
                        }
                    } else {
                        lo8Var = lo8Var2;
                        r5 = 1;
                        i = 0;
                        ra3Var.a0(174216268);
                        Integer numValueOf3 = Integer.valueOf(R.string.events_disable_all);
                        objO = ra3Var.O();
                        obj4 = objO;
                        if (objO == lo8Var) {
                            x83 x83Var3 = new x83() { // from class: xg6
                                @Override // defpackage.x83
                                public final Object c() {
                                    int i3 = i;
                                    mm7 mm7Var2 = mm7.a;
                                    vw6 vw6Var3 = vw6Var2;
                                    switch (i3) {
                                        case 0:
                                            Object it2 = vw6Var3.W.iterator();
                                            while (((h0) it2).hasNext()) {
                                                vw6Var3.put((rv2) ((yz6) it2).next(), Boolean.FALSE);
                                            }
                                            break;
                                        default:
                                            Object it3 = vw6Var3.W.iterator();
                                            while (((h0) it3).hasNext()) {
                                                vw6Var3.put((rv2) ((yz6) it3).next(), Boolean.TRUE);
                                            }
                                            break;
                                    }
                                    return mm7Var2;
                                }
                            };
                            ra3Var.k0(x83Var3);
                            obj4 = x83Var3;
                        }
                        ch5Var = new ch5(numValueOf3, (x83) obj4);
                        ra3Var.p(false);
                    }
                    boolean zF = ra3Var.f(ch5Var);
                    Object objO5 = ra3Var.O();
                    Object obj7 = objO5;
                    if (zF || objO5 == lo8Var) {
                        e71 e71Var = new e71(ch5Var, 3);
                        ra3Var.k0(e71Var);
                        obj7 = e71Var;
                    }
                    x7a.c((x83) obj7, ze9.m(iu4Var, 0.0f, 0.0f, 16.0f, 0.0f, 11), false, null, null, null, null, i29.c(328512887, new g8(27, ch5Var), ra3Var), ra3Var, 805306368, 508);
                    h5a.b(ra3Var, new k74(1.0f, r5));
                    boolean zF2 = ra3Var.f(z83Var);
                    Object objO6 = ra3Var.O();
                    Object obj8 = objO6;
                    if (zF2 || objO6 == lo8Var) {
                        dh3 dh3Var = new dh3(z83Var, vw6Var2, r5);
                        ra3Var.k0(dh3Var);
                        obj8 = dh3Var;
                    }
                    x7a.a((x83) obj8, null, false, null, null, null, null, null, k49.a, ra3Var, 805306368, 510);
                    ra3Var.p(r5);
                    ra3Var.p(r5);
                } else {
                    ra3Var.U();
                }
                break;
        }
        return mm7Var;
    }

    public /* synthetic */ b55(List list, z83 z83Var, int i) {
        this.V = list;
        this.W = z83Var;
    }
}
