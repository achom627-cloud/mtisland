package defpackage;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class sc8 {
    public final List a;
    public final fa8 b;
    public final Object c;

    public /* synthetic */ sc8(List list, fa8 fa8Var, Object obj) {
        c89.n(list, "addresses");
        this.a = Collections.unmodifiableList(new ArrayList(list));
        c89.n(fa8Var, "attributes");
        this.b = fa8Var;
        this.c = obj;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof sc8)) {
            return false;
        }
        sc8 sc8Var = (sc8) obj;
        return Objects.equals(this.a, sc8Var.a) && Objects.equals(this.b, sc8Var.b) && Objects.equals(this.c, sc8Var.c);
    }

    public final int hashCode() {
        return Objects.hash(this.a, this.b, this.c);
    }

    public final String toString() {
        j30 j30VarC = wd5.c(this);
        j30VarC.i(this.a, "addresses");
        j30VarC.i(this.c, "loadBalancingPolicyConfig");
        j30VarC.i(this.b, "attributes");
        return j30VarC.toString();
    }
}
