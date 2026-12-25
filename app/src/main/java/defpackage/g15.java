package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class g15 {
    public final int a;
    public final float b;
    public final float c;
    public final float d;
    public final long e;

    public g15(int i, float f, float f2, float f3, long j) {
        this.a = i;
        this.b = f;
        this.c = f2;
        this.d = f3;
        this.e = j;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && g15.class == obj.getClass()) {
            g15 g15Var = (g15) obj;
            return this.c == g15Var.c && this.d == g15Var.d && this.b == g15Var.b && this.a == g15Var.a && this.e == g15Var.e;
        }
        return false;
    }

    public final int hashCode() {
        return Long.hashCode(this.e) + hi0.x(this.a, kq5.d(this.b, kq5.d(this.d, Float.hashCode(this.c) * 31, 31), 31), 31);
    }

    public final String toString() {
        return "NavigationEvent(touchX=" + this.c + ", touchY=" + this.d + ", progress=" + this.b + ", swipeEdge=" + this.a + ", frameTimeMillis=" + this.e + ')';
    }
}
