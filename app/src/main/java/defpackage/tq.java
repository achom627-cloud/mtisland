package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class tq implements n93 {
    public final /* synthetic */ int U;
    public final /* synthetic */ boolean V;
    public final /* synthetic */ int W;
    public final /* synthetic */ Object X;

    public /* synthetic */ tq(boolean z, n93 n93Var, int i) {
        this.U = 2;
        this.V = z;
        this.X = n93Var;
        this.W = i;
    }

    @Override // defpackage.n93
    public final Object k(Object obj, Object obj2) {
        int i = this.U;
        mm7 mm7Var = mm7.a;
        int i2 = this.W;
        Object obj3 = this.X;
        boolean z = this.V;
        switch (i) {
            case 0:
                ((Integer) obj2).getClass();
                e3a.a(z, i2, (String) obj3, (ra3) obj, hv9.j(3073));
                break;
            case 1:
                ((Integer) obj2).getClass();
                i69.a(z, i2, (ij1) obj3, (ra3) obj, hv9.j(385));
                break;
            default:
                ((Integer) obj2).getClass();
                ej9.a(z, (n93) obj3, (ra3) obj, hv9.j(i2 | 1));
                break;
        }
        return mm7Var;
    }

    public /* synthetic */ tq(boolean z, int i, Object obj, int i2, int i3) {
        this.U = i3;
        this.V = z;
        this.W = i;
        this.X = obj;
    }
}
