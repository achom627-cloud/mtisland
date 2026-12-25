package defpackage;

import java.util.List;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class p8 {
    public static final List b = qz8.l(new p8(0), new p8(1), new p8(2), new p8(3), new p8(4), new p8(5), new p8(6));
    public final int a;

    public /* synthetic */ p8(int i) {
        this.a = i;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof p8) {
            return this.a == ((p8) obj).a;
        }
        return false;
    }

    public final int hashCode() {
        return Integer.hashCode(this.a);
    }

    public final String toString() {
        return "AeMode(value=" + this.a + ')';
    }
}
