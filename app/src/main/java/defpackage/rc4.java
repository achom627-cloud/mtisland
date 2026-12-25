package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class rc4 {
    public final long a;
    public final long b;

    public rc4(long j, long j2) {
        this.a = j;
        this.b = j2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof rc4)) {
            return false;
        }
        rc4 rc4Var = (rc4) obj;
        return ef1.d(this.a, rc4Var.a) && Float.compare(0.87f, 0.87f) == 0 && ch2.b(28.0f, 28.0f) && Float.compare(3.0f, 3.0f) == 0 && ch2.b(1.5f, 1.5f) && Float.compare(25.0f, 25.0f) == 0 && Float.compare(0.8f, 0.8f) == 0 && ch2.b(0.75f, 0.75f) && Float.compare(0.3f, 0.3f) == 0 && ef1.d(this.b, rc4Var.b);
    }

    public final int hashCode() {
        int i = ef1.k;
        return Long.hashCode(this.b) + kq5.d(0.3f, kq5.d(0.75f, kq5.d(0.8f, kq5.d(25.0f, kq5.d(1.5f, kq5.d(3.0f, kq5.d(28.0f, kq5.d(0.87f, Long.hashCode(this.a) * 31, 31), 31), 31), 31), 31), 31), 31), 31);
    }

    public final String toString() {
        String strJ = ef1.j(this.a);
        String strC = ch2.c(28.0f);
        String strC2 = ch2.c(1.5f);
        String strC3 = ch2.c(0.75f);
        String strJ2 = ef1.j(this.b);
        StringBuilder sbO = uq1.o("LightParams(lightColor=", strJ, ", intensity=0.87, rimWidth=", strC, ", rimFalloff=3.0, edgeWidth=");
        hi0.w(sbO, strC2, ", lightSpread=25.0, lightFocus=0.8, topWidth=", strC3, ", topIntensity=0.3, topColor=");
        return kq5.q(sbO, strJ2, ")");
    }
}
