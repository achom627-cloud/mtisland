package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class en6 implements x83 {
    public final /* synthetic */ int U;
    public final /* synthetic */ boolean V;
    public final /* synthetic */ x83 W;
    public final /* synthetic */ x83 X;

    public /* synthetic */ en6(boolean z, x83 x83Var, x83 x83Var2, int i) {
        this.U = i;
        this.V = z;
        this.W = x83Var;
        this.X = x83Var2;
    }

    @Override // defpackage.x83
    public final Object c() {
        int i = this.U;
        mm7 mm7Var = mm7.a;
        x83 x83Var = this.X;
        x83 x83Var2 = this.W;
        boolean z = this.V;
        switch (i) {
            case 0:
                if (!z) {
                    x83Var2.c();
                } else {
                    x83Var.c();
                }
                break;
            default:
                if (!z) {
                    x83Var.c();
                } else {
                    x83Var2.c();
                }
                break;
        }
        return mm7Var;
    }
}
