package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public interface g96 {
    static lu4 b(lu4 lu4Var, float f) {
        if (f <= 0.0d) {
            tv3.a("invalid weight; must be greater than zero");
        }
        if (f > Float.MAX_VALUE) {
            f = Float.MAX_VALUE;
        }
        return lu4Var.c(new k74(f, true));
    }

    lu4 a(lu4 lu4Var);
}
