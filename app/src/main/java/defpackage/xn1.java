package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class xn1 implements n93 {
    public final /* synthetic */ int U = 0;
    public final /* synthetic */ boolean V;
    public final /* synthetic */ int W;
    public final /* synthetic */ int X;
    public final /* synthetic */ int Y;
    public final /* synthetic */ Object Z;
    public final /* synthetic */ Object a0;
    public final /* synthetic */ Object b0;

    public /* synthetic */ xn1(int i, boolean z, x83 x83Var, x83 x83Var2, o93 o93Var, int i2, int i3) {
        this.W = i;
        this.V = z;
        this.Z = x83Var;
        this.a0 = x83Var2;
        this.b0 = o93Var;
        this.X = i2;
        this.Y = i3;
    }

    @Override // defpackage.n93
    public final Object k(Object obj, Object obj2) {
        int i = this.U;
        int i2 = this.X;
        Object obj3 = this.Z;
        mm7 mm7Var = mm7.a;
        Object obj4 = this.b0;
        Object obj5 = this.a0;
        switch (i) {
            case 0:
                ((Integer) obj2).getClass();
                int iJ = hv9.j(i2 | 1);
                k49.a(this.W, this.V, (x83) obj3, (x83) obj5, (o93) obj4, (ra3) obj, iJ, this.Y);
                break;
            case 1:
                ((Integer) obj2).getClass();
                int iJ2 = hv9.j(i2 | 1);
                x79.a(this.Z, (lu4) obj5, this.V, this.W, (ij1) obj4, (ra3) obj, iJ2, this.Y);
                break;
            case 2:
                ((Integer) obj2).getClass();
                int iJ3 = hv9.j(1);
                em7.b(this.V, this.W, (lu4) obj5, this.X, (String) obj4, (x83) obj3, (ra3) obj, iJ3, this.Y);
                break;
            default:
                ((Integer) obj2).getClass();
                int iJ4 = hv9.j(i2 | 1);
                cn7.d((lu4) obj5, (om7) obj4, this.V, this.W, (x83) obj3, (ra3) obj, iJ4, this.Y);
                break;
        }
        return mm7Var;
    }

    public /* synthetic */ xn1(lu4 lu4Var, om7 om7Var, boolean z, int i, x83 x83Var, int i2, int i3) {
        this.a0 = lu4Var;
        this.b0 = om7Var;
        this.V = z;
        this.W = i;
        this.Z = x83Var;
        this.X = i2;
        this.Y = i3;
    }

    public /* synthetic */ xn1(Object obj, lu4 lu4Var, boolean z, int i, ij1 ij1Var, int i2, int i3) {
        this.Z = obj;
        this.a0 = lu4Var;
        this.V = z;
        this.W = i;
        this.b0 = ij1Var;
        this.X = i2;
        this.Y = i3;
    }

    public /* synthetic */ xn1(boolean z, int i, lu4 lu4Var, int i2, String str, x83 x83Var, int i3, int i4) {
        this.V = z;
        this.W = i;
        this.a0 = lu4Var;
        this.X = i2;
        this.b0 = str;
        this.Z = x83Var;
        this.Y = i4;
    }
}
