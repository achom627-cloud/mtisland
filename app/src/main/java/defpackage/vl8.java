package defpackage;

import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class vl8 extends qc8 {
    public final ia8 a;
    public final od8 b;
    public final ng5 c;
    public final oc8 d;

    public vl8(ng5 ng5Var, od8 od8Var, ia8 ia8Var, oc8 oc8Var) {
        c89.n(ng5Var, "method");
        this.c = ng5Var;
        c89.n(od8Var, "headers");
        this.b = od8Var;
        c89.n(ia8Var, "callOptions");
        this.a = ia8Var;
        c89.n(oc8Var, "pickDetailsConsumer");
        this.d = oc8Var;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && vl8.class == obj.getClass()) {
            vl8 vl8Var = (vl8) obj;
            if (this.a == vl8Var.a && this.b == vl8Var.b && this.c == vl8Var.c && Objects.equals(this.d, vl8Var.d)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(this.a, this.b, this.c, this.d);
    }

    public final String toString() {
        String string = this.c.toString();
        int length = string.length();
        String string2 = this.b.toString();
        int length2 = string2.length();
        String string3 = this.a.toString();
        StringBuilder sb = new StringBuilder(length + 17 + length2 + 13 + string3.length() + 1);
        hi0.w(sb, "[method=", string, " headers=", string2);
        sb.append(" callOptions=");
        sb.append(string3);
        sb.append(']');
        return sb.toString();
    }
}
