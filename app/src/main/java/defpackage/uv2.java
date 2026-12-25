package defpackage;

import java.util.List;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class uv2 implements n93 {
    public final /* synthetic */ int U;
    public final /* synthetic */ boolean V;
    public final /* synthetic */ int W;
    public final /* synthetic */ int X;
    public final /* synthetic */ Object Y;
    public final /* synthetic */ Object Z;
    public final /* synthetic */ Object a0;
    public final /* synthetic */ Object b0;
    public final /* synthetic */ Object c0;

    public /* synthetic */ uv2(hs4 hs4Var, boolean z, a01 a01Var, a01 a01Var2, ht0 ht0Var, Integer num, int i, int i2) {
        this.U = 0;
        this.Y = hs4Var;
        this.V = z;
        this.Z = a01Var;
        this.a0 = a01Var2;
        this.b0 = ht0Var;
        this.c0 = num;
        this.W = i;
        this.X = i2;
    }

    @Override // defpackage.n93
    public final Object k(Object obj, Object obj2) {
        int i = this.U;
        mm7 mm7Var = mm7.a;
        int i2 = this.W;
        Object obj3 = this.c0;
        Object obj4 = this.b0;
        Object obj5 = this.a0;
        Object obj6 = this.Z;
        Object obj7 = this.Y;
        switch (i) {
            case 0:
                ((Integer) obj2).getClass();
                int iJ = hv9.j(i2 | 1);
                ju9.b((hs4) obj7, this.V, (a01) obj6, (a01) obj5, (ht0) obj4, (Integer) obj3, (ra3) obj, iJ, this.X);
                break;
            case 1:
                ((Integer) obj2).getClass();
                int iJ2 = hv9.j(i2 | 1);
                gf9.a((lu4) obj7, (gf1) obj6, this.V, (x83) obj5, (x83) obj4, (List) obj3, (ra3) obj, iJ2, this.X);
                break;
            default:
                ((Integer) obj2).getClass();
                int iJ3 = hv9.j(i2 | 1);
                mf9.b((lu4) obj7, (if1) obj6, this.V, (x83) obj5, (x83) obj4, (List) obj3, (ra3) obj, iJ3, this.X);
                break;
        }
        return mm7Var;
    }

    public /* synthetic */ uv2(lu4 lu4Var, Object obj, boolean z, x83 x83Var, x83 x83Var2, List list, int i, int i2, int i3) {
        this.U = i3;
        this.Y = lu4Var;
        this.Z = obj;
        this.V = z;
        this.a0 = x83Var;
        this.b0 = x83Var2;
        this.c0 = list;
        this.W = i;
        this.X = i2;
    }
}
