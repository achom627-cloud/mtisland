package defpackage;

import java.util.concurrent.CancellationException;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import sun.misc.Unsafe;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class eb0 implements ob0, jc0 {
    public static final /* synthetic */ AtomicReferenceFieldUpdater g = AtomicReferenceFieldUpdater.newUpdater(eb0.class, Object.class, "suspensionSlot");
    public static final /* synthetic */ AtomicReferenceFieldUpdater h;
    public static final /* synthetic */ AtomicReferenceFieldUpdater i;
    public static final /* synthetic */ long j;
    public static final /* synthetic */ long k;
    public static final /* synthetic */ long l;
    public final boolean b;
    private volatile int flushBufferSize;
    public final d90 c = new d90();
    public final Object d = new Object();
    volatile /* synthetic */ Object suspensionSlot = wa0.b;
    public final d90 e = new d90();
    public final d90 f = new d90();
    volatile /* synthetic */ Object _closedCause = null;
    private volatile /* synthetic */ Object closeHandler = null;

    static {
        Unsafe unsafe = fb0.a;
        l = unsafe.objectFieldOffset(eb0.class.getDeclaredField("suspensionSlot"));
        h = AtomicReferenceFieldUpdater.newUpdater(eb0.class, Object.class, "_closedCause");
        j = unsafe.objectFieldOffset(eb0.class.getDeclaredField("_closedCause"));
        i = AtomicReferenceFieldUpdater.newUpdater(eb0.class, Object.class, "closeHandler");
        k = unsafe.objectFieldOffset(eb0.class.getDeclaredField("closeHandler"));
    }

    public eb0(boolean z) {
        this.b = z;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // defpackage.ob0, defpackage.jc0
    public final void a(Throwable th) {
        eb0 eb0Var;
        Throwable thB;
        if (this._closedCause != null) {
            return;
        }
        xd1 xd1Var = new xd1(th);
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = h;
        while (true) {
            atomicReferenceFieldUpdater.getClass();
            Unsafe unsafe = fb0.a;
            long j2 = j;
            eb0Var = this;
            if (unsafe.compareAndSwapObject(eb0Var, j2, (Object) null, xd1Var) || unsafe.getObjectVolatile(eb0Var, j2) != null) {
                break;
            } else {
                this = eb0Var;
            }
        }
        Throwable th2 = xd1Var.a;
        if (th2 == 0) {
            thB = null;
        } else if (th2 instanceof wp1) {
            thB = ((wp1) th2).a();
        } else {
            thB = th2 instanceof CancellationException ? dv9.b(((CancellationException) th2).getMessage(), xd1Var.a) : new ae1(th2);
        }
        eb0Var.k(thB);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // defpackage.ob0, defpackage.jc0
    public final Throwable b() {
        Throwable th;
        xd1 xd1Var = (xd1) this._closedCause;
        if (xd1Var == null || (th = xd1Var.a) == 0) {
            return null;
        }
        if (th instanceof wp1) {
            return ((wp1) th).a();
        }
        return th instanceof CancellationException ? dv9.b(((CancellationException) th).getMessage(), xd1Var.a) : new ae1(th);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // defpackage.jc0
    public final d90 c() {
        Throwable thB;
        if (!o()) {
            return this.f;
        }
        xd1 xd1Var = (xd1) this._closedCause;
        if (xd1Var != null) {
            Throwable th = xd1Var.a;
            if (th == 0) {
                thB = null;
            } else if (th instanceof wp1) {
                thB = ((wp1) th).a();
            } else {
                thB = th instanceof CancellationException ? dv9.b(((CancellationException) th).getMessage(), xd1Var.a) : new ce1(th);
            }
            if (thB != null) {
                throw thB;
            }
        }
        throw new ce1(null, null);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // defpackage.jc0
    public final Object d(rp1 rp1Var) {
        db0 db0Var;
        if (rp1Var instanceof db0) {
            db0Var = (db0) rp1Var;
            int i2 = db0Var.Z;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                db0Var.Z = i2 - Integer.MIN_VALUE;
            } else {
                db0Var = new db0(this, rp1Var);
            }
        } else {
            db0Var = new db0(this, rp1Var);
        }
        Object obj = db0Var.X;
        int i3 = db0Var.Z;
        try {
            if (i3 == 0) {
                fy9.e(obj);
                db0Var.Z = 1;
                Object objF = f(db0Var);
                hr1 hr1Var = hr1.U;
                if (objF == hr1Var) {
                    return hr1Var;
                }
            } else {
                if (i3 != 1) {
                    ev2.r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                fy9.e(obj);
            }
            while (true) {
                h.getClass();
                Unsafe unsafe = fb0.a;
                long j2 = j;
                eb0 eb0Var = this;
                boolean zCompareAndSwapObject = unsafe.compareAndSwapObject(eb0Var, j2, (Object) null, w58.a);
                mm7 mm7Var = mm7.a;
                if (zCompareAndSwapObject) {
                    eb0Var.k(null);
                    return mm7Var;
                }
                if (unsafe.getObjectVolatile(eb0Var, j2) != null) {
                    return mm7Var;
                }
                this = eb0Var;
            }
        } catch (Throwable unused) {
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // defpackage.ob0
    public final d90 e() throws Throwable {
        Throwable thB;
        xd1 xd1Var = (xd1) this._closedCause;
        if (xd1Var != null) {
            Throwable th = xd1Var.a;
            if (th == 0) {
                thB = null;
            } else if (th instanceof wp1) {
                thB = ((wp1) th).a();
            } else {
                thB = th instanceof CancellationException ? dv9.b(((CancellationException) th).getMessage(), xd1Var.a) : new ce1(th);
            }
            if (thB != null) {
                throw thB;
            }
        }
        if (this.e.J()) {
            p();
        }
        return this.e;
    }

    /* JADX WARN: Code duplicated, block: B:22:0x005e  */
    /* JADX WARN: Code duplicated, block: B:26:0x0081  */
    /* JADX WARN: Code duplicated, block: B:30:0x009d  */
    /* JADX WARN: Code duplicated, block: B:34:0x00a9 A[LOOP:0: B:27:0x0083->B:34:0x00a9, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:35:0x00af  */
    /* JADX WARN: Code duplicated, block: B:63:0x0120 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:69:0x00b3 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:70:0x00a3 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:7:0x001b  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:62:0x011e -> B:64:0x0121). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions count limit reached at block B:69:0x00b3
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    @Override // defpackage.jc0
    public final java.lang.Object f(defpackage.sp1 r20) {
        /*
            Method dump skipped, instruction units count: 300
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.eb0.f(sp1):java.lang.Object");
    }

    @Override // defpackage.ob0
    public final boolean g() {
        if (b() == null) {
            return o() && this.flushBufferSize == 0 && this.e.J();
        }
        return true;
    }

    /* JADX WARN: Code duplicated, block: B:31:0x00b3  */
    /* JADX WARN: Code duplicated, block: B:35:0x00bf A[LOOP:0: B:28:0x0090->B:35:0x00bf, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:64:0x0146 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:65:0x0147  */
    /* JADX WARN: Code duplicated, block: B:7:0x0019  */
    /* JADX WARN: Code duplicated, block: B:82:0x00b9 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:83:0x00d3 A[SYNTHETIC] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:65:0x0147 -> B:66:0x0149). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions count limit reached at block B:31:0x00b3
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    @Override // defpackage.ob0
    public final java.lang.Object h(int r22, defpackage.sp1 r23) {
        /*
            Method dump skipped, instruction units count: 376
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.eb0.h(int, sp1):java.lang.Object");
    }

    @Override // defpackage.jc0
    public final boolean i() {
        return this.b;
    }

    public final void j() {
        l();
        while (true) {
            h.getClass();
            Unsafe unsafe = fb0.a;
            long j2 = j;
            eb0 eb0Var = this;
            if (unsafe.compareAndSwapObject(eb0Var, j2, (Object) null, w58.a)) {
                eb0Var.k(null);
                return;
            } else if (unsafe.getObjectVolatile(eb0Var, j2) != null) {
                return;
            } else {
                this = eb0Var;
            }
        }
    }

    public final void k(Throwable th) {
        va0 va0Var;
        if (th != null) {
            va0Var = new va0(th);
        } else {
            ab0.a.getClass();
            va0Var = lo8.W;
        }
        g.getClass();
        Unsafe unsafe = fb0.a;
        ab0 ab0Var = (ab0) unsafe.getAndSetObject(this, l, va0Var);
        if (ab0Var instanceof ya0) {
            ((ya0) ab0Var).a(th);
        }
        i.getClass();
        z83 z83Var = (z83) unsafe.getAndSetObject(this, k, (Object) null);
        if (z83Var != null) {
            z83Var.n(th);
        }
    }

    public final void l() {
        if (this.f.J()) {
            return;
        }
        synchronized (this.d) {
            d90 d90Var = this.f;
            int i2 = (int) d90Var.W;
            this.c.y(d90Var);
            this.flushBufferSize += i2;
        }
        ab0 ab0Var = (ab0) this.suspensionSlot;
        if (!(ab0Var instanceof xa0)) {
            return;
        }
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = g;
        wa0 wa0Var = wa0.b;
        while (true) {
            atomicReferenceFieldUpdater.getClass();
            Unsafe unsafe = fb0.a;
            long j2 = l;
            eb0 eb0Var = this;
            if (unsafe.compareAndSwapObject(eb0Var, j2, ab0Var, wa0Var)) {
                ((ya0) ab0Var).d();
                return;
            } else if (unsafe.getObjectVolatile(eb0Var, j2) != ab0Var) {
                return;
            } else {
                this = eb0Var;
            }
        }
    }

    public final boolean m() {
        return this.flushBufferSize < 1048576;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void n(x xVar) {
        Unsafe unsafe;
        long j2;
        xd1 xd1Var = (xd1) this._closedCause;
        Throwable thB = null;
        if (xd1Var != null) {
            Throwable th = xd1Var.a;
            if (th != 0) {
                if (th instanceof wp1) {
                    thB = ((wp1) th).a();
                } else {
                    thB = th instanceof CancellationException ? dv9.b(((CancellationException) th).getMessage(), xd1Var.a) : new ae1(th);
                }
            }
            xVar.n(thB);
            return;
        }
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = i;
        while (true) {
            atomicReferenceFieldUpdater.getClass();
            Unsafe unsafe2 = fb0.a;
            long j3 = k;
            eb0 eb0Var = this;
            x xVar2 = xVar;
            if (unsafe2.compareAndSwapObject(eb0Var, j3, (Object) null, xVar2)) {
                xd1 xd1Var2 = (xd1) eb0Var._closedCause;
                if (xd1Var2 != null) {
                    AtomicReferenceFieldUpdater atomicReferenceFieldUpdater2 = i;
                    do {
                        atomicReferenceFieldUpdater2.getClass();
                        unsafe = fb0.a;
                        j2 = k;
                        x xVar3 = xVar2;
                        xVar2 = xVar3;
                        if (unsafe.compareAndSwapObject(eb0Var, j2, xVar3, (Object) null)) {
                            Throwable th2 = xd1Var2.a;
                            if (th2 != 0) {
                                if (th2 instanceof wp1) {
                                    thB = ((wp1) th2).a();
                                } else {
                                    thB = th2 instanceof CancellationException ? dv9.b(((CancellationException) th2).getMessage(), xd1Var2.a) : new ae1(th2);
                                }
                            }
                            xVar2.n(thB);
                            return;
                        }
                    } while (unsafe.getObjectVolatile(eb0Var, j2) == xVar2);
                    return;
                }
                return;
            }
            if (unsafe2.getObjectVolatile(eb0Var, j3) != null) {
                ev2.r("Only one invokeOnClose handler is supported per channel");
                return;
            } else {
                this = eb0Var;
                xVar = xVar2;
            }
        }
    }

    public final boolean o() {
        return this._closedCause != null;
    }

    public final void p() {
        synchronized (this.d) {
            this.c.z(this.e);
            this.flushBufferSize = 0;
        }
        ab0 ab0Var = (ab0) this.suspensionSlot;
        if (!(ab0Var instanceof za0)) {
            return;
        }
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = g;
        wa0 wa0Var = wa0.b;
        while (true) {
            atomicReferenceFieldUpdater.getClass();
            Unsafe unsafe = fb0.a;
            long j2 = l;
            eb0 eb0Var = this;
            if (unsafe.compareAndSwapObject(eb0Var, j2, ab0Var, wa0Var)) {
                ((ya0) ab0Var).d();
                return;
            } else if (unsafe.getObjectVolatile(eb0Var, j2) != ab0Var) {
                return;
            } else {
                this = eb0Var;
            }
        }
    }

    public final String toString() {
        return "ByteChannel[" + hashCode() + ']';
    }
}
