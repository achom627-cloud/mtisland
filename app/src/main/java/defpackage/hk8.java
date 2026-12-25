package defpackage;

import java.util.List;
import java.util.Map;
import java.util.logging.Level;
import java.util.logging.Logger;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class hk8 extends yd8 {
    public final gk8 a;
    public final ce8 b;
    public final /* synthetic */ rk8 c;

    public hk8(rk8 rk8Var, gk8 gk8Var, gn8 gn8Var) {
        this.c = rk8Var;
        this.a = gk8Var;
        c89.n(gn8Var, "resolver");
        this.b = gn8Var;
    }

    @Override // defpackage.yd8
    public final pe8 a(ae8 ae8Var) {
        al8 al8Var;
        Object obj;
        nn1 nn1Var = dc8.a;
        rk8 rk8Var = this.c;
        we8 we8Var = rk8Var.o;
        we8Var.c();
        if (rk8Var.v != this.b) {
            return pe8.e;
        }
        se8 se8Var = ae8Var.a;
        boolean zB = se8Var.b();
        pe8 pe8Var = se8Var.a;
        if (!zB) {
            if (pe8Var == null) {
                pe8Var = pe8.e;
            }
            b(pe8Var);
            pe8 pe8Var2 = se8Var.a;
            return pe8Var2 == null ? pe8.e : pe8Var2;
        }
        if (pe8Var != null) {
            ev2.r("No value present.");
            return null;
        }
        List list = (List) se8Var.b;
        rk8Var.L.b(1, "Resolved address: {0}, config={1}", list, ae8Var.b);
        if (rk8Var.a0 != 2) {
            rk8Var.L.b(2, "Address resolved: {0}", list);
            rk8Var.a0 = 2;
        }
        wd8 wd8Var = ae8Var.c;
        dc8 dc8Var = (dc8) ae8Var.b.a.get(nn1Var);
        al8 al8Var2 = (wd8Var == null || (obj = wd8Var.b) == null) ? null : (al8) obj;
        pe8 pe8Var3 = wd8Var != null ? wd8Var.a : null;
        boolean z = false;
        if (rk8Var.Q) {
            if (al8Var2 != null) {
                if (dc8Var != null) {
                    rk8Var.N.g(dc8Var);
                    if (al8Var2.a() != null) {
                        rk8Var.L.a("Method configs in service config will be discarded due to presence ofconfig-selector", 1);
                    }
                } else {
                    rk8Var.N.g(al8Var2.a());
                }
            } else if (pe8Var3 == null) {
                rk8Var.N.g(null);
                al8Var2 = rk8.e0;
            } else {
                if (!rk8Var.P) {
                    rk8Var.L.a("Fallback to error due to invalid first service config without default config", 2);
                    pe8 pe8Var4 = wd8Var.a;
                    c89.e("the error status must not be OK", !pe8Var4.f());
                    we8Var.b(new ju8(this, pe8Var4, z, 17));
                    we8Var.a();
                    return wd8Var.a;
                }
                al8Var2 = rk8Var.O;
            }
            if (!al8Var2.equals(rk8Var.O)) {
                rk8Var.L.b(2, "Service config changed{0}", al8Var2 == rk8.e0 ? " to empty" : "");
                rk8Var.O = al8Var2;
                rk8Var.X.b = al8Var2.d;
            }
            try {
                rk8Var.P = true;
            } catch (RuntimeException e) {
                rk8 rk8Var2 = this.c;
                Logger logger = rk8.b0;
                Level level = Level.WARNING;
                String strValueOf = String.valueOf(rk8Var2.b);
                StringBuilder sb = new StringBuilder(strValueOf.length() + 51);
                sb.append('[');
                sb.append(strValueOf);
                sb.append("] Unexpected exception from parsing service config");
                logger.logp(level, "io.grpc.internal.ManagedChannelImpl$NameResolverListener", "onResult2", sb.toString(), (Throwable) e);
            }
            al8Var = al8Var2;
        } else {
            if (al8Var2 != null) {
                rk8Var.L.a("Service config from name resolver discarded by channel settings", 2);
            }
            if (dc8Var != null) {
                rk8Var.L.a("Config selector from name resolver discarded by channel settings", 2);
            }
            nk8 nk8Var = rk8Var.N;
            al8Var = rk8.e0;
            nk8Var.g(al8Var.a());
        }
        fa8 fa8Var = ae8Var.b;
        gk8 gk8Var = this.a;
        if (gk8Var != this.c.x) {
            return pe8.e;
        }
        fa8Var.getClass();
        i58 i58Var = new i58(fa8Var);
        if (fa8Var.a.containsKey(nn1Var)) {
            i58Var.k(0).remove(nn1Var);
        }
        Map map = al8Var.f;
        if (map != null) {
            i58Var.e(wc8.a, map);
            i58Var.h();
        }
        fa8 fa8VarH = i58Var.h();
        rc8 rc8Var = new rc8();
        if (se8Var.a != null) {
            ev2.r("No value present.");
            return null;
        }
        List list2 = (List) se8Var.b;
        Object obj2 = al8Var.e;
        rc8Var.a = obj2;
        return gk8Var.a.a(new sc8(list2, fa8VarH, obj2));
    }

    public final void b(pe8 pe8Var) {
        Logger logger = rk8.b0;
        Level level = Level.WARNING;
        rk8 rk8Var = this.c;
        logger.logp(level, "io.grpc.internal.ManagedChannelImpl$NameResolverListener", "handleErrorInSyncContext", "[{0}] Failed to resolve name. status={1}", new Object[]{rk8Var.b, pe8Var});
        nk8 nk8Var = rk8Var.N;
        if (nk8Var.a.get() == rk8.f0) {
            nk8Var.g(null);
        }
        if (rk8Var.a0 != 3) {
            rk8Var.L.b(3, "Failed to resolve name: {0}", pe8Var);
            rk8Var.a0 = 3;
        }
        gk8 gk8Var = rk8Var.x;
        gk8 gk8Var2 = this.a;
        if (gk8Var2 != gk8Var) {
            return;
        }
        gk8Var2.a.b(pe8Var);
    }
}
