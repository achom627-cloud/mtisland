package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class uo7 implements ix5 {
    public final /* synthetic */ int a;
    public final /* synthetic */ vo7 b;

    public /* synthetic */ uo7(vo7 vo7Var, int i) {
        this.a = i;
        this.b = vo7Var;
    }

    @Override // defpackage.ix5
    public final Object get() {
        int i = this.a;
        vo7 vo7Var = this.b;
        switch (i) {
            case 0:
                return (ci0) vo7Var.a.n(((yh0) vo7Var.d.getValue()).a);
            default:
                return ((yh0) vo7Var.d.getValue()).b;
        }
    }
}
