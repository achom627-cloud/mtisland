package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class t74 {
    public final int a;
    public final int b;

    public t74(int i, int i2) {
        this.a = i;
        this.b = i2;
        if (!(i >= 0)) {
            yv3.a("negative start index");
        }
        if (i2 >= i) {
            return;
        }
        yv3.a("end index greater than start");
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof t74)) {
            return false;
        }
        t74 t74Var = (t74) obj;
        return this.a == t74Var.a && this.b == t74Var.b;
    }

    public final int hashCode() {
        return Integer.hashCode(this.b) + (Integer.hashCode(this.a) * 31);
    }

    public final String toString() {
        return kq5.k(this.a, this.b, "Interval(start=", ", end=", ")");
    }
}
