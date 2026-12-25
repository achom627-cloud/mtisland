package defpackage;

import android.os.IBinder;
import android.os.IInterface;
import android.util.Log;
import android.view.View;
import java.io.IOException;
import java.io.Serializable;
import java.lang.ref.ReferenceQueue;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.HashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.RandomAccess;
import java.util.Set;
import java.util.concurrent.CancellationException;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Executor;
import java.util.concurrent.Future;
import java.util.concurrent.TimeUnit;
import java.util.logging.Level;
import java.util.logging.Logger;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class ca3 implements Runnable {
    public final /* synthetic */ int U;
    public final Object V;
    public final Object W;

    public ca3(ki8 ki8Var, fn8 fn8Var) {
        this.U = 16;
        this.W = ki8Var;
        c89.n(fn8Var, "savedListener");
        this.V = fn8Var;
    }

    private final void a() {
        synchronized (((v39) this.W).W) {
            ((tb5) ((v39) this.W).X).e(((w5a) this.V).d());
        }
    }

    /* JADX WARN: Code duplicated, block: B:113:0x029d A[Catch: all -> 0x029a, TryCatch #15 {all -> 0x029a, blocks: (B:98:0x0260, B:118:0x02bd, B:101:0x026a, B:103:0x027e, B:105:0x0282, B:110:0x0290, B:113:0x029d, B:117:0x02b9, B:116:0x02a4), top: B:340:0x0260 }] */
    /* JADX WARN: Code duplicated, block: B:115:0x02a3  */
    /* JADX WARN: Code duplicated, block: B:116:0x02a4 A[Catch: all -> 0x029a, TryCatch #15 {all -> 0x029a, blocks: (B:98:0x0260, B:118:0x02bd, B:101:0x026a, B:103:0x027e, B:105:0x0282, B:110:0x0290, B:113:0x029d, B:117:0x02b9, B:116:0x02a4), top: B:340:0x0260 }] */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r4v0, types: [le4] */
    /* JADX WARN: Type inference failed for: r4v14 */
    /* JADX WARN: Type inference failed for: r4v6, types: [ae8, java.lang.Object] */
    @Override // java.lang.Runnable
    public final void run() {
        up4 up4Var;
        rp3 yz9Var;
        ae8 ae8VarE;
        an8 an8Var;
        Throwable thD;
        boolean z = false;
        boolean z2 = true;
        ae8 ae8Var = 0;
        x8aVar = null;
        x8a x8aVar = null;
        ae8Var = 0;
        try {
            switch (this.U) {
                case 0:
                    aa3 aa3Var = (aa3) this.W;
                    try {
                        aa3Var.e(d89.d((Future) this.V));
                        return;
                    } catch (Error | RuntimeException e) {
                        aa3Var.u(e);
                        return;
                    } catch (ExecutionException e2) {
                        Throwable cause = e2.getCause();
                        if (cause == null) {
                            aa3Var.u(e2);
                            return;
                        } else {
                            aa3Var.u(cause);
                            return;
                        }
                    }
                case 1:
                    g3 g3Var = (g3) this.V;
                    j3 j3Var = (j3) this.W;
                    wp4 wp4Var = j3Var.W;
                    if (wp4Var != null && (up4Var = wp4Var.e) != null) {
                        up4Var.j(wp4Var);
                    }
                    View view = (View) j3Var.b0;
                    if (view != null && view.getWindowToken() != null) {
                        if (g3Var.b()) {
                            j3Var.m0 = g3Var;
                        } else if (g3Var.e != null) {
                            g3Var.d(0, 0, false, false);
                            j3Var.m0 = g3Var;
                        }
                    }
                    j3Var.o0 = null;
                    return;
                case 2:
                    try {
                        c61 c61Var = (c61) this.W;
                        Object objE = d89.e((le4) this.V);
                        ie0 ie0Var = c61Var.V;
                        if (ie0Var != null) {
                            ie0Var.a(objE);
                        }
                        break;
                    } catch (CancellationException unused) {
                        ((c61) this.W).cancel(false);
                    } catch (ExecutionException e3) {
                        c61 c61Var2 = (c61) this.W;
                        Throwable cause2 = e3.getCause();
                        ie0 ie0Var2 = c61Var2.V;
                        if (ie0Var2 != null) {
                            ie0Var2.c(cause2);
                        }
                    }
                    return;
                case 3:
                    ba4 ba4Var = (ba4) this.V;
                    jx5 jx5Var = (jx5) this.W;
                    synchronized (ba4Var) {
                        try {
                            if (ba4Var.b == null) {
                                ba4Var.a.add(jx5Var);
                            } else {
                                ba4Var.b.add(jx5Var.get());
                            }
                        } catch (Throwable th) {
                            throw th;
                        }
                    }
                    return;
                case 4:
                    ((qm2) this.V).accept(this.W);
                    return;
                case 5:
                    le4 le4Var = (le4) this.V;
                    boolean zIsCancelled = le4Var.isCancelled();
                    wl0 wl0Var = (wl0) this.W;
                    if (zIsCancelled) {
                        wl0Var.a(null);
                        return;
                    }
                    try {
                        wl0Var.j(c1.g(le4Var));
                        return;
                    } catch (ExecutionException e4) {
                        Throwable cause3 = e4.getCause();
                        if (cause3 != null) {
                            wl0Var.j(new g66(cause3));
                            return;
                        } else {
                            v44 v44Var = new v44();
                            oz3.h(v44Var, oz3.class.getName());
                            throw v44Var;
                        }
                    }
                case 6:
                    g38 g38Var = (g38) this.W;
                    t38 t38Var = (t38) this.V;
                    nm1 nm1Var = t38Var.V;
                    if (nm1Var.V == 0) {
                        a48 a48Var = t38Var.W;
                        ni9.e(a48Var);
                        nm1 nm1Var2 = a48Var.W;
                        if (nm1Var2.V != 0) {
                            Log.wtf("SignInCoordinator", "Sign-in succeeded with resolve account failure: ".concat(String.valueOf(nm1Var2)), new Exception());
                            g38Var.k.a(nm1Var2);
                            g38Var.j.m();
                            return;
                        }
                        ng5 ng5Var = g38Var.k;
                        IBinder iBinder = a48Var.V;
                        if (iBinder == null) {
                            yz9Var = null;
                        } else {
                            int i = u2.e;
                            IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.common.internal.IAccountAccessor");
                            yz9Var = iInterfaceQueryLocalInterface instanceof rp3 ? (rp3) iInterfaceQueryLocalInterface : new yz9(iBinder, "com.google.android.gms.common.internal.IAccountAccessor", 1);
                        }
                        Set set = g38Var.h;
                        ng5Var.getClass();
                        if (yz9Var == null || set == null) {
                            Log.wtf("GoogleApiManager", "Received null response from onSignInSuccess", new Exception());
                            ng5Var.a(new nm1(4, null, null));
                        } else {
                            ng5Var.Y = yz9Var;
                            ng5Var.Z = set;
                            if (ng5Var.V) {
                                ((sm) ng5Var.W).k(yz9Var, set);
                            }
                        }
                    } else {
                        g38Var.k.a(nm1Var);
                    }
                    g38Var.j.m();
                    return;
                case 7:
                    h30 h30Var = (h30) this.V;
                    z30 z30Var = (z30) this.W;
                    i86 i86Var = (i86) h30Var.f.c;
                    tc2 tc2Var = h30Var.f;
                    if (i86Var != null) {
                        ((i86) tc2Var.c).r(z30Var, null);
                        return;
                    } else {
                        uq8.h("BillingClient", "No valid listener is set in BroadcastManager");
                        return;
                    }
                case 8:
                    ((rg8) this.V).d((pe8) this.W);
                    return;
                case 9:
                    pe8 pe8Var = (pe8) this.V;
                    ((mk8) this.W).h.c(pe8Var.b, pe8Var.c);
                    return;
                case 10:
                    ci8 ci8Var = (ci8) this.W;
                    od8 od8Var = (od8) this.V;
                    if (ci8Var.d != null) {
                        return;
                    }
                    try {
                        ci8Var.b.a(od8Var);
                        return;
                    } catch (Throwable th2) {
                        ci8Var.d = pe8.f.d(th2).e("Failed to read headers");
                        ci8Var.a.c("Failed to read headers", th2);
                        return;
                    }
                case 11:
                    ((fi8) this.W).h.e((pe8) this.V, 1);
                    return;
                case 12:
                    ((ei8) this.W).X.h((qb8) this.V);
                    return;
                case 13:
                    ((ei8) this.W).X.q((gb0) this.V);
                    return;
                case 14:
                    ((ph8) ((t37) this.W).V).i((xf8) this.V);
                    return;
                case 15:
                    ((yd8) ((ca3) this.V).V).a((ae8) this.W);
                    return;
                case 16:
                    ki8 ki8Var = (ki8) this.W;
                    Logger logger = ki8.r;
                    Level level = Level.FINER;
                    if (logger.isLoggable(level)) {
                        logger.logp(level, "io.grpc.internal.DnsNameResolver$Resolve", "run", "Attempting DNS resolution of ".concat(String.valueOf(ki8Var.f)));
                    }
                    int i2 = 15;
                    try {
                        try {
                            rb8 rb8VarF = ki8Var.f();
                            if (rb8VarF != null) {
                                if (logger.isLoggable(level)) {
                                    String string = rb8VarF.toString();
                                    StringBuilder sb = new StringBuilder(string.length() + 20);
                                    sb.append("Using proxy address ");
                                    sb.append(string);
                                    logger.logp(level, "io.grpc.internal.DnsNameResolver$Resolve", "run", sb.toString());
                                }
                                zd8 zd8Var = new zd8();
                                zd8Var.a = new se8(null, Collections.singletonList(rb8VarF));
                                ae8VarE = zd8Var.a();
                            } else {
                                ae8VarE = ki8Var.e();
                            }
                            ae8Var = ae8VarE;
                            we8 we8Var = ki8Var.j;
                            we8Var.b(new ca3(i2, this, ae8Var));
                            we8Var.a();
                            if (ae8Var.a.b()) {
                                z = true;
                            }
                        } catch (Throwable th3) {
                            if (ae8Var != 0 && ae8Var.a.b()) {
                                z = true;
                            }
                            ii8 ii8Var = new ii8(this, z);
                            we8 we8Var2 = ki8Var.j;
                            we8Var2.b(ii8Var);
                            we8Var2.a();
                            throw th3;
                        }
                    } catch (IOException e5) {
                        we8 we8Var3 = ki8Var.j;
                        we8Var3.b(new ju8(i2, this, e5));
                        we8Var3.a();
                        if (ae8Var != 0 && ae8Var.a.b()) {
                        }
                    }
                    ii8 ii8Var2 = new ii8(this, z);
                    we8 we8Var4 = ki8Var.j;
                    we8Var4.b(ii8Var2);
                    we8Var4.a();
                    return;
                case 17:
                    rj8 rj8Var = (rj8) this.W;
                    db8 db8Var = rj8Var.w.a;
                    db8 db8Var2 = db8.Y;
                    if (db8Var == db8Var2) {
                        return;
                    }
                    pe8 pe8Var2 = (pe8) this.V;
                    rj8Var.x = pe8Var2;
                    nj8 nj8Var = rj8Var.v;
                    rj8Var.v = null;
                    rj8Var.u = null;
                    rj8Var.i(db8Var2);
                    rj8Var.m.s();
                    if (rj8Var.s.isEmpty()) {
                        jj8 jj8Var = new jj8(rj8Var, 2);
                        we8 we8Var5 = rj8Var.l;
                        we8Var5.b(jj8Var);
                        we8Var5.a();
                    }
                    rj8Var.l.c();
                    i58 i58Var = rj8Var.p;
                    if (i58Var != null) {
                        i58Var.d();
                        rj8Var.p = null;
                        rj8Var.A = null;
                    }
                    i58 i58Var2 = rj8Var.q;
                    if (i58Var2 != null) {
                        i58Var2.d();
                        rj8Var.r.b(pe8Var2);
                        rj8Var.q = null;
                        rj8Var.r = null;
                    }
                    if (nj8Var != null) {
                        nj8Var.b(pe8Var2);
                    }
                    nj8 nj8Var2 = rj8Var.u;
                    if (nj8Var2 != null) {
                        nj8Var2.b(pe8Var2);
                        return;
                    }
                    return;
                case 18:
                    nk8 nk8Var = (nk8) this.W;
                    if (nk8Var.a.get() != rk8.f0) {
                        ((mk8) this.V).g();
                        return;
                    }
                    rk8 rk8Var = nk8Var.d;
                    if (rk8Var.A == null) {
                        rk8Var.A = new LinkedHashSet();
                        rk8Var.W.a(rk8Var.B, true);
                    }
                    mk8 mk8Var = (mk8) this.V;
                    rk8Var.A.add(mk8Var);
                    synchronized (mk8Var) {
                        if (!mk8Var.q && !mk8Var.p) {
                            mk8Var.p = true;
                            for (ua8 ua8Var : mk8Var.n.d) {
                                if (mk8Var.q) {
                                }
                            }
                        }
                    }
                    return;
                case 19:
                    ju8 ju8Var = (ju8) this.W;
                    dk8 dk8Var = (dk8) ju8Var.W;
                    synchronized (dk8Var.c0) {
                        try {
                            if (((x8a) ju8Var.V).V) {
                                z = true;
                            } else {
                                dk8Var.i0 = dk8Var.i0.b((cn8) this.V);
                                if (dk8Var.m(dk8Var.i0)) {
                                    dn8 dn8Var = dk8Var.g0;
                                    if (dn8Var != null) {
                                        if (dn8Var.d.get() <= dn8Var.b) {
                                            z2 = false;
                                        }
                                        if (!z2) {
                                            an8Var = dk8Var.i0;
                                            if (an8Var.h) {
                                                an8Var = new an8(an8Var.b, an8Var.c, an8Var.d, an8Var.f, an8Var.g, an8Var.a, true, an8Var.e);
                                            }
                                            dk8Var.i0 = an8Var;
                                            dk8Var.q0 = null;
                                        }
                                    }
                                    x8aVar = new x8a(dk8Var.c0);
                                    dk8Var.q0 = x8aVar;
                                } else {
                                    an8Var = dk8Var.i0;
                                    if (an8Var.h) {
                                        an8Var = new an8(an8Var.b, an8Var.c, an8Var.d, an8Var.f, an8Var.g, an8Var.a, true, an8Var.e);
                                    }
                                    dk8Var.i0 = an8Var;
                                    dk8Var.q0 = null;
                                }
                            }
                        } catch (Throwable th4) {
                            throw th4;
                        }
                        break;
                    }
                    if (z) {
                        cn8 cn8Var = (cn8) this.V;
                        cn8Var.a.s(new i58((dk8) ((ju8) this.W).W, cn8Var));
                        cn8Var.a.v(pe8.f.e("Unneeded hedging"));
                        return;
                    } else {
                        if (x8aVar != null) {
                            dk8 dk8Var2 = (dk8) ((ju8) this.W).W;
                            x8aVar.v(dk8Var2.X.schedule(new ju8(dk8Var2, x8aVar), dk8Var2.a0.b, TimeUnit.NANOSECONDS));
                        }
                        ((dk8) ((ju8) this.W).W).e((cn8) this.V);
                        return;
                    }
                case 20:
                    ((dk8) ((i58) this.W).V).o0.p((od8) this.V);
                    return;
                case 21:
                    ((dk8) ((i58) this.W).V).e((cn8) this.V);
                    return;
                case 22:
                    Future future = (Future) this.V;
                    if (future.isDone() || future.isCancelled()) {
                        return;
                    }
                    Runnable runnable = (Runnable) this.W;
                    future.cancel(true);
                    uq8.h("BillingClient", "Async task is taking too long, cancel it!");
                    if (runnable != null) {
                        runnable.run();
                        return;
                    }
                    return;
                case 23:
                    ReferenceQueue referenceQueue = (ReferenceQueue) this.V;
                    while (!((Set) this.W).isEmpty()) {
                        try {
                            c48 c48Var = (c48) referenceQueue.remove();
                            if (c48Var.a.remove(c48Var)) {
                                c48Var.clear();
                                c48Var.b.getClass();
                            }
                        } catch (InterruptedException unused2) {
                        }
                    }
                    return;
                case 24:
                    r09 r09Var = (r09) this.W;
                    le4 le4Var2 = (le4) this.V;
                    if ((le4Var2 instanceof h09) && (thD = ((h09) le4Var2).d()) != null) {
                        r09Var.c(thD);
                        return;
                    }
                    try {
                        c89.l(le4Var2, "Future was expected to be done: %s", le4Var2.isDone());
                        while (true) {
                            try {
                                Object obj = le4Var2.get();
                                if (z) {
                                    Thread.currentThread().interrupt();
                                }
                                r09Var.a(obj);
                                return;
                            } catch (InterruptedException unused3) {
                                z = true;
                            } catch (Throwable th5) {
                                if (z) {
                                    Thread.currentThread().interrupt();
                                }
                                throw th5;
                            }
                        }
                    } catch (ExecutionException e6) {
                        r09Var.c(e6.getCause());
                        return;
                    } catch (Throwable th6) {
                        r09Var.c(th6);
                        return;
                    }
                    break;
                case 25:
                    synchronized (((v39) this.W).W) {
                        ((hb5) ((v39) this.W).X).b((w5a) this.V);
                        break;
                    }
                    return;
                case 26:
                    a();
                    return;
                case a85.ANIM_SPEED_LEFT_FIELD_NUMBER /* 27 */:
                    v39 v39Var = (v39) this.W;
                    w5a w5aVar = (w5a) v39Var.X;
                    try {
                        w5a w5aVarJ = ((zw7) v39Var.W).j(((w5a) this.V).d());
                        ke2 ke2Var = q87.b;
                        w5aVarJ.b(ke2Var, v39Var);
                        w5aVarJ.a(ke2Var, v39Var);
                        w5aVarJ.b.w(new v39((Executor) ke2Var, (gb5) v39Var));
                        w5aVarJ.l();
                        return;
                    } catch (CancellationException unused4) {
                        v39Var.b();
                        return;
                    } catch (k96 e7) {
                        if (e7.getCause() instanceof Exception) {
                            v39Var.o((Exception) e7.getCause());
                            return;
                        } else {
                            w5aVar.g(e7);
                            return;
                        }
                    } catch (Exception e8) {
                        w5aVar.g(e8);
                        return;
                    }
                default:
                    v6a v6aVar = (v6a) this.V;
                    cw9 cw9Var = cw9.Z1;
                    zw7 zw7Var = (zw7) this.W;
                    HashMap map = v6aVar.j;
                    dq8 dq8Var = (dq8) map.get(cw9Var);
                    if (dq8Var != null) {
                        for (Object obj2 : (to8) dq8Var.b()) {
                            Collection collection = (Collection) dq8Var.W.get(obj2);
                            Collection arrayList = collection;
                            if (collection == null) {
                                arrayList = new ArrayList(3);
                            }
                            List list = (List) arrayList;
                            ArrayList arrayList2 = new ArrayList(list instanceof RandomAccess ? new hp8(dq8Var, obj2, list, null) : new up8(dq8Var, obj2, list, null));
                            Collections.sort(arrayList2);
                            xo xoVar = new xo();
                            int size = arrayList2.size();
                            long jLongValue = 0;
                            int i3 = 0;
                            while (i3 < size) {
                                Object obj3 = arrayList2.get(i3);
                                i3++;
                                jLongValue += ((Long) obj3).longValue();
                            }
                            xoVar.c = Long.valueOf((jLongValue / ((long) arrayList2.size())) & Long.MAX_VALUE);
                            xoVar.a = Long.valueOf(v6a.a(arrayList2, 100.0d) & Long.MAX_VALUE);
                            xoVar.f = Long.valueOf(v6a.a(arrayList2, 75.0d) & Long.MAX_VALUE);
                            xoVar.e = Long.valueOf(v6a.a(arrayList2, 50.0d) & Long.MAX_VALUE);
                            xoVar.d = Long.valueOf(v6a.a(arrayList2, 25.0d) & Long.MAX_VALUE);
                            xoVar.b = Long.valueOf(v6a.a(arrayList2, 0.0d) & Long.MAX_VALUE);
                            fu9 fu9Var = new fu9(xoVar);
                            int size2 = arrayList2.size();
                            ih9 ih9Var = (ih9) zw7Var.V;
                            f09 f09Var = (f09) obj2;
                            xo xoVar2 = new xo();
                            xoVar2.c = ih9Var.i ? yv9.W : yv9.V;
                            uu4 uu4Var = new uu4(29, z);
                            uu4Var.W = Integer.valueOf(size2 & Integer.MAX_VALUE);
                            uu4Var.V = f09Var;
                            uu4Var.X = fu9Var;
                            xoVar2.f = new j09(uu4Var);
                            u09.U.execute(new s51((Object) v6aVar, (Object) new cf(xoVar2, 0), (Object) cw9Var, (Serializable) v6aVar.c(), 6));
                        }
                        map.remove(cw9Var);
                        return;
                    }
                    return;
            }
        } finally {
            ((c61) this.W).a0 = null;
        }
        ((c61) this.W).a0 = null;
    }

    public String toString() {
        int i = this.U;
        Object obj = this.W;
        switch (i) {
            case 0:
                return ca3.class.getSimpleName() + "," + ((aa3) obj);
            case 24:
                j30 j30VarC = wd5.c(this);
                uu4 uu4Var = new uu4(28, false);
                ((uu4) j30VarC.e).X = uu4Var;
                j30VarC.e = uu4Var;
                uu4Var.W = (r09) obj;
                return j30VarC.toString();
            default:
                return super.toString();
        }
    }

    public /* synthetic */ ca3(Object obj, Object obj2, boolean z, int i) {
        this.U = i;
        this.W = obj;
        this.V = obj2;
    }

    public /* synthetic */ ca3(v6a v6aVar, zw7 zw7Var) {
        this.U = 28;
        cw9 cw9Var = cw9.V;
        this.V = v6aVar;
        this.W = zw7Var;
    }

    public /* synthetic */ ca3(int i, Object obj, Object obj2) {
        this.U = i;
        this.V = obj;
        this.W = obj2;
    }
}
