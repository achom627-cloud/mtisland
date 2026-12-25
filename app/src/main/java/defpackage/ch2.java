package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class ch2 implements Comparable {
    public final float U;

    public static int a(float f, float f2) {
        if (Float.isNaN(f) || Float.isNaN(f2)) {
            return 0;
        }
        return Float.compare(f, f2);
    }

    public static final boolean b(float f, float f2) {
        return Float.compare(f, f2) == 0;
    }

    public static String c(float f) {
        if (Float.isNaN(f)) {
            return "Dp.Unspecified";
        }
        return f + ".dp";
    }

    @Override // java.lang.Comparable
    public final int compareTo(Object obj) {
        return a(this.U, ((ch2) obj).U);
    }

    public final boolean equals(Object obj) {
        if (obj instanceof ch2) {
            return Float.compare(this.U, ((ch2) obj).U) == 0;
        }
        return false;
    }

    public final int hashCode() {
        return Float.hashCode(this.U);
    }

    public final String toString() {
        return c(this.U);
    }
}
