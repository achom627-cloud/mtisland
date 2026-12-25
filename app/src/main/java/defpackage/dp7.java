package defpackage;

import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.Map;
import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class dp7 {
    public final ag0 a;
    public final Map b;
    public final Set c;
    public c56 d;

    public /* synthetic */ dp7(ag0 ag0Var, LinkedHashMap linkedHashMap, c56 c56Var, int i) {
        this((i & 1) != 0 ? new ag0(0) : ag0Var, (i & 2) != 0 ? new LinkedHashMap() : linkedHashMap, new LinkedHashSet(), (i & 8) != 0 ? null : c56Var);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof dp7)) {
            return false;
        }
        dp7 dp7Var = (dp7) obj;
        return oz3.d(this.a, dp7Var.a) && oz3.d(this.b, dp7Var.b) && oz3.d(this.c, dp7Var.c) && oz3.d(this.d, dp7Var.d);
    }

    public final int hashCode() {
        int iHashCode = (this.c.hashCode() + ((this.b.hashCode() + (this.a.hashCode() * 31)) * 31)) * 31;
        c56 c56Var = this.d;
        return iHashCode + (c56Var == null ? 0 : Integer.hashCode(c56Var.a));
    }

    public final String toString() {
        return "InfoBundle(options=" + this.a + ", tags=" + this.b + ", listeners=" + this.c + ", template=" + this.d + ')';
    }

    public dp7(ag0 ag0Var, Map map, Set set, c56 c56Var) {
        ag0Var.getClass();
        map.getClass();
        this.a = ag0Var;
        this.b = map;
        this.c = set;
        this.d = c56Var;
    }
}
