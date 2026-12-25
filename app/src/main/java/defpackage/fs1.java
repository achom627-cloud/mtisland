package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class fs1 extends j79 {
    public final z20 b;

    public fs1(z20 z20Var) {
        this.b = z20Var;
    }

    @Override // defpackage.j79
    public final int c(int i, int i2, d64 d64Var) {
        return this.b.a(i2, i, d64Var);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof fs1) && oz3.d(this.b, ((fs1) obj).b);
    }

    public final int hashCode() {
        return Float.hashCode(this.b.a);
    }

    public final String toString() {
        return "HorizontalCrossAxisAlignment(horizontal=" + this.b + ")";
    }
}
