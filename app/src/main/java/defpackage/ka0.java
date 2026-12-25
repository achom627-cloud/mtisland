package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class ka0 implements n93 {
    public final /* synthetic */ int U;
    public final /* synthetic */ x83 V;
    public final /* synthetic */ lu4 W;
    public final /* synthetic */ boolean X;
    public final /* synthetic */ Object Y;
    public final /* synthetic */ Object Z;
    public final /* synthetic */ Object a0;
    public final /* synthetic */ int b0;
    public final /* synthetic */ int c0;
    public final /* synthetic */ Object d0;
    public final /* synthetic */ o93 e0;

    public /* synthetic */ ka0(lu4 lu4Var, ij1 ij1Var, ij1 ij1Var2, z83 z83Var, boolean z, x83 x83Var, o93 o93Var, v94 v94Var, int i, int i2) {
        this.U = 2;
        this.W = lu4Var;
        this.e0 = ij1Var;
        this.Y = ij1Var2;
        this.Z = z83Var;
        this.X = z;
        this.V = x83Var;
        this.d0 = o93Var;
        this.a0 = v94Var;
        this.b0 = i;
        this.c0 = i2;
    }

    @Override // defpackage.n93
    public final Object k(Object obj, Object obj2) {
        int i = this.U;
        o93 o93Var = this.e0;
        mm7 mm7Var = mm7.a;
        int i2 = this.b0;
        Object obj3 = this.a0;
        Object obj4 = this.d0;
        Object obj5 = this.Z;
        Object obj6 = this.Y;
        switch (i) {
            case 0:
                ((Integer) obj2).getClass();
                int iJ = hv9.j(i2 | 1);
                x7a.b(this.V, this.W, this.X, (mo6) obj6, (fa0) obj5, (ja0) obj4, (wf5) obj3, (ij1) o93Var, (ra3) obj, iJ, this.c0);
                break;
            case 1:
                ((Integer) obj2).getClass();
                int iJ2 = hv9.j(i2 | 1);
                x7a.c(this.V, this.W, this.X, (mo6) obj6, (fa0) obj5, (w50) obj4, (wf5) obj3, this.e0, (ra3) obj, iJ2, this.c0);
                break;
            case 2:
                ((Integer) obj2).getClass();
                int iJ3 = hv9.j(i2 | 1);
                gf5.d(this.W, (ij1) o93Var, (ij1) obj6, (z83) obj5, this.X, this.V, (o93) obj4, (v94) obj3, (ra3) obj, iJ3, this.c0);
                break;
            default:
                ((Integer) obj2).getClass();
                int iJ4 = hv9.j(i2 | 1);
                gf5.c(this.W, (n93) obj6, (ij1) o93Var, (z83) obj5, this.X, this.V, (n93) obj4, (n93) obj3, (ra3) obj, iJ4, this.c0);
                break;
        }
        return mm7Var;
    }

    public /* synthetic */ ka0(x83 x83Var, lu4 lu4Var, boolean z, mo6 mo6Var, fa0 fa0Var, Object obj, wf5 wf5Var, o93 o93Var, int i, int i2, int i3) {
        this.U = i3;
        this.V = x83Var;
        this.W = lu4Var;
        this.X = z;
        this.Y = mo6Var;
        this.Z = fa0Var;
        this.d0 = obj;
        this.a0 = wf5Var;
        this.e0 = o93Var;
        this.b0 = i;
        this.c0 = i2;
    }

    public /* synthetic */ ka0(lu4 lu4Var, n93 n93Var, ij1 ij1Var, z83 z83Var, boolean z, x83 x83Var, n93 n93Var2, n93 n93Var3, int i, int i2) {
        this.U = 3;
        this.W = lu4Var;
        this.Y = n93Var;
        this.e0 = ij1Var;
        this.Z = z83Var;
        this.X = z;
        this.V = x83Var;
        this.d0 = n93Var2;
        this.a0 = n93Var3;
        this.b0 = i;
        this.c0 = i2;
    }
}
