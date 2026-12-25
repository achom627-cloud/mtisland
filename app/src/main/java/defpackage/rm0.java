package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class rm0 implements tm0 {
    public final String a;
    public final String b;
    public final String c;

    public rm0(String str, String str2, String str3) {
        str.getClass();
        str2.getClass();
        str3.getClass();
        this.a = str;
        this.b = str2;
        this.c = str3;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof rm0)) {
            return false;
        }
        rm0 rm0Var = (rm0) obj;
        return oz3.d(this.a, rm0Var.a) && oz3.d(this.b, rm0Var.b) && oz3.d(this.c, rm0Var.c);
    }

    public final int hashCode() {
        return this.c.hashCode() + kq5.f(this.a.hashCode() * 31, 31, this.b);
    }

    public final String toString() {
        return kq5.q(uq1.o("SendBroadcast(action=", this.a, ", key=", this.b, ", value="), this.c, ")");
    }
}
