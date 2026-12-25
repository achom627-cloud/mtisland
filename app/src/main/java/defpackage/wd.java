package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class wd implements z83 {
    public final /* synthetic */ int U;
    public final /* synthetic */ de2 V;

    public /* synthetic */ wd(de2 de2Var, int i) {
        this.U = i;
        this.V = de2Var;
    }

    @Override // defpackage.z83
    public final Object n(Object obj) {
        int i = this.U;
        de2 de2Var = this.V;
        switch (i) {
            case 0:
                de2Var.show();
                return new j4(1, de2Var);
            default:
                if (de2Var.Z.a) {
                    de2Var.Y.c();
                }
                return mm7.a;
        }
    }
}
