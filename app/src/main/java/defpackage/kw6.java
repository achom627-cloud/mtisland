package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class kw6 extends c07 {
    public float c;

    public kw6(float f, long j) {
        super(j);
        this.c = f;
    }

    @Override // defpackage.c07
    public final void a(c07 c07Var) {
        c07Var.getClass();
        this.c = ((kw6) c07Var).c;
    }

    @Override // defpackage.c07
    public final c07 b(long j) {
        return new kw6(this.c, j);
    }
}
