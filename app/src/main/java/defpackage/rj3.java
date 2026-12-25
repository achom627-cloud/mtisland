package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class rj3 implements x83 {
    public final /* synthetic */ int U;
    public final /* synthetic */ sj3 V;

    public /* synthetic */ rj3(sj3 sj3Var, int i) {
        this.U = i;
        this.V = sj3Var;
    }

    @Override // defpackage.x83
    public final Object c() {
        int i = this.U;
        mm7 mm7Var = mm7.a;
        sj3 sj3Var = this.V;
        switch (i) {
            case 0:
                bk7 bk7Var = sj3Var.p0;
                if (bk7Var == null) {
                    throw j33.d("Font resolution state is not set.");
                }
                bk7Var.getValue();
                return mm7Var;
            default:
                bk7 bk7Var2 = sj3Var.p0;
                if (bk7Var2 == null) {
                    throw j33.d("Font resolution state is not set.");
                }
                bk7Var2.getValue();
                return mm7Var;
        }
    }
}
