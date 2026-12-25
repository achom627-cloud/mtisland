package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class u86 extends a69 {
    @Override // defpackage.a69
    public final void e(kp6 kp6Var, float f, float f2) {
        float f3 = f2 * f;
        kp6Var.d(f3, 180.0f, 90.0f);
        float f4 = f3 * 2.0f;
        gp6 gp6Var = new gp6(0.0f, 0.0f, f4, f4);
        gp6Var.f = 180.0f;
        gp6Var.g = 90.0f;
        kp6Var.f.add(gp6Var);
        ep6 ep6Var = new ep6(gp6Var);
        kp6Var.a(180.0f);
        kp6Var.g.add(ep6Var);
        kp6Var.d = 270.0f;
        float f5 = (0.0f + f4) * 0.5f;
        float f6 = (f4 - 0.0f) / 2.0f;
        kp6Var.b = (((float) Math.cos(Math.toRadians(270.0d))) * f6) + f5;
        kp6Var.c = (f6 * ((float) Math.sin(Math.toRadians(270.0d)))) + f5;
    }
}
