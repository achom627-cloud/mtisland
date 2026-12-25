package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
@wl6
public final class kv5 {
    public static final jv5 Companion = new jv5();
    public final int a;
    public final int b;
    public final int c;
    public final int d;
    public final int e;
    public final int f;
    public final int g;
    public final float h;

    public /* synthetic */ kv5(int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8, float f) {
        if (251 != (i & 251)) {
            mf9.d(i, 251, iv5.a.c());
            throw null;
        }
        this.a = i2;
        this.b = i3;
        if ((i & 4) == 0) {
            this.c = 0;
        } else {
            this.c = i4;
        }
        this.d = i5;
        this.e = i6;
        this.f = i7;
        this.g = i8;
        this.h = f;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof kv5)) {
            return false;
        }
        kv5 kv5Var = (kv5) obj;
        return this.a == kv5Var.a && this.b == kv5Var.b && this.c == kv5Var.c && this.d == kv5Var.d && this.e == kv5Var.e && this.f == kv5Var.f && this.g == kv5Var.g && Float.compare(this.h, kv5Var.h) == 0;
    }

    public final int hashCode() {
        return Float.hashCode(this.h) + hi0.x(this.g, hi0.x(this.f, hi0.x(this.e, hi0.x(this.d, hi0.x(this.c, hi0.x(this.b, Integer.hashCode(this.a) * 31, 31), 31), 31), 31), 31), 31);
    }

    public final String toString() {
        StringBuilder sbN = hi0.n(this.a, this.b, "ProfileInfo(screenWidth=", ", screenHeight=", ", orientation=");
        sbN.append(this.c);
        sbN.append(", capsuleWidth=");
        sbN.append(this.d);
        sbN.append(", capsuleHeight=");
        sbN.append(this.e);
        sbN.append(", capsuleX=");
        sbN.append(this.f);
        sbN.append(", capsuleY=");
        sbN.append(this.g);
        sbN.append(", capsuleAlpha=");
        sbN.append(this.h);
        sbN.append(")");
        return sbN.toString();
    }

    public kv5(int i, int i2, int i3, int i4, int i5, int i6, int i7, float f) {
        this.a = i;
        this.b = i2;
        this.c = i3;
        this.d = i4;
        this.e = i5;
        this.f = i6;
        this.g = i7;
        this.h = f;
    }
}
