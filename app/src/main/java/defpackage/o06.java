package defpackage;

import android.util.CloseGuard;
import java.io.IOException;
import java.io.InterruptedIOException;
import java.lang.ref.Reference;
import java.net.Socket;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.TimeZone;
import java.util.concurrent.ConcurrentLinkedQueue;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicReference;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class o06 implements Cloneable {
    public final z95 U;
    public final l46 V;
    public final boolean W;
    public final zp2 X;
    public volatile fv2 Y;
    public final n06 Z;
    public final AtomicBoolean a0;
    public CloseGuard b0;
    public iw2 c0;
    public p06 d0;
    public boolean e0;
    public fw2 f0;
    public boolean g0;
    public boolean h0;
    public boolean i0;
    public boolean j0;
    public boolean k0;
    public volatile boolean l0;
    public volatile fw2 m0;
    public final CopyOnWriteArrayList n0;

    static {
        AtomicReferenceFieldUpdater.newUpdater(o06.class, fv2.class, "Y");
    }

    public o06(z95 z95Var, l46 l46Var, boolean z) {
        l46Var.getClass();
        this.U = z95Var;
        this.V = l46Var;
        this.W = z;
        this.X = (zp2) z95Var.C.V;
        z95Var.d.getClass();
        this.Y = fv2.a;
        n06 n06Var = new n06(this);
        n06Var.g(0L, TimeUnit.MILLISECONDS);
        this.Z = n06Var;
        this.a0 = new AtomicBoolean();
        this.k0 = true;
        this.n0 = new CopyOnWriteArrayList();
        new AtomicReference(l46Var.e);
    }

    public static final String a(o06 o06Var) {
        StringBuilder sb = new StringBuilder();
        sb.append(o06Var.l0 ? "canceled " : "");
        sb.append(o06Var.W ? "web socket" : "call");
        sb.append(" to ");
        sb.append(o06Var.V.a.f());
        return sb.toString();
    }

    public final void b(p06 p06Var) {
        p06Var.getClass();
        TimeZone timeZone = n18.a;
        if (this.d0 != null) {
            ev2.r("Check failed.");
        } else {
            this.d0 = p06Var;
            p06Var.p.add(new m06(this, this.b0));
        }
    }

    public final IOException c(IOException iOException) {
        IOException interruptedIOException;
        Socket socketJ;
        TimeZone timeZone = n18.a;
        p06 p06Var = this.d0;
        if (p06Var != null) {
            synchronized (p06Var) {
                socketJ = j();
            }
            if (this.d0 == null) {
                if (socketJ != null) {
                    n18.c(socketJ);
                }
                this.Y.getClass();
            } else if (socketJ != null) {
                ev2.r("Check failed.");
                return null;
            }
        }
        if (!this.e0 && this.Z.i()) {
            interruptedIOException = new InterruptedIOException("timeout");
            if (iOException != null) {
                interruptedIOException.initCause(iOException);
            }
        } else {
            interruptedIOException = iOException;
        }
        fv2 fv2Var = this.Y;
        if (iOException == null) {
            fv2Var.getClass();
            return interruptedIOException;
        }
        interruptedIOException.getClass();
        fv2Var.getClass();
        return interruptedIOException;
    }

    public final Object clone() {
        return new o06(this.U, this.V, this.W);
    }

    public final void d() {
        if (this.l0) {
            return;
        }
        this.l0 = true;
        fw2 fw2Var = this.m0;
        if (fw2Var != null) {
            fw2Var.c.cancel();
        }
        Iterator it = this.n0.iterator();
        it.getClass();
        while (it.hasNext()) {
            ((b96) it.next()).cancel();
        }
        this.Y.getClass();
    }

    public final void e(fe0 fe0Var) {
        if (!this.a0.compareAndSet(false, true)) {
            ev2.r("Already Executed");
            return;
        }
        kb kbVar = xl5.a;
        xl5.a.getClass();
        CloseGuard closeGuard = new CloseGuard();
        closeGuard.open("response.body().close()");
        this.b0 = closeGuard;
        this.Y.getClass();
        gh5 gh5Var = this.U.a;
        l06 l06Var = new l06(this, fe0Var);
        gh5Var.getClass();
        gh5.G(gh5Var, l06Var, null, 6);
    }

    public final void f(boolean z) {
        fw2 fw2Var;
        synchronized (this) {
            if (!this.k0) {
                throw new IllegalStateException("released");
            }
        }
        if (z && (fw2Var = this.m0) != null) {
            fw2Var.c.cancel();
            fw2Var.a.h(fw2Var, true, true, true, true, null);
        }
        this.f0 = null;
    }

    /* JADX WARN: Code duplicated, block: B:19:0x00a5  */
    public final w56 g() {
        ArrayList arrayList = new ArrayList();
        df1.w(arrayList, this.U.b);
        arrayList.add(new xd0(5));
        arrayList.add(new xd0(3));
        arrayList.add(new xd0(4));
        arrayList.add(xd0.c);
        if (!this.W) {
            df1.w(arrayList, this.U.c);
        }
        arrayList.add(xd0.b);
        l46 l46Var = this.V;
        z95 z95Var = this.U;
        l46Var.getClass();
        z06 z06Var = new z06(this, arrayList, 0, null, l46Var, z95Var.v, z95Var.w, z95Var.x, z95Var.g, z95Var.t, z95Var.C, z95Var.j, z95Var.k, z95Var.s, z95Var.m, z95Var.l, z95Var.e, z95Var.n, z95Var.o, z95Var.p, z95Var.u);
        boolean z = false;
        try {
            try {
                w56 w56VarB = z06Var.b(this.V);
                if (this.l0) {
                    l18.b(w56VarB);
                    throw new IOException("Canceled");
                }
                i(null);
                return w56VarB;
            } catch (IOException e) {
                z = true;
                IOException iOExceptionI = i(e);
                iOExceptionI.getClass();
                throw iOExceptionI;
            }
        } catch (Throwable th) {
            if (!z) {
                i(null);
            }
            throw th;
        }
        if (!z) {
            i(null);
        }
        throw th;
    }

    /* JADX WARN: Code duplicated, block: B:22:0x002b A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:23:0x002d A[Catch: all -> 0x0017, TryCatch #0 {all -> 0x0017, blocks: (B:8:0x0012, B:23:0x002d, B:25:0x0031, B:27:0x0035, B:29:0x0039, B:30:0x003b, B:32:0x003f, B:34:0x0043, B:36:0x0047, B:41:0x0050, B:14:0x001b, B:17:0x0021, B:20:0x0027), top: B:63:0x0012 }] */
    /* JADX WARN: Code duplicated, block: B:25:0x0031 A[Catch: all -> 0x0017, TryCatch #0 {all -> 0x0017, blocks: (B:8:0x0012, B:23:0x002d, B:25:0x0031, B:27:0x0035, B:29:0x0039, B:30:0x003b, B:32:0x003f, B:34:0x0043, B:36:0x0047, B:41:0x0050, B:14:0x001b, B:17:0x0021, B:20:0x0027), top: B:63:0x0012 }] */
    /* JADX WARN: Code duplicated, block: B:27:0x0035 A[Catch: all -> 0x0017, TryCatch #0 {all -> 0x0017, blocks: (B:8:0x0012, B:23:0x002d, B:25:0x0031, B:27:0x0035, B:29:0x0039, B:30:0x003b, B:32:0x003f, B:34:0x0043, B:36:0x0047, B:41:0x0050, B:14:0x001b, B:17:0x0021, B:20:0x0027), top: B:63:0x0012 }] */
    /* JADX WARN: Code duplicated, block: B:29:0x0039 A[Catch: all -> 0x0017, TryCatch #0 {all -> 0x0017, blocks: (B:8:0x0012, B:23:0x002d, B:25:0x0031, B:27:0x0035, B:29:0x0039, B:30:0x003b, B:32:0x003f, B:34:0x0043, B:36:0x0047, B:41:0x0050, B:14:0x001b, B:17:0x0021, B:20:0x0027), top: B:63:0x0012 }] */
    /* JADX WARN: Code duplicated, block: B:39:0x004d  */
    public final IOException h(fw2 fw2Var, boolean z, boolean z2, boolean z3, boolean z4, IOException iOException) {
        boolean z5;
        boolean z6;
        boolean z7;
        fw2Var.getClass();
        if (fw2Var.equals(this.m0)) {
            synchronized (this) {
                z5 = false;
                if (z) {
                    try {
                        if (this.g0) {
                            if (z) {
                                this.g0 = false;
                            }
                            if (z2) {
                                this.h0 = false;
                            }
                            if (z4) {
                                this.i0 = false;
                            }
                            if (z3) {
                                this.j0 = false;
                            }
                            if (this.g0) {
                                z7 = false;
                            } else {
                                z7 = false;
                            }
                            if (z7) {
                                z5 = true;
                            }
                            boolean z8 = z5;
                            z5 = z7;
                            z6 = z8;
                        } else if ((!z2 && this.h0) || ((z4 && this.i0) || (z3 && this.j0))) {
                            if (z) {
                                this.g0 = false;
                            }
                            if (z2) {
                                this.h0 = false;
                            }
                            if (z4) {
                                this.i0 = false;
                            }
                            if (z3) {
                                this.j0 = false;
                            }
                            if (this.g0 || this.h0 || this.i0 || this.j0) {
                                z7 = false;
                            } else {
                                z7 = true;
                            }
                            if (z7 && !this.k0) {
                                z5 = true;
                            }
                            boolean z9 = z5;
                            z5 = z7;
                            z6 = z9;
                        }
                    } catch (Throwable th) {
                        throw th;
                    }
                } else {
                    z6 = !z2 ? false : false;
                }
            }
            if (z5) {
                this.m0 = null;
                p06 p06Var = this.d0;
                if (p06Var != null) {
                    synchronized (p06Var) {
                        p06Var.m++;
                    }
                }
            }
            if (z6) {
                return c(iOException);
            }
        }
        return iOException;
    }

    public final IOException i(IOException iOException) {
        boolean z;
        synchronized (this) {
            z = false;
            if (this.k0) {
                this.k0 = false;
                if (!this.g0 && !this.h0 && !this.i0 && !this.j0) {
                    z = true;
                }
            }
        }
        return z ? c(iOException) : iOException;
    }

    public final Socket j() {
        p06 p06Var = this.d0;
        p06Var.getClass();
        TimeZone timeZone = n18.a;
        ArrayList arrayList = p06Var.p;
        int size = arrayList.size();
        int i = 0;
        int i2 = 0;
        while (true) {
            if (i2 >= size) {
                i = -1;
                break;
            }
            Object obj = arrayList.get(i2);
            i2++;
            if (oz3.d(((Reference) obj).get(), this)) {
                break;
            }
            i++;
        }
        if (i == -1) {
            ev2.r("Check failed.");
            return null;
        }
        arrayList.remove(i);
        this.d0 = null;
        if (!arrayList.isEmpty()) {
            return null;
        }
        p06Var.q = System.nanoTime();
        zp2 zp2Var = this.X;
        ConcurrentLinkedQueue concurrentLinkedQueue = (ConcurrentLinkedQueue) zp2Var.d;
        s87 s87Var = (s87) zp2Var.b;
        TimeZone timeZone2 = n18.a;
        if (!p06Var.j) {
            s87Var.d((q06) zp2Var.c, 0L);
            return null;
        }
        p06Var.j = true;
        concurrentLinkedQueue.remove(p06Var);
        if (concurrentLinkedQueue.isEmpty()) {
            s87Var.a();
        }
        return p06Var.e;
    }
}
