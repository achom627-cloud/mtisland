package defpackage;

import java.util.List;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class q8 {
    public static final List b = qz8.l(new q8(0), new q8(1), new q8(2), new q8(3), new q8(4), new q8(5));
    public final int a;

    public /* synthetic */ q8(int i) {
        this.a = i;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof q8) {
            return this.a == ((q8) obj).a;
        }
        return false;
    }

    public final int hashCode() {
        return Integer.hashCode(this.a);
    }

    public final String toString() {
        return "AfMode(value=" + this.a + ')';
    }
}
