package defpackage;

import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.Executor;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class pj0 {
    public final Executor a;
    public final ii3 b;
    public ScheduledFuture e;
    public gb f;
    public uj0 g;
    public jl5 h;
    public kl0 i;
    public final Object c = new Object();
    public final Object d = new Object();
    public final oj0 j = new oj0(0, this);
    public volatile List k = kr2.U;
    public final AtomicBoolean l = new AtomicBoolean(false);
    public final CopyOnWriteArrayList m = new CopyOnWriteArrayList();
    public final CopyOnWriteArrayList n = new CopyOnWriteArrayList();
    public final LinkedHashMap o = new LinkedHashMap();

    public pj0(Executor executor, ii3 ii3Var) {
        this.a = executor;
        this.b = ii3Var;
    }

    public final void a(String str) {
        uj0 uj0Var = this.g;
        if (uj0Var == null) {
            return;
        }
        try {
            mi0 mi0VarM = uj0Var.b(str).m();
            mi0VarM.getClass();
            e(mi0VarM);
        } catch (IllegalArgumentException unused) {
            cba.g("CameraPresencePrvdr", "CameraInternal not found for " + str + ". Cannot setup state observer.");
        }
    }

    public final void b(Set set, Set set2) {
        boolean zIsEmpty = set.isEmpty();
        CopyOnWriteArrayList<nj0> copyOnWriteArrayList = this.n;
        if (!zIsEmpty) {
            cba.e("CameraPresencePrvdr", "Notifying " + set.size() + " cameras added.");
            for (nj0 nj0Var : copyOnWriteArrayList) {
                nj0Var.b.execute(new w8(nj0Var, set));
            }
        }
        if (set2.isEmpty()) {
            return;
        }
        cba.e("CameraPresencePrvdr", "Notifying " + set2.size() + " cameras removed.");
        for (nj0 nj0Var2 : copyOnWriteArrayList) {
            nj0Var2.b.execute(new kd(5, nj0Var2, set2));
        }
    }

    public final void c(String str) {
        synchronized (this.c) {
            k95 k95Var = (k95) this.o.remove(str);
            uj0 uj0Var = this.g;
            if (k95Var != null && uj0Var != null) {
                try {
                    faa.g().execute(new kd(6, uj0Var.b(str), k95Var));
                    cba.b("CameraPresencePrvdr", "Removed state observer for: " + str);
                } catch (IllegalArgumentException unused) {
                }
            }
        }
    }

    public final void d(int i, List list) {
        if (i > 0 && this.l.get()) {
            this.e = this.b.schedule(new lj0(this, list, i, 1), i == 3 ? 0L : 400L, TimeUnit.MILLISECONDS);
        } else if (i <= 0) {
            cba.g("CameraPresencePrvdr", "Exhausted all retries for camera list refresh.");
        }
    }

    public final void e(mi0 mi0Var) {
        final String strI = mi0Var.i();
        strI.getClass();
        if (this.l.get()) {
            synchronized (this.c) {
                if (this.o.containsKey(strI)) {
                    return;
                }
                k95 k95Var = new k95() { // from class: mj0
                    @Override // defpackage.k95
                    public final void a(Object obj) {
                        aw awVar = (aw) obj;
                        pj0 pj0Var = this.a;
                        if (!pj0Var.l.get()) {
                            cba.b("CameraPresencePrvdr", "Ignore camera state change handling since already stop monitoring");
                            return;
                        }
                        if (awVar.b != null) {
                            StringBuilder sbN = uq1.n("Camera ", strI, " state changed to ");
                            sbN.append(hi0.C(awVar.a));
                            sbN.append(" with error: ");
                            bw bwVar = awVar.b;
                            sbN.append(bwVar != null ? Integer.valueOf(bwVar.a) : null);
                            sbN.append(". Triggering refresh.");
                            cba.g("CameraPresencePrvdr", sbN.toString());
                            pj0Var.a.execute(new kj0(pj0Var, 2));
                        }
                    }
                };
                faa.g().execute(new kd(7, mi0Var, k95Var));
                this.o.put(strI, k95Var);
                cba.b("CameraPresencePrvdr", "Registered state observer for camera: ".concat(strI));
            }
        }
    }

    public final void f() {
        if (!this.l.getAndSet(false)) {
            cba.b("CameraPresencePrvdr", "Shutdown called when not monitoring. Ignoring.");
            return;
        }
        cba.e("CameraPresencePrvdr", "Shutting down CameraPresenceProvider monitoring.");
        synchronized (this.d) {
            try {
                ScheduledFuture scheduledFuture = this.e;
                if (scheduledFuture != null) {
                    scheduledFuture.cancel(false);
                }
                this.e = null;
            } catch (Throwable th) {
                throw th;
            }
        }
        jl5 jl5Var = this.h;
        if (jl5Var != null) {
            jl5Var.f(this.j);
        }
        synchronized (this.c) {
            if (!this.o.isEmpty()) {
                Map mapJ = xl4.j(this.o);
                this.o.clear();
                uj0 uj0Var = this.g;
                if (uj0Var != null) {
                    LinkedHashSet<oi0> linkedHashSetC = uj0Var.c();
                    ArrayList arrayList = new ArrayList();
                    for (oi0 oi0Var : linkedHashSetC) {
                        mi0 mi0VarM = oi0Var != null ? oi0Var.m() : null;
                        if (mi0VarM != null) {
                            arrayList.add(mi0VarM);
                        }
                    }
                    cba.b("CameraPresencePrvdr", "Clearing all " + mapJ.size() + " state observers.");
                    for (Map.Entry entry : mapJ.entrySet()) {
                        faa.g().execute(new k(4, arrayList, (k95) entry.getValue(), (String) entry.getKey()));
                    }
                }
            }
        }
        this.i = null;
        this.m.clear();
        this.n.clear();
        this.k = kr2.U;
        this.f = null;
        this.g = null;
    }

    public final void g(kl0 kl0Var, gb gbVar, uj0 uj0Var) {
        gbVar.getClass();
        uj0Var.getClass();
        if (this.l.compareAndSet(false, true)) {
            cba.e("CameraPresencePrvdr", "Starting CameraPresenceProvider monitoring.");
            this.i = kl0Var;
            Set<String> setH = gbVar.h();
            ArrayList arrayList = new ArrayList(ye1.r(setH, 10));
            for (String str : setH) {
                str.getClass();
                arrayList.add(z9a.a(str, null, null));
            }
            this.k = arrayList;
            this.f = gbVar;
            this.g = uj0Var;
            this.h = (jl5) gbVar.g;
            this.a.execute(new kj0(this, 0));
            jl5 jl5Var = this.h;
            if (jl5Var != null) {
                jl5Var.c(new ql6(this.a), this.j);
            }
        }
    }
}
