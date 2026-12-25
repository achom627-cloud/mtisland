package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class kd0 implements n93 {
    public final /* synthetic */ int U;
    public final /* synthetic */ Object V;
    public final /* synthetic */ boolean W;
    public final /* synthetic */ int X;
    public final /* synthetic */ int Y;

    public /* synthetic */ kd0(int i, int i2, x83 x83Var, boolean z) {
        this.U = 3;
        this.X = i;
        this.W = z;
        this.V = x83Var;
        this.Y = i2;
    }

    @Override // defpackage.n93
    public final Object k(Object obj, Object obj2) {
        int i = this.U;
        mm7 mm7Var = mm7.a;
        int i2 = this.Y;
        Object obj3 = this.V;
        boolean z = this.W;
        int i3 = this.X;
        switch (i) {
            case 0:
                ((Integer) obj2).getClass();
                d9a.b((k21) obj3, z, (ra3) obj, hv9.j(i3 | 1), i2);
                break;
            case 1:
                ((Integer) obj2).getClass();
                no8.a((k21) obj3, z, (ra3) obj, hv9.j(i3 | 1), i2);
                break;
            case 2:
                ((Integer) obj2).getClass();
                ms9.b((k21) obj3, z, (ra3) obj, hv9.j(i3 | 1), i2);
                break;
            default:
                ((Integer) obj2).intValue();
                f7a.d(i3, z, (x83) obj3, (ra3) obj, hv9.j(i2 | 1));
                break;
        }
        return mm7Var;
    }

    public /* synthetic */ kd0(k21 k21Var, boolean z, int i, int i2, int i3) {
        this.U = i3;
        this.V = k21Var;
        this.W = z;
        this.X = i;
        this.Y = i2;
    }
}
