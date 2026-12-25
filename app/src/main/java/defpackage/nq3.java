package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class nq3 implements n93 {
    public final /* synthetic */ int U;
    public final /* synthetic */ lu4 V;
    public final /* synthetic */ x83 W;
    public final /* synthetic */ long X;
    public final /* synthetic */ ch2 Y;
    public final /* synthetic */ hs1 Z;
    public final /* synthetic */ int a0;
    public final /* synthetic */ Object b0;

    public /* synthetic */ nq3(lu4 lu4Var, x83 x83Var, Object obj, long j, ch2 ch2Var, hs1 hs1Var, int i, int i2) {
        this.U = i2;
        this.V = lu4Var;
        this.W = x83Var;
        this.b0 = obj;
        this.X = j;
        this.Y = ch2Var;
        this.Z = hs1Var;
        this.a0 = i;
    }

    @Override // defpackage.n93
    public final Object k(Object obj, Object obj2) {
        int i = this.U;
        mm7 mm7Var = mm7.a;
        int i2 = this.a0;
        Object obj3 = this.b0;
        switch (i) {
            case 0:
                ((Integer) obj2).getClass();
                int iJ = hv9.j(i2 | 1);
                l81.a(this.V, this.W, (zg5) obj3, this.X, this.Y, this.Z, (ra3) obj, iJ);
                break;
            default:
                ((Integer) obj2).getClass();
                int iJ2 = hv9.j(i2 | 1);
                s48.b(this.V, this.W, (ji4) obj3, this.X, this.Y, this.Z, (ra3) obj, iJ2);
                break;
        }
        return mm7Var;
    }
}
