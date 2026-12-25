package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class g13 extends m44 {
    @Override // defpackage.z00
    public final Object f(l44 l44Var, float f) {
        return Float.valueOf(m(l44Var, f));
    }

    public final float l() {
        return m(this.c.d(), c());
    }

    public final float m(l44 l44Var, float f) {
        float f2;
        Object obj = l44Var.b;
        Object obj2 = l44Var.b;
        if (obj == null || l44Var.c == null) {
            ev2.r("Missing values for keyframe.");
            return 0.0f;
        }
        p00 p00Var = this.e;
        if (p00Var != null) {
            f2 = f;
            Float f3 = (Float) p00Var.y(l44Var.g, l44Var.h.floatValue(), (Float) obj2, (Float) l44Var.c, f2, d(), this.d);
            if (f3 != null) {
                return f3.floatValue();
            }
        } else {
            f2 = f;
        }
        if (l44Var.i == -3987645.8f) {
            l44Var.i = ((Float) obj2).floatValue();
        }
        float f4 = l44Var.i;
        if (l44Var.j == -3987645.8f) {
            l44Var.j = ((Float) l44Var.c).floatValue();
        }
        return et4.f(f4, l44Var.j, f2);
    }
}
