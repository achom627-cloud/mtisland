package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class km8 implements nm8 {
    public final /* synthetic */ int a;
    public final /* synthetic */ int b;

    public /* synthetic */ km8(dk8 dk8Var, int i, int i2) {
        this.a = i2;
        this.b = i;
    }

    @Override // defpackage.nm8
    public final void a(cn8 cn8Var) {
        int i = this.a;
        int i2 = this.b;
        switch (i) {
            case 0:
                cn8Var.a.k(i2);
                break;
            case 1:
                cn8Var.a.t(i2);
                break;
            default:
                cn8Var.a.l(i2);
                break;
        }
    }
}
