package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class tx9 extends np9 {
    public final /* synthetic */ xz9 b0;

    public tx9(xz9 xz9Var) {
        this.b0 = xz9Var;
    }

    @Override // defpackage.np9
    public final String c() {
        tr9 tr9Var = (tr9) this.b0.U.get();
        return tr9Var == null ? "Completer object has been garbage collected, future will fail soon" : kq5.o("tag=[", String.valueOf(tr9Var.a), "]");
    }
}
