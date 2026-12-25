package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class wn7 {
    public final long a;
    public final String b;
    public final long c;

    public wn7(long j, long j2, String str) {
        str.getClass();
        this.a = j;
        this.b = str;
        this.c = j2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof wn7)) {
            return false;
        }
        wn7 wn7Var = (wn7) obj;
        return this.a == wn7Var.a && oz3.d(this.b, wn7Var.b) && this.c == wn7Var.c;
    }

    public final int hashCode() {
        return Long.hashCode(this.c) + kq5.f(Long.hashCode(this.a) * 31, 31, this.b);
    }

    public final String toString() {
        return "UnselectedApp(id=" + this.a + ", packageName=" + this.b + ", cardId=" + this.c + ")";
    }
}
