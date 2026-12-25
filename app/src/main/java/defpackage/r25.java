package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class r25 {
    public final boolean a;
    public final int b;
    public final int c;

    public /* synthetic */ r25(int i) {
        this(0, 0, (i & 1) == 0);
    }

    public static r25 a(r25 r25Var, int i, int i2, int i3) {
        boolean z = r25Var.a;
        if ((i3 & 2) != 0) {
            i = r25Var.b;
        }
        if ((i3 & 4) != 0) {
            i2 = r25Var.c;
        }
        r25Var.getClass();
        return new r25(i, i2, z);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof r25)) {
            return false;
        }
        r25 r25Var = (r25) obj;
        return this.a == r25Var.a && this.b == r25Var.b && this.c == r25Var.c;
    }

    public final int hashCode() {
        return Integer.hashCode(this.c) + hi0.x(this.b, Boolean.hashCode(this.a) * 31, 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("State(active=");
        sb.append(this.a);
        sb.append(", above=");
        sb.append(this.b);
        sb.append(", below=");
        return hi0.j(this.c, ")", sb);
    }

    public r25(int i, int i2, boolean z) {
        this.a = z;
        this.b = i;
        this.c = i2;
    }
}
