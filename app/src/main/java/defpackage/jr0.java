package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class jr0 implements n93 {
    public final /* synthetic */ int U;
    public final /* synthetic */ boolean V;
    public final /* synthetic */ boolean W;
    public final /* synthetic */ Object X;
    public final /* synthetic */ int Y;

    public /* synthetic */ jr0(boolean z, boolean z2, Object obj, int i, int i2) {
        this.U = i2;
        this.V = z;
        this.W = z2;
        this.X = obj;
        this.Y = i;
    }

    @Override // defpackage.n93
    public final Object k(Object obj, Object obj2) {
        int i = this.U;
        mm7 mm7Var = mm7.a;
        int i2 = this.Y;
        Object obj3 = this.X;
        boolean z = this.W;
        boolean z2 = this.V;
        switch (i) {
            case 0:
                ((Integer) obj2).intValue();
                tr0.f(z2, z, (lu4) obj3, (ra3) obj, hv9.j(i2 | 1));
                break;
            case 1:
                ((Integer) obj2).intValue();
                tr0.f(z2, z, (lu4) obj3, (ra3) obj, hv9.j(i2 | 1));
                break;
            default:
                ((Integer) obj2).getClass();
                b49.b(z2, z, (ij1) obj3, (ra3) obj, hv9.j(i2 | 1));
                break;
        }
        return mm7Var;
    }
}
