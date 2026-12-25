package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class ci4 extends qu4 {
    public final int b;
    public final int c;

    public ci4(int i, int i2) {
        this.b = i;
        this.c = i2;
    }

    @Override // defpackage.qu4
    public final ku4 d() {
        di4 di4Var = new di4();
        di4Var.i0 = this.b;
        di4Var.j0 = this.c;
        return di4Var;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ci4)) {
            return false;
        }
        ci4 ci4Var = (ci4) obj;
        return this.b == ci4Var.b && this.c == ci4Var.c;
    }

    @Override // defpackage.qu4
    public final void g(ku4 ku4Var) {
        di4 di4Var = (di4) ku4Var;
        di4Var.getClass();
        di4Var.i0 = this.b;
        di4Var.j0 = this.c;
    }

    public final int hashCode() {
        return Integer.hashCode(this.c) + (Integer.hashCode(this.b) * 31);
    }

    public final String toString() {
        return kq5.k(this.b, this.c, "LottieAnimationSizeElement(width=", ", height=", ")");
    }
}
