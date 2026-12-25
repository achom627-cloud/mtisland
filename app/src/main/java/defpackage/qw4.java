package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class qw4 implements x83 {
    public final /* synthetic */ int U;
    public final /* synthetic */ z83 V;
    public final /* synthetic */ int W;

    public /* synthetic */ qw4(int i, int i2, z83 z83Var) {
        this.U = i2;
        this.V = z83Var;
        this.W = i;
    }

    @Override // defpackage.x83
    public final Object c() {
        int i = this.U;
        int i2 = this.W;
        z83 z83Var = this.V;
        switch (i) {
            case 0:
                z83Var.n(Integer.valueOf(i2));
                return mm7.a;
            default:
                z83Var.n(Integer.valueOf(i2));
                return Boolean.TRUE;
        }
    }
}
