package defpackage;

import java.util.List;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class k20 implements n93 {
    public final /* synthetic */ int U;
    public final /* synthetic */ boolean V;
    public final /* synthetic */ int W;
    public final /* synthetic */ Object X;
    public final /* synthetic */ Object Y;
    public final /* synthetic */ Object Z;
    public final /* synthetic */ Object a0;
    public final /* synthetic */ Object b0;

    public /* synthetic */ k20(int i, List list, List list2, Object obj, Object obj2, boolean z, z83 z83Var, int i2) {
        this.U = 4;
        this.W = i;
        this.X = list;
        this.Y = list2;
        this.Z = obj;
        this.a0 = obj2;
        this.V = z;
        this.b0 = z83Var;
    }

    @Override // defpackage.n93
    public final Object k(Object obj, Object obj2) {
        int i = this.U;
        int i2 = this.W;
        Object obj3 = this.a0;
        Object obj4 = this.Z;
        mm7 mm7Var = mm7.a;
        Object obj5 = this.Y;
        Object obj6 = this.b0;
        Object obj7 = this.X;
        switch (i) {
            case 0:
                ((Integer) obj2).getClass();
                int iJ = hv9.j(i2 | 1);
                j5a.b((or5) obj7, (xg7) obj5, (gr1) obj4, this.V, (oy4) obj3, (ij1) obj6, (ra3) obj, iJ);
                break;
            case 1:
                ((Integer) obj2).getClass();
                int iJ2 = hv9.j(i2 | 1);
                f68.b(this.V, (bg7) obj7, (lu4) obj5, (ha1) obj4, (a37) obj3, (a37) obj6, (ra3) obj, iJ2);
                break;
            case 2:
                ((Integer) obj2).getClass();
                int iJ3 = hv9.j(i2 | 1);
                op1.c((String) obj7, this.V, (lp1) obj5, (lu4) obj4, (o93) obj3, (x83) obj6, (ra3) obj, iJ3);
                break;
            case 3:
                ((Integer) obj2).getClass();
                int iJ4 = hv9.j(i2 | 1);
                lu9.a((lu4) obj7, (rv2) obj5, (Boolean) obj4, this.V, (z83) obj3, (z83) obj6, (ra3) obj, iJ4);
                break;
            case 4:
                ((Integer) obj2).getClass();
                int iJ5 = hv9.j(221569);
                gs9.b(this.W, (List) obj7, (List) obj5, this.Z, this.a0, this.V, (z83) obj6, (ra3) obj, iJ5);
                break;
            default:
                ((Integer) obj2).getClass();
                int iJ6 = hv9.j(i2 | 1);
                ug7.c((or5) obj7, (ij1) obj6, (xg7) obj5, (lu4) obj4, this.V, (n93) obj3, (ra3) obj, iJ6);
                break;
        }
        return mm7Var;
    }

    public /* synthetic */ k20(or5 or5Var, ij1 ij1Var, xg7 xg7Var, lu4 lu4Var, boolean z, n93 n93Var, int i) {
        this.U = 5;
        this.X = or5Var;
        this.b0 = ij1Var;
        this.Y = xg7Var;
        this.Z = lu4Var;
        this.V = z;
        this.a0 = n93Var;
        this.W = i;
    }

    public /* synthetic */ k20(Object obj, Object obj2, Object obj3, boolean z, Object obj4, j93 j93Var, int i, int i2) {
        this.U = i2;
        this.X = obj;
        this.Y = obj2;
        this.Z = obj3;
        this.V = z;
        this.a0 = obj4;
        this.b0 = j93Var;
        this.W = i;
    }

    public /* synthetic */ k20(String str, boolean z, lp1 lp1Var, lu4 lu4Var, o93 o93Var, x83 x83Var, int i) {
        this.U = 2;
        this.X = str;
        this.V = z;
        this.Y = lp1Var;
        this.Z = lu4Var;
        this.a0 = o93Var;
        this.b0 = x83Var;
        this.W = i;
    }

    public /* synthetic */ k20(boolean z, bg7 bg7Var, lu4 lu4Var, ha1 ha1Var, a37 a37Var, a37 a37Var2, int i) {
        this.U = 1;
        this.V = z;
        this.X = bg7Var;
        this.Y = lu4Var;
        this.Z = ha1Var;
        this.a0 = a37Var;
        this.b0 = a37Var2;
        this.W = i;
    }
}
