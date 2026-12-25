package defpackage;

import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class ae8 {
    public final se8 a;
    public final fa8 b;
    public final wd8 c;

    public ae8(se8 se8Var, fa8 fa8Var, wd8 wd8Var) {
        this.a = se8Var;
        c89.n(fa8Var, "attributes");
        this.b = fa8Var;
        this.c = wd8Var;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof ae8)) {
            return false;
        }
        ae8 ae8Var = (ae8) obj;
        return Objects.equals(this.a, ae8Var.a) && Objects.equals(this.b, ae8Var.b) && Objects.equals(this.c, ae8Var.c);
    }

    public final int hashCode() {
        return Objects.hash(this.a, this.b, this.c);
    }

    public final String toString() {
        j30 j30VarC = wd5.c(this);
        j30VarC.i(this.a.toString(), "addressesOrError");
        j30VarC.i(this.b, "attributes");
        j30VarC.i(this.c, "serviceConfigOrError");
        return j30VarC.toString();
    }
}
