package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class ak extends t54 implements n93 {
    public final /* synthetic */ int V = 0;
    public final /* synthetic */ fi7 W;
    public final /* synthetic */ z83 X;
    public final /* synthetic */ lu4 Y;
    public final /* synthetic */ int Z;
    public final /* synthetic */ Object a0;
    public final /* synthetic */ Object b0;
    public final /* synthetic */ p93 c0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ak(fi7 fi7Var, z83 z83Var, lu4 lu4Var, ys2 ys2Var, zw2 zw2Var, ij1 ij1Var, int i) {
        super(2);
        this.W = fi7Var;
        this.X = z83Var;
        this.Y = lu4Var;
        this.a0 = ys2Var;
        this.b0 = zw2Var;
        this.c0 = ij1Var;
        this.Z = i;
    }

    @Override // defpackage.n93
    public final Object k(Object obj, Object obj2) {
        int i = this.V;
        mm7 mm7Var = mm7.a;
        int i2 = this.Z;
        Object obj3 = this.b0;
        Object obj4 = this.a0;
        switch (i) {
            case 0:
                ((Number) obj2).intValue();
                int iJ = hv9.j(i2 | 1);
                fi7 fi7Var = this.W;
                lu4 lu4Var = this.Y;
                z83 z83Var = this.X;
                ln4.a(fi7Var, lu4Var, z83Var, (o9) obj3, (z83) obj4, this.c0, (ra3) obj, iJ);
                break;
            default:
                ((Number) obj2).intValue();
                ij1 ij1Var = (ij1) this.c0;
                int iJ2 = hv9.j(i2 | 1);
                fi7 fi7Var2 = this.W;
                z83 z83Var2 = this.X;
                lu4 lu4Var2 = this.Y;
                do4.f(fi7Var2, z83Var2, lu4Var2, (ys2) obj4, (zw2) obj3, ij1Var, (ra3) obj, iJ2);
                break;
        }
        return mm7Var;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ak(fi7 fi7Var, lu4 lu4Var, z83 z83Var, o9 o9Var, z83 z83Var2, p93 p93Var, int i) {
        super(2);
        this.W = fi7Var;
        this.Y = lu4Var;
        this.X = z83Var;
        this.b0 = o9Var;
        this.a0 = z83Var2;
        this.c0 = p93Var;
        this.Z = i;
    }
}
