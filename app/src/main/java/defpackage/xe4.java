package defpackage;

import java.util.List;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class xe4 implements n93 {
    public final /* synthetic */ int U = 1;
    public final /* synthetic */ long V;
    public final /* synthetic */ long W;
    public final /* synthetic */ int X;
    public final /* synthetic */ Object Y;
    public final /* synthetic */ Object Z;
    public final /* synthetic */ Object a0;

    public /* synthetic */ xe4(long j, long j2, x83 x83Var, x83 x83Var2, x83 x83Var3, int i) {
        this.V = j;
        this.W = j2;
        this.Y = x83Var;
        this.Z = x83Var2;
        this.a0 = x83Var3;
        this.X = i;
    }

    @Override // defpackage.n93
    public final Object k(Object obj, Object obj2) {
        int i = this.U;
        mm7 mm7Var = mm7.a;
        int i2 = this.X;
        Object obj3 = this.Y;
        Object obj4 = this.a0;
        Object obj5 = this.Z;
        switch (i) {
            case 0:
                ((Integer) obj2).intValue();
                int iJ = hv9.j(i2 | 1);
                wa9.b((lu4) obj3, this.V, this.W, (mo6) obj5, (List) obj4, (ra3) obj, iJ);
                break;
            case 1:
                ((Integer) obj2).getClass();
                int iJ2 = hv9.j(i2 | 1);
                b59.a(this.V, this.W, (x83) obj3, (x83) obj5, (x83) obj4, (ra3) obj, iJ2);
                break;
            default:
                ((Integer) obj2).getClass();
                int iJ3 = hv9.j(i2 | 1);
                ss9.a((ow5) obj5, (x83) obj4, this.V, this.W, (lu4) obj3, (ra3) obj, iJ3);
                break;
        }
        return mm7Var;
    }

    public /* synthetic */ xe4(lu4 lu4Var, long j, long j2, mo6 mo6Var, List list, int i) {
        this.Y = lu4Var;
        this.V = j;
        this.W = j2;
        this.Z = mo6Var;
        this.a0 = list;
        this.X = i;
    }

    public /* synthetic */ xe4(ow5 ow5Var, x83 x83Var, long j, long j2, lu4 lu4Var, int i) {
        this.Z = ow5Var;
        this.a0 = x83Var;
        this.V = j;
        this.W = j2;
        this.Y = lu4Var;
        this.X = i;
    }
}
