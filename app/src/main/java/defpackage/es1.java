package defpackage;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class es1 implements p93 {
    public final /* synthetic */ int U;
    public final /* synthetic */ Object V;
    public final /* synthetic */ Object W;
    public final /* synthetic */ Object X;

    public /* synthetic */ es1(int i, Object obj, Object obj2, Object obj3) {
        this.U = i;
        this.V = obj;
        this.W = obj2;
        this.X = obj3;
    }

    @Override // defpackage.p93
    public final Object s(Object obj, Object obj2, Object obj3, Object obj4) {
        int i = this.U;
        mm7 mm7Var = mm7.a;
        iu4 iu4Var = iu4.b;
        Object obj5 = this.X;
        Object obj6 = this.W;
        Object obj7 = this.V;
        switch (i) {
            case 0:
                jq3 jq3Var = (jq3) obj7;
                z83 z83Var = (z83) obj6;
                dm1 dm1Var = (dm1) obj5;
                List list = (List) obj2;
                ra3 ra3Var = (ra3) obj3;
                int iIntValue = ((Integer) obj4).intValue();
                ((lk) obj).getClass();
                list.getClass();
                if ((iIntValue & 48) == 0) {
                    iIntValue |= (iIntValue & 64) == 0 ? ra3Var.f(list) : ra3Var.h(list) ? 32 : 16;
                }
                if (!ra3Var.R(iIntValue & 1, (iIntValue & 145) != 144)) {
                    ra3Var.U();
                } else {
                    int i2 = iIntValue & 112;
                    boolean z = i2 == 32 || ((iIntValue & 64) != 0 && ra3Var.f(list));
                    Object objO = ra3Var.O();
                    lo8 lo8Var = wk1.a;
                    Object obj8 = objO;
                    if (z || objO == lo8Var) {
                        ArrayList arrayList = new ArrayList(ye1.r(list, 10));
                        Iterator it = list.iterator();
                        while (it.hasNext()) {
                            arrayList.add(h79.d((jq3) it.next()));
                        }
                        ra3Var.k0(arrayList);
                        obj8 = arrayList;
                    }
                    List list2 = (List) obj8;
                    lu4 lu4VarC = nt6.c(ze9.l(iu4Var, 16.0f, 14.0f, 16.0f, 0.0f), 1.0f);
                    int i3 = st6.a;
                    lu4 lu4VarE = nt6.e(lu4VarC, 72.0f);
                    int iIndexOf = list.indexOf(jq3Var);
                    if (iIndexOf < 0) {
                        iIndexOf = 0;
                    }
                    ra4 ra4VarC = s7a.c(0, ra3Var, true);
                    boolean zF = ra3Var.f(z83Var) | (i2 == 32 || ((iIntValue & 64) != 0 && ra3Var.h(list))) | ra3Var.h(dm1Var);
                    Object objO2 = ra3Var.O();
                    if (zF || objO2 == lo8Var) {
                        objO2 = new ni(12, list, z83Var, dm1Var);
                        ra3Var.k0(objO2);
                    }
                    gt9.b(lu4VarE, list2, iIndexOf, ra4VarC, false, false, false, (z83) objO2, ra3Var, 0, 112);
                }
                break;
            default:
                vd6 vd6Var = (vd6) obj7;
                yv5 yv5Var = (yv5) obj6;
                q05 q05Var = (q05) obj5;
                int iIntValue2 = ((Integer) obj2).intValue();
                ra3 ra3Var2 = (ra3) obj3;
                int iIntValue3 = ((Integer) obj4).intValue();
                ((lk) obj).getClass();
                if ((iIntValue3 & 48) == 0) {
                    iIntValue3 |= ra3Var2.d(iIntValue2) ? 32 : 16;
                }
                if (!ra3Var2.R(iIntValue3 & 1, (iIntValue3 & 145) != 144)) {
                    ra3Var2.U();
                } else {
                    lu4 lu4VarM = ze9.m(nt6.c(iu4Var, 1.0f), 0.0f, 0.0f, 0.0f, 22.0f, 7);
                    hh1 hh1VarA = gh1.a(i18.c, ro3.h0, ra3Var2, 0);
                    int iHashCode = Long.hashCode(ra3Var2.T);
                    qk5 qk5VarL = ra3Var2.l();
                    lu4 lu4VarD = x29.d(ra3Var2, lu4VarM);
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
                    if (iIntValue2 == 1) {
                        ra3Var2.a0(344684759);
                        gs9.e(vd6Var, yv5Var, ra3Var2, 582);
                        ra3Var2.p(false);
                    } else if (iIntValue2 != 2) {
                        ra3Var2.a0(344691147);
                        gs9.c(vd6Var, yv5Var, q05Var, ra3Var2, 582);
                        ra3Var2.p(false);
                    } else {
                        ra3Var2.a0(344687786);
                        gs9.d(vd6Var, yv5Var, q05Var, ra3Var2, 582);
                        ra3Var2.p(false);
                    }
                    ra3Var2.p(true);
                }
                break;
        }
        return mm7Var;
    }
}
