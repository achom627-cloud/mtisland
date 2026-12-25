package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class ak6 {
    public final zj6 a;
    public final zj6 b;
    public final boolean c;

    public ak6(zj6 zj6Var, zj6 zj6Var2, boolean z) {
        this.a = zj6Var;
        this.b = zj6Var2;
        this.c = z;
    }

    public static ak6 a(ak6 ak6Var, zj6 zj6Var, zj6 zj6Var2, boolean z, int i) {
        if ((i & 1) != 0) {
            zj6Var = ak6Var.a;
        }
        if ((i & 2) != 0) {
            zj6Var2 = ak6Var.b;
        }
        ak6Var.getClass();
        return new ak6(zj6Var, zj6Var2, z);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ak6)) {
            return false;
        }
        ak6 ak6Var = (ak6) obj;
        return oz3.d(this.a, ak6Var.a) && oz3.d(this.b, ak6Var.b) && this.c == ak6Var.c;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.c) + ((this.b.hashCode() + (this.a.hashCode() * 31)) * 31);
    }

    public final String toString() {
        return "Selection(start=" + this.a + ", end=" + this.b + ", handlesCrossed=" + this.c + ")";
    }
}
