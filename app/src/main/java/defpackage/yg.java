package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class yg implements n93 {
    public final /* synthetic */ int U = 1;
    public final /* synthetic */ boolean V;
    public final /* synthetic */ long W;
    public final /* synthetic */ Object X;
    public final /* synthetic */ Object Y;
    public final /* synthetic */ Object Z;

    public /* synthetic */ yg(a01 a01Var, ht0 ht0Var, String str, boolean z, long j) {
        this.X = a01Var;
        this.Y = ht0Var;
        this.Z = str;
        this.V = z;
        this.W = j;
    }

    @Override // defpackage.n93
    public final Object k(Object obj, Object obj2) {
        int i = this.U;
        mm7 mm7Var = mm7.a;
        Object obj3 = this.Z;
        Object obj4 = this.Y;
        Object obj5 = this.X;
        switch (i) {
            case 0:
                yt7 yt7Var = (yt7) obj5;
                lu4 lu4Var = (lu4) obj4;
                u95 u95Var = (u95) obj3;
                ra3 ra3Var = (ra3) obj;
                int iIntValue = ((Integer) obj2).intValue();
                if (!ra3Var.R(iIntValue & 1, (iIntValue & 3) != 2)) {
                    ra3Var.U();
                } else {
                    e39.a(ol1.t.a(yt7Var), i29.c(1260045569, new ah(this.W, this.V, lu4Var, u95Var), ra3Var), ra3Var, 56);
                }
                break;
            default:
                a01 a01Var = (a01) obj5;
                ht0 ht0Var = (ht0) obj4;
                String str = (String) obj3;
                ra3 ra3Var2 = (ra3) obj;
                int iIntValue2 = ((Integer) obj2).intValue();
                if (!ra3Var2.R(iIntValue2 & 1, (iIntValue2 & 3) != 2)) {
                    ra3Var2.U();
                } else {
                    iu0 iu0Var = a01Var.a;
                    if (iu0Var == iu0.I0) {
                        ra3Var2.a0(-840394157);
                        f9a.c(ht0Var, false, a01Var, str, str, null, null, null, false, ra3Var2, 48, 480);
                        ra3Var2.p(false);
                    } else if (!this.V) {
                        iu0 iu0Var2 = iu0.E0;
                        long j = this.W;
                        if (iu0Var != iu0Var2) {
                            ra3Var2.a0(-839950857);
                            s69.b(os9.h(j, ra3Var2), ht0Var.f, a01Var, null, ra3Var2, 0, 8);
                            ra3Var2.p(false);
                        } else {
                            ra3Var2.a0(-840151675);
                            boolean zE = ra3Var2.e(j / 1000);
                            Object objO = ra3Var2.O();
                            if (zE || objO == wk1.a) {
                                objO = po8.f(j);
                                ra3Var2.k0(objO);
                            }
                            f9a.c(ht0Var, false, a01Var, (String) objO, j >= 3600000 ? "0:00:00" : "00:00", null, null, null, false, ra3Var2, 48, 480);
                            ra3Var2.p(false);
                        }
                    } else {
                        ra3Var2.a0(-840288478);
                        w8a.a(ht0Var.f, a01Var, ra3Var2, 0);
                        ra3Var2.p(false);
                    }
                }
                break;
        }
        return mm7Var;
    }

    public /* synthetic */ yg(yt7 yt7Var, long j, boolean z, lu4 lu4Var, u95 u95Var) {
        this.X = yt7Var;
        this.W = j;
        this.V = z;
        this.Y = lu4Var;
        this.Z = u95Var;
    }
}
