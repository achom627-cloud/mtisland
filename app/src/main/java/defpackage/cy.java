package defpackage;

import java.util.List;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class cy {
    public static final List b = qz8.l(new cy(0), new cy(1), new cy(6), new cy(5), new cy(2), new cy(3), new cy(8), new cy(7));
    public final int a;

    public /* synthetic */ cy(int i) {
        this.a = i;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof cy) {
            return this.a == ((cy) obj).a;
        }
        return false;
    }

    public final int hashCode() {
        return Integer.hashCode(this.a);
    }

    public final String toString() {
        return "AwbMode(value=" + this.a + ')';
    }
}
