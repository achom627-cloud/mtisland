package defpackage;

import android.graphics.Point;
import android.graphics.Rect;
import android.os.Parcel;
import android.os.RemoteException;
import java.lang.ref.WeakReference;
import java.util.IdentityHashMap;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.Objects;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;
import java.util.logging.Level;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class th7 implements n08, im, n49, r09, gg8, bl8, hl8, g00 {
    public final /* synthetic */ int U;
    public Object V;

    public th7(int i) {
        this.U = i;
        switch (i) {
            case 4:
                this.V = new jj4();
                break;
            default:
                this.V = new im2(0);
                break;
        }
    }

    @Override // defpackage.r09
    public void a(Object obj) {
        qf8 qf8Var = (qf8) this.V;
        pe8 pe8Var = (pe8) obj;
        synchronized (qf8Var) {
            if (qf8Var.h(2)) {
                if (!pe8Var.f()) {
                    qf8Var.f(pe8Var, true);
                    return;
                }
                qf8 qf8Var2 = qf8Var.C.U;
                qf8Var2.i(3);
                x8a x8aVar = qf8Var2.z;
                fa8 fa8Var = qf8Var2.h;
                Iterator it = ((rj8) x8aVar.X).k.iterator();
                if (it.hasNext()) {
                    throw null;
                }
                qf8Var2.h = fa8Var;
                x8a x8aVar2 = qf8Var2.z;
                rj8 rj8Var = (rj8) x8aVar2.X;
                rj8Var.i.a("READY", 2);
                pj8 pj8Var = new pj8(x8aVar2, 0);
                we8 we8Var = rj8Var.l;
                we8Var.b(pj8Var);
                we8Var.a();
                ScheduledFuture scheduledFuture = qf8Var2.B;
                if (scheduledFuture != null) {
                    scheduledFuture.cancel(false);
                    qf8Var2.B = null;
                }
            }
        }
    }

    @Override // defpackage.hl8
    public void b(Object obj) {
        tn8 tn8Var = (tn8) this.V;
        un8 un8Var = un8.c;
        synchronized (un8Var) {
            try {
                sn8 sn8Var = (sn8) un8Var.a.get(tn8Var);
                if (sn8Var == null) {
                    throw new IllegalArgumentException("No cached instance found for ".concat(String.valueOf(tn8Var)));
                }
                c89.e("Releasing the wrong instance", obj == sn8Var.a);
                c89.k("Refcount has already reached zero", sn8Var.b > 0);
                int i = sn8Var.b - 1;
                sn8Var.b = i;
                if (i == 0) {
                    c89.k("Destroy task already scheduled", sn8Var.c == null);
                    if (un8Var.b == null) {
                        un8Var.b = Executors.newSingleThreadScheduledExecutor(dj8.a("grpc-shared-destroyer-%d"));
                    }
                    sn8Var.c = un8Var.b.schedule(new wj8(new s51(un8Var, sn8Var, tn8Var, obj)), 1L, TimeUnit.SECONDS);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // defpackage.r09
    public void c(Throwable th) {
        ((qf8) this.V).p(th);
    }

    @Override // defpackage.bl8
    public void d() {
        rk8 rk8Var = (rk8) this.V;
        c89.k("Channel must have been shut down", rk8Var.E.get());
        rk8Var.F = true;
        rk8Var.h(false);
        rk8Var.n();
    }

    @Override // defpackage.bl8
    public void e(pe8 pe8Var, int i) {
        c89.k("Channel must have been shut down", ((rk8) this.V).E.get());
    }

    @Override // defpackage.g00
    public Rect f() {
        Point[] pointArr = ((e9a) this.V).Y;
        if (pointArr == null) {
            return null;
        }
        int iMax = Integer.MIN_VALUE;
        int iMin = Integer.MAX_VALUE;
        int iMin2 = Integer.MAX_VALUE;
        int iMax2 = Integer.MIN_VALUE;
        for (Point point : pointArr) {
            iMin = Math.min(iMin, point.x);
            iMax = Math.max(iMax, point.x);
            iMin2 = Math.min(iMin2, point.y);
            iMax2 = Math.max(iMax2, point.y);
        }
        return new Rect(iMin, iMin2, iMax, iMax2);
    }

    @Override // defpackage.g00
    public String g() {
        return ((e9a) this.V).W;
    }

    @Override // defpackage.im
    public a13 get(int i) {
        switch (this.U) {
            case 2:
                return ((j13[]) this.V)[i];
            default:
                return (a13) this.V;
        }
    }

    @Override // defpackage.g00
    public int getFormat() {
        return ((e9a) this.V).U;
    }

    @Override // defpackage.g00
    public int h() {
        return ((e9a) this.V).Z;
    }

    @Override // defpackage.g00
    public Point[] i() {
        return ((e9a) this.V).Y;
    }

    @Override // defpackage.gg8
    public boolean j(Parcel parcel, int i) {
        tf8 tf8Var = (tf8) this.V;
        try {
            if (i < 1001) {
                synchronized (tf8Var) {
                    try {
                        if (i == 1) {
                            tf8Var.k(parcel);
                        } else if (i == 2) {
                            tf8Var.f(pe8.n.e("transport shutdown by peer"), true);
                        } else if (i == 3) {
                            long j = parcel.readLong();
                            wf8 wf8Var = tf8Var.k;
                            synchronized (wf8Var) {
                                try {
                                    long j2 = wf8Var.b;
                                    if (j2 - j >= 0) {
                                        j = j2;
                                    }
                                    wf8Var.b = j;
                                    if (wf8Var.a - j < 131072 && wf8Var.c) {
                                        wf8Var.c = false;
                                        tf8.o.logp(Level.FINE, "io.grpc.binder.internal.BinderTransport", "handleAcknowledgedBytes", "handleAcknowledgedBytes: Transmit Window No-Longer Full. Unblock calls: ".concat(tf8Var.toString()));
                                        LinkedHashSet linkedHashSet = tf8Var.f;
                                        ConcurrentHashMap concurrentHashMap = tf8Var.e;
                                        linkedHashSet.addAll(concurrentHashMap.keySet());
                                        Iterator it = linkedHashSet.iterator();
                                        while (tf8Var.l() && it.hasNext()) {
                                            xf8 xf8Var = (xf8) concurrentHashMap.get(it.next());
                                            it.remove();
                                            if (xf8Var != null) {
                                                xf8Var.d();
                                            }
                                        }
                                    }
                                } catch (Throwable th) {
                                    throw th;
                                }
                            }
                        } else if (i == 4) {
                            int i2 = parcel.readInt();
                            if (tf8Var.n == 3) {
                                try {
                                    pg8 pg8VarG = pg8.g();
                                    try {
                                        pg8VarG.h().writeInt(i2);
                                        tf8Var.j.a(5, pg8VarG);
                                        pg8VarG.close();
                                    } catch (Throwable th2) {
                                        try {
                                            pg8VarG.close();
                                            throw th2;
                                        } catch (Throwable th3) {
                                            th2.addSuppressed(th3);
                                            throw th2;
                                        }
                                    }
                                } catch (RemoteException unused) {
                                }
                            }
                        } else {
                            if (i != 5) {
                                return false;
                            }
                            z09 z09Var = ((qf8) tf8Var).x;
                            parcel.readInt();
                            synchronized (z09Var) {
                            }
                        }
                    } catch (Throwable th4) {
                        throw th4;
                    }
                }
            } else {
                int iDataSize = parcel.dataSize();
                xf8 xf8Var2 = (xf8) tf8Var.e.get(Integer.valueOf(i));
                if (xf8Var2 == null) {
                    synchronized (tf8Var) {
                    }
                    xf8Var2 = null;
                }
                if (xf8Var2 != null) {
                    xf8Var2.e(parcel);
                }
                long j3 = tf8Var.l + ((long) iDataSize);
                tf8Var.l = j3;
                if (j3 - tf8Var.m <= 16384) {
                    return true;
                }
                synchronized (tf8Var) {
                    mg8 mg8Var = tf8Var.j;
                    if (mg8Var == null) {
                        throw null;
                    }
                    long j4 = tf8Var.l;
                    try {
                        pg8 pg8VarG2 = pg8.g();
                        try {
                            pg8VarG2.h().writeLong(j4);
                            mg8Var.a(3, pg8VarG2);
                            pg8VarG2.close();
                        } catch (Throwable th5) {
                            try {
                                pg8VarG2.close();
                                throw th5;
                            } catch (Throwable th6) {
                                th5.addSuppressed(th6);
                                throw th5;
                            }
                        }
                    } catch (RemoteException e) {
                        tf8Var.f(tf8.j(e), true);
                    }
                }
                tf8Var.m = tf8Var.l;
            }
            return true;
        } catch (RuntimeException e2) {
            tf8.o.logp(Level.SEVERE, "io.grpc.binder.internal.BinderTransport", "handleTransaction", kq5.l(i, "Terminating transport for uncaught Exception in transaction ", new StringBuilder(String.valueOf(i).length() + 60)), (Throwable) e2);
            synchronized (tf8Var) {
                tf8Var.f(pe8.m.d(e2), true);
                return false;
            }
        }
    }

    public long k(long j) {
        jj4 jj4Var = (jj4) this.V;
        jj4Var.getClass();
        if (ns7.b(j) <= 0.0f || ns7.c(j) <= 0.0f) {
            vv3.b("maximumVelocity should be a positive value. You specified=".concat(ns7.g(j)));
        }
        return po8.d(((qs7) jj4Var.V).c(ns7.b(j)), ((qs7) jj4Var.W).c(ns7.c(j)));
    }

    @Override // defpackage.n08
    public c40 l(int i, int i2, uz uzVar, String str) {
        if (uzVar != uz.f0) {
            e83.y(uzVar, "Can only encode UPC-A, but got ");
            return null;
        }
        return ((im2) this.V).l(i, i2, uz.b0, hi0.k("0", str));
    }

    public void m(int i, Object obj, z78 z78Var) {
        vp vpVar = (vp) this.V;
        h68 h68Var = (h68) obj;
        vpVar.t(i, 2);
        vpVar.I(h68Var.b(z78Var));
        z78Var.h(h68Var, this);
    }

    @Override // defpackage.bl8
    public void o(boolean z) {
        rk8 rk8Var = (rk8) this.V;
        rk8Var.W.a(rk8Var.C, z);
        if (z) {
            rk8Var.j();
        }
    }

    @Override // defpackage.n49, defpackage.hl8
    public Object zza() {
        Object obj;
        switch (this.U) {
            case 8:
                return ((uu4) this.V).P("FIREBASE_ML_SDK", new as2("proto"), sv4.e0);
            default:
                tn8 tn8Var = (tn8) this.V;
                un8 un8Var = un8.c;
                synchronized (un8Var) {
                    try {
                        IdentityHashMap identityHashMap = un8Var.a;
                        sn8 sn8Var = (sn8) identityHashMap.get(tn8Var);
                        if (sn8Var == null) {
                            sn8Var = new sn8(tn8Var.zzb());
                            identityHashMap.put(tn8Var, sn8Var);
                        }
                        ScheduledFuture scheduledFuture = sn8Var.c;
                        if (scheduledFuture != null) {
                            scheduledFuture.cancel(false);
                            sn8Var.c = null;
                        }
                        sn8Var.b++;
                        obj = sn8Var.a;
                    } catch (Throwable th) {
                        throw th;
                    }
                }
                return obj;
        }
    }

    public /* synthetic */ th7(int i, boolean z) {
        this.U = i;
    }

    public th7(vp vpVar) {
        this.U = 9;
        this.V = vpVar;
        vpVar.d = this;
    }

    public th7(qf8 qf8Var) {
        this.U = 10;
        Objects.requireNonNull(qf8Var);
        this.V = qf8Var;
    }

    public th7(fc4 fc4Var) {
        this.U = 5;
        fc4Var.getClass();
        this.V = new WeakReference(fc4Var);
    }

    public /* synthetic */ th7(int i, Object obj) {
        this.U = i;
        this.V = obj;
    }

    public th7(hm hmVar, float f, float f2) {
        this.U = 2;
        int iB = hmVar.b();
        j13[] j13VarArr = new j13[iB];
        for (int i = 0; i < iB; i++) {
            j13VarArr[i] = new j13(f, f2, hmVar.a(i));
        }
        this.V = j13VarArr;
    }
}
