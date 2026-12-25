package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class qa7 implements n93 {
    public final /* synthetic */ int U = 0;
    public final /* synthetic */ qz6 V;
    public final /* synthetic */ ma7 W;
    public final /* synthetic */ boolean X;
    public final /* synthetic */ boolean Y;
    public final /* synthetic */ boolean Z;
    public final /* synthetic */ fi7 a0;
    public final /* synthetic */ hd7 b0;
    public final /* synthetic */ hd7 c0;
    public final /* synthetic */ o93 d0;

    public /* synthetic */ qa7(qz6 qz6Var, ma7 ma7Var, boolean z, boolean z2, boolean z3, fi7 fi7Var, hd7 hd7Var, hd7 hd7Var2, o93 o93Var, int i) {
        this.V = qz6Var;
        this.W = ma7Var;
        this.X = z;
        this.Y = z2;
        this.Z = z3;
        this.a0 = fi7Var;
        this.b0 = hd7Var;
        this.c0 = hd7Var2;
        this.d0 = o93Var;
    }

    @Override // defpackage.n93
    public final Object k(Object obj, Object obj2) {
        int i = this.U;
        mm7 mm7Var = mm7.a;
        switch (i) {
            case 0:
                ra3 ra3Var = (ra3) obj;
                int iIntValue = ((Integer) obj2).intValue();
                if (!ra3Var.R(1 & iIntValue, (iIntValue & 3) != 2)) {
                    ra3Var.U();
                } else {
                    m9a.b(this.V, this.W, this.X, this.Y, this.Z, this.a0, this.b0, this.c0, this.d0, ra3Var, 0);
                }
                break;
            default:
                ((Integer) obj2).getClass();
                m9a.b(this.V, this.W, this.X, this.Y, this.Z, this.a0, this.b0, this.c0, this.d0, (ra3) obj, hv9.j(1));
                break;
        }
        return mm7Var;
    }

    public /* synthetic */ qa7(di7 di7Var, ma7 ma7Var, boolean z, boolean z2, boolean z3, fi7 fi7Var, hd7 hd7Var, hd7 hd7Var2, o93 o93Var) {
        this.V = di7Var;
        this.W = ma7Var;
        this.X = z;
        this.Y = z2;
        this.Z = z3;
        this.a0 = fi7Var;
        this.b0 = hd7Var;
        this.c0 = hd7Var2;
        this.d0 = o93Var;
    }
}
