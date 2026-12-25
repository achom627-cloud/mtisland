package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class mm {
    public final Object a;
    public final int b;
    public final int c;
    public final String d;

    public mm(Object obj, int i, int i2, String str) {
        this.a = obj;
        this.b = i;
        this.c = i2;
        this.d = str;
        if (i <= i2) {
            return;
        }
        wv3.a("Reversed range is not supported");
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof mm)) {
            return false;
        }
        mm mmVar = (mm) obj;
        return oz3.d(this.a, mmVar.a) && this.b == mmVar.b && this.c == mmVar.c && oz3.d(this.d, mmVar.d);
    }

    public final int hashCode() {
        Object obj = this.a;
        return this.d.hashCode() + hi0.x(this.c, hi0.x(this.b, (obj == null ? 0 : obj.hashCode()) * 31, 31), 31);
    }

    public final String toString() {
        return "Range(item=" + this.a + ", start=" + this.b + ", end=" + this.c + ", tag=" + this.d + ")";
    }

    public mm(Object obj, int i, int i2) {
        this(obj, i, i2, "");
    }
}
