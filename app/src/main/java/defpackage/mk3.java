package defpackage;

import java.util.List;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class mk3 implements n93 {
    public final /* synthetic */ int U = 2;
    public final /* synthetic */ j93 V;
    public final /* synthetic */ lu4 W;
    public final /* synthetic */ boolean X;
    public final /* synthetic */ int Y;
    public final /* synthetic */ Object Z;
    public final /* synthetic */ Object a0;

    public /* synthetic */ mk3(x83 x83Var, lu4 lu4Var, boolean z, mo6 mo6Var, lq3 lq3Var, int i) {
        this.V = x83Var;
        this.W = lu4Var;
        this.X = z;
        this.Z = mo6Var;
        this.a0 = lq3Var;
        this.Y = i;
    }

    @Override // defpackage.n93
    public final Object k(Object obj, Object obj2) {
        int i = this.U;
        int i2 = this.Y;
        mm7 mm7Var = mm7.a;
        j93 j93Var = this.V;
        Object obj3 = this.Z;
        Object obj4 = this.a0;
        switch (i) {
            case 0:
                ((Integer) obj2).getClass();
                int iJ = hv9.j(i2 | 1);
                rk3.a((uk3) obj3, (List) obj4, this.X, (x83) j93Var, this.W, (ra3) obj, iJ);
                break;
            case 1:
                ((Integer) obj2).getClass();
                int iJ2 = hv9.j(i2 | 1);
                r4a.d((x83) j93Var, this.W, this.X, (mo6) obj3, (lq3) obj4, (ra3) obj, iJ2);
                break;
            default:
                ((Integer) obj2).getClass();
                int iJ3 = hv9.j(1);
                ie6.d(this.W, this.Y, (List) obj4, (List) obj3, this.X, (z83) j93Var, (ra3) obj, iJ3);
                break;
        }
        return mm7Var;
    }

    public /* synthetic */ mk3(uk3 uk3Var, List list, boolean z, x83 x83Var, lu4 lu4Var, int i) {
        this.Z = uk3Var;
        this.a0 = list;
        this.X = z;
        this.V = x83Var;
        this.W = lu4Var;
        this.Y = i;
    }

    public /* synthetic */ mk3(lu4 lu4Var, int i, List list, List list2, boolean z, z83 z83Var, int i2) {
        this.W = lu4Var;
        this.Y = i;
        this.a0 = list;
        this.Z = list2;
        this.X = z;
        this.V = z83Var;
    }
}
