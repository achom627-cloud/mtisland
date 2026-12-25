package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class hn0 implements n93 {
    public final /* synthetic */ int U;
    public final /* synthetic */ int V;
    public final /* synthetic */ int W;
    public final /* synthetic */ long X;
    public final /* synthetic */ Object Y;

    public /* synthetic */ hn0(int i, int i2, Object obj, long j, int i3, int i4) {
        this.U = i4;
        this.V = i;
        this.W = i2;
        this.Y = obj;
        this.X = j;
    }

    @Override // defpackage.n93
    public final Object k(Object obj, Object obj2) {
        int i = this.U;
        mm7 mm7Var = mm7.a;
        Object obj3 = this.Y;
        switch (i) {
            case 0:
                ((Integer) obj2).getClass();
                int iJ = hv9.j(7);
                un0.d(this.V, this.W, (p07) obj3, this.X, (ra3) obj, iJ);
                break;
            default:
                ((Integer) obj2).getClass();
                int iJ2 = hv9.j(28033);
                m0a.a(this.V, this.W, (lu4) obj3, this.X, (ra3) obj, iJ2);
                break;
        }
        return mm7Var;
    }
}
