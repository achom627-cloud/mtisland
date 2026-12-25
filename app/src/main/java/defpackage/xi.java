package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class xi implements fy7 {
    public final int a;
    public final String b;
    public final ji5 c = a5a.k(ow3.e);
    public final ji5 d = a5a.k(Boolean.TRUE);

    public xi(String str, int i) {
        this.a = i;
        this.b = str;
    }

    @Override // defpackage.fy7
    public final int a(dc2 dc2Var) {
        return e().d;
    }

    @Override // defpackage.fy7
    public final int b(dc2 dc2Var) {
        return e().b;
    }

    @Override // defpackage.fy7
    public final int c(dc2 dc2Var, d64 d64Var) {
        return e().c;
    }

    @Override // defpackage.fy7
    public final int d(dc2 dc2Var, d64 d64Var) {
        return e().a;
    }

    public final ow3 e() {
        return (ow3) this.c.getValue();
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof xi) {
            return this.a == ((xi) obj).a;
        }
        return false;
    }

    public final void f(boolean z) {
        this.d.setValue(Boolean.valueOf(z));
    }

    public final void g(az7 az7Var, int i) {
        int i2 = this.a;
        if (i == 0 || (i & i2) != 0) {
            this.c.setValue(az7Var.a.i(i2));
            f(az7Var.a.u(i2));
        }
    }

    public final int hashCode() {
        return this.a;
    }

    public final String toString() {
        return this.b + "(" + e().a + ", " + e().b + ", " + e().c + ", " + e().d + ")";
    }
}
