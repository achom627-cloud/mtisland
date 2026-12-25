package defpackage;

import java.util.List;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class dn6 implements n93 {
    public final /* synthetic */ int U = 2;
    public final /* synthetic */ Object V;
    public final /* synthetic */ int W;
    public final /* synthetic */ int X;
    public final /* synthetic */ Object Y;

    public /* synthetic */ dn6(int i, int i2, x83 x83Var, String str) {
        this.W = i;
        this.V = str;
        this.Y = x83Var;
        this.X = i2;
    }

    @Override // defpackage.n93
    public final Object k(Object obj, Object obj2) {
        int i = this.U;
        mm7 mm7Var = mm7.a;
        int i2 = this.X;
        Object obj3 = this.Y;
        Object obj4 = this.V;
        int i3 = this.W;
        switch (i) {
            case 0:
                ((Integer) obj2).intValue();
                m2a.c((lu4) obj4, i3, (dx2) obj3, (ra3) obj, hv9.j(i2 | 1));
                break;
            case 1:
                ((Integer) obj2).getClass();
                at9.a((lu4) obj4, (n93) obj3, (ra3) obj, hv9.j(i3 | 1), i2);
                break;
            case 2:
                ((Integer) obj2).getClass();
                int iJ = hv9.j(i2 | 1);
                yg7.d(i3, iJ, (x83) obj3, (ra3) obj, (String) obj4);
                break;
            default:
                ((Integer) obj2).intValue();
                k58.e(i3, (x83) obj4, (List) obj3, (ra3) obj, hv9.j(i2 | 1));
                break;
        }
        return mm7Var;
    }

    public /* synthetic */ dn6(int i, x83 x83Var, List list, int i2) {
        this.W = i;
        this.V = x83Var;
        this.Y = list;
        this.X = i2;
    }

    public /* synthetic */ dn6(lu4 lu4Var, int i, dx2 dx2Var, int i2) {
        this.V = lu4Var;
        this.W = i;
        this.Y = dx2Var;
        this.X = i2;
    }

    public /* synthetic */ dn6(lu4 lu4Var, n93 n93Var, int i, int i2) {
        this.V = lu4Var;
        this.Y = n93Var;
        this.W = i;
        this.X = i2;
    }
}
