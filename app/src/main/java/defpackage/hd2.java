package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class hd2 implements k95 {
    public final /* synthetic */ jd2 a;

    public hd2(jd2 jd2Var) {
        this.a = jd2Var;
    }

    @Override // defpackage.k95
    public final void a(Object obj) {
        if (((fc4) obj) != null) {
            jd2 jd2Var = this.a;
            if (jd2Var.R0) {
                throw new IllegalStateException("Fragment " + jd2Var + " did not return a View from onCreateView() or this was called before onCreateView().");
            }
        }
    }
}
