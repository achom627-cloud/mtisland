package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class fp6 extends jp6 {
    public final hp6 a;
    public final float b;
    public final float c;

    public fp6(hp6 hp6Var, float f, float f2) {
        this.a = hp6Var;
        this.b = f;
        this.c = f2;
    }

    public final float a() {
        hp6 hp6Var = this.a;
        return (float) Math.toDegrees(Math.atan((hp6Var.c - this.c) / (hp6Var.b - this.b)));
    }
}
