package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class gi7 implements z83 {
    public final /* synthetic */ int U;
    public final /* synthetic */ fi7 V;

    public /* synthetic */ gi7(fi7 fi7Var, int i) {
        this.U = i;
        this.V = fi7Var;
    }

    @Override // defpackage.z83
    public final Object n(Object obj) {
        int i = this.U;
        fi7 fi7Var = this.V;
        switch (i) {
            case 0:
                return new hi7(fi7Var, 0);
            default:
                return new hi7(fi7Var, 1);
        }
    }
}
