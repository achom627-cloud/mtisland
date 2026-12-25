package defpackage;

import com.pryshedko.mtisland.R;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class a66 implements n93 {
    public final /* synthetic */ int U = 0;
    public final /* synthetic */ Set V;
    public final /* synthetic */ x83 W;
    public final /* synthetic */ z83 X;

    public /* synthetic */ a66(Set set, x83 x83Var, z83 z83Var) {
        this.V = set;
        this.W = x83Var;
        this.X = z83Var;
    }

    @Override // defpackage.n93
    public final Object k(Object obj, Object obj2) {
        int i = this.U;
        mm7 mm7Var = mm7.a;
        z83 z83Var = this.X;
        x83 x83Var = this.W;
        Set set = this.V;
        switch (i) {
            case 0:
                ra3 ra3Var = (ra3) obj;
                int iIntValue = ((Integer) obj2).intValue();
                if (ra3Var.R(iIntValue & 1, (iIntValue & 3) != 2)) {
                    Object objO = ra3Var.O();
                    ft2<ez> ft2Var = ez.c0;
                    lo8 lo8Var = wk1.a;
                    Object obj3 = objO;
                    if (objO == lo8Var) {
                        vw6 vw6Var = new vw6();
                        for (ez ezVar : ft2Var) {
                            vw6Var.put(ezVar, Boolean.valueOf(set.contains(ezVar)));
                        }
                        ra3Var.k0(vw6Var);
                        obj3 = vw6Var;
                    }
                    vw6 vw6Var2 = (vw6) obj3;
                    hh1 hh1VarA = gh1.a(i18.c, ro3.h0, ra3Var, 0);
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
                    t58.e(xj1Var, ra3Var, hh1VarA);
                    xj1 xj1Var2 = m7a.Z;
                    t58.e(xj1Var2, ra3Var, qk5VarL);
                    Integer numValueOf = Integer.valueOf(iHashCode);
                    xj1 xj1Var3 = m7a.b0;
                    t58.e(xj1Var3, ra3Var, numValueOf);
                    t58.d(ra3Var);
                    xj1 xj1Var4 = m7a.Y;
                    t58.e(xj1Var4, ra3Var, lu4VarD);
                    lu4 lu4VarJ = ze9.j(nt6.p(nt6.f(iu4Var, et1.d, Float.NaN), 2), et1.c + 4.0f, 10.0f);
                    String strC = p6a.c(R.string.backup_restore_dialog_title, ra3Var);
                    i07 i07Var = jn4.a;
                    nc7.b(strC, lu4VarJ, ((hn4) ra3Var.j(i07Var)).a.q, null, 0L, null, null, 0L, new z87(5), 0L, 2, false, 2, 0, ((hn4) ra3Var.j(i07Var)).b.f, ra3Var, 0, 24960, 109560);
                    k74 k74Var = new k74(1.0f, false);
                    boolean zH = ra3Var.h(ft2Var) | ra3Var.h(set);
                    Object objO2 = ra3Var.O();
                    if (zH || objO2 == lo8Var) {
                        objO2 = new u45(3, ft2Var, set, vw6Var2);
                        ra3Var.k0(objO2);
                    }
                    s8a.a(k74Var, null, null, null, null, null, false, null, (z83) objO2, ra3Var, 0, 510);
                    lu4 lu4VarJ2 = ze9.j(iu4Var, 20.0f, 16.0f);
                    f96 f96VarA = e96.a(i18.a, ro3.e0, ra3Var, 0);
                    int iHashCode2 = Long.hashCode(ra3Var.T);
                    qk5 qk5VarL2 = ra3Var.l();
                    lu4 lu4VarD2 = x29.d(ra3Var, lu4VarJ2);
                    ra3Var.e0();
                    if (ra3Var.S) {
                        ra3Var.k(e04Var);
                    } else {
                        ra3Var.n0();
                    }
                    t58.e(xj1Var, ra3Var, f96VarA);
                    t58.e(xj1Var2, ra3Var, qk5VarL2);
                    hi0.r(iHashCode2, ra3Var, xj1Var3, ra3Var);
                    t58.e(xj1Var4, ra3Var, lu4VarD2);
                    boolean zF = ra3Var.f(x83Var);
                    Object objO3 = ra3Var.O();
                    if (zF || objO3 == lo8Var) {
                        objO3 = new f55(14, x83Var);
                        ra3Var.k0(objO3);
                    }
                    x7a.c((x83) objO3, ze9.m(iu4Var, 0.0f, 0.0f, 16.0f, 0.0f, 11), false, null, null, null, null, b49.a, ra3Var, 805306368, 508);
                    h5a.b(ra3Var, new k74(1.0f, true));
                    LinkedHashMap linkedHashMap = new LinkedHashMap();
                    Object it = vw6Var2.V.iterator();
                    while (((h0) it).hasNext()) {
                        Map.Entry entry = (Map.Entry) ((yz6) it).next();
                        if (((Boolean) entry.getValue()).booleanValue()) {
                            linkedHashMap.put(entry.getKey(), entry.getValue());
                        }
                    }
                    Set setKeySet = linkedHashMap.keySet();
                    boolean zF2 = ra3Var.f(z83Var) | ra3Var.h(setKeySet);
                    Object objO4 = ra3Var.O();
                    if (zF2 || objO4 == lo8Var) {
                        objO4 = new ga5(7, z83Var, setKeySet);
                        ra3Var.k0(objO4);
                    }
                    x7a.a((x83) objO4, null, !setKeySet.isEmpty(), null, null, null, null, null, b49.b, ra3Var, 805306368, 506);
                    ra3Var.p(true);
                    ra3Var.p(true);
                } else {
                    ra3Var.U();
                }
                break;
            default:
                ((Integer) obj2).getClass();
                dy9.a(set, x83Var, z83Var, (ra3) obj, hv9.j(1));
                break;
        }
        return mm7Var;
    }

    public /* synthetic */ a66(Set set, x83 x83Var, z83 z83Var, int i) {
        this.V = set;
        this.W = x83Var;
        this.X = z83Var;
    }
}
