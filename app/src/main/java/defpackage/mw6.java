package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class mw6 extends c07 {
    public long c;

    public mw6(long j, long j2) {
        super(j);
        this.c = j2;
    }

    @Override // defpackage.c07
    public final void a(c07 c07Var) {
        c07Var.getClass();
        this.c = ((mw6) c07Var).c;
    }

    @Override // defpackage.c07
    public final c07 b(long j) {
        return new mw6(j, this.c);
    }
}
