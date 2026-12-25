package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class hy {
    public final gh5 a;
    public final eb5 b;

    public hy(gh5 gh5Var, eb5 eb5Var) {
        this.a = gh5Var;
        this.b = eb5Var;
        if ((gh5Var == null ? eb5Var : gh5Var) != null) {
            return;
        }
        ev2.o("At least one dispatcher (NavigationEventDispatcher or OnBackPressedDispatcher) must be non-null.");
        throw null;
    }

    public final void a(x1 x1Var) {
        gh5 gh5Var = this.a;
        if (gh5Var != null) {
            gh5.f(gh5Var, (fy) x1Var.b);
            return;
        }
        eb5 eb5Var = this.b;
        if (eb5Var == null) {
            ev2.r("Unreachable");
            return;
        }
        gy gyVar = (gy) x1Var.a;
        gyVar.getClass();
        ya5 ya5Var = new ya5(gyVar, new ab5(null, gyVar));
        gyVar.a.add(ya5Var);
        gh5.f(eb5Var.b().c, ya5Var);
    }

    public final void b(x1 x1Var) throws Exception {
        if (this.a != null) {
            ((fy) x1Var.b).e();
        } else if (this.b != null) {
            ((gy) x1Var.a).e();
        } else {
            ev2.r("Unreachable");
        }
    }
}
