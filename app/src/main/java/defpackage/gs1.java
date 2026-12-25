package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class gs1 extends j79 {
    public final a30 b;

    public gs1(a30 a30Var) {
        this.b = a30Var;
    }

    @Override // defpackage.j79
    public final int c(int i, int i2, d64 d64Var) {
        return this.b.a(i2, i);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof gs1) && oz3.d(this.b, ((gs1) obj).b);
    }

    public final int hashCode() {
        return Float.hashCode(this.b.a);
    }

    public final String toString() {
        return "VerticalCrossAxisAlignment(vertical=" + this.b + ")";
    }
}
