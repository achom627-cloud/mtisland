package defpackage;

import com.pryshedko.mtisland.service.GlobalActionBarService;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class xd3 implements n93 {
    public final /* synthetic */ int U;
    public final /* synthetic */ GlobalActionBarService V;

    public /* synthetic */ xd3(GlobalActionBarService globalActionBarService, int i) {
        this.U = i;
        this.V = globalActionBarService;
    }

    @Override // defpackage.n93
    public final Object k(Object obj, Object obj2) {
        int i = this.U;
        lo8 lo8Var = wk1.a;
        mm7 mm7Var = mm7.a;
        GlobalActionBarService globalActionBarService = this.V;
        switch (i) {
            case 0:
                ra3 ra3Var = (ra3) obj;
                int iIntValue = ((Integer) obj2).intValue();
                int i2 = GlobalActionBarService.C0;
                if (!ra3Var.R(iIntValue & 1, (iIntValue & 3) != 2)) {
                    ra3Var.U();
                } else {
                    dv9.a(globalActionBarService.c(), globalActionBarService.f(), ra3Var, 72);
                }
                break;
            case 1:
                ra3 ra3Var2 = (ra3) obj;
                int iIntValue2 = ((Integer) obj2).intValue();
                int i3 = GlobalActionBarService.C0;
                if (!ra3Var2.R(iIntValue2 & 1, (iIntValue2 & 3) != 2)) {
                    ra3Var2.U();
                } else {
                    boolean zH = ra3Var2.h(globalActionBarService);
                    Object objO = ra3Var2.O();
                    if (zH || objO == lo8Var) {
                        objO = new ae3(globalActionBarService, 2);
                        ra3Var2.k0(objO);
                    }
                    pv9.a((x83) objO, ra3Var2, 0);
                }
                break;
            case 2:
                ra3 ra3Var3 = (ra3) obj;
                int iIntValue3 = ((Integer) obj2).intValue();
                int i4 = GlobalActionBarService.C0;
                if (!ra3Var3.R(iIntValue3 & 1, (iIntValue3 & 3) != 2)) {
                    ra3Var3.U();
                } else {
                    e2a.b((pg1) a5a.c(globalActionBarService.f().M, ra3Var3).getValue(), ((Number) a5a.c(globalActionBarService.f().K, ra3Var3).getValue()).intValue(), globalActionBarService.f(), globalActionBarService.c(), ra3Var3, 4608);
                }
                break;
            case 3:
                ra3 ra3Var4 = (ra3) obj;
                int iIntValue4 = ((Integer) obj2).intValue();
                int i5 = GlobalActionBarService.C0;
                if (!ra3Var4.R(iIntValue4 & 1, (iIntValue4 & 3) != 2)) {
                    ra3Var4.U();
                } else {
                    qx0 qx0VarF = globalActionBarService.f();
                    boolean zH2 = ra3Var4.h(globalActionBarService);
                    Object objO2 = ra3Var4.O();
                    if (zH2 || objO2 == lo8Var) {
                        objO2 = new ip1(15, globalActionBarService);
                        ra3Var4.k0(objO2);
                    }
                    dh7.a(qx0VarF, (z83) objO2, ra3Var4, 8);
                }
                break;
            case 4:
                ra3 ra3Var5 = (ra3) obj;
                int iIntValue5 = ((Integer) obj2).intValue();
                int i6 = GlobalActionBarService.C0;
                if (!ra3Var5.R(iIntValue5 & 1, (iIntValue5 & 3) != 2)) {
                    ra3Var5.U();
                } else {
                    vd6 vd6Var = (vd6) a5a.c(globalActionBarService.f().o, ra3Var5).getValue();
                    if (vd6Var != null) {
                        ra3Var5.a0(-1766242837);
                        dv9.c(null, vd6Var, false, false, false, ra3Var5, 24640, 13);
                    } else {
                        ra3Var5.a0(1081107446);
                    }
                    ra3Var5.p(false);
                }
                break;
            case 5:
                ra3 ra3Var6 = (ra3) obj;
                int iIntValue6 = ((Integer) obj2).intValue();
                int i7 = GlobalActionBarService.C0;
                if (!ra3Var6.R(iIntValue6 & 1, (iIntValue6 & 3) != 2)) {
                    ra3Var6.U();
                } else {
                    a58.a(globalActionBarService.c(), globalActionBarService.f(), ra3Var6, 72);
                }
                break;
            case 6:
                ra3 ra3Var7 = (ra3) obj;
                int iIntValue7 = ((Integer) obj2).intValue();
                int i8 = GlobalActionBarService.C0;
                if (!ra3Var7.R(iIntValue7 & 1, (iIntValue7 & 3) != 2)) {
                    ra3Var7.U();
                } else {
                    l69.b(globalActionBarService.c(), globalActionBarService.f(), ra3Var7, 72);
                }
                break;
            default:
                ra3 ra3Var8 = (ra3) obj;
                int iIntValue8 = ((Integer) obj2).intValue();
                int i9 = GlobalActionBarService.C0;
                if (!ra3Var8.R(iIntValue8 & 1, (iIntValue8 & 3) != 2)) {
                    ra3Var8.U();
                } else {
                    oy4 oy4VarC = a5a.c(globalActionBarService.f().M, ra3Var8);
                    oy4 oy4VarC2 = a5a.c(globalActionBarService.f().K, ra3Var8);
                    pg1 pg1Var = (pg1) oy4VarC.getValue();
                    int iIntValue9 = ((Number) oy4VarC2.getValue()).intValue();
                    qx0 qx0VarF2 = globalActionBarService.f();
                    ed0 ed0VarC = globalActionBarService.c();
                    boolean zH3 = ra3Var8.h(globalActionBarService);
                    Object objO3 = ra3Var8.O();
                    if (zH3 || objO3 == lo8Var) {
                        objO3 = new ae3(globalActionBarService, 1);
                        ra3Var8.k0(objO3);
                    }
                    e2a.c(pg1Var, iIntValue9, qx0VarF2, ed0VarC, (x83) objO3, ra3Var8, 4608);
                }
                break;
        }
        return mm7Var;
    }
}
