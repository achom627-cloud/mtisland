package defpackage;

import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class sh8 {
    public String a = "unknown-authority";
    public fa8 b = fa8.b;
    public xb8 c;

    public final boolean equals(Object obj) {
        if (!(obj instanceof sh8)) {
            return false;
        }
        sh8 sh8Var = (sh8) obj;
        return this.a.equals(sh8Var.a) && this.b.equals(sh8Var.b) && Objects.equals(this.c, sh8Var.c);
    }

    public final int hashCode() {
        return Objects.hash(this.a, this.b, null, this.c);
    }
}
