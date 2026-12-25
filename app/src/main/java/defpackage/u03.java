package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class u03 implements n93 {
    public final /* synthetic */ int U = 0;
    public final /* synthetic */ float V;
    public final /* synthetic */ int W;
    public final /* synthetic */ Object X;
    public final /* synthetic */ Object Y;
    public final /* synthetic */ Object Z;

    public /* synthetic */ u03(a01 a01Var, a01 a01Var2, ht0 ht0Var, float f, int i) {
        this.X = a01Var;
        this.Y = a01Var2;
        this.Z = ht0Var;
        this.V = f;
        this.W = i;
    }

    @Override // defpackage.n93
    public final Object k(Object obj, Object obj2) {
        int i = this.U;
        mm7 mm7Var = mm7.a;
        int i2 = this.W;
        Object obj3 = this.Z;
        Object obj4 = this.Y;
        Object obj5 = this.X;
        switch (i) {
            case 0:
                ((Integer) obj2).getClass();
                int iJ = hv9.j(i2 | 1);
                hz9.a((a01) obj5, (a01) obj4, (ht0) obj3, this.V, (ra3) obj, iJ);
                break;
            default:
                ((Integer) obj2).intValue();
                int iJ2 = hv9.j(i2 | 1);
                m49.a((lu4) obj5, (float[]) obj4, this.V, (z83) obj3, (ra3) obj, iJ2);
                break;
        }
        return mm7Var;
    }

    public /* synthetic */ u03(lu4 lu4Var, float[] fArr, float f, z83 z83Var, int i) {
        this.X = lu4Var;
        this.Y = fArr;
        this.V = f;
        this.Z = z83Var;
        this.W = i;
    }
}
