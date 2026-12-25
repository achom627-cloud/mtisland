package defpackage;

import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class xq6 {
    public final Object a;

    public xq6(Object obj) {
        this.a = obj;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return obj != null && xq6.class == obj.getClass() && this.a.equals(((xq6) obj).a);
    }

    public final int hashCode() {
        return Objects.hash(this.a, null);
    }
}
