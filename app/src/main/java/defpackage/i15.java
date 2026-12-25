package defpackage;

import java.util.LinkedHashSet;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public abstract class i15 {
    public x29 a;
    public boolean b;
    public gh5 c;

    public abstract void a();

    public abstract void b();

    public abstract void c(g15 g15Var);

    public abstract void d(g15 g15Var);

    public final void e() {
        gh5 gh5Var = this.c;
        if (gh5Var == null || !((LinkedHashSet) gh5Var.X).remove(this)) {
            return;
        }
        l15 l15Var = (l15) gh5Var.W;
        l15Var.getClass();
        if (equals(l15Var.g)) {
            if (l15Var.h == -1) {
                a();
            }
            l15Var.g = null;
            l15Var.h = 0;
            l15Var.i = null;
        }
        l15Var.e.remove(this);
        l15Var.f.remove(this);
        this.c = null;
        l15Var.b();
    }

    public final void f(boolean z) {
        l15 l15Var;
        if (this.b == z) {
            return;
        }
        this.b = z;
        gh5 gh5Var = this.c;
        if (gh5Var == null || (l15Var = (l15) gh5Var.W) == null) {
            return;
        }
        l15Var.b();
    }
}
