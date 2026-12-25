package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class sc2 {
    public final String a;
    public final String b;
    public final float c;
    public final float d;
    public final float e;
    public final float f;
    public final float g;
    public final float h;
    public final int i;
    public final int j;

    public sc2(String str, String str2, float f, float f2, float f3, float f4, float f5, float f6, int i, int i2) {
        this.a = str;
        this.b = str2;
        this.c = f;
        this.d = f2;
        this.e = f3;
        this.f = f4;
        this.g = f5;
        this.h = f6;
        this.i = i;
        this.j = i2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof sc2)) {
            return false;
        }
        sc2 sc2Var = (sc2) obj;
        return this.a.equals(sc2Var.a) && this.b.equals(sc2Var.b) && Float.compare(this.c, sc2Var.c) == 0 && Float.compare(this.d, sc2Var.d) == 0 && Float.compare(this.e, sc2Var.e) == 0 && Float.compare(this.f, sc2Var.f) == 0 && Float.compare(this.g, sc2Var.g) == 0 && Float.compare(this.h, sc2Var.h) == 0 && this.i == sc2Var.i && this.j == sc2Var.j;
    }

    public final int hashCode() {
        return Integer.hashCode(this.j) + hi0.x(this.i, kq5.d(this.h, kq5.d(this.g, kq5.d(this.f, kq5.d(this.e, kq5.d(this.d, kq5.d(this.c, kq5.f(this.a.hashCode() * 31, 31, this.b), 31), 31), 31), 31), 31), 31), 31);
    }

    public final String toString() {
        StringBuilder sbO = uq1.o("DevicePreset(manufacturer=", this.a, ", codename=", this.b, ", positionX=");
        hi0.v(sbO, this.c, ", positionY=", this.d, ", width=");
        hi0.v(sbO, this.e, ", height=", this.f, ", cameraRadius=");
        hi0.v(sbO, this.g, ", screenRadius=", this.h, ", defaultMaxBrightness=");
        sbO.append(this.i);
        sbO.append(", screenWidth=");
        sbO.append(this.j);
        sbO.append(")");
        return sbO.toString();
    }
}
