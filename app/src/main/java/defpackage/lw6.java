package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class lw6 extends c07 {
    public int c;

    public lw6(int i, long j) {
        super(j);
        this.c = i;
    }

    @Override // defpackage.c07
    public final void a(c07 c07Var) {
        c07Var.getClass();
        this.c = ((lw6) c07Var).c;
    }

    @Override // defpackage.c07
    public final c07 b(long j) {
        return new lw6(this.c, j);
    }
}
