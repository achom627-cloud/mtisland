package defpackage;

import java.util.List;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class br implements n93 {
    public final /* synthetic */ int U = 2;
    public final /* synthetic */ Object V;
    public final /* synthetic */ long W;
    public final /* synthetic */ Object X;
    public final /* synthetic */ Object Y;

    public /* synthetic */ br(qx0 qx0Var, lu4 lu4Var, r43 r43Var, long j, int i) {
        this.X = qx0Var;
        this.V = lu4Var;
        this.Y = r43Var;
        this.W = j;
    }

    @Override // defpackage.n93
    public final Object k(Object obj, Object obj2) {
        int i = this.U;
        mm7 mm7Var = mm7.a;
        Object obj3 = this.Y;
        Object obj4 = this.V;
        Object obj5 = this.X;
        switch (i) {
            case 0:
                ((Integer) obj2).getClass();
                or.d((qx0) obj5, (lu4) obj4, (r43) obj3, this.W, (ra3) obj, hv9.j(393));
                break;
            case 1:
                ((Integer) obj2).getClass();
                x39.c((lu4) obj4, (a01) obj5, this.W, (x25) obj3, (ra3) obj, hv9.j(1));
                break;
            default:
                a01 a01Var = (a01) obj5;
                ht0 ht0Var = (ht0) obj4;
                List list = (List) obj3;
                ra3 ra3Var = (ra3) obj;
                int iIntValue = ((Integer) obj2).intValue();
                if (ra3Var.R(iIntValue & 1, (iIntValue & 3) != 2)) {
                    int iOrdinal = a01Var.a.ordinal();
                    long j = this.W;
                    if (iOrdinal == 8) {
                        ra3Var.a0(1283294141);
                        s69.b(ow9.b(j, d.U), ht0Var.f, a01Var, null, ra3Var, 0, 8);
                        ra3Var.p(false);
                    } else if (iOrdinal == 36) {
                        ra3Var.a0(1127616224);
                        Integer num = a01Var.i;
                        if (num == null) {
                            ra3Var.a0(1127616223);
                            ra3Var.p(false);
                        } else {
                            ra3Var.a0(1127616224);
                            String strC = p6a.c(num.intValue(), ra3Var);
                            f9a.c(ht0Var, false, a01Var, strC, strC, null, null, null, false, ra3Var, 48, 480);
                            ra3Var = ra3Var;
                            ra3Var.p(false);
                        }
                        ra3Var.p(false);
                    } else if (iOrdinal != 37) {
                        ra3Var.a0(1283305905);
                        iv7.c(ht0Var.f, a01Var, list, ra3Var, 0);
                        ra3Var.p(false);
                    } else {
                        ra3Var.a0(1127194748);
                        String strF = po8.f(j);
                        int i2 = 0;
                        for (int i3 = 0; i3 < strF.length(); i3++) {
                            if (strF.charAt(i3) == ':') {
                                i2++;
                            }
                        }
                        f9a.c(ht0Var, false, a01Var, strF, i2 == 2 ? "0:00:00" : "00:00", null, null, null, false, ra3Var, 48, 480);
                        ra3Var.p(false);
                    }
                } else {
                    ra3Var.U();
                }
                break;
        }
        return mm7Var;
    }

    public /* synthetic */ br(a01 a01Var, long j, ht0 ht0Var, List list) {
        this.X = a01Var;
        this.W = j;
        this.V = ht0Var;
        this.Y = list;
    }

    public /* synthetic */ br(lu4 lu4Var, a01 a01Var, long j, x25 x25Var, int i) {
        this.V = lu4Var;
        this.X = a01Var;
        this.W = j;
        this.Y = x25Var;
    }
}
