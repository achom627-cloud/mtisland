package defpackage;

import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class wd8 {
    public final pe8 a;
    public final Object b;

    public wd8(pe8 pe8Var) {
        this.b = null;
        c89.n(pe8Var, "status");
        this.a = pe8Var;
        c89.h(pe8Var, "cannot use OK status: %s", !pe8Var.f());
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && wd8.class == obj.getClass()) {
            wd8 wd8Var = (wd8) obj;
            if (this.a == wd8Var.a && Objects.equals(this.b, wd8Var.b)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(this.a, this.b);
    }

    public final String toString() {
        Object obj = this.b;
        if (obj != null) {
            j30 j30VarC = wd5.c(this);
            j30VarC.i(obj, "config");
            return j30VarC.toString();
        }
        j30 j30VarC2 = wd5.c(this);
        j30VarC2.i(this.a, "error");
        return j30VarC2.toString();
    }

    public wd8(Object obj) {
        this.b = obj;
        this.a = null;
    }
}
