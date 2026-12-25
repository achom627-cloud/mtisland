package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class ny6 extends ry6 {
    public final xa3 a;

    public ny6(xa3 xa3Var) {
        this.a = xa3Var;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof ny6) && this.a == ((ny6) obj).a;
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    public final String toString() {
        xa3 xa3Var = this.a;
        StringBuilder sb = new StringBuilder(String.valueOf(xa3Var).length() + 17);
        sb.append("ErrorResponse(e=");
        sb.append(xa3Var);
        sb.append(')');
        return sb.toString();
    }
}
