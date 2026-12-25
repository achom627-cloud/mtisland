package defpackage;

import java.util.Map;
import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public abstract class bq8 {
    public transient to8 U;
    public transient zo8 V;

    public final Map a() {
        zo8 zo8Var = this.V;
        if (zo8Var != null) {
            return zo8Var;
        }
        dq8 dq8Var = (dq8) this;
        zo8 zo8Var2 = new zo8(dq8Var, dq8Var.W);
        this.V = zo8Var2;
        return zo8Var2;
    }

    public final Set b() {
        to8 to8Var = this.U;
        if (to8Var != null) {
            return to8Var;
        }
        dq8 dq8Var = (dq8) this;
        to8 to8Var2 = new to8(dq8Var, dq8Var.W);
        this.U = to8Var2;
        return to8Var2;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof bq8) {
            return a().equals(((bq8) obj).a());
        }
        return false;
    }

    public final int hashCode() {
        return ((zo8) a()).W.hashCode();
    }

    public final String toString() {
        return ((zo8) a()).W.toString();
    }
}
