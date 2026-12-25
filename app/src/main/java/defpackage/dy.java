package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class dy {
    public final float a;
    public final float b;
    public final float c;
    public final int d;
    public final long e;

    public dy(g15 g15Var) {
        g15Var.getClass();
        float f = g15Var.c;
        float f2 = g15Var.d;
        float f3 = g15Var.b;
        int i = g15Var.a;
        long j = g15Var.e;
        this.a = f;
        this.b = f2;
        this.c = f3;
        this.d = i;
        this.e = j;
    }

    public final String toString() {
        return "BackEventCompat(touchX=" + this.a + ", touchY=" + this.b + ", progress=" + this.c + ", swipeEdge=" + this.d + ", frameTimeMillis=" + this.e + ')';
    }
}
