package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class ms6 implements os6 {
    public final k21 a;

    static {
        g77 g77Var = k21.h1;
    }

    public ms6(k21 k21Var) {
        k21Var.getClass();
        this.a = k21Var;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof ms6) && oz3.d(this.a, ((ms6) obj).a);
    }

    @Override // defpackage.os6
    public final long getId() {
        return this.a.a;
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    public final String toString() {
        return "Card(card=" + this.a + ")";
    }
}
