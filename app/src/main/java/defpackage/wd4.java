package defpackage;

import java.util.List;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class wd4 implements n93 {
    public final /* synthetic */ int U = 1;
    public final /* synthetic */ int V;
    public final /* synthetic */ int W;
    public final /* synthetic */ int X;
    public final /* synthetic */ int Y;
    public final /* synthetic */ Object Z;
    public final /* synthetic */ Object a0;

    public /* synthetic */ wd4(int i, List list, int i2, int i3, z83 z83Var, int i4) {
        this.V = i;
        this.Z = list;
        this.W = i2;
        this.X = i3;
        this.a0 = z83Var;
        this.Y = i4;
    }

    @Override // defpackage.n93
    public final Object k(Object obj, Object obj2) {
        int i = this.U;
        mm7 mm7Var = mm7.a;
        int i2 = this.Y;
        Object obj3 = this.a0;
        Object obj4 = this.Z;
        switch (i) {
            case 0:
                ((Integer) obj2).intValue();
                int iJ = hv9.j(i2 | 1);
                oaa.a((lu4) obj4, this.V, this.W, this.X, (n04) obj3, (ra3) obj, iJ);
                break;
            default:
                ((Integer) obj2).getClass();
                int iJ2 = hv9.j(i2 | 1);
                p09.f(this.V, (List) obj4, this.W, this.X, (z83) obj3, (ra3) obj, iJ2);
                break;
        }
        return mm7Var;
    }

    public /* synthetic */ wd4(lu4 lu4Var, int i, int i2, int i3, n04 n04Var, int i4) {
        this.Z = lu4Var;
        this.V = i;
        this.W = i2;
        this.X = i3;
        this.a0 = n04Var;
        this.Y = i4;
    }
}
