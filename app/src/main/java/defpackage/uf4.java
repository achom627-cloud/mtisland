package defpackage;

import java.util.concurrent.atomic.AtomicLongFieldUpdater;
import java.util.concurrent.atomic.AtomicReferenceArray;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import sun.misc.Unsafe;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class uf4 {
    private volatile /* synthetic */ Object _next$volatile;
    private volatile /* synthetic */ long _state$volatile;
    public final int a;
    public final boolean b;
    public final int c;
    public final /* synthetic */ AtomicReferenceArray d;
    public static final /* synthetic */ AtomicReferenceFieldUpdater e = AtomicReferenceFieldUpdater.newUpdater(uf4.class, Object.class, "_next$volatile");
    public static final /* synthetic */ long h = fb0.a.objectFieldOffset(uf4.class.getDeclaredField("_next$volatile"));
    public static final /* synthetic */ AtomicLongFieldUpdater f = AtomicLongFieldUpdater.newUpdater(uf4.class, "_state$volatile");
    public static final v2 g = new v2("REMOVE_FROZEN", 2);

    public uf4(int i, boolean z) {
        this.a = i;
        this.b = z;
        int i2 = i - 1;
        this.c = i2;
        this.d = new AtomicReferenceArray(i);
        if (i2 > 1073741823) {
            ev2.r("Check failed.");
            throw null;
        }
        if ((i & i2) == 0) {
            return;
        }
        ev2.r("Check failed.");
        throw null;
    }

    public final int a(Object obj) {
        while (true) {
            AtomicLongFieldUpdater atomicLongFieldUpdater = f;
            long j = atomicLongFieldUpdater.get(this);
            if ((3458764513820540928L & j) != 0) {
                return (2305843009213693952L & j) != 0 ? 2 : 1;
            }
            int i = (int) (1073741823 & j);
            int i2 = (int) ((1152921503533105152L & j) >> 30);
            int i3 = this.c;
            if (((i2 + 2) & i3) == (i & i3)) {
                return 1;
            }
            boolean z = this.b;
            AtomicReferenceArray atomicReferenceArray = this.d;
            if (z || atomicReferenceArray.get(i2 & i3) == null) {
                uf4 uf4Var = this;
                if (f.compareAndSet(uf4Var, j, ((-1152921503533105153L) & j) | (((long) ((i2 + 1) & 1073741823)) << 30))) {
                    atomicReferenceArray.set(i2 & i3, obj);
                    uf4 uf4VarD = uf4Var;
                    while ((atomicLongFieldUpdater.get(uf4VarD) & 1152921504606846976L) != 0) {
                        uf4VarD = uf4VarD.d();
                        AtomicReferenceArray atomicReferenceArray2 = uf4VarD.d;
                        int i4 = uf4VarD.c & i2;
                        Object obj2 = atomicReferenceArray2.get(i4);
                        if ((obj2 instanceof tf4) && ((tf4) obj2).a == i2) {
                            atomicReferenceArray2.set(i4, obj);
                        } else {
                            uf4VarD = null;
                        }
                        if (uf4VarD == null) {
                            return 0;
                        }
                    }
                    return 0;
                }
                this = uf4Var;
            } else {
                int i5 = this.a;
                if (i5 < 1024 || ((i2 - i) & 1073741823) > (i5 >> 1)) {
                    return 1;
                }
            }
        }
    }

    public final uf4 b(long j) {
        uf4 uf4Var;
        while (true) {
            e.getClass();
            Unsafe unsafe = fb0.a;
            long j2 = h;
            uf4 uf4Var2 = (uf4) unsafe.getObjectVolatile(this, j2);
            if (uf4Var2 != null) {
                return uf4Var2;
            }
            uf4 uf4Var3 = new uf4(this.a * 2, this.b);
            int i = (int) (1073741823 & j);
            int i2 = (int) ((1152921503533105152L & j) >> 30);
            while (true) {
                int i3 = this.c;
                int i4 = i & i3;
                if (i4 == (i3 & i2)) {
                    break;
                }
                Object tf4Var = this.d.get(i4);
                if (tf4Var == null) {
                    tf4Var = new tf4(i);
                }
                uf4Var3.d.set(uf4Var3.c & i, tf4Var);
                i++;
            }
            f.set(uf4Var3, (-1152921504606846977L) & j);
            while (true) {
                Unsafe unsafe2 = fb0.a;
                uf4Var = this;
                if (unsafe2.compareAndSwapObject(uf4Var, h, (Object) null, uf4Var3) || unsafe2.getObjectVolatile(uf4Var, j2) != null) {
                    break;
                }
                this = uf4Var;
            }
            this = uf4Var;
        }
    }

    public final boolean c() {
        while (true) {
            AtomicLongFieldUpdater atomicLongFieldUpdater = f;
            long j = atomicLongFieldUpdater.get(this);
            if ((j & 2305843009213693952L) != 0) {
                return true;
            }
            if ((1152921504606846976L & j) != 0) {
                return false;
            }
            uf4 uf4Var = this;
            if (atomicLongFieldUpdater.compareAndSet(uf4Var, j, 2305843009213693952L | j)) {
                return true;
            }
            this = uf4Var;
        }
    }

    public final uf4 d() {
        long j;
        uf4 uf4Var;
        while (true) {
            AtomicLongFieldUpdater atomicLongFieldUpdater = f;
            j = atomicLongFieldUpdater.get(this);
            if ((j & 1152921504606846976L) != 0) {
                uf4Var = this;
                break;
            }
            long j2 = 1152921504606846976L | j;
            uf4Var = this;
            if (atomicLongFieldUpdater.compareAndSet(uf4Var, j, j2)) {
                j = j2;
                break;
            }
            this = uf4Var;
        }
        return uf4Var.b(j);
    }

    public final Object e() {
        uf4 uf4VarD = this;
        while (true) {
            AtomicLongFieldUpdater atomicLongFieldUpdater = f;
            long j = atomicLongFieldUpdater.get(uf4VarD);
            if ((j & 1152921504606846976L) != 0) {
                return g;
            }
            int i = (int) (j & 1073741823);
            int i2 = uf4VarD.c;
            int i3 = i & i2;
            if ((((int) ((1152921503533105152L & j) >> 30)) & i2) != i3) {
                AtomicReferenceArray atomicReferenceArray = uf4VarD.d;
                Object obj = atomicReferenceArray.get(i3);
                boolean z = uf4VarD.b;
                if (obj == null) {
                    if (z) {
                    }
                } else if (!(obj instanceof tf4)) {
                    long j2 = (i + 1) & 1073741823;
                    if (f.compareAndSet(uf4VarD, j, (j & (-1073741824)) | j2)) {
                        atomicReferenceArray.set(i3, null);
                        return obj;
                    }
                    uf4VarD = this;
                    if (z) {
                        while (true) {
                            long j3 = atomicLongFieldUpdater.get(uf4VarD);
                            int i4 = (int) (j3 & 1073741823);
                            if ((j3 & 1152921504606846976L) != 0) {
                                uf4VarD = uf4VarD.d();
                            } else {
                                uf4 uf4Var = uf4VarD;
                                if (f.compareAndSet(uf4Var, j3, (j3 & (-1073741824)) | j2)) {
                                    uf4Var.d.set(i4 & uf4Var.c, null);
                                    uf4VarD = null;
                                } else {
                                    uf4VarD = uf4Var;
                                }
                            }
                            if (uf4VarD == null) {
                                return obj;
                            }
                        }
                    }
                }
            }
            return null;
        }
    }
}
