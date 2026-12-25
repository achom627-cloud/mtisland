package defpackage;

import java.util.List;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class qd implements n93 {
    public final /* synthetic */ int U;
    public final /* synthetic */ long V;
    public final /* synthetic */ Object W;
    public final /* synthetic */ Object X;

    public /* synthetic */ qd(long j, ij1 ij1Var, ij1 ij1Var2, int i) {
        this.U = 7;
        this.V = j;
        this.W = ij1Var;
        this.X = ij1Var2;
    }

    @Override // defpackage.n93
    public final Object k(Object obj, Object obj2) {
        int i = this.U;
        int i2 = 7;
        mm7 mm7Var = mm7.a;
        Object obj3 = this.X;
        Object obj4 = this.W;
        switch (i) {
            case 0:
                ((Integer) obj2).getClass();
                td.a((u95) obj4, (lu4) obj3, this.V, (ra3) obj, hv9.j(1));
                break;
            case 1:
                wf5 wf5Var = (wf5) obj4;
                o93 o93Var = (o93) obj3;
                ra3 ra3Var = (ra3) obj;
                int iIntValue = ((Integer) obj2).intValue();
                if (!ra3Var.R(iIntValue & 1, (iIntValue & 3) != 2)) {
                    ra3Var.U();
                } else {
                    ys9.a(this.V, ((hn4) ra3Var.j(jn4.a)).b.m, i29.c(417635459, new ud0(26, wf5Var, o93Var), ra3Var), ra3Var, 384);
                }
                break;
            case 2:
                ((Integer) obj2).getClass();
                ze9.a((v94) obj4, (lu4) obj3, this.V, (ra3) obj, hv9.j(1));
                break;
            case 3:
                hd7 hd7Var = (hd7) obj4;
                ij1 ij1Var = (ij1) obj3;
                ra3 ra3Var2 = (ra3) obj;
                int iIntValue2 = ((Integer) obj2).intValue();
                if (!ra3Var2.R(iIntValue2 & 1, (iIntValue2 & 3) != 2)) {
                    ra3Var2.U();
                } else {
                    ys9.a(this.V, hd7Var, i29.c(-1767363041, new g60(ij1Var, i2), ra3Var2), ra3Var2, 384);
                }
                break;
            case 4:
                ((Integer) obj2).getClass();
                wa9.a((lu4) obj3, this.V, (List) obj4, (ra3) obj, hv9.j(7));
                break;
            case 5:
                ((Integer) obj2).getClass();
                nh5.c((List) obj4, this.V, (ij1) obj3, (ra3) obj, hv9.j(385));
                break;
            case 6:
                hd7 hd7Var2 = (hd7) obj4;
                n93 n93Var = (n93) obj3;
                ra3 ra3Var3 = (ra3) obj;
                int iIntValue3 = ((Integer) obj2).intValue();
                if (!ra3Var3.R(iIntValue3 & 1, (iIntValue3 & 3) != 2)) {
                    ra3Var3.U();
                } else {
                    m9a.c(this.V, hd7Var2, n93Var, ra3Var3, 0);
                }
                break;
            default:
                ((Integer) obj2).getClass();
                cba.a(this.V, (ij1) obj4, (ij1) obj3, (ra3) obj, hv9.j(433));
                break;
        }
        return mm7Var;
    }

    public /* synthetic */ qd(long j, Object obj, j93 j93Var, int i) {
        this.U = i;
        this.V = j;
        this.W = obj;
        this.X = j93Var;
    }

    public /* synthetic */ qd(lu4 lu4Var, long j, List list, int i) {
        this.U = 4;
        this.X = lu4Var;
        this.V = j;
        this.W = list;
    }

    public /* synthetic */ qd(Object obj, lu4 lu4Var, long j, int i, int i2) {
        this.U = i2;
        this.W = obj;
        this.X = lu4Var;
        this.V = j;
    }

    public /* synthetic */ qd(List list, long j, ij1 ij1Var, int i) {
        this.U = 5;
        this.W = list;
        this.V = j;
        this.X = ij1Var;
    }
}
