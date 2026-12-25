package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class vn5 implements n93 {
    public final /* synthetic */ int U;
    public final /* synthetic */ lu4 V;
    public final /* synthetic */ Object W;
    public final /* synthetic */ Object X;
    public final /* synthetic */ boolean Y;
    public final /* synthetic */ float Z;
    public final /* synthetic */ long a0;
    public final /* synthetic */ long b0;
    public final /* synthetic */ int c0;

    public /* synthetic */ vn5(oq3 oq3Var, int i, boolean z, long j, long j2, float f, lu4 lu4Var, x83 x83Var, int i2) {
        this.U = 2;
        this.W = oq3Var;
        this.c0 = i;
        this.Y = z;
        this.a0 = j;
        this.b0 = j2;
        this.Z = f;
        this.V = lu4Var;
        this.X = x83Var;
    }

    @Override // defpackage.n93
    public final Object k(Object obj, Object obj2) {
        int i = this.U;
        int i2 = this.c0;
        mm7 mm7Var = mm7.a;
        Object obj3 = this.X;
        Object obj4 = this.W;
        switch (i) {
            case 0:
                ((Integer) obj2).getClass();
                int iJ = hv9.j(i2 | 1);
                be9.c(this.V, (k21) obj4, (cp5) obj3, this.Y, this.Z, this.a0, this.b0, (ra3) obj, iJ);
                break;
            case 1:
                ((Integer) obj2).getClass();
                int iJ2 = hv9.j(i2 | 1);
                be9.c(this.V, (k21) obj4, (cp5) obj3, this.Y, this.Z, this.a0, this.b0, (ra3) obj, iJ2);
                break;
            default:
                ((Integer) obj2).getClass();
                int iJ3 = hv9.j(9);
                or.e((oq3) obj4, this.c0, this.Y, this.a0, this.b0, this.Z, this.V, (x83) obj3, (ra3) obj, iJ3);
                break;
        }
        return mm7Var;
    }

    public /* synthetic */ vn5(lu4 lu4Var, k21 k21Var, cp5 cp5Var, boolean z, float f, long j, long j2, int i, int i2) {
        this.U = i2;
        this.V = lu4Var;
        this.W = k21Var;
        this.X = cp5Var;
        this.Y = z;
        this.Z = f;
        this.a0 = j;
        this.b0 = j2;
        this.c0 = i;
    }
}
