package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class ib extends e5a {
    public final int a;

    public ib(int i) {
        this.a = i;
    }

    public final boolean equals(Object obj) {
        return (obj instanceof ib) && ((ib) obj).a == this.a;
    }

    public final int hashCode() {
        return this.a * 31;
    }
}
