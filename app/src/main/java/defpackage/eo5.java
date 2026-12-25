package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class eo5 implements n93 {
    public final /* synthetic */ int U = 1;
    public final /* synthetic */ a01 V;
    public final /* synthetic */ int W;
    public final /* synthetic */ ao5 X;
    public final /* synthetic */ boolean Y;
    public final /* synthetic */ boolean Z;
    public final /* synthetic */ long a0;
    public final /* synthetic */ boolean b0;
    public final /* synthetic */ Object c0;

    public /* synthetic */ eo5(a01 a01Var, ht0 ht0Var, int i, ao5 ao5Var, boolean z, boolean z2, long j, boolean z3) {
        this.V = a01Var;
        this.c0 = ht0Var;
        this.W = i;
        this.X = ao5Var;
        this.Y = z;
        this.Z = z2;
        this.a0 = j;
        this.b0 = z3;
    }

    @Override // defpackage.n93
    public final Object k(Object obj, Object obj2) {
        int i = this.U;
        mm7 mm7Var = mm7.a;
        Object obj3 = this.c0;
        switch (i) {
            case 0:
                ((Integer) obj2).getClass();
                ie9.b((lu4) obj3, this.V, this.W, this.X, this.Y, this.Z, this.a0, this.b0, (ra3) obj, hv9.j(4097));
                break;
            default:
                ht0 ht0Var = (ht0) obj3;
                ra3 ra3Var = (ra3) obj;
                int iIntValue = ((Integer) obj2).intValue();
                if (!ra3Var.R(iIntValue & 1, (iIntValue & 3) != 2)) {
                    ra3Var.U();
                } else {
                    a01 a01Var = this.V;
                    iu0 iu0Var = a01Var.a;
                    iu0Var.getClass();
                    iu0 iu0Var2 = iu0.N0;
                    int i2 = this.W;
                    ao5 ao5Var = this.X;
                    boolean z = this.Y;
                    boolean z2 = this.Z;
                    long j = this.a0;
                    boolean z3 = this.b0;
                    if ((iu0Var == iu0Var2 || iu0Var == iu0.O0) && ht0Var.n) {
                        ra3Var.a0(1097977608);
                        ie9.c(ht0Var.g, a01Var, ht0Var.c, ht0Var.k, i2, ao5Var, z, z2, j, z3, ra3Var, 262144);
                        ra3Var.p(false);
                    } else {
                        ra3Var.a0(1097987834);
                        ie9.b(ht0Var.e, a01Var, i2, ao5Var, z, z2, j, z3, ra3Var, 4096);
                        ra3Var.p(false);
                    }
                }
                break;
        }
        return mm7Var;
    }

    public /* synthetic */ eo5(lu4 lu4Var, a01 a01Var, int i, ao5 ao5Var, boolean z, boolean z2, long j, boolean z3, int i2) {
        this.c0 = lu4Var;
        this.V = a01Var;
        this.W = i;
        this.X = ao5Var;
        this.Y = z;
        this.Z = z2;
        this.a0 = j;
        this.b0 = z3;
    }
}
