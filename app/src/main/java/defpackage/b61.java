package defpackage;

import java.util.ArrayList;
import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class b61 {
    public static final b61 c = new b61(df1.r0(new ArrayList()), null);
    public final Set a;
    public final rv4 b;

    public b61(Set set, rv4 rv4Var) {
        this.a = set;
        this.b = rv4Var;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof b61)) {
            return false;
        }
        b61 b61Var = (b61) obj;
        return b61Var.a.equals(this.a) && oz3.d(b61Var.b, this.b);
    }

    public final int hashCode() {
        int iHashCode = (this.a.hashCode() + 1517) * 41;
        rv4 rv4Var = this.b;
        return iHashCode + (rv4Var != null ? rv4Var.hashCode() : 0);
    }
}
