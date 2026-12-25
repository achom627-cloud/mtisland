package defpackage;

import java.lang.ref.ReferenceQueue;
import java.util.concurrent.ConcurrentHashMap;
import java.util.logging.Logger;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class xk8 extends ed8 {
    public static final ReferenceQueue c = new ReferenceQueue();
    public static final ConcurrentHashMap d = new ConcurrentHashMap();
    public static final Logger e = Logger.getLogger(xk8.class.getName());
    public final rk8 a;
    public final wk8 b;

    public xk8(rk8 rk8Var) {
        this.a = rk8Var;
        this.b = new wk8(this, rk8Var, c, d);
    }

    @Override // defpackage.oa8
    public final sa8 f(ng5 ng5Var, ia8 ia8Var) {
        return this.a.t.f(ng5Var, ia8Var);
    }

    @Override // defpackage.ed8
    public final ed8 g() {
        wk8 wk8Var = this.b;
        if (!wk8Var.e.getAndSet(true)) {
            wk8Var.clear();
        }
        rk8 rk8Var = this.a;
        rk8Var.l();
        return rk8Var;
    }

    public final String toString() {
        j30 j30VarC = wd5.c(this);
        j30VarC.i(this.a, "delegate");
        return j30VarC.toString();
    }
}
