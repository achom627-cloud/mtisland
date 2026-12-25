package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class yh7 implements x83 {
    public final /* synthetic */ int U;
    public final /* synthetic */ fi7 V;

    public /* synthetic */ yh7(fi7 fi7Var, int i) {
        this.U = i;
        this.V = fi7Var;
    }

    @Override // defpackage.x83
    public final Object c() {
        int i = this.U;
        fi7 fi7Var = this.V;
        switch (i) {
            case 0:
                return Boolean.valueOf(!oz3.d(fi7Var.d.getValue(), fi7Var.a.u()) || fi7Var.g() || ((Boolean) fi7Var.i.getValue()).booleanValue());
            default:
                return Long.valueOf(fi7Var.b());
        }
    }
}
