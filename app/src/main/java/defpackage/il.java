package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class il extends t54 implements n93 {
    public final /* synthetic */ int V;
    public final /* synthetic */ boolean W;
    public final /* synthetic */ lu4 X;
    public final /* synthetic */ ys2 Y;
    public final /* synthetic */ zw2 Z;
    public final /* synthetic */ String a0;
    public final /* synthetic */ ij1 b0;
    public final /* synthetic */ int c0;
    public final /* synthetic */ int d0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ il(boolean z, lu4 lu4Var, ys2 ys2Var, zw2 zw2Var, String str, ij1 ij1Var, int i, int i2, int i3) {
        super(2);
        this.V = i3;
        this.W = z;
        this.X = lu4Var;
        this.Y = ys2Var;
        this.Z = zw2Var;
        this.a0 = str;
        this.b0 = ij1Var;
        this.c0 = i;
        this.d0 = i2;
    }

    @Override // defpackage.n93
    public final Object k(Object obj, Object obj2) {
        int i = this.V;
        mm7 mm7Var = mm7.a;
        int i2 = this.c0;
        switch (i) {
            case 0:
                ((Number) obj2).intValue();
                int iJ = hv9.j(i2 | 1);
                int i3 = this.d0;
                do4.d(this.W, this.X, this.Y, this.Z, this.a0, this.b0, (ra3) obj, iJ, i3);
                break;
            default:
                ((Number) obj2).intValue();
                int iJ2 = hv9.j(i2 | 1);
                int i4 = this.d0;
                do4.e(this.W, this.X, this.Y, this.Z, this.a0, this.b0, (ra3) obj, iJ2, i4);
                break;
        }
        return mm7Var;
    }
}
