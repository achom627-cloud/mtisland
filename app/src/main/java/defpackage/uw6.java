package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class uw6 extends c07 {
    public rk5 c;
    public int d;

    public uw6(long j, rk5 rk5Var) {
        super(j);
        this.c = rk5Var;
    }

    @Override // defpackage.c07
    public final void a(c07 c07Var) {
        c07Var.getClass();
        uw6 uw6Var = (uw6) c07Var;
        synchronized (qs9.a) {
            this.c = uw6Var.c;
            this.d = uw6Var.d;
        }
    }

    @Override // defpackage.c07
    public final c07 b(long j) {
        return new uw6(j, this.c);
    }
}
