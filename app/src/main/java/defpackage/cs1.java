package defpackage;

import java.util.LinkedHashMap;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public abstract class cs1 {
    public final LinkedHashMap a = new LinkedHashMap();

    public abstract Object a(bs1 bs1Var);

    public final boolean equals(Object obj) {
        if (obj instanceof cs1) {
            return oz3.d(this.a, ((cs1) obj).a);
        }
        return false;
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    public final String toString() {
        return "CreationExtras(extras=" + this.a + ")";
    }
}
