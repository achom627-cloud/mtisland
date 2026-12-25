package defpackage;

import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Objects;
import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class xb4 {
    public final Object a = new Object();
    public final HashMap b = new HashMap();
    public final HashMap c = new HashMap();
    public final ArrayDeque d = new ArrayDeque();
    public lh0 e;

    /* JADX WARN: Code duplicated, block: B:25:0x0048 A[Catch: all -> 0x0021, TryCatch #0 {all -> 0x0021, blocks: (B:4:0x0003, B:6:0x001f, B:10:0x0024, B:12:0x0031, B:13:0x0033, B:15:0x0036, B:45:0x008a, B:46:0x008d, B:51:0x009f, B:52:0x00a2, B:55:0x00a5, B:56:0x00aa, B:20:0x003c, B:21:0x003d, B:22:0x003e, B:23:0x0042, B:25:0x0048, B:27:0x005f, B:29:0x0069, B:30:0x006b, B:37:0x0077, B:39:0x007b, B:40:0x007f, B:41:0x0086, B:44:0x0089, B:31:0x006c, B:35:0x0074, B:34:0x0072, B:14:0x0034), top: B:59:0x0003, inners: #1, #2, #3 }] */
    public final void a(tb4 tb4Var, ra4 ra4Var, lh0 lh0Var) {
        Iterator it;
        tb4 tb4Var2;
        boolean z;
        int i;
        synchronized (this.a) {
            try {
                boolean z2 = true;
                bj9.c(!((List) ra4Var.g).isEmpty());
                this.e = lh0Var;
                fc4 fc4VarN = tb4Var.n();
                e(fc4VarN);
                wb4 wb4VarC = c(fc4VarN);
                if (wb4VarC == null) {
                    return;
                }
                Set set = (Set) this.c.get(wb4VarC);
                lh0 lh0Var2 = this.e;
                if (lh0Var2 != null) {
                    synchronized (lh0Var2.b) {
                        i = lh0Var2.e;
                    }
                    if (i != 2) {
                        it = set.iterator();
                        while (it.hasNext()) {
                            tb4Var2 = (tb4) this.b.get((tw) it.next());
                            tb4Var2.getClass();
                            if (tb4Var2.equals(tb4Var) && !tb4Var2.p().isEmpty()) {
                                synchronized (tb4Var2.U) {
                                    ra4 ra4Var2 = tb4Var2.Y;
                                    z = ra4Var2 == null ? false : ra4Var2.b;
                                }
                                if (z || ra4Var.b) {
                                    throw new IllegalArgumentException("Multiple LifecycleCameras with use cases are registered to the same LifecycleOwner. Please unbind first.");
                                }
                                tb4Var2.u();
                            }
                        }
                    }
                    throw th;
                }
                it = set.iterator();
                while (it.hasNext()) {
                    tb4Var2 = (tb4) this.b.get((tw) it.next());
                    tb4Var2.getClass();
                    if (tb4Var2.equals(tb4Var)) {
                    }
                }
                try {
                    tb4Var.e(ra4Var);
                    if (fc4VarN.i().h.compareTo(sb4.X) < 0) {
                        z2 = false;
                    }
                    if (z2) {
                        g(fc4VarN);
                    }
                } catch (al0 e) {
                    throw new IllegalArgumentException(e);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final tb4 b(fc4 fc4Var, gl0 gl0Var, o86 o86Var) {
        synchronized (this.a) {
            try {
                bj9.b("LifecycleCamera already exists for the given LifecycleOwner and set of cameras", this.b.get(new tw(System.identityHashCode(fc4Var), gl0Var.X)) == null);
                tb4 tb4Var = new tb4(fc4Var, gl0Var, o86Var);
                if (((ArrayList) gl0Var.A()).isEmpty()) {
                    tb4Var.t();
                }
                if (fc4Var.i().h == sb4.U) {
                    return tb4Var;
                }
                f(tb4Var);
                return tb4Var;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final wb4 c(fc4 fc4Var) {
        synchronized (this.a) {
            try {
                for (wb4 wb4Var : this.c.keySet()) {
                    if (fc4Var.equals(wb4Var.V)) {
                        return wb4Var;
                    }
                }
                return null;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final boolean d(fc4 fc4Var) {
        synchronized (this.a) {
            try {
                wb4 wb4VarC = c(fc4Var);
                if (wb4VarC == null) {
                    return false;
                }
                Iterator it = ((Set) this.c.get(wb4VarC)).iterator();
                while (it.hasNext()) {
                    tb4 tb4Var = (tb4) this.b.get((tw) it.next());
                    tb4Var.getClass();
                    if (!tb4Var.p().isEmpty()) {
                        return true;
                    }
                }
                return false;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void e(fc4 fc4Var) {
        HashMap map;
        t4 t4Var;
        wb4 wb4VarC = c(fc4Var);
        if (wb4VarC == null) {
            return;
        }
        HashSet hashSet = new HashSet();
        Set set = (Set) this.c.get(wb4VarC);
        Objects.requireNonNull(set);
        Iterator it = set.iterator();
        while (true) {
            boolean zHasNext = it.hasNext();
            map = this.b;
            if (!zHasNext) {
                break;
            }
            tw twVar = (tw) it.next();
            tb4 tb4Var = (tb4) map.get(twVar);
            if (tb4Var != null) {
                gl0 gl0Var = tb4Var.W;
                if (gl0Var.U.U.f() || ((t4Var = gl0Var.V) != null && t4Var.U.f())) {
                    hashSet.add(twVar);
                }
            }
        }
        if (hashSet.isEmpty()) {
            return;
        }
        cba.g("LifecycleCameraRepository", "Removing " + hashSet.size() + " stale LifecycleCamera(s).");
        Iterator it2 = hashSet.iterator();
        while (it2.hasNext()) {
            tb4 tb4Var2 = (tb4) map.get((tw) it2.next());
            Objects.requireNonNull(tb4Var2);
            k(tb4Var2);
        }
    }

    public final void f(tb4 tb4Var) {
        synchronized (this.a) {
            try {
                fc4 fc4VarN = tb4Var.n();
                tw twVar = new tw(System.identityHashCode(fc4VarN), tb4Var.W.X);
                wb4 wb4VarC = c(fc4VarN);
                Set hashSet = wb4VarC != null ? (Set) this.c.get(wb4VarC) : new HashSet();
                hashSet.add(twVar);
                this.b.put(twVar, tb4Var);
                if (wb4VarC == null) {
                    wb4 wb4Var = new wb4(fc4VarN, this);
                    this.c.put(wb4Var, hashSet);
                    fc4VarN.i().a(wb4Var);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:27:0x003a A[Catch: all -> 0x000b, TryCatch #1 {all -> 0x000b, blocks: (B:4:0x0003, B:6:0x0009, B:10:0x000d, B:12:0x0015, B:28:0x0047, B:29:0x004a, B:13:0x001b, B:15:0x001f, B:16:0x0021, B:18:0x0024, B:23:0x002a, B:24:0x002b, B:25:0x002c, B:27:0x003a, B:17:0x0022), top: B:35:0x0003, inners: #0 }] */
    public final void g(fc4 fc4Var) {
        fc4 fc4Var2;
        int i;
        synchronized (this.a) {
            try {
                if (d(fc4Var)) {
                    if (this.d.isEmpty()) {
                        this.d.push(fc4Var);
                    } else {
                        lh0 lh0Var = this.e;
                        if (lh0Var != null) {
                            synchronized (lh0Var.b) {
                                i = lh0Var.e;
                            }
                            if (i != 2) {
                                fc4Var2 = (fc4) this.d.peek();
                                if (!fc4Var.equals(fc4Var2)) {
                                    i(fc4Var2);
                                    this.d.remove(fc4Var);
                                    this.d.push(fc4Var);
                                }
                            }
                        } else {
                            fc4Var2 = (fc4) this.d.peek();
                            if (!fc4Var.equals(fc4Var2)) {
                                i(fc4Var2);
                                this.d.remove(fc4Var);
                                this.d.push(fc4Var);
                            }
                        }
                    }
                    m(fc4Var);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void h(fc4 fc4Var) {
        synchronized (this.a) {
            try {
                this.d.remove(fc4Var);
                i(fc4Var);
                if (!this.d.isEmpty()) {
                    m((fc4) this.d.peek());
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void i(fc4 fc4Var) {
        synchronized (this.a) {
            try {
                wb4 wb4VarC = c(fc4Var);
                if (wb4VarC == null) {
                    return;
                }
                Iterator it = ((Set) this.c.get(wb4VarC)).iterator();
                while (it.hasNext()) {
                    tb4 tb4Var = (tb4) this.b.get((tw) it.next());
                    tb4Var.getClass();
                    tb4Var.t();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void j(HashSet hashSet) {
        Set setKeySet = hashSet;
        synchronized (this.a) {
            if (hashSet == null) {
                try {
                    setKeySet = this.b.keySet();
                } catch (Throwable th) {
                    throw th;
                }
            }
            Iterator it = setKeySet.iterator();
            while (it.hasNext()) {
                tb4 tb4Var = (tb4) this.b.get((tw) it.next());
                if (tb4Var != null) {
                    tb4Var.u();
                    h(tb4Var.n());
                }
            }
        }
    }

    public final void k(tb4 tb4Var) {
        synchronized (this.a) {
            try {
                fc4 fc4VarN = tb4Var.n();
                tw twVar = new tw(System.identityHashCode(fc4VarN), tb4Var.W.X);
                this.b.remove(twVar);
                HashSet hashSet = new HashSet();
                for (wb4 wb4Var : this.c.keySet()) {
                    if (fc4VarN.equals(wb4Var.V)) {
                        Set set = (Set) this.c.get(wb4Var);
                        set.remove(twVar);
                        if (set.isEmpty()) {
                            hashSet.add(wb4Var.V);
                        }
                    }
                }
                Iterator it = hashSet.iterator();
                while (it.hasNext()) {
                    l((fc4) it.next());
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void l(fc4 fc4Var) {
        synchronized (this.a) {
            try {
                wb4 wb4VarC = c(fc4Var);
                if (wb4VarC == null) {
                    return;
                }
                h(fc4Var);
                Iterator it = ((Set) this.c.get(wb4VarC)).iterator();
                while (it.hasNext()) {
                    this.b.remove((tw) it.next());
                }
                this.c.remove(wb4VarC);
                wb4VarC.V.i().f(wb4VarC);
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void m(fc4 fc4Var) {
        synchronized (this.a) {
            try {
                Iterator it = ((Set) this.c.get(c(fc4Var))).iterator();
                while (it.hasNext()) {
                    tb4 tb4Var = (tb4) this.b.get((tw) it.next());
                    tb4Var.getClass();
                    if (!tb4Var.p().isEmpty()) {
                        tb4Var.v();
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
