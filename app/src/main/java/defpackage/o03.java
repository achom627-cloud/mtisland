package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class o03 {
    public final int a;

    static {
        qz8.l(new o03(0), new o03(1), new o03(2));
    }

    public /* synthetic */ o03(int i) {
        this.a = i;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof o03) {
            return this.a == ((o03) obj).a;
        }
        return false;
    }

    public final int hashCode() {
        return Integer.hashCode(this.a);
    }

    public final String toString() {
        return "FlashMode(value=" + this.a + ')';
    }
}
