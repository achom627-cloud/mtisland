package defpackage;

import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class se8 {
    public final pe8 a;
    public final Object b;

    public se8(pe8 pe8Var, Object obj) {
        this.a = pe8Var;
        this.b = obj;
    }

    public static se8 a(pe8 pe8Var) {
        c89.n(pe8Var, "status");
        se8 se8Var = new se8(pe8Var, null);
        c89.h(pe8Var, "cannot use OK status: %s", !pe8Var.f());
        return se8Var;
    }

    public final boolean b() {
        return this.a == null;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof se8) {
            se8 se8Var = (se8) obj;
            if (b() == se8Var.b()) {
                if (b()) {
                    return Objects.equals(this.b, se8Var.b);
                }
                return this.a == se8Var.a;
            }
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(this.a, this.b);
    }

    public final String toString() {
        j30 j30VarC = wd5.c(this);
        pe8 pe8Var = this.a;
        if (pe8Var == null) {
            j30VarC.i(this.b, "value");
        } else {
            j30VarC.i(pe8Var, "error");
        }
        return j30VarC.toString();
    }
}
