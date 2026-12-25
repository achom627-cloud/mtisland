package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
@wl6
public final class jy3 {
    public static final iy3 Companion = new iy3();
    public final String a;
    public final String b;
    public final String c;

    public /* synthetic */ jy3(int i, String str, String str2, String str3) {
        if (7 != (i & 7)) {
            mf9.d(i, 7, hy3.a.c());
            throw null;
        }
        this.a = str;
        this.b = str2;
        this.c = str3;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof jy3)) {
            return false;
        }
        jy3 jy3Var = (jy3) obj;
        return oz3.d(this.a, jy3Var.a) && oz3.d(this.b, jy3Var.b) && oz3.d(this.c, jy3Var.c);
    }

    public final int hashCode() {
        return this.c.hashCode() + kq5.f(this.a.hashCode() * 31, 31, this.b);
    }

    public final String toString() {
        return kq5.q(uq1.o("IntegrityRequest(installationId=", this.a, ", nonce=", this.b, ", integrityToken="), this.c, ")");
    }

    public jy3(String str, String str2, String str3) {
        str.getClass();
        str2.getClass();
        str3.getClass();
        this.a = str;
        this.b = str2;
        this.c = str3;
    }
}
