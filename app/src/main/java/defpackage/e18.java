package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class e18 {
    public final float a;
    public final float b;

    public e18(float f, float f2) {
        this.a = f;
        this.b = f2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof e18)) {
            return false;
        }
        e18 e18Var = (e18) obj;
        return Float.compare(1.0f, 1.0f) == 0 && Float.compare(this.a, e18Var.a) == 0 && Float.compare(this.b, e18Var.b) == 0;
    }

    public final int hashCode() {
        return Float.hashCode(this.b) + kq5.d(this.a, Float.hashCode(1.0f) * 31, 31);
    }

    public final String toString() {
        return "ZoomValue(zoomRatio=1.0, minZoomRatio=" + this.a + ", maxZoomRatio=" + this.b + ')';
    }
}
