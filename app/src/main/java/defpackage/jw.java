package defpackage;

import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class jw {
    public final g57 a;
    public final g57 b;
    public final ArrayList c;

    public jw(g57 g57Var, g57 g57Var2, ArrayList arrayList) {
        if (g57Var == null) {
            b66.d("Null primarySurfaceEdge");
            throw null;
        }
        this.a = g57Var;
        if (g57Var2 == null) {
            b66.d("Null secondarySurfaceEdge");
            throw null;
        }
        this.b = g57Var2;
        this.c = arrayList;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof jw)) {
            return false;
        }
        jw jwVar = (jw) obj;
        return this.a.equals(jwVar.a) && this.b.equals(jwVar.b) && this.c.equals(jwVar.c);
    }

    public final int hashCode() {
        return this.c.hashCode() ^ ((((this.a.hashCode() ^ 1000003) * 1000003) ^ this.b.hashCode()) * 1000003);
    }

    public final String toString() {
        return "In{primarySurfaceEdge=" + this.a + ", secondarySurfaceEdge=" + this.b + ", outConfigs=" + this.c + "}";
    }
}
