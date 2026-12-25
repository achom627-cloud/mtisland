package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class fl implements n93 {
    public final /* synthetic */ int U;
    public final /* synthetic */ boolean V;
    public final /* synthetic */ Object W;
    public final /* synthetic */ int X;
    public final /* synthetic */ Object Y;

    public /* synthetic */ fl(er6 er6Var, boolean z, x83 x83Var, int i, int i2) {
        this.U = 8;
        this.W = er6Var;
        this.V = z;
        this.Y = x83Var;
        this.X = i2;
    }

    @Override // defpackage.n93
    public final Object k(Object obj, Object obj2) {
        int i = this.U;
        int i2 = this.X;
        boolean z = this.V;
        mm7 mm7Var = mm7.a;
        Object obj3 = this.Y;
        Object obj4 = this.W;
        switch (i) {
            case 0:
                ((Integer) obj2).getClass();
                t2a.a(z, (lu4) obj4, (ij1) obj3, (ra3) obj, hv9.j(i2 | 1));
                break;
            case 1:
                ((Integer) obj2).getClass();
                tr0.a((dm1) obj3, z, (lu4) obj4, (ra3) obj, hv9.j(i2 | 1));
                break;
            case 2:
                ((Integer) obj2).getClass();
                v48.b(this.V, (gp0) obj4, (pg1) obj3, this.X, (ra3) obj, hv9.j(1));
                break;
            case 3:
                ((Integer) obj2).intValue();
                cs4.a((er0) obj4, z, (ht0) obj3, (ra3) obj, hv9.j(i2 | 1));
                break;
            case 4:
                ((Integer) obj2).getClass();
                j79.a(this.V, (eb5) obj4, (x83) obj3, (ra3) obj, hv9.j(1), this.X);
                break;
            case 5:
                ((Integer) obj2).getClass();
                ee9.c((k21) obj3, z, (lu4) obj4, (ra3) obj, hv9.j(i2 | 1));
                break;
            case 6:
                ij1 ij1Var = (ij1) obj3;
                ra3 ra3Var = (ra3) obj;
                int iIntValue = ((Integer) obj2).intValue();
                if (!ra3Var.R(iIntValue & 1, (iIntValue & 3) != 2)) {
                    ra3Var.U();
                } else {
                    ij1Var.s(obj4, Boolean.valueOf(z), ra3Var, Integer.valueOf((i2 >> 3) & 8));
                }
                break;
            case 7:
                ((Integer) obj2).intValue();
                cs9.e((s70) obj4, z, (x83) obj3, (ra3) obj, hv9.j(i2 | 1));
                break;
            case 8:
                ((Integer) obj2).getClass();
                p3a.a((er6) obj4, this.V, (x83) obj3, (ra3) obj, hv9.j(1), this.X);
                break;
            default:
                ((Integer) obj2).getClass();
                q9a.b(z, (k56) obj4, (rb7) obj3, (ra3) obj, hv9.j(i2 | 1));
                break;
        }
        return mm7Var;
    }

    public /* synthetic */ fl(ij1 ij1Var, Object obj, boolean z, int i) {
        this.U = 6;
        this.Y = ij1Var;
        this.W = obj;
        this.V = z;
        this.X = i;
    }

    public /* synthetic */ fl(Object obj, boolean z, lu4 lu4Var, int i, int i2) {
        this.U = i2;
        this.Y = obj;
        this.V = z;
        this.W = lu4Var;
        this.X = i;
    }

    public /* synthetic */ fl(Object obj, boolean z, Object obj2, int i, int i2) {
        this.U = i2;
        this.W = obj;
        this.V = z;
        this.Y = obj2;
        this.X = i;
    }

    public /* synthetic */ fl(boolean z, gp0 gp0Var, pg1 pg1Var, int i, int i2) {
        this.U = 2;
        this.V = z;
        this.W = gp0Var;
        this.Y = pg1Var;
        this.X = i;
    }

    public /* synthetic */ fl(boolean z, eb5 eb5Var, x83 x83Var, int i, int i2) {
        this.U = 4;
        this.V = z;
        this.W = eb5Var;
        this.Y = x83Var;
        this.X = i2;
    }

    public /* synthetic */ fl(boolean z, Object obj, Object obj2, int i, int i2) {
        this.U = i2;
        this.V = z;
        this.W = obj;
        this.Y = obj2;
        this.X = i;
    }
}
