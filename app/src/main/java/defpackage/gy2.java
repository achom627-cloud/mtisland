package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class gy2 extends o87 {
    public final /* synthetic */ b96 e;
    public final /* synthetic */ hy2 f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public gy2(String str, b96 b96Var, hy2 hy2Var) {
        super(str, true);
        this.e = b96Var;
        this.f = hy2Var;
    }

    @Override // defpackage.o87
    public final long a() throws InterruptedException {
        a96 a96Var;
        b96 b96Var = this.e;
        try {
            a96Var = b96Var.g();
        } catch (Throwable th) {
            a96Var = new a96(b96Var, th, 2);
        }
        hy2 hy2Var = this.f;
        if (!hy2Var.X.contains(b96Var)) {
            return -1L;
        }
        hy2Var.Y.put(a96Var);
        return -1L;
    }
}
