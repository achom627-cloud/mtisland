package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class eb1 {
    public final boolean a;
    public final boolean b;
    public final String c;

    public eb1(String str, boolean z, boolean z2) {
        this.a = z;
        this.b = z2;
        this.c = str;
    }

    public static eb1 a(eb1 eb1Var, boolean z, String str, int i) {
        boolean z2 = (i & 1) != 0 ? eb1Var.a : false;
        if ((i & 2) != 0) {
            z = eb1Var.b;
        }
        if ((i & 4) != 0) {
            str = eb1Var.c;
        }
        eb1Var.getClass();
        str.getClass();
        return new eb1(str, z2, z);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof eb1)) {
            return false;
        }
        eb1 eb1Var = (eb1) obj;
        return this.a == eb1Var.a && this.b == eb1Var.b && this.c.equals(eb1Var.c);
    }

    public final int hashCode() {
        return this.c.hashCode() + kq5.g(Boolean.hashCode(this.a) * 31, 31, this.b);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("ChooseWidgetState(isLoading=");
        sb.append(this.a);
        sb.append(", isSearching=");
        sb.append(this.b);
        sb.append(", searchingText=");
        return kq5.q(sb, this.c, ")");
    }
}
