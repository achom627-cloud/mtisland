package defpackage;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Objects;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class qk8 extends zg8 {
    public final uu4 a;
    public final ic8 b;
    public final gh8 c;
    public List d;
    public rj8 e;
    public boolean f;
    public boolean g;
    public i58 h;
    public final /* synthetic */ rk8 i;

    public qk8(rk8 rk8Var, uu4 uu4Var) {
        Objects.requireNonNull(rk8Var);
        this.i = rk8Var;
        List list = (List) uu4Var.V;
        this.d = list;
        this.a = uu4Var;
        ic8 ic8Var = new ic8(ic8.d.incrementAndGet(), "Subchannel", rk8Var.t.b);
        this.b = ic8Var;
        xn8 xn8Var = rk8Var.n;
        this.c = new gh8(new hh8(ic8Var, xn8Var.zza(), "Subchannel for ".concat(list.toString())), xn8Var);
    }

    @Override // defpackage.tc8
    public final void a(vc8 vc8Var) {
        rk8 rk8Var = this.i;
        we8 we8Var = rk8Var.o;
        we8Var.c();
        c89.k("already started", !this.f);
        c89.k("already shutdown", !this.g);
        c89.k("Channel is being terminated", !rk8Var.F);
        this.f = true;
        String str = rk8Var.t.b;
        fh8 fh8Var = rk8Var.h;
        ScheduledExecutorService scheduledExecutorService = fh8Var.U.U.b0;
        pk8 pk8Var = new pk8(this, vc8Var);
        zw7 zw7Var = rk8Var.x.b.Z;
        rj8 rj8Var = new rj8(this.a, str, fh8Var, scheduledExecutorService, rk8Var.q, we8Var, pk8Var, rk8Var.M, new gh5((xn8) rk8Var.I.V), this.b, this.c, rk8Var.u, rk8Var.c, zw7Var);
        yb8 yb8Var = new yb8();
        yb8Var.a = "Child Subchannel started";
        yb8Var.b = zb8.U;
        yb8Var.c = Long.valueOf(rk8Var.n.zza());
        yb8Var.d = rj8Var;
        rk8Var.K.a(yb8Var.a());
        this.e = rj8Var;
        rk8Var.z.add(rj8Var);
    }

    @Override // defpackage.tc8
    public final void b() {
        i58 i58Var;
        rk8 rk8Var = this.i;
        we8 we8Var = rk8Var.o;
        we8Var.c();
        if (this.e == null) {
            this.g = true;
            return;
        }
        if (!this.g) {
            this.g = true;
        } else {
            if (!rk8Var.F || (i58Var = this.h) == null) {
                return;
            }
            i58Var.d();
            this.h = null;
        }
        if (!rk8Var.F) {
            this.h = we8Var.d(new wj8(new rc(25, this)), 5L, TimeUnit.SECONDS, rk8Var.h.U.U.b0);
            return;
        }
        rj8 rj8Var = this.e;
        pe8 pe8Var = rk8.c0;
        rj8Var.getClass();
        ca3 ca3Var = new ca3(rj8Var, pe8Var, false, 17);
        we8 we8Var2 = rj8Var.l;
        we8Var2.b(ca3Var);
        we8Var2.a();
    }

    @Override // defpackage.tc8
    public final void c() {
        this.i.o.c();
        c89.k("not started", this.f);
        if (this.g) {
            return;
        }
        rj8 rj8Var = this.e;
        if (rj8Var.v != null) {
            return;
        }
        we8 we8Var = rj8Var.l;
        we8Var.b(new jj8(rj8Var, 1));
        we8Var.a();
    }

    @Override // defpackage.tc8
    public final void d(List list) {
        this.i.o.c();
        this.d = list;
        rj8 rj8Var = this.e;
        rj8Var.getClass();
        c89.n(list, "newAddressGroups");
        Iterator it = list.iterator();
        while (it.hasNext()) {
            c89.n(it.next(), "newAddressGroups contains null entry");
        }
        c89.e("newAddressGroups is empty", !list.isEmpty());
        ju8 ju8Var = new ju8(rj8Var, Collections.unmodifiableList(new ArrayList(list)));
        we8 we8Var = rj8Var.l;
        we8Var.b(ju8Var);
        we8Var.a();
    }

    @Override // defpackage.tc8
    public final Object e() {
        c89.k("Subchannel is not started", this.f);
        return this.e;
    }

    public final String toString() {
        return this.b.toString();
    }
}
