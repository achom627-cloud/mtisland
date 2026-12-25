package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class fp2 implements z83 {
    public final /* synthetic */ int U = 1;
    public final /* synthetic */ boolean V;
    public final /* synthetic */ long W;
    public final /* synthetic */ long X;
    public final /* synthetic */ pg1 Y;
    public final /* synthetic */ Object Z;
    public final /* synthetic */ Object a0;
    public final /* synthetic */ Object b0;

    public /* synthetic */ fp2(oy4 oy4Var, nv2 nv2Var, ln2 ln2Var, boolean z, pg1 pg1Var, long j, long j2) {
        this.Z = oy4Var;
        this.a0 = nv2Var;
        this.b0 = ln2Var;
        this.V = z;
        this.Y = pg1Var;
        this.W = j;
        this.X = j2;
    }

    @Override // defpackage.z83
    public final Object n(Object obj) {
        int i = this.U;
        mm7 mm7Var = mm7.a;
        Object obj2 = this.b0;
        Object obj3 = this.a0;
        Object obj4 = this.Z;
        switch (i) {
            case 0:
                j94 j94Var = (j94) obj;
                j94Var.getClass();
                j94.g(j94Var, null, new ij1(2132529120, true, new hp2((oy4) obj4, (nv2) obj3, (ln2) obj2, this.V, this.Y, this.W, this.X)), 3);
                break;
            default:
                j94 j94Var2 = (j94) obj;
                j94Var2.getClass();
                long j = this.W;
                long j2 = this.X;
                j94.g(j94Var2, null, new ij1(-402276960, true, new hp2(j, j2, (rt0) obj3, this.Y, (m85) obj4, (qz6) obj2, this.V)), 3);
                break;
        }
        return mm7Var;
    }

    public /* synthetic */ fp2(m85 m85Var, rt0 rt0Var, boolean z, long j, long j2, pg1 pg1Var, oy4 oy4Var) {
        this.Z = m85Var;
        this.a0 = rt0Var;
        this.V = z;
        this.W = j;
        this.X = j2;
        this.Y = pg1Var;
        this.b0 = oy4Var;
    }
}
