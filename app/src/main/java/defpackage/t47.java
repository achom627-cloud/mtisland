package defpackage;

import android.util.Range;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class t47 {
    public final int a;
    public final int b;
    public final boolean c;
    public final lt7 d;
    public final boolean e;
    public final boolean f;
    public final boolean g;
    public final boolean h;
    public final Range i;
    public final boolean j;

    public t47(int i, int i2, boolean z, lt7 lt7Var, boolean z2, boolean z3, boolean z4, boolean z5, Range range, boolean z6) {
        lt7Var.getClass();
        range.getClass();
        this.a = i;
        this.b = i2;
        this.c = z;
        this.d = lt7Var;
        this.e = z2;
        this.f = z3;
        this.g = z4;
        this.h = z5;
        this.i = range;
        this.j = z6;
    }

    public static t47 a(t47 t47Var, boolean z, Range range, int i) {
        int i2 = t47Var.a;
        int i3 = t47Var.b;
        boolean z2 = t47Var.c;
        lt7 lt7Var = t47Var.d;
        boolean z3 = t47Var.e;
        boolean z4 = t47Var.f;
        boolean z5 = t47Var.g;
        if ((i & 256) != 0) {
            range = t47Var.i;
        }
        Range range2 = range;
        boolean z6 = t47Var.j;
        lt7Var.getClass();
        range2.getClass();
        return new t47(i2, i3, z2, lt7Var, z3, z4, z5, z, range2, z6);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof t47)) {
            return false;
        }
        t47 t47Var = (t47) obj;
        return this.a == t47Var.a && this.b == t47Var.b && this.c == t47Var.c && this.d == t47Var.d && this.e == t47Var.e && this.f == t47Var.f && this.g == t47Var.g && this.h == t47Var.h && oz3.d(this.i, t47Var.i) && this.j == t47Var.j;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.j) + ((this.i.hashCode() + kq5.g(kq5.g(kq5.g(kq5.g((this.d.hashCode() + kq5.g(hi0.x(this.b, Integer.hashCode(this.a) * 31, 31), 31, this.c)) * 31, 31, this.e), 31, this.f), 31, this.g), 31, this.h)) * 31);
    }

    public final String toString() {
        return "FeatureSettings(cameraMode=" + this.a + ", requiredMaxBitDepth=" + this.b + ", hasVideoCapture=" + this.c + ", videoStabilization=" + this.d + ", isUltraHdrOn=" + this.e + ", isHighSpeedOn=" + this.f + ", isFeatureComboInvocation=" + this.g + ", requiresFeatureComboQuery=" + this.h + ", targetFpsRange=" + this.i + ", isStrictFpsRequired=" + this.j + ')';
    }
}
