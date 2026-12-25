package defpackage;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.os.Binder;
import android.os.IBinder;
import android.os.Parcel;
import android.os.Process;
import android.os.RemoteException;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.Executor;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.logging.Logger;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class qf8 extends tf8 implements vh8 {
    public int A;
    public ScheduledFuture B;
    public final kf8 C;
    public final hl8 r;
    public final Executor s;
    public final jf8 t;
    public final rg8 u;
    public final AtomicInteger v;
    public final long w;
    public final z09 x;
    public final boolean y;
    public x8a z;

    public qf8(sf8 sf8Var, bf8 bf8Var, sh8 sh8Var) {
        th7 th7Var = sf8Var.W;
        fa8 fa8Var = sh8Var.b;
        Context context = sf8Var.U;
        gf8 gf8Var = sf8Var.a0;
        i58 i58Var = new i58(fa8.b);
        i58Var.e(vx9.a, ke8.U);
        i58Var.e(vx9.b, fa8Var);
        i58Var.e(mx9.b, new bf8(new Intent("grpc.io.action.BIND").setComponent(new ComponentName(context, context.getClass())), null));
        i58Var.e(mx9.a, bf8Var);
        i58Var.e(tf8.q, gf8Var);
        fa8 fa8VarH = i58Var.h();
        String simpleName = context.getClass().getSimpleName();
        String strValueOf = String.valueOf(bf8Var);
        StringBuilder sb = new StringBuilder(simpleName.length() + 2 + strValueOf.length());
        sb.append(simpleName);
        sb.append("->");
        sb.append(strValueOf);
        super(th7Var, fa8VarH, ic8.a(qf8.class, sb.toString()));
        this.A = 1001;
        hl8 hl8Var = sf8Var.X;
        this.r = hl8Var;
        this.t = sf8Var.Y;
        this.s = (Executor) hl8Var.zza();
        this.w = 60000L;
        Boolean bool = (Boolean) sh8Var.b.a.get(ox9.c);
        this.y = bool != null ? bool.booleanValue() : false;
        this.C = new kf8(this);
        this.v = new AtomicInteger();
        this.x = new z09(27);
        this.u = new rg8(sf8Var.V, sf8Var.U, bf8Var.U.cloneFilter(), bf8Var.V, sf8Var.Z.a, this);
    }

    @Override // defpackage.fl8
    public final synchronized void b(pe8 pe8Var) {
        c89.n(pe8Var, "reason");
        f(pe8Var, false);
    }

    @Override // defpackage.fl8
    public final synchronized Runnable c(bl8 bl8Var) {
        this.z = (x8a) bl8Var;
        return new of8(this, 0);
    }

    @Override // defpackage.rh8
    public final synchronized nh8 e(ng5 ng5Var, od8 od8Var, ia8 ia8Var, wa8[] wa8VarArr) throws Throwable {
        qf8 qf8Var;
        Throwable th;
        pe8 pe8VarE;
        try {
            int i = 0;
            try {
                if (h(3)) {
                    int i2 = this.A;
                    int i3 = i2 + 1;
                    this.A = i3;
                    if (i3 == 16777215) {
                        this.A = 1001;
                    }
                    try {
                        vn8 vn8Var = new vn8(wa8VarArr);
                        for (wa8 wa8Var : wa8VarArr) {
                        }
                        xf8 xf8Var = new xf8(this, this.h, i2, !Boolean.TRUE.equals(ia8Var.b(dj8.j)));
                        qf8Var = this;
                        try {
                            og8 og8Var = new og8(qf8Var, i2, ng5Var, od8Var, vn8Var);
                            try {
                                qd8 qd8Var = (qd8) ng5Var.W;
                                qd8Var.getClass();
                                try {
                                    if (((qd8Var == qd8.U || qd8Var == qd8.W) ? 1 : 0) != 0) {
                                        kf1 kf1Var = new kf1(qf8Var, xf8Var, og8Var);
                                        return kf1Var;
                                    }
                                    uu4 uu4Var = new uu4(24, qf8Var, xf8Var, og8Var);
                                    return uu4Var;
                                } catch (Throwable th2) {
                                    th = th2;
                                    th = th;
                                    throw th;
                                }
                            } catch (Throwable th3) {
                                th = th3;
                            }
                        } catch (Throwable th4) {
                            th = th4;
                        }
                    } catch (Throwable th5) {
                        th = th5;
                        qf8Var = this;
                    }
                } else {
                    pe8VarE = m() ? this.i : pe8.m.e("newStream() before transportReady()");
                    vn8 vn8Var2 = new vn8(wa8VarArr);
                    for (wa8 wa8Var2 : wa8VarArr) {
                    }
                    while (true) {
                        ue8[] ue8VarArr = vn8Var2.a;
                        if (i < ue8VarArr.length) {
                            i++;
                        }
                    }
                }
            } catch (Throwable th6) {
                th = th6;
                qf8Var = this;
            }
        } catch (Throwable th7) {
            th = th7;
            qf8Var = this;
        }
        th = th;
        throw th;
        return new oi8(pe8VarE, oh8.U, wa8VarArr);
    }

    @Override // defpackage.tf8
    public final void k(Parcel parcel) {
        o29 o29VarB;
        if (h(2)) {
            if (parcel.readInt() != 1) {
                f(pe8.n.e("Wire format version mismatch"), true);
                return;
            }
            IBinder strongBinder = parcel.readStrongBinder();
            if (strongBinder == null) {
                f(pe8.n.e("Malformed SETUP_TRANSPORT data"), true);
                return;
            }
            Executor executor = this.s;
            kg8 kg8Var = ng8.a;
            mg8 jg8Var = strongBinder instanceof Binder ? new jg8(strongBinder, executor) : new lg8(strongBinder);
            this.j = jg8Var;
            try {
                jg8Var.b.linkToDeath(this, 0);
                qf8 qf8Var = this.C.U;
                int callingUid = Binder.getCallingUid();
                hg8 hg8Var = qf8Var.d;
                gg8 gg8Var = hg8Var.d;
                if (gg8Var != null) {
                    hg8Var.d = new cf(callingUid, Logger.getLogger(wg8.class.getName()), gg8Var);
                }
                fa8 fa8Var = qf8Var.h;
                fa8Var.getClass();
                i58 i58Var = new i58(fa8Var);
                i58Var.e(tf8.p, Integer.valueOf(callingUid));
                i58Var.e(vx9.a, callingUid == Process.myUid() ? ke8.W : ke8.V);
                qf8Var.h = i58Var.h();
                jf8 jf8Var = qf8Var.t;
                if (jf8Var instanceof cf8) {
                    o29VarB = ((cf8) jf8Var).b(callingUid);
                } else {
                    pf8 pf8Var = new pf8(qf8Var, callingUid);
                    Executor executor2 = qf8Var.s;
                    o29 o29Var = new o29();
                    o29Var.b0 = new k29(o29Var, pf8Var);
                    executor2.execute(o29Var);
                    o29VarB = o29Var;
                }
                qf8Var.g.add(o29VarB);
                o29VarB.a(new ca3(24, o29VarB, new th7(qf8Var)), qf8Var.s);
            } catch (RemoteException unused) {
                f(pe8.n.e("Failed to observe outgoing binder"), true);
            }
        }
    }

    public final boolean n(xf8 xf8Var, og8 og8Var, ph8 ph8Var) {
        pe8 pe8VarE;
        synchronized (xf8Var) {
            yf8 yf8Var = xf8Var.n;
            c89.l(yf8Var, "init() in state %s", yf8Var == yf8.U);
            xf8Var.d = og8Var;
            xf8Var.e = og8Var.c;
            xf8Var.f = ph8Var;
            xf8Var.b(yf8.V);
        }
        synchronized (this) {
            if (m()) {
                pe8VarE = this.i;
            } else if (this.e.putIfAbsent(Integer.valueOf(xf8Var.c), xf8Var) != null) {
                pe8VarE = pe8.m.e("Clashing call IDs");
                f(pe8VarE, true);
            } else {
                if (xf8Var.s && this.v.getAndIncrement() == 0) {
                    this.z.o(true);
                }
                pe8VarE = null;
            }
        }
        if (pe8VarE == null) {
            return true;
        }
        synchronized (og8Var) {
            og8Var.b(5);
        }
        synchronized (xf8Var) {
            yf8 yf8Var2 = xf8Var.n;
            yf8 yf8Var3 = yf8.Z;
            c89.k("already closed", !(yf8Var2 == yf8Var3));
            xf8Var.b(yf8Var3);
            xf8Var.e.a();
            xf8Var.f.m(pe8VarE, oh8.X, new od8());
        }
        return false;
    }

    public final boolean o(xf8 xf8Var) {
        Integer numValueOf = Integer.valueOf(xf8Var.c);
        ConcurrentHashMap concurrentHashMap = this.e;
        boolean z = concurrentHashMap.remove(numValueOf) != null;
        if (z && concurrentHashMap.isEmpty()) {
            this.b.execute(new of8(this, 2));
            z = true;
        }
        if (!z || !xf8Var.s || this.v.decrementAndGet() != 0) {
            return z;
        }
        this.z.o(false);
        return true;
    }

    public final void p(Throwable th) {
        synchronized (this) {
            f(pe8.m.e("Could not evaluate SecurityPolicy").d(th), true);
        }
    }
}
