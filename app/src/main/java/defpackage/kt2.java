package defpackage;

import java.util.List;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class kt2 implements n93 {
    public final /* synthetic */ int U = 0;
    public final /* synthetic */ boolean V;
    public final /* synthetic */ float W;
    public final /* synthetic */ Object X;
    public final /* synthetic */ Object Y;
    public final /* synthetic */ Object Z;
    public final /* synthetic */ Object a0;

    public /* synthetic */ kt2(lu4 lu4Var, o9 o9Var, float f, boolean z, a01 a01Var, ef1 ef1Var, int i) {
        this.X = lu4Var;
        this.Y = o9Var;
        this.W = f;
        this.V = z;
        this.Z = a01Var;
        this.a0 = ef1Var;
    }

    @Override // defpackage.n93
    public final Object k(Object obj, Object obj2) {
        int i = this.U;
        mm7 mm7Var = mm7.a;
        Object obj3 = this.a0;
        Object obj4 = this.Z;
        Object obj5 = this.Y;
        Object obj6 = this.X;
        switch (i) {
            case 0:
                ((Integer) obj2).getClass();
                int iJ = hv9.j(1);
                m79.d((lu4) obj6, (o9) obj5, this.W, this.V, (a01) obj4, (ef1) obj3, (ra3) obj, iJ);
                break;
            default:
                ((Integer) obj2).getClass();
                int iJ2 = hv9.j(1);
                t59.a(this.V, this.W, (List) obj6, (b75) obj5, (z83) obj4, (x83) obj3, (ra3) obj, iJ2);
                break;
        }
        return mm7Var;
    }

    public /* synthetic */ kt2(boolean z, float f, List list, b75 b75Var, z83 z83Var, x83 x83Var, int i) {
        this.V = z;
        this.W = f;
        this.X = list;
        this.Y = b75Var;
        this.Z = z83Var;
        this.a0 = x83Var;
    }
}
