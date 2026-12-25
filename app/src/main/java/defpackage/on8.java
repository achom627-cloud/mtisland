package defpackage;

import java.util.Map;
import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class on8 {
    public final String a;
    public final Map b;

    public on8(String str, Map map) {
        c89.n(str, "policyName");
        this.a = str;
        c89.n(map, "rawConfigValue");
        this.b = map;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof on8) {
            on8 on8Var = (on8) obj;
            if (this.a.equals(on8Var.a) && this.b.equals(on8Var.b)) {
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
        j30VarC.i(this.a, "policyName");
        j30VarC.i(this.b, "rawConfigValue");
        return j30VarC.toString();
    }
}
