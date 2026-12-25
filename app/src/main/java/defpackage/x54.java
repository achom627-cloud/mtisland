package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class x54 {
    public static final x54 a;

    static {
        x54 x54Var = new x54();
        if (ch2.a(0.0f, 0.0f) < 0 || ch2.a(0.0f, 0.0f) < 0 || ch2.a(0.0f, 0.0f) < 0 || ch2.a(0.0f, 0.0f) < 0) {
            uv3.a("Layer outsets must be non-negative");
        }
        a = x54Var;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof x54) && ch2.b(0.0f, 0.0f) && ch2.b(0.0f, 0.0f) && ch2.b(0.0f, 0.0f) && ch2.b(0.0f, 0.0f);
    }

    public final int hashCode() {
        return Float.hashCode(0.0f) + kq5.d(0.0f, kq5.d(0.0f, Float.hashCode(0.0f) * 31, 31), 31);
    }

    public final String toString() {
        String strC = ch2.c(0.0f);
        String strC2 = ch2.c(0.0f);
        return hi0.m(uq1.o("LayerOutsets(left=", strC, ", top=", strC2, ", right="), ch2.c(0.0f), ", bottom=", ch2.c(0.0f), ")");
    }
}
