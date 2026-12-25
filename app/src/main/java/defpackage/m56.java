package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class m56 {
    public final int a;
    public final n63 b;
    public final int c;
    public final m63 d;

    public m56(int i, n63 n63Var, int i2, m63 m63Var) {
        this.a = i;
        this.b = n63Var;
        this.c = i2;
        this.d = m63Var;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof m56)) {
            return false;
        }
        m56 m56Var = (m56) obj;
        return this.a == m56Var.a && oz3.d(this.b, m56Var.b) && this.c == m56Var.c && this.d.equals(m56Var.d);
    }

    public final int hashCode() {
        return this.d.a.hashCode() + hi0.x(0, hi0.x(this.c, ((this.a * 31) + this.b.U) * 31, 31), 31);
    }

    public final String toString() {
        String str;
        int i = this.c;
        if (i == 0) {
            str = "Normal";
        } else {
            str = i == 1 ? "Italic" : "Invalid";
        }
        StringBuilder sb = new StringBuilder("ResourceFont(resId=");
        sb.append(this.a);
        sb.append(", weight=");
        sb.append(this.b);
        sb.append(", style=");
        return kq5.q(sb, str, ", loadingStrategy=Blocking)");
    }
}
