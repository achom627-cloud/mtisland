package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class it2 implements n93 {
    public final /* synthetic */ int U;
    public final /* synthetic */ boolean V;
    public final /* synthetic */ long W;
    public final /* synthetic */ Object X;
    public final /* synthetic */ int Y;

    public /* synthetic */ it2(int i, long j, x83 x83Var, boolean z) {
        this.U = 3;
        this.W = j;
        this.X = x83Var;
        this.V = z;
        this.Y = i;
    }

    @Override // defpackage.n93
    public final Object k(Object obj, Object obj2) {
        int i = this.U;
        int i2 = this.Y;
        mm7 mm7Var = mm7.a;
        Object obj3 = this.X;
        switch (i) {
            case 0:
                ((Integer) obj2).getClass();
                int iJ = hv9.j(i2 | 1);
                jt2.a(this.V, this.W, (lu4) obj3, (ra3) obj, iJ);
                break;
            case 1:
                ((Integer) obj2).getClass();
                int iJ2 = hv9.j(i2 | 1);
                jt2.a(this.V, this.W, (lu4) obj3, (ra3) obj, iJ2);
                break;
            case 2:
                ((Integer) obj2).getClass();
                int iJ3 = hv9.j(1);
                rk3.c(this.Y, this.V, this.W, (lu4) obj3, (ra3) obj, iJ3);
                break;
            default:
                ((Integer) obj2).intValue();
                wb9.b(hv9.j(i2 | 1), this.W, (x83) obj3, (ra3) obj, this.V);
                break;
        }
        return mm7Var;
    }

    public /* synthetic */ it2(int i, boolean z, long j, lu4 lu4Var, int i2) {
        this.U = 2;
        this.Y = i;
        this.V = z;
        this.W = j;
        this.X = lu4Var;
    }

    public /* synthetic */ it2(boolean z, long j, lu4 lu4Var, int i, int i2) {
        this.U = i2;
        this.V = z;
        this.W = j;
        this.X = lu4Var;
        this.Y = i;
    }
}
