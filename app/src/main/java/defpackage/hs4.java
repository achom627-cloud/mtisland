package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class hs4 {
    public final int a;
    public final int b;

    public hs4(int i, int i2) {
        this.a = i;
        this.b = i2;
    }

    public final boolean a() {
        int i = this.a;
        return i != 0 && i == this.b;
    }

    public final boolean b() {
        return this.a != 0;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof hs4)) {
            return false;
        }
        hs4 hs4Var = (hs4) obj;
        return this.a == hs4Var.a && this.b == hs4Var.b;
    }

    public final int hashCode() {
        return Integer.hashCode(this.b) + (Integer.hashCode(this.a) * 31);
    }

    public final String toString() {
        return kq5.k(this.a, this.b, "MiniIntro(token=", ", playedToken=", ")");
    }
}
