package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public abstract class k15 {
    public gh5 a;
    public boolean b;

    public final void a() {
        gh5 gh5Var = this.a;
        if (gh5Var == null) {
            ev2.r("This input is not added to any dispatcher.");
            return;
        }
        if (!this.b) {
            gh5Var.m(this, null);
        }
        l15 l15Var = (l15) gh5Var.W;
        tq1 tq1Var = (tq1) gh5Var.V;
        l15Var.getClass();
        if (equals(l15Var.i) && -1 == l15Var.h) {
            i15 i15VarC = l15Var.g;
            if (i15VarC == null) {
                i15VarC = l15Var.c(-1);
            }
            l15Var.g = null;
            l15Var.h = 0;
            l15Var.i = null;
            if (i15VarC == null) {
                ((eb5) tq1Var.V).a.run();
            } else {
                i15VarC.b();
            }
            tz6 tz6Var = l15Var.a;
            tz6Var.getClass();
            tz6Var.l(null, m15.a);
        }
        this.b = false;
    }

    public void b(boolean z) {
    }
}
