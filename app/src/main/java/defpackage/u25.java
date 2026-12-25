package defpackage;

import java.util.List;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class u25 implements n93 {
    public final /* synthetic */ int U;
    public final /* synthetic */ a01 V;
    public final /* synthetic */ a01 W;
    public final /* synthetic */ ht0 X;
    public final /* synthetic */ long Y;
    public final /* synthetic */ int Z;
    public final /* synthetic */ Object a0;

    public /* synthetic */ u25(a01 a01Var, a01 a01Var2, ht0 ht0Var, long j, Object obj, int i, int i2) {
        this.U = i2;
        this.V = a01Var;
        this.W = a01Var2;
        this.X = ht0Var;
        this.Y = j;
        this.a0 = obj;
        this.Z = i;
    }

    @Override // defpackage.n93
    public final Object k(Object obj, Object obj2) {
        int i = this.U;
        mm7 mm7Var = mm7.a;
        int i2 = this.Z;
        Object obj3 = this.a0;
        switch (i) {
            case 0:
                ((Integer) obj2).getClass();
                int iJ = hv9.j(i2 | 1);
                x39.a(this.V, this.W, this.X, this.Y, (x25) obj3, (ra3) obj, iJ);
                break;
            default:
                ((Integer) obj2).getClass();
                int iJ2 = hv9.j(i2 | 1);
                iv7.f(this.V, this.W, this.X, this.Y, (List) obj3, (ra3) obj, iJ2);
                break;
        }
        return mm7Var;
    }
}
