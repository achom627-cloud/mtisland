package defpackage;

import java.util.List;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class rj7 implements g34 {
    public final pb1 U;
    public final String V;
    public final u34 W;
    public volatile List X;

    public rj7(pb1 pb1Var) {
        this.U = pb1Var;
        u8a.d(ya4.U, new nz2(13, this));
        this.V = "PluginConfigT";
        this.W = u34.U;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof rj7)) {
            return false;
        }
        rj7 rj7Var = (rj7) obj;
        return oz3.d(this.V, rj7Var.V) && this.U.equals(rj7Var.U);
    }

    public final int hashCode() {
        return this.V.hashCode() + (this.U.hashCode() * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder();
        int iOrdinal = this.W.ordinal();
        if (iOrdinal != 0) {
            if (iOrdinal == 1) {
                sb.append("in ");
            } else {
                if (iOrdinal != 2) {
                    ev2.m();
                    return null;
                }
                sb.append("out ");
            }
        }
        sb.append(this.V);
        return sb.toString();
    }
}
