package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public abstract class d79 {
    public static final /* synthetic */ int a = 0;

    public static final long a(float f, float f2) {
        return (((long) Float.floatToRawIntBits(f2)) & 4294967295L) | (Float.floatToRawIntBits(f) << 32);
    }

    public static final lu4 b(lu4 lu4Var, z83 z83Var) {
        return lu4Var.c(new ij2(z83Var));
    }

    public static final lu4 c(lu4 lu4Var, z83 z83Var) {
        return lu4Var.c(new oj2(z83Var));
    }

    public static final lu4 d(lu4 lu4Var, z83 z83Var) {
        return lu4Var.c(new pj2(z83Var));
    }

    public abstract boolean e(nn8 nn8Var);

    public abstract void f(nn8 nn8Var);
}
