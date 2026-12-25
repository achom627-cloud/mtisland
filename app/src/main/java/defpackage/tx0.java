package defpackage;

import com.pryshedko.mtisland.R;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class tx0 implements o93 {
    public final /* synthetic */ int U;
    public final /* synthetic */ q05 V;

    public /* synthetic */ tx0(q05 q05Var, int i) {
        this.U = i;
        this.V = q05Var;
    }

    @Override // defpackage.o93
    public final Object h(Object obj, Object obj2, Object obj3) {
        int i = this.U;
        lo8 lo8Var = wk1.a;
        iu4 iu4Var = iu4.b;
        mm7 mm7Var = mm7.a;
        q05 q05Var = this.V;
        switch (i) {
            case 0:
                ra3 ra3Var = (ra3) obj2;
                int iIntValue = ((Integer) obj3).intValue();
                ((q74) obj).getClass();
                if (!ra3Var.R(iIntValue & 1, (iIntValue & 17) != 16)) {
                    ra3Var.U();
                } else {
                    lu4 lu4VarM = ze9.m(nt6.p(nt6.c(iu4Var, 1.0f), 3), 0.0f, 22.0f, 0.0f, 0.0f, 13);
                    boolean zH = ra3Var.h(q05Var);
                    Object objO = ra3Var.O();
                    if (zH || objO == lo8Var) {
                        objO = new u5(q05Var, 3);
                        ra3Var.k0(objO);
                    }
                    oz3.a(lu4VarM, R.string.profile_settings_title, (x83) objO, ra3Var, 3072);
                }
                break;
            case 1:
                s70 s70Var = (s70) obj;
                ra3 ra3Var2 = (ra3) obj2;
                int iIntValue2 = ((Integer) obj3).intValue();
                s70Var.getClass();
                if ((iIntValue2 & 6) == 0) {
                    iIntValue2 |= ra3Var2.f(s70Var) ? 4 : 2;
                }
                if (!ra3Var2.R(iIntValue2 & 1, (iIntValue2 & 19) != 18)) {
                    ra3Var2.U();
                } else {
                    lu4 lu4VarG = x79.g(s70Var.a(iu4Var, ro3.c0));
                    boolean zH2 = ra3Var2.h(q05Var);
                    Object objO2 = ra3Var2.O();
                    if (zH2 || objO2 == lo8Var) {
                        objO2 = new u5(q05Var, 11);
                        ra3Var2.k0(objO2);
                    }
                    cl8.c(lu4VarG, (x83) objO2, ra3Var2, 0);
                }
                break;
            case 2:
                ((Integer) obj3).getClass();
                ((uz4) obj).getClass();
                cn7.e(null, q05Var, (ra3) obj2, 0);
                break;
            case 3:
                ((Integer) obj3).getClass();
                ((uz4) obj).getClass();
                f7a.e(q05Var, null, (ra3) obj2, 0);
                break;
            case 4:
                ((Integer) obj3).getClass();
                ((uz4) obj).getClass();
                d19.b(null, q05Var, (ra3) obj2, 0);
                break;
            case 5:
                ((Integer) obj3).getClass();
                ((uz4) obj).getClass();
                t4a.a(null, q05Var, (ra3) obj2, 0);
                break;
            case 6:
                ((Integer) obj3).getClass();
                ((uz4) obj).getClass();
                l89.a(null, q05Var, (ra3) obj2, 0);
                break;
            case 7:
                ((Integer) obj3).getClass();
                ((uz4) obj).getClass();
                wg9.a(null, q05Var, (ra3) obj2, 0);
                break;
            case 8:
                ((Integer) obj3).getClass();
                ((uz4) obj).getClass();
                zh9.a(null, q05Var, (ra3) obj2, 0);
                break;
            case 9:
                ((Integer) obj3).getClass();
                ((uz4) obj).getClass();
                n2a.a(null, q05Var, (ra3) obj2, 0);
                break;
            case 10:
                ((Integer) obj3).intValue();
                ((uz4) obj).getClass();
                w48.f(q05Var, (ra3) obj2, 0);
                break;
            default:
                s70 s70Var2 = (s70) obj;
                ra3 ra3Var3 = (ra3) obj2;
                int iIntValue3 = ((Integer) obj3).intValue();
                s70Var2.getClass();
                if ((iIntValue3 & 6) == 0) {
                    iIntValue3 |= ra3Var3.f(s70Var2) ? 4 : 2;
                }
                if (!ra3Var3.R(iIntValue3 & 1, (iIntValue3 & 19) != 18)) {
                    ra3Var3.U();
                } else {
                    lu4 lu4VarG2 = x79.g(s70Var2.a(iu4Var, ro3.c0));
                    boolean zH3 = ra3Var3.h(q05Var);
                    Object objO3 = ra3Var3.O();
                    if (zH3 || objO3 == lo8Var) {
                        objO3 = new ak4(q05Var, 13);
                        ra3Var3.k0(objO3);
                    }
                    cl8.c(lu4VarG2, (x83) objO3, ra3Var3, 0);
                }
                break;
        }
        return mm7Var;
    }
}
