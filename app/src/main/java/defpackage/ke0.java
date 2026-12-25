package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class ke0 extends c1 {
    public final /* synthetic */ le0 b0;

    public ke0(le0 le0Var) {
        this.b0 = le0Var;
    }

    @Override // defpackage.c1
    public final String h() {
        ie0 ie0Var = (ie0) this.b0.U.get();
        if (ie0Var == null) {
            return "Completer object has been garbage collected, future will fail soon";
        }
        return "tag=[" + ie0Var.a + "]";
    }
}
