package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class tg7 implements x83 {
    public final /* synthetic */ int U;
    public final /* synthetic */ fi7 V;

    public /* synthetic */ tg7(fi7 fi7Var, int i) {
        this.U = i;
        this.V = fi7Var;
    }

    @Override // defpackage.x83
    public final Object c() {
        int i = this.U;
        fi7 fi7Var = this.V;
        switch (i) {
            case 0:
                return fi7Var.d.getValue();
            case 1:
                return fi7Var.f();
            case 2:
                return fi7Var.d.getValue();
            default:
                return fi7Var.f();
        }
    }
}
