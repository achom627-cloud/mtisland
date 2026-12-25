package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class fq6 {
    public final ji5 a;
    public final ji5 b;
    public final kk0 c;
    public final long d;
    public long e;
    public float f;
    public float g;
    public long h;
    public long i;
    public qs7 j;

    public fq6() {
        Boolean bool = Boolean.FALSE;
        this.a = a5a.k(bool);
        this.b = a5a.k(bool);
        this.c = new kk0(2);
        this.d = vu4.a();
        this.e = ef1.i;
        this.f = 1.0f;
        this.g = 1.0f;
        this.h = qh7.b;
        this.i = 0L;
    }

    public final boolean a() {
        return ((Boolean) this.b.getValue()).booleanValue();
    }

    public final boolean b() {
        return ((Boolean) this.a.getValue()).booleanValue();
    }

    public final void c(boolean z) {
        ji5 ji5Var = this.a;
        boolean zBooleanValue = ((Boolean) ji5Var.getValue()).booleanValue();
        ji5 ji5Var2 = this.b;
        if (zBooleanValue && !z) {
            ji5Var2.setValue(Boolean.TRUE);
        } else if (z) {
            ji5Var2.setValue(Boolean.FALSE);
        }
        ji5Var.setValue(Boolean.valueOf(z));
    }
}
