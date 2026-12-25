package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class bz6 {
    public final int a;

    public bz6(int i) {
        this.a = i;
        if (i > 0) {
            return;
        }
        yv3.a("grid with no rows/columns");
    }

    public final boolean equals(Object obj) {
        if (obj instanceof bz6) {
            return this.a == ((bz6) obj).a;
        }
        return false;
    }

    public final int hashCode() {
        return -this.a;
    }
}
