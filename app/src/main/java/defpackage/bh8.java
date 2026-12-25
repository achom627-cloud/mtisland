package defpackage;

import java.util.List;
import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class bh8 extends wc8 {
    public final nc8 f;
    public wc8 g;
    public yc8 h;
    public final /* synthetic */ ch8 i;

    public bh8(ch8 ch8Var, nc8 nc8Var) {
        Objects.requireNonNull(ch8Var);
        this.i = ch8Var;
        this.f = nc8Var;
        yc8 yc8Var = ch8Var.c;
        this.h = yc8Var;
        this.g = yc8Var.a(nc8Var);
    }

    /* JADX WARN: Code duplicated, block: B:9:0x0026  */
    @Override // defpackage.wc8
    public final pe8 a(sc8 sc8Var) {
        pn8 pn8Var = (pn8) sc8Var.c;
        if (pn8Var == null) {
            pn8Var = new pn8(this.i.c, null);
        }
        yc8 yc8Var = pn8Var.a;
        yc8 yc8Var2 = this.h;
        nc8 nc8Var = this.f;
        if (yc8Var2 != null) {
            if (!yc8Var.b().equals(yc8Var2.b())) {
                nc8Var.b(db8.U, new mc8(pc8.f));
                this.g.c();
                this.h = yc8Var;
                wc8 wc8Var = this.g;
                this.g = yc8Var.a(nc8Var);
                ((gk8) nc8Var).b.L.b(2, "Load balancer changed from {0} to {1}", wc8Var.getClass().getSimpleName(), this.g.getClass().getSimpleName());
            }
        } else {
            nc8Var.b(db8.U, new mc8(pc8.f));
            this.g.c();
            this.h = yc8Var;
            wc8 wc8Var2 = this.g;
            this.g = yc8Var.a(nc8Var);
            ((gk8) nc8Var).b.L.b(2, "Load balancer changed from {0} to {1}", wc8Var2.getClass().getSimpleName(), this.g.getClass().getSimpleName());
        }
        Object obj = pn8Var.b;
        if (obj != null) {
            ((gk8) nc8Var).b.L.b(1, "Load-balancing config: {0}", obj);
        }
        wc8 wc8Var3 = this.g;
        rc8 rc8Var = new rc8();
        List list = sc8Var.a;
        fa8 fa8Var = sc8Var.b;
        rc8Var.a = obj;
        return wc8Var3.a(new sc8(list, fa8Var, obj));
    }

    @Override // defpackage.wc8
    public final void b(pe8 pe8Var) {
        this.g.b(pe8Var);
    }

    @Override // defpackage.wc8
    public final void c() {
        this.g.c();
        this.g = null;
    }
}
