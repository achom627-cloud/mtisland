package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class xz6 extends c07 {
    public s0 c;
    public int d;
    public int e;

    public xz6(long j, s0 s0Var) {
        super(j);
        this.c = s0Var;
    }

    @Override // defpackage.c07
    public final void a(c07 c07Var) {
        synchronized (os9.a) {
            c07Var.getClass();
            this.c = ((xz6) c07Var).c;
            this.d = ((xz6) c07Var).d;
            this.e = ((xz6) c07Var).e;
        }
    }

    @Override // defpackage.c07
    public final c07 b(long j) {
        return new xz6(j, this.c);
    }
}
