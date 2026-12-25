package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class gh2 {
    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof gh2) && ch2.b(10.0f, 10.0f) && ch2.b(40.0f, 40.0f) && ch2.b(10.0f, 10.0f) && ch2.b(40.0f, 40.0f);
    }

    public final int hashCode() {
        return Boolean.hashCode(true) + kq5.d(40.0f, kq5.d(10.0f, kq5.d(40.0f, Float.hashCode(10.0f) * 31, 31), 31), 31);
    }

    public final String toString() {
        String strC = ch2.c(10.0f);
        String strC2 = ch2.c(40.0f);
        return hi0.m(uq1.o("DpTouchBoundsExpansion(start=", strC, ", top=", strC2, ", end="), ch2.c(10.0f), ", bottom=", ch2.c(40.0f), ", isLayoutDirectionAware=true)");
    }
}
