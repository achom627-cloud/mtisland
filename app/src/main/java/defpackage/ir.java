package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class ir implements jf2 {
    public final /* synthetic */ int a;
    public final /* synthetic */ qx0 b;

    public /* synthetic */ ir(qx0 qx0Var, int i) {
        this.a = i;
        this.b = qx0Var;
    }

    @Override // defpackage.jf2
    public final void a() {
        int i = this.a;
        qx0 qx0Var = this.b;
        switch (i) {
            case 0:
                qx0Var.n(new mu0(2, qx0Var, null));
                break;
            default:
                qx0Var.k.stopListening();
                break;
        }
    }
}
