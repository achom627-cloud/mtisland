package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class j35 {
    public final String a;
    public final String b;
    public final h35 c;
    public final zx2 d;

    public j35(String str, String str2, h35 h35Var, zx2 zx2Var) {
        this.a = str;
        this.b = str2;
        this.c = h35Var;
        this.d = zx2Var;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof j35)) {
            return false;
        }
        j35 j35Var = (j35) obj;
        return this.a.equals(j35Var.a) && oz3.d(this.b, j35Var.b) && this.c.equals(j35Var.c) && oz3.d(this.d, j35Var.d);
    }

    public final int hashCode() {
        return this.d.a.hashCode() + ((this.c.a.hashCode() + kq5.f(this.a.hashCode() * 31, 31, this.b)) * 961);
    }

    public final String toString() {
        StringBuilder sbO = uq1.o("NetworkRequest(url=", this.a, ", method=", this.b, ", headers=");
        sbO.append(this.c);
        sbO.append(", body=null, extras=");
        sbO.append(this.d);
        sbO.append(")");
        return sbO.toString();
    }
}
