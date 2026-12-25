package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class ai4 extends t54 implements n93 {
    public final /* synthetic */ int V;
    public final /* synthetic */ ji4 W;
    public final /* synthetic */ x83 X;
    public final /* synthetic */ lu4 Y;
    public final /* synthetic */ ui4 Z;
    public final /* synthetic */ int a0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ ai4(ji4 ji4Var, x83 x83Var, lu4 lu4Var, ui4 ui4Var, int i, int i2) {
        super(2);
        this.V = i2;
        this.W = ji4Var;
        this.X = x83Var;
        this.Y = lu4Var;
        this.Z = ui4Var;
        this.a0 = i;
    }

    @Override // defpackage.n93
    public final Object k(Object obj, Object obj2) {
        int i = this.V;
        mm7 mm7Var = mm7.a;
        int i2 = this.a0;
        switch (i) {
            case 0:
                ((Number) obj2).intValue();
                int iJ = hv9.j(i2 | 1);
                q48.b(this.W, this.X, this.Y, this.Z, (ra3) obj, iJ);
                break;
            default:
                ((Number) obj2).intValue();
                int iJ2 = hv9.j(i2 | 1);
                q48.b(this.W, this.X, this.Y, this.Z, (ra3) obj, iJ2);
                break;
        }
        return mm7Var;
    }
}
