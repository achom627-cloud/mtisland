package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class ws1 implements n93 {
    public final /* synthetic */ int U = 0;
    public final /* synthetic */ boolean V;
    public final /* synthetic */ boolean W;
    public final /* synthetic */ int X;
    public final /* synthetic */ j93 Y;
    public final /* synthetic */ Object Z;
    public final /* synthetic */ j93 a0;
    public final /* synthetic */ Object b0;

    public /* synthetic */ ws1(int i, boolean z, boolean z2, x83 x83Var, x83 x83Var2, x83 x83Var3, x83 x83Var4, int i2) {
        this.X = i;
        this.V = z;
        this.W = z2;
        this.Y = x83Var;
        this.Z = x83Var2;
        this.a0 = x83Var3;
        this.b0 = x83Var4;
    }

    @Override // defpackage.n93
    public final Object k(Object obj, Object obj2) {
        int i = this.U;
        mm7 mm7Var = mm7.a;
        Object obj3 = this.b0;
        j93 j93Var = this.a0;
        Object obj4 = this.Z;
        j93 j93Var2 = this.Y;
        switch (i) {
            case 0:
                ((Integer) obj2).getClass();
                int iJ = hv9.j(1);
                r79.e(this.X, this.V, this.W, (x83) j93Var2, (x83) obj4, (x83) j93Var, (x83) obj3, (ra3) obj, iJ);
                break;
            default:
                ((Integer) obj2).getClass();
                int iJ2 = hv9.j(this.X | 1);
                et9.a(this.V, (z83) j93Var2, (lu4) obj4, (n93) j93Var, this.W, (o67) obj3, (ra3) obj, iJ2);
                break;
        }
        return mm7Var;
    }

    public /* synthetic */ ws1(boolean z, z83 z83Var, lu4 lu4Var, n93 n93Var, boolean z2, o67 o67Var, int i) {
        this.V = z;
        this.Y = z83Var;
        this.Z = lu4Var;
        this.a0 = n93Var;
        this.W = z2;
        this.b0 = o67Var;
        this.X = i;
    }
}
