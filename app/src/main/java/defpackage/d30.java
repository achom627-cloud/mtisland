package defpackage;

import java.util.List;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class d30 implements n93 {
    public final /* synthetic */ int U = 1;
    public final /* synthetic */ lu4 V;
    public final /* synthetic */ int W;
    public final /* synthetic */ Integer X;
    public final /* synthetic */ int Y;
    public final /* synthetic */ int Z;
    public final /* synthetic */ Object a0;
    public final /* synthetic */ Object b0;

    public /* synthetic */ d30(lu4 lu4Var, int i, List list, Integer num, String str, int i2, int i3) {
        this.V = lu4Var;
        this.W = i;
        this.a0 = list;
        this.X = num;
        this.b0 = str;
        this.Y = i2;
        this.Z = i3;
    }

    @Override // defpackage.n93
    public final Object k(Object obj, Object obj2) {
        int i = this.U;
        mm7 mm7Var = mm7.a;
        int i2 = this.Y;
        Object obj3 = this.b0;
        Object obj4 = this.a0;
        switch (i) {
            case 0:
                ((Integer) obj2).getClass();
                int iJ = hv9.j(i2 | 1);
                z5a.a(this.V, this.X, this.W, (x83) obj4, (mo6) obj3, (ra3) obj, iJ, this.Z);
                break;
            default:
                ((Integer) obj2).getClass();
                int iJ2 = hv9.j(i2 | 1);
                wf7.a(this.V, this.W, (List) obj4, this.X, (String) obj3, (ra3) obj, iJ2, this.Z);
                break;
        }
        return mm7Var;
    }

    public /* synthetic */ d30(lu4 lu4Var, Integer num, int i, x83 x83Var, mo6 mo6Var, int i2, int i3) {
        this.V = lu4Var;
        this.X = num;
        this.W = i;
        this.a0 = x83Var;
        this.b0 = mo6Var;
        this.Y = i2;
        this.Z = i3;
    }
}
