package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class km {
    public final Object a;
    public final int b;
    public final int c;
    public final String d;

    public km(Object obj, int i, int i2, String str) {
        this.a = obj;
        this.b = i;
        this.c = i2;
        this.d = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof km)) {
            return false;
        }
        km kmVar = (km) obj;
        return oz3.d(this.a, kmVar.a) && this.b == kmVar.b && this.c == kmVar.c && oz3.d(this.d, kmVar.d);
    }

    public final int hashCode() {
        Object obj = this.a;
        return this.d.hashCode() + hi0.x(this.c, hi0.x(this.b, (obj == null ? 0 : obj.hashCode()) * 31, 31), 31);
    }

    public final String toString() {
        return "MutableRange(item=" + this.a + ", start=" + this.b + ", end=" + this.c + ", tag=" + this.d + ")";
    }
}
