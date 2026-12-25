package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class hw7 {
    public final sk2 a;
    public final sk2 b;
    public final sk2 c;

    public hw7(sk2 sk2Var, sk2 sk2Var2, sk2 sk2Var3) {
        this.a = sk2Var;
        this.b = sk2Var2;
        this.c = sk2Var3;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof hw7)) {
            return false;
        }
        hw7 hw7Var = (hw7) obj;
        return this.a.equals(hw7Var.a) && this.b.equals(hw7Var.b) && this.c.equals(hw7Var.c);
    }

    public final int hashCode() {
        return this.c.hashCode() + ((this.b.hashCode() + (this.a.hashCode() * 31)) * 31);
    }

    public final String toString() {
        return "WaveAnimationSpecs(waveHeightAnimationSpec=" + this.a + ", waveVelocityAnimationSpec=" + this.b + ", waveAppearanceAnimationSpec=" + this.c + ")";
    }
}
