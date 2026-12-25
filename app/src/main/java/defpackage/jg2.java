package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class jg2 implements n93 {
    public final /* synthetic */ int U;
    public final /* synthetic */ bv6 V;
    public final /* synthetic */ long W;
    public final /* synthetic */ long X;
    public final /* synthetic */ x83 Y;
    public final /* synthetic */ x83 Z;
    public final /* synthetic */ int a0;

    public /* synthetic */ jg2(bv6 bv6Var, long j, long j2, x83 x83Var, x83 x83Var2, int i, int i2) {
        this.U = i2;
        this.V = bv6Var;
        this.W = j;
        this.X = j2;
        this.Y = x83Var;
        this.Z = x83Var2;
        this.a0 = i;
    }

    @Override // defpackage.n93
    public final Object k(Object obj, Object obj2) {
        int i = this.U;
        mm7 mm7Var = mm7.a;
        int i2 = this.a0;
        switch (i) {
            case 0:
                ((Integer) obj2).intValue();
                int iJ = hv9.j(i2 | 1);
                ud9.b(this.V, this.W, this.X, this.Y, this.Z, (ra3) obj, iJ);
                break;
            default:
                ((Integer) obj2).intValue();
                int iJ2 = hv9.j(i2 | 1);
                we3.b(this.V, this.W, this.X, this.Y, this.Z, (ra3) obj, iJ2);
                break;
        }
        return mm7Var;
    }
}
