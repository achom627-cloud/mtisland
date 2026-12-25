package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public enum mo5 {
    V("NONE"),
    W("GLASS"),
    X("LIGHT_GLASS"),
    Y("COLOR_SHIFT"),
    Z("HOLOGRAM"),
    a0("SPRINKLES"),
    b0("DITHER"),
    c0("PIXELATE"),
    d0("GLOW");

    public final int U;

    mo5(String str) {
        this.U = i;
    }

    public final pq3 a() {
        ft2 ft2Var = pq3.f0;
        int i = this.U;
        return (pq3) ((i < 0 || i >= ft2Var.b()) ? (pq3) df1.F(ft2Var) : ft2Var.get(i));
    }
}
