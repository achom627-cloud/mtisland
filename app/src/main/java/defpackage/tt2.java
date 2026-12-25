package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class tt2 implements gt3 {
    public final lr3 a;
    public final ct3 b;
    public final Throwable c;

    public tt2(lr3 lr3Var, ct3 ct3Var, Throwable th) {
        this.a = lr3Var;
        this.b = ct3Var;
        this.c = th;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof tt2)) {
            return false;
        }
        tt2 tt2Var = (tt2) obj;
        return oz3.d(this.a, tt2Var.a) && oz3.d(this.b, tt2Var.b) && this.c.equals(tt2Var.c);
    }

    @Override // defpackage.gt3
    public final ct3 g() {
        return this.b;
    }

    public final int hashCode() {
        lr3 lr3Var = this.a;
        int iHashCode = lr3Var == null ? 0 : lr3Var.hashCode();
        return this.c.hashCode() + ((this.b.hashCode() + (iHashCode * 31)) * 31);
    }

    public final String toString() {
        return "ErrorResult(image=" + this.a + ", request=" + this.b + ", throwable=" + this.c + ")";
    }
}
