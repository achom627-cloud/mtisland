package defpackage;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class ug6 implements o93 {
    public final /* synthetic */ int U;
    public final /* synthetic */ int V;
    public final /* synthetic */ Object W;
    public final /* synthetic */ Object X;
    public final /* synthetic */ Object Y;

    public /* synthetic */ ug6(int i, int i2, Object obj, Object obj2, Object obj3) {
        this.U = i2;
        this.V = i;
        this.W = obj;
        this.X = obj2;
        this.Y = obj3;
    }

    @Override // defpackage.o93
    public final Object h(Object obj, Object obj2, Object obj3) {
        int i = this.U;
        mm7 mm7Var = mm7.a;
        lo8 lo8Var = wk1.a;
        Object obj4 = this.Y;
        Object obj5 = this.X;
        Object obj6 = this.W;
        switch (i) {
            case 0:
                qz6 qz6Var = (qz6) obj6;
                oq3 oq3Var = (oq3) obj5;
                wg6 wg6Var = (wg6) obj4;
                ra3 ra3Var = (ra3) obj2;
                int iIntValue = ((Integer) obj3).intValue();
                ((q74) obj).getClass();
                if (!ra3Var.R(iIntValue & 1, (iIntValue & 17) != 16)) {
                    ra3Var.U();
                } else {
                    int i2 = this.V;
                    sq1 sq1Var = i2 == 0 ? sq1.V : i2 == ((List) qz6Var.getValue()).size() - 1 ? sq1.X : sq1.W;
                    lu4 lu4VarM = ze9.m(iu4.b, 0.0f, (sq1Var == sq1.W || sq1Var == sq1.X) ? 2.0f : 0.0f, 0.0f, 0.0f, 13);
                    boolean zH = ra3Var.h(wg6Var) | ra3Var.h(oq3Var);
                    Object objO = ra3Var.O();
                    if (zH || objO == lo8Var) {
                        objO = new qp5(8, wg6Var, oq3Var);
                        ra3Var.k0(objO);
                    }
                    b3a.a(lu4VarM, oq3Var, sq1Var, (z83) objO, ra3Var, 64);
                }
                break;
            default:
                List list = (List) obj6;
                m85 m85Var = (m85) obj5;
                q05 q05Var = (q05) obj4;
                s70 s70Var = (s70) obj;
                ra3 ra3Var2 = (ra3) obj2;
                int iIntValue2 = ((Integer) obj3).intValue();
                s70Var.getClass();
                if ((iIntValue2 & 6) == 0) {
                    iIntValue2 |= ra3Var2.f(s70Var) ? 4 : 2;
                }
                if (!ra3Var2.R(1 & iIntValue2, (iIntValue2 & 19) != 18)) {
                    ra3Var2.U();
                } else {
                    ArrayList arrayList = new ArrayList(ye1.r(list, 10));
                    Iterator it = list.iterator();
                    while (it.hasNext()) {
                        arrayList.add(((tl2) it.next()).a);
                    }
                    boolean zH2 = ra3Var2.h(m85Var);
                    Object objO2 = ra3Var2.O();
                    if (zH2 || objO2 == lo8Var) {
                        objO2 = new s21(m85Var, 22);
                        ra3Var2.k0(objO2);
                    }
                    z83 z83Var = (z83) objO2;
                    boolean zH3 = ra3Var2.h(q05Var);
                    Object objO3 = ra3Var2.O();
                    if (zH3 || objO3 == lo8Var) {
                        objO3 = new ak4(q05Var, 15);
                        ra3Var2.k0(objO3);
                    }
                    cs9.b(this.V, arrayList, z83Var, (x83) objO3, s70Var.a(iu4.b, ro3.c0), ra3Var2, 0);
                }
                break;
        }
        return mm7Var;
    }
}
