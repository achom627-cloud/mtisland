package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
final class am4 extends qu4 {
    public final int b;
    public final e83 c;
    public final float d;

    public am4(int i, e83 e83Var, float f) {
        this.b = i;
        this.c = e83Var;
        this.d = f;
    }

    @Override // defpackage.qu4
    public final ku4 d() {
        return new cm4(this.b, this.c, this.d);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof am4)) {
            return false;
        }
        am4 am4Var = (am4) obj;
        return this.b == am4Var.b && oz3.d(this.c, am4Var.c) && ch2.b(this.d, am4Var.d);
    }

    @Override // defpackage.qu4
    public final void g(ku4 ku4Var) {
        cm4 cm4Var = (cm4) ku4Var;
        cm4Var.p0.setValue(this.c);
        cm4Var.q0.setValue(new zl4());
        int i = cm4Var.i0;
        int i2 = this.b;
        float f = this.d;
        if (i == i2 && ch2.b(cm4Var.j0, f)) {
            return;
        }
        cm4Var.i0 = i2;
        cm4Var.j0 = f;
        cm4Var.Y0();
    }

    public final int hashCode() {
        return Float.hashCode(this.d) + ((this.c.hashCode() + hi0.x(this.b, hi0.x(1200, hi0.x(0, Integer.hashCode(3) * 31, 31), 31), 31)) * 31);
    }

    public final String toString() {
        String strC = ch2.c(this.d);
        StringBuilder sb = new StringBuilder("MarqueeModifierElement(iterations=3, animationMode=Immediately, delayMillis=1200, initialDelayMillis=");
        sb.append(this.b);
        sb.append(", spacing=");
        sb.append(this.c);
        sb.append(", velocity=");
        return kq5.q(sb, strC, ")");
    }
}
