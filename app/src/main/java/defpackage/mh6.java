package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class mh6 implements x83 {
    public final /* synthetic */ int U;
    public final /* synthetic */ n93 V;
    public final /* synthetic */ long W;
    public final /* synthetic */ gr1 X;
    public final /* synthetic */ v94 Y;
    public final /* synthetic */ int Z;
    public final /* synthetic */ int a0;

    public /* synthetic */ mh6(n93 n93Var, long j, gr1 gr1Var, v94 v94Var, int i, int i2, int i3) {
        this.U = i3;
        this.V = n93Var;
        this.W = j;
        this.X = gr1Var;
        this.Y = v94Var;
        this.Z = i;
        this.a0 = i2;
    }

    @Override // defpackage.x83
    public final Object c() {
        int i = this.U;
        mm7 mm7Var = mm7.a;
        gr1 gr1Var = this.X;
        long j = this.W;
        n93 n93Var = this.V;
        switch (i) {
            case 0:
                n93Var.k(Long.valueOf(j), Boolean.TRUE);
                t7a.e(gr1Var, null, null, new b81(this.Y, this.Z, this.a0, null, 3), 3);
                break;
            case 1:
                n93Var.k(Long.valueOf(j), Boolean.TRUE);
                t7a.e(gr1Var, null, null, new b81(this.Y, this.Z, this.a0, null, 4), 3);
                break;
            default:
                n93Var.k(Long.valueOf(j), Boolean.TRUE);
                t7a.e(gr1Var, null, null, new b81(this.Y, this.Z, this.a0, null, 5), 3);
                break;
        }
        return mm7Var;
    }
}
