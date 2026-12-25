package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class cp0 {
    public final mt0 a;
    public final cm b;
    public final am c;
    public final g70 d;
    public final boolean e;
    public final float f;
    public final boolean g;
    public final boolean h;

    public cp0(mt0 mt0Var, cm cmVar, am amVar, g70 g70Var, boolean z, float f, boolean z2, boolean z3) {
        mt0Var.getClass();
        cmVar.getClass();
        amVar.getClass();
        g70Var.getClass();
        this.a = mt0Var;
        this.b = cmVar;
        this.c = amVar;
        this.d = g70Var;
        this.e = z;
        this.f = f;
        this.g = z2;
        this.h = z3;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof cp0)) {
            return false;
        }
        cp0 cp0Var = (cp0) obj;
        return this.a == cp0Var.a && this.b == cp0Var.b && this.c == cp0Var.c && this.d == cp0Var.d && this.e == cp0Var.e && Float.compare(this.f, cp0Var.f) == 0 && this.g == cp0Var.g && this.h == cp0Var.h;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.h) + kq5.g(kq5.d(this.f, kq5.g((this.d.hashCode() + ((this.c.hashCode() + ((this.b.hashCode() + (this.a.hashCode() * 31)) * 31)) * 31)) * 31, 31, this.e), 31), 31, this.g);
    }

    public final String toString() {
        return "CapsuleBehaviorParams(capsuleMode=" + this.a + ", animationStyle=" + this.b + ", animationSpeed=" + this.c + ", animationBounceIntensity=" + this.d + ", reduceAnimations=" + this.e + ", animationSpeedRatio=" + this.f + ", sideBubblesFirstOnLeft=" + this.g + ", sideBubblesSmall=" + this.h + ")";
    }
}
