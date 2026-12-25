package defpackage;

import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.concurrent.atomic.AtomicReference;
import java.util.logging.Logger;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class nk8 extends oa8 {
    public final String b;
    public final /* synthetic */ rk8 d;
    public final AtomicReference a = new AtomicReference(rk8.f0);
    public final ik8 c = new ik8(this);

    public /* synthetic */ nk8(rk8 rk8Var, String str) {
        this.d = rk8Var;
        c89.n(str, "authority");
        this.b = str;
    }

    @Override // defpackage.oa8
    public final sa8 f(ng5 ng5Var, ia8 ia8Var) {
        AtomicReference atomicReference = this.a;
        Object obj = atomicReference.get();
        yj8 yj8Var = rk8.f0;
        if (obj != yj8Var) {
            return h(ng5Var, ia8Var);
        }
        jk8 jk8Var = new jk8(this, 1);
        rk8 rk8Var = this.d;
        we8 we8Var = rk8Var.o;
        we8Var.b(jk8Var);
        we8Var.a();
        if (atomicReference.get() != yj8Var) {
            return h(ng5Var, ia8Var);
        }
        if (rk8Var.E.get()) {
            return new lk8();
        }
        Logger logger = lb8.a;
        lb8 lb8VarC = fb8.a.c();
        if (lb8VarC == null) {
            lb8VarC = lb8.b;
        }
        mk8 mk8Var = new mk8(this, lb8VarC, ng5Var, ia8Var);
        we8Var.b(new ca3(this, mk8Var, false, 18));
        we8Var.a();
        return mk8Var;
    }

    public final void g(dc8 dc8Var) {
        LinkedHashSet linkedHashSet;
        AtomicReference atomicReference = this.a;
        dc8 dc8Var2 = (dc8) atomicReference.get();
        atomicReference.set(dc8Var);
        yj8 yj8Var = rk8.f0;
        if (dc8Var2 != yj8Var || dc8Var == yj8Var || (linkedHashSet = this.d.A) == null) {
            return;
        }
        Iterator it = linkedHashSet.iterator();
        while (it.hasNext()) {
            ((mk8) it.next()).g();
        }
    }

    public final sa8 h(ng5 ng5Var, ia8 ia8Var) {
        dc8 dc8Var = (dc8) this.a.get();
        ik8 ik8Var = this.c;
        if (dc8Var == null) {
            return ik8Var.f(ng5Var, ia8Var);
        }
        if (!(dc8Var instanceof zk8)) {
            return new ek8(dc8Var, ik8Var, this.d.j, ng5Var, ia8Var);
        }
        al8 al8Var = ((zk8) dc8Var).b;
        yk8 yk8Var = (yk8) al8Var.b.get((String) ng5Var.X);
        if (yk8Var == null) {
            yk8Var = (yk8) al8Var.c.get((String) ng5Var.Y);
        }
        if (yk8Var == null) {
            yk8Var = al8Var.a;
        }
        if (yk8Var != null) {
            ia8Var = ia8Var.a(yk8.g, yk8Var);
        }
        return ik8Var.f(ng5Var, ia8Var);
    }
}
