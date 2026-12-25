package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class of3 {
    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof of3) && ch2.b(320.0f, 320.0f) && ch2.b(80.0f, 80.0f) && Float.compare(1.0f, 1.0f) == 0 && ch2.b(8.0f, 8.0f) && ch2.b(32.0f, 32.0f) && ch2.b(150.0f, 150.0f) && Float.compare(2.2f, 2.2f) == 0 && Float.compare(0.35f, 0.35f) == 0 && Float.compare(0.35f, 0.35f) == 0;
    }

    public final int hashCode() {
        return Float.hashCode(0.35f) + kq5.d(0.35f, kq5.d(2.2f, kq5.d(150.0f, kq5.d(32.0f, kq5.d(8.0f, kq5.d(1.0f, kq5.d(80.0f, Float.hashCode(320.0f) * 31, 31), 31), 31), 31), 31), 31), 31);
    }

    public final String toString() {
        String strC = ch2.c(320.0f);
        String strC2 = ch2.c(80.0f);
        String strC3 = ch2.c(8.0f);
        String strC4 = ch2.c(32.0f);
        String strC5 = ch2.c(150.0f);
        StringBuilder sbO = uq1.o("GradientParams(spread=", strC, ", extraSize=", strC2, ", verticalFactor=1.0, innerShadowWidth=");
        hi0.w(sbO, strC3, ", innerShadowBlur=", strC4, ", coreSpread=");
        return kq5.q(sbO, strC5, ", horizontalFactor=2.2, tailIntensity=0.35, shadowStrength=0.35)");
    }
}
