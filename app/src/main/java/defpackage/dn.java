package defpackage;

import java.util.Arrays;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class dn {
    public final int a;
    public final fw3 b;
    public final rm c;
    public final String d;

    public dn(fw3 fw3Var, rm rmVar, String str) {
        this.b = fw3Var;
        this.c = rmVar;
        this.d = str;
        this.a = Arrays.hashCode(new Object[]{fw3Var, rmVar, str});
    }

    public final boolean equals(Object obj) {
        if (obj == null) {
            return false;
        }
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof dn)) {
            return false;
        }
        dn dnVar = (dn) obj;
        return u69.c(this.b, dnVar.b) && u69.c(this.c, dnVar.c) && u69.c(this.d, dnVar.d);
    }

    public final int hashCode() {
        return this.a;
    }
}
