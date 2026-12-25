package defpackage;

import java.util.Collections;
import java.util.HashMap;
import java.util.Map;
import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class al8 {
    public final yk8 a;
    public final Map b;
    public final Map c;
    public final dn8 d;
    public final Object e;
    public final Map f;

    public al8(yk8 yk8Var, HashMap map, HashMap map2, dn8 dn8Var, Object obj, Map map3) {
        this.a = yk8Var;
        this.b = uq1.p(map);
        this.c = uq1.p(map2);
        this.d = dn8Var;
        this.e = obj;
        this.f = map3 != null ? Collections.unmodifiableMap(new HashMap(map3)) : null;
    }

    public final zk8 a() {
        if (this.c.isEmpty() && this.b.isEmpty() && this.a == null) {
            return null;
        }
        return new zk8(this);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && al8.class == obj.getClass()) {
            al8 al8Var = (al8) obj;
            if (Objects.equals(this.a, al8Var.a) && Objects.equals(this.b, al8Var.b) && Objects.equals(this.c, al8Var.c) && Objects.equals(this.d, al8Var.d) && Objects.equals(this.e, al8Var.e)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(this.a, this.b, this.c, this.d, this.e);
    }

    public final String toString() {
        j30 j30VarC = wd5.c(this);
        j30VarC.i(this.a, "defaultMethodConfig");
        j30VarC.i(this.b, "serviceMethodMap");
        j30VarC.i(this.c, "serviceMap");
        j30VarC.i(this.d, "retryThrottling");
        j30VarC.i(this.e, "loadBalancingConfig");
        return j30VarC.toString();
    }
}
