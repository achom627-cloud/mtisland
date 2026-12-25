package defpackage;

import android.os.Trace;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class fk5 {
    public final il1 a;
    public final dl1 b;
    public final ra3 c;
    public final n93 d;
    public final boolean e;
    public final il7 f;
    public final Object g;
    public final AtomicReference h = new AtomicReference(hk5.W);
    public long i = raa.a();
    public iy4 j;
    public final ev1 k;
    public final t16 l;

    public fk5(il1 il1Var, dl1 dl1Var, ra3 ra3Var, ky4 ky4Var, n93 n93Var, boolean z, il7 il7Var, Object obj) {
        this.a = il1Var;
        this.b = dl1Var;
        this.c = ra3Var;
        this.d = n93Var;
        this.e = z;
        this.f = il7Var;
        this.g = obj;
        iy4 iy4Var = sb6.a;
        iy4Var.getClass();
        this.j = iy4Var;
        ev1 ev1Var = new ev1();
        ev1Var.g(ky4Var, ra3Var.B());
        this.k = ev1Var;
        this.l = new t16(il7Var.W);
    }

    public final void a() throws Exception {
        AtomicReference atomicReference = this.h;
        try {
            switch (((hk5) atomicReference.get()).ordinal()) {
                case 0:
                    throw new IllegalStateException("The paused composition is invalid because of a previous exception");
                case 1:
                    throw new IllegalStateException("The paused composition has been cancelled");
                case 2:
                case 3:
                case 4:
                    throw new IllegalStateException("The paused composition has not completed yet");
                case 5:
                    b();
                    hk5 hk5Var = hk5.Z;
                    hk5 hk5Var2 = hk5.a0;
                    while (!atomicReference.compareAndSet(hk5Var, hk5Var2)) {
                        if (atomicReference.get() != hk5Var) {
                            wr5.b("Unexpected state change from: " + hk5Var + " to: " + hk5Var2 + ".");
                            return;
                        }
                    }
                    return;
                case 6:
                    throw new IllegalStateException("The paused composition has already been applied");
                default:
                    throw new ii1();
            }
        } catch (Exception e) {
            atomicReference.set(hk5.U);
            throw e;
        }
    }

    public final void b() {
        Trace.beginSection("PausedComposition:applyChanges");
        try {
            synchronized (this.g) {
                try {
                    this.l.a(this.f, this.k);
                    this.k.c();
                    this.k.d();
                    this.k.b();
                    this.a.k0 = null;
                } catch (Throwable th) {
                    this.k.b();
                    this.a.k0 = null;
                    throw th;
                }
            }
            Trace.endSection();
        } catch (Throwable th2) {
            Trace.endSection();
            throw th2;
        }
    }

    public final boolean c() {
        return ((hk5) this.h.get()).compareTo(hk5.Z) >= 0;
    }

    public final void d() {
        hk5 hk5Var;
        hk5 hk5Var2;
        boolean z;
        while (true) {
            AtomicReference atomicReference = this.h;
            hk5Var = hk5.X;
            hk5Var2 = hk5.Z;
            if (atomicReference.compareAndSet(hk5Var, hk5Var2)) {
                z = true;
                break;
            } else if (atomicReference.get() != hk5Var) {
                z = false;
                break;
            }
        }
        if (z) {
            return;
        }
        wr5.b("Unexpected state change from: " + hk5Var + " to: " + hk5Var2 + ".");
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:28:0x0082 A[Catch: Exception -> 0x0023, TryCatch #1 {Exception -> 0x0023, blocks: (B:3:0x0004, B:6:0x001d, B:7:0x0022, B:10:0x0026, B:11:0x002d, B:12:0x002e, B:13:0x0035, B:14:0x0036, B:15:0x0040, B:16:0x0041, B:22:0x0069, B:24:0x0079, B:25:0x007b, B:31:0x00a3, B:33:0x00ab, B:28:0x0082, B:30:0x0088, B:35:0x00b1, B:36:0x00b3, B:38:0x00b9, B:41:0x00c0, B:42:0x00db, B:19:0x0048, B:21:0x004e, B:45:0x00e3, B:48:0x00f2, B:50:0x00f6, B:54:0x0100, B:53:0x00fb, B:55:0x0105, B:56:0x0107, B:62:0x012f, B:64:0x0137, B:59:0x010e, B:61:0x0114, B:68:0x0140, B:69:0x0141, B:70:0x0148, B:71:0x0149, B:72:0x0150, B:23:0x006b, B:46:0x00e8), top: B:77:0x0004, inners: #0, #2 }] */
    /* JADX WARN: Code duplicated, block: B:33:0x00ab A[Catch: Exception -> 0x0023, TryCatch #1 {Exception -> 0x0023, blocks: (B:3:0x0004, B:6:0x001d, B:7:0x0022, B:10:0x0026, B:11:0x002d, B:12:0x002e, B:13:0x0035, B:14:0x0036, B:15:0x0040, B:16:0x0041, B:22:0x0069, B:24:0x0079, B:25:0x007b, B:31:0x00a3, B:33:0x00ab, B:28:0x0082, B:30:0x0088, B:35:0x00b1, B:36:0x00b3, B:38:0x00b9, B:41:0x00c0, B:42:0x00db, B:19:0x0048, B:21:0x004e, B:45:0x00e3, B:48:0x00f2, B:50:0x00f6, B:54:0x0100, B:53:0x00fb, B:55:0x0105, B:56:0x0107, B:62:0x012f, B:64:0x0137, B:59:0x010e, B:61:0x0114, B:68:0x0140, B:69:0x0141, B:70:0x0148, B:71:0x0149, B:72:0x0150, B:23:0x006b, B:46:0x00e8), top: B:77:0x0004, inners: #0, #2 }] */
    /* JADX WARN: Code duplicated, block: B:64:0x0137 A[Catch: Exception -> 0x0023, TRY_LEAVE, TryCatch #1 {Exception -> 0x0023, blocks: (B:3:0x0004, B:6:0x001d, B:7:0x0022, B:10:0x0026, B:11:0x002d, B:12:0x002e, B:13:0x0035, B:14:0x0036, B:15:0x0040, B:16:0x0041, B:22:0x0069, B:24:0x0079, B:25:0x007b, B:31:0x00a3, B:33:0x00ab, B:28:0x0082, B:30:0x0088, B:35:0x00b1, B:36:0x00b3, B:38:0x00b9, B:41:0x00c0, B:42:0x00db, B:19:0x0048, B:21:0x004e, B:45:0x00e3, B:48:0x00f2, B:50:0x00f6, B:54:0x0100, B:53:0x00fb, B:55:0x0105, B:56:0x0107, B:62:0x012f, B:64:0x0137, B:59:0x010e, B:61:0x0114, B:68:0x0140, B:69:0x0141, B:70:0x0148, B:71:0x0149, B:72:0x0150, B:23:0x006b, B:46:0x00e8), top: B:77:0x0004, inners: #0, #2 }] */
    /* JADX WARN: Code duplicated, block: B:84:0x0088 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:85:? A[LOOP:1: B:25:0x007b->B:85:?, LOOP_END, SYNTHETIC] */
    public final boolean e(xr6 xr6Var) throws Exception {
        long j;
        hk5 hk5Var = hk5.Y;
        AtomicReference atomicReference = this.h;
        try {
            int iOrdinal = ((hk5) atomicReference.get()).ordinal();
            hk5 hk5Var2 = hk5.X;
            il1 il1Var = this.a;
            dl1 dl1Var = this.b;
            switch (iOrdinal) {
                case 0:
                    throw new IllegalStateException("The paused composition is invalid because of a previous exception");
                case 1:
                    throw new IllegalStateException("The paused composition has been cancelled");
                case 2:
                    ra3 ra3Var = this.c;
                    boolean z = this.e;
                    if (z) {
                        ra3Var.z = 0;
                        ra3Var.y = true;
                    }
                    this.j = dl1Var.b(il1Var, xr6Var, this.d);
                    if (z) {
                        if (ra3Var.F || ra3Var.z != 0) {
                            wr5.a("Cannot disable reuse from root if it was caused by other groups");
                        }
                        ra3Var.z = -1;
                        ra3Var.y = false;
                    }
                    hk5 hk5Var3 = hk5.W;
                    while (!atomicReference.compareAndSet(hk5Var3, hk5Var2)) {
                        if (atomicReference.get() != hk5Var3) {
                            wr5.b("Unexpected state change from: " + hk5Var3 + " to: " + hk5Var2 + ".");
                            if (this.j.g()) {
                                d();
                            }
                            return c();
                        }
                    }
                    if (this.j.g()) {
                        d();
                    }
                    return c();
                case 3:
                    try {
                        while (!atomicReference.compareAndSet(hk5Var2, hk5Var)) {
                            if (atomicReference.get() != hk5Var2) {
                                wr5.b("Unexpected state change from: " + hk5Var2 + " to: " + hk5Var + ".");
                                j = this.i;
                                this.i = raa.a();
                                this.j = dl1Var.n(il1Var, xr6Var, this.j);
                                this.i = j;
                                while (!atomicReference.compareAndSet(hk5Var, hk5Var2)) {
                                    if (atomicReference.get() != hk5Var) {
                                        wr5.b("Unexpected state change from: " + hk5Var + " to: " + hk5Var2 + ".");
                                        if (this.j.g()) {
                                            d();
                                        }
                                        return c();
                                    }
                                }
                                if (this.j.g()) {
                                    d();
                                }
                                return c();
                            }
                        }
                        this.i = raa.a();
                        this.j = dl1Var.n(il1Var, xr6Var, this.j);
                        this.i = j;
                        while (!atomicReference.compareAndSet(hk5Var, hk5Var2)) {
                            if (atomicReference.get() != hk5Var) {
                                wr5.b("Unexpected state change from: " + hk5Var + " to: " + hk5Var2 + ".");
                                if (this.j.g()) {
                                    d();
                                }
                                return c();
                            }
                        }
                        if (this.j.g()) {
                            d();
                        }
                        return c();
                    } catch (Throwable th) {
                        this.i = j;
                        while (!atomicReference.compareAndSet(hk5Var, hk5Var2)) {
                            if (atomicReference.get() != hk5Var) {
                                wr5.b("Unexpected state change from: " + hk5Var + " to: " + hk5Var2 + ".");
                                throw th;
                            }
                        }
                        throw th;
                    }
                    j = this.i;
                case 4:
                    al1.b("Recursive call to resume()");
                    throw new ii1();
                case 5:
                    throw new IllegalStateException("Pausable composition is complete and apply() should be applied");
                case 6:
                    throw new IllegalStateException("The paused composition has been applied");
                default:
                    throw new ii1();
            }
        } catch (Exception e) {
            atomicReference.set(hk5.U);
            throw e;
        }
    }
}
