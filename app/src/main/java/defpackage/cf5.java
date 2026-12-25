package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class cf5 implements n93 {
    public final /* synthetic */ int U = 1;
    public final /* synthetic */ float V;
    public final /* synthetic */ z83 W;
    public final /* synthetic */ lu4 X;
    public final /* synthetic */ boolean Y;
    public final /* synthetic */ x83 Z;
    public final /* synthetic */ int a0;
    public final /* synthetic */ ij1 b0;
    public final /* synthetic */ int c0;
    public final /* synthetic */ int d0;
    public final /* synthetic */ Object e0;
    public final /* synthetic */ Object f0;
    public final /* synthetic */ Object g0;
    public final /* synthetic */ o93 h0;

    public /* synthetic */ cf5(float f, z83 z83Var, lu4 lu4Var, boolean z, x83 x83Var, xt6 xt6Var, nx4 nx4Var, be1 be1Var, int i, ij1 ij1Var, ij1 ij1Var2, int i2, int i3) {
        this.V = f;
        this.W = z83Var;
        this.X = lu4Var;
        this.Y = z;
        this.Z = x83Var;
        this.e0 = xt6Var;
        this.f0 = nx4Var;
        this.g0 = be1Var;
        this.a0 = i;
        this.b0 = ij1Var;
        this.h0 = ij1Var2;
        this.c0 = i2;
        this.d0 = i3;
    }

    @Override // defpackage.n93
    public final Object k(Object obj, Object obj2) {
        int i = this.U;
        mm7 mm7Var = mm7.a;
        int i2 = this.c0;
        Object obj3 = this.g0;
        Object obj4 = this.f0;
        Object obj5 = this.e0;
        switch (i) {
            case 0:
                ((Integer) obj2).getClass();
                int iJ = hv9.j(this.a0 | 1);
                int iJ2 = hv9.j(i2);
                gf5.a(this.X, (n93) obj5, this.b0, this.W, this.Y, this.Z, this.h0, this.V, (n93) obj4, (n93) obj3, (ra3) obj, iJ, iJ2, this.d0);
                break;
            default:
                ((Integer) obj2).getClass();
                int iJ3 = hv9.j(i2 | 1);
                ru6.b(this.V, this.W, this.X, this.Y, this.Z, (xt6) obj5, (nx4) obj4, (be1) obj3, this.a0, this.b0, (ij1) this.h0, (ra3) obj, iJ3, this.d0);
                break;
        }
        return mm7Var;
    }

    public /* synthetic */ cf5(lu4 lu4Var, n93 n93Var, ij1 ij1Var, z83 z83Var, boolean z, x83 x83Var, o93 o93Var, float f, n93 n93Var2, n93 n93Var3, int i, int i2, int i3) {
        this.X = lu4Var;
        this.e0 = n93Var;
        this.b0 = ij1Var;
        this.W = z83Var;
        this.Y = z;
        this.Z = x83Var;
        this.h0 = o93Var;
        this.V = f;
        this.f0 = n93Var2;
        this.g0 = n93Var3;
        this.a0 = i;
        this.c0 = i2;
        this.d0 = i3;
    }
}
