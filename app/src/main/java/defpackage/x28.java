package defpackage;

import java.util.Arrays;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class x28 {
    public final dn a;
    public final my2 b;

    public /* synthetic */ x28(dn dnVar, my2 my2Var) {
        this.a = dnVar;
        this.b = my2Var;
    }

    public final boolean equals(Object obj) {
        if (obj == null || !(obj instanceof x28)) {
            return false;
        }
        x28 x28Var = (x28) obj;
        return u69.c(this.a, x28Var.a) && u69.c(this.b, x28Var.b);
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.a, this.b});
    }

    public final String toString() {
        gu3 gu3Var = new gu3(this);
        gu3Var.a(this.a, "key");
        gu3Var.a(this.b, "feature");
        return gu3Var.toString();
    }
}
