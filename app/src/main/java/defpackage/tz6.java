package defpackage;

import java.util.concurrent.atomic.AtomicReference;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class tz6 extends i1 implements py4, t13, z93 {
    public static final /* synthetic */ AtomicReferenceFieldUpdater Z = AtomicReferenceFieldUpdater.newUpdater(tz6.class, Object.class, "_state$volatile");
    public static final /* synthetic */ long a0 = fb0.a.objectFieldOffset(tz6.class.getDeclaredField("_state$volatile"));
    public int Y;
    private volatile /* synthetic */ Object _state$volatile;

    public tz6(Object obj) {
        this._state$volatile = obj;
    }

    /* JADX WARN: Code duplicated, block: B:53:0x00d7 A[Catch: all -> 0x0036, TryCatch #0 {all -> 0x0036, blocks: (B:14:0x0032, B:28:0x006d, B:30:0x0075, B:33:0x007c, B:34:0x0080, B:36:0x0083, B:46:0x00a4, B:49:0x00b4, B:50:0x00d0, B:56:0x00e0, B:53:0x00d7, B:55:0x00dd, B:38:0x0089, B:42:0x0090, B:21:0x0047, B:24:0x004f, B:27:0x005d), top: B:63:0x0022 }] */
    /* JADX WARN: Code duplicated, block: B:67:0x00dd A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:68:? A[LOOP:0: B:50:0x00d0->B:68:?, LOOP_END, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:48:0x00b3 -> B:28:0x006d). Please report as a decompilation issue!!! */
    /*  JADX ERROR: StackOverflowError in pass: RegionMakerVisitor
        java.lang.StackOverflowError
        	at jadx.core.utils.BlockUtils.traverseSuccessorsUntil(BlockUtils.java:731)
        	at jadx.core.utils.BlockUtils.traverseSuccessorsUntil(BlockUtils.java:749)
        */
    @Override // defpackage.t13
    public final java.lang.Object a(defpackage.u13 r14, defpackage.rp1 r15) {
        /*
            Method dump skipped, instruction units count: 238
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.tz6.a(u13, rp1):java.lang.Object");
    }

    @Override // defpackage.ly4, defpackage.u13
    public final Object b(Object obj, rp1 rp1Var) {
        k(obj);
        return mm7.a;
    }

    @Override // defpackage.z93
    public final t13 c(xq1 xq1Var, int i, f90 f90Var) {
        return (((i < 0 || i >= 2) && i != -2) || f90Var != f90.V) ? es9.e(this, xq1Var, i, f90Var) : this;
    }

    @Override // defpackage.i1
    public final j1 f() {
        return new uz6();
    }

    @Override // defpackage.i1
    public final j1[] g() {
        return new uz6[2];
    }

    @Override // defpackage.rz6
    public final Object getValue() {
        Z.getClass();
        Object objectVolatile = fb0.a.getObjectVolatile(this, a0);
        if (objectVolatile == xc9.a) {
            return null;
        }
        return objectVolatile;
    }

    public final boolean j(Object obj, Object obj2) {
        v2 v2Var = xc9.a;
        if (obj == null) {
            obj = v2Var;
        }
        if (obj2 == null) {
            obj2 = v2Var;
        }
        return l(obj, obj2);
    }

    public final void k(Object obj) {
        if (obj == null) {
            obj = xc9.a;
        }
        l(null, obj);
    }

    public final boolean l(Object obj, Object obj2) {
        int i;
        j1[] j1VarArr;
        v2 v2Var;
        synchronized (this) {
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = Z;
            Object obj3 = atomicReferenceFieldUpdater.get(this);
            if (obj != null && !oz3.d(obj3, obj)) {
                return false;
            }
            if (oz3.d(obj3, obj2)) {
                return true;
            }
            atomicReferenceFieldUpdater.set(this, obj2);
            int i2 = this.Y;
            if ((i2 & 1) != 0) {
                this.Y = i2 + 2;
                return true;
            }
            int i3 = i2 + 1;
            this.Y = i3;
            j1[] j1VarArr2 = this.U;
            while (true) {
                uz6[] uz6VarArr = (uz6[]) j1VarArr2;
                if (uz6VarArr != null) {
                    for (uz6 uz6Var : uz6VarArr) {
                        if (uz6Var != null) {
                            AtomicReference atomicReference = uz6Var.a;
                            while (true) {
                                Object obj4 = atomicReference.get();
                                if (obj4 == null || obj4 == (v2Var = ws9.b)) {
                                    break;
                                }
                                v2 v2Var2 = ws9.a;
                                if (obj4 != v2Var2) {
                                    do {
                                        if (atomicReference.compareAndSet(obj4, v2Var2)) {
                                            ((wl0) obj4).j(mm7.a);
                                            break;
                                        }
                                    } while (atomicReference.get() == obj4);
                                } else {
                                    do {
                                        if (atomicReference.compareAndSet(obj4, v2Var)) {
                                            break;
                                        }
                                    } while (atomicReference.get() == obj4);
                                }
                            }
                        }
                    }
                }
                synchronized (this) {
                    i = this.Y;
                    if (i == i3) {
                        this.Y = i3 + 1;
                        return true;
                    }
                    j1VarArr = this.U;
                }
                j1VarArr2 = j1VarArr;
                i3 = i;
            }
        }
    }

    @Override // defpackage.ly4
    public final void q() {
        throw new UnsupportedOperationException("MutableStateFlow.resetReplayCache is not supported");
    }

    @Override // defpackage.ly4
    public final boolean r(Object obj) {
        k(obj);
        return true;
    }
}
