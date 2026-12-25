package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class fx5 implements n93 {
    public final /* synthetic */ int U;
    public final /* synthetic */ long V;
    public final /* synthetic */ hd7 W;
    public final /* synthetic */ n93 X;
    public final /* synthetic */ int Y;

    public /* synthetic */ fx5(long j, hd7 hd7Var, n93 n93Var, int i, int i2) {
        this.U = i2;
        this.V = j;
        this.W = hd7Var;
        this.X = n93Var;
        this.Y = i;
    }

    @Override // defpackage.n93
    public final Object k(Object obj, Object obj2) {
        int i = this.U;
        mm7 mm7Var = mm7.a;
        int i2 = this.Y;
        switch (i) {
            case 0:
                ((Integer) obj2).getClass();
                int iJ = hv9.j(i2 | 1);
                ys9.a(this.V, this.W, this.X, (ra3) obj, iJ);
                break;
            default:
                ((Integer) obj2).getClass();
                int iJ2 = hv9.j(i2 | 1);
                m9a.c(this.V, this.W, this.X, (ra3) obj, iJ2);
                break;
        }
        return mm7Var;
    }
}
