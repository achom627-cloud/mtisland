package defpackage;

import java.util.Iterator;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class kv6 implements fl1, Iterable, h34 {
    public final jv6 U;
    public final int V;
    public final int W;

    public kv6(jv6 jv6Var, int i, int i2) {
        this.U = jv6Var;
        this.V = i;
        this.W = i2;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof kv6)) {
            return false;
        }
        kv6 kv6Var = (kv6) obj;
        return kv6Var.V == this.V && kv6Var.W == this.W && kv6Var.U == this.U;
    }

    public final int hashCode() {
        return (this.U.hashCode() * 31) + this.V;
    }

    @Override // java.lang.Iterable
    public final Iterator iterator() {
        jv6 jv6Var = this.U;
        if (jv6Var.b0 != this.W) {
            lv6.f();
        }
        int i = this.V;
        jv6Var.j(i);
        return new ih3(jv6Var, i + 1, jv6Var.U[(i * 5) + 3] + i);
    }
}
