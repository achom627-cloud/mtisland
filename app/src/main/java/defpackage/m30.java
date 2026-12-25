package defpackage;

import java.util.List;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class m30 {
    public final /* synthetic */ wl0 a;

    public /* synthetic */ m30(wl0 wl0Var) {
        this.a = wl0Var;
    }

    public void a(z30 z30Var) {
        z30Var.getClass();
        wl0 wl0Var = this.a;
        if (wl0Var.w() instanceof p45) {
            if (z30Var.a == 0) {
                wl0Var.j(mm7.a);
            } else {
                wl0Var.j(new g66(new Exception(j33.m(z30Var.a, "Acknowledge failed: ", "}"))));
            }
        }
    }

    public void b(z30 z30Var, String str) {
        z30Var.getClass();
        str.getClass();
        wl0 wl0Var = this.a;
        if (wl0Var.w() instanceof p45) {
            if (z30Var.a == 0) {
                wl0Var.j(mm7.a);
            } else {
                wl0Var.j(new g66(new Exception(kq5.n("Consume failed: ", z30Var.a))));
            }
        }
    }

    public void c(z30 z30Var, List list) {
        z30Var.getClass();
        list.getClass();
        wl0 wl0Var = this.a;
        if (wl0Var.w() instanceof p45) {
            int i = z30Var.a;
            if (i == 0) {
                wl0Var.G(new j66(list), mg.X);
            } else {
                wl0Var.G(new j66(new g66(new RuntimeException(kq5.n("Query failed: ", i)))), mg.Y);
            }
        }
    }
}
