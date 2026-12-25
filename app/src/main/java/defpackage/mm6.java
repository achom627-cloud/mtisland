package defpackage;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.concurrent.Executor;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class mm6 {
    public final int a;
    public final List b;
    public final ArrayList c;
    public final Executor d;
    public final m11 e;
    public final int f;
    public final Map g;

    public mm6(int i, ArrayList arrayList, ArrayList arrayList2, Executor executor, m11 m11Var, int i2, Map map) {
        executor.getClass();
        m11Var.getClass();
        map.getClass();
        this.a = i;
        this.b = arrayList;
        this.c = arrayList2;
        this.d = executor;
        this.e = m11Var;
        this.f = i2;
        this.g = map;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof mm6)) {
            return false;
        }
        mm6 mm6Var = (mm6) obj;
        return this.a == mm6Var.a && oz3.d(this.b, mm6Var.b) && this.c.equals(mm6Var.c) && oz3.d(this.d, mm6Var.d) && oz3.d(this.e, mm6Var.e) && this.f == mm6Var.f && oz3.d(this.g, mm6Var.g);
    }

    public final int hashCode() {
        int iHashCode = Integer.hashCode(this.a) * 31;
        List list = this.b;
        return (this.g.hashCode() + hi0.x(this.f, (this.e.hashCode() + ((this.d.hashCode() + ((this.c.hashCode() + ((iHashCode + (list == null ? 0 : list.hashCode())) * 31)) * 31)) * 31)) * 31, 31)) * 31;
    }

    public final String toString() {
        return "SessionConfigData(sessionType=" + this.a + ", inputConfiguration=" + this.b + ", outputConfigurations=" + this.c + ", executor=" + this.d + ", stateCallback=" + this.e + ", sessionTemplateId=" + this.f + ", sessionParameters=" + this.g + ", sessionColorSpace=" + ((Object) "null") + ')';
    }
}
