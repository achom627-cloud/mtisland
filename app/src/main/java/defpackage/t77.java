package defpackage;

import java.util.AbstractSet;
import java.util.Map;
import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class t77 {
    public final String a;
    public final Map b;
    public final Set c;
    public final Set d;

    public t77(String str, Map map, AbstractSet abstractSet, AbstractSet abstractSet2) {
        abstractSet.getClass();
        this.a = str;
        this.b = map;
        this.c = abstractSet;
        this.d = abstractSet2;
    }

    public final boolean equals(Object obj) {
        Set set;
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof t77)) {
            return false;
        }
        t77 t77Var = (t77) obj;
        if (!this.a.equals(t77Var.a) || !this.b.equals(t77Var.b) || !oz3.d(this.c, t77Var.c)) {
            return false;
        }
        Set set2 = this.d;
        if (set2 == null || (set = t77Var.d) == null) {
            return true;
        }
        return set2.equals(set);
    }

    public final int hashCode() {
        return this.c.hashCode() + ((this.b.hashCode() + (this.a.hashCode() * 31)) * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("\n            |TableInfo {\n            |    name = '");
        sb.append(this.a);
        sb.append("',\n            |    columns = {");
        sb.append(g8a.e(df1.g0(this.b.values(), new x06(6))));
        sb.append("\n            |    foreignKeys = {");
        sb.append(g8a.e(this.c));
        sb.append("\n            |    indices = {");
        Set set = this.d;
        sb.append(g8a.e(set != null ? df1.g0(set, new x06(7)) : kr2.U));
        sb.append("\n            |}\n        ");
        return s27.h(sb.toString());
    }
}
