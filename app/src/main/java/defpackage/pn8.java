package defpackage;

import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class pn8 {
    public final yc8 a;
    public final Object b;

    public pn8(yc8 yc8Var, Object obj) {
        this.a = yc8Var;
        this.b = obj;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && pn8.class == obj.getClass()) {
            pn8 pn8Var = (pn8) obj;
            if (Objects.equals(this.a, pn8Var.a) && Objects.equals(this.b, pn8Var.b)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(this.a, this.b);
    }

    public final String toString() {
        j30 j30VarC = wd5.c(this);
        j30VarC.i(this.a, "provider");
        j30VarC.i(this.b, "config");
        return j30VarC.toString();
    }
}
