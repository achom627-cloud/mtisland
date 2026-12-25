package defpackage;

import java.util.Iterator;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class nx6 implements fl1, Iterable, h34 {
    public final jv6 U;
    public final int V;
    public final z26 W;

    public nx6(jv6 jv6Var, int i, ta3 ta3Var, z26 z26Var) {
        this.U = jv6Var;
        this.V = i;
        this.W = z26Var;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof nx6)) {
            return false;
        }
        nx6 nx6Var = (nx6) obj;
        return nx6Var.V == this.V && nx6Var.U == this.U && nx6Var.W.equals(this.W);
    }

    public final int hashCode() {
        return this.W.hashCode() + ((this.U.hashCode() + (this.V * 31)) * 31);
    }

    @Override // java.lang.Iterable
    public final Iterator iterator() {
        return new ac2(this.U, this.V, null, this.W);
    }
}
