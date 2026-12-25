package defpackage;

import java.util.concurrent.atomic.AtomicLongFieldUpdater;
import java.util.concurrent.atomic.AtomicReferenceArray;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public abstract class x92 implements c95 {
    public static final /* synthetic */ AtomicLongFieldUpdater Y = AtomicLongFieldUpdater.newUpdater(x92.class, "top");
    public final int U;
    public final int V;
    public final AtomicReferenceArray W;
    public final int[] X;
    private volatile /* synthetic */ long top;

    public x92(int i) {
        if (i <= 0) {
            ev2.g(kq5.n("capacity should be positive but it is ", i));
            throw null;
        }
        if (i > 536870911) {
            ev2.g(kq5.n("capacity should be less or equal to 536870911 but it is ", i));
            throw null;
        }
        this.top = 0L;
        int iHighestOneBit = Integer.highestOneBit((i * 4) - 1) * 2;
        this.U = iHighestOneBit;
        this.V = Integer.numberOfLeadingZeros(iHighestOneBit) + 1;
        int i2 = iHighestOneBit + 1;
        this.W = new AtomicReferenceArray(i2);
        this.X = new int[i2];
    }

    @Override // defpackage.c95
    public final Object D() {
        Object objM = m();
        return objM != null ? g(objM) : h();
    }

    @Override // defpackage.c95
    public final void X(Object obj) {
        x92 x92Var;
        obj.getClass();
        int iIdentityHashCode = ((System.identityHashCode(obj) * (-1640531527)) >>> this.V) + 1;
        int i = 0;
        while (i < 8) {
            AtomicReferenceArray atomicReferenceArray = this.W;
            while (true) {
                if (!atomicReferenceArray.compareAndSet(iIdentityHashCode, null, obj)) {
                    x92Var = this;
                    if (atomicReferenceArray.get(iIdentityHashCode) != null) {
                        break;
                    } else {
                        this = x92Var;
                    }
                } else {
                    if (iIdentityHashCode <= 0) {
                        ev2.o("index should be positive");
                        return;
                    }
                    while (true) {
                        long j = this.top;
                        long j2 = ((((j >> 32) & 4294967295L) + 1) << 32) | ((long) iIdentityHashCode);
                        this.X[iIdentityHashCode] = (int) (4294967295L & j);
                        x92 x92Var2 = this;
                        if (Y.compareAndSet(x92Var2, j, j2)) {
                            return;
                        } else {
                            this = x92Var2;
                        }
                    }
                }
            }
            iIdentityHashCode--;
            if (iIdentityHashCode == 0) {
                iIdentityHashCode = x92Var.U;
            }
            i++;
            this = x92Var;
        }
    }

    @Override // defpackage.c95
    public final void a() {
        while (m() != null) {
        }
    }

    public abstract Object h();

    public final Object m() {
        int i;
        x92 x92Var;
        while (true) {
            long j = this.top;
            if (j != 0) {
                long j2 = ((j >> 32) & 4294967295L) + 1;
                i = (int) (4294967295L & j);
                if (i != 0) {
                    x92Var = this;
                    if (Y.compareAndSet(x92Var, j, (j2 << 32) | ((long) this.X[i]))) {
                        break;
                    }
                    this = x92Var;
                }
            }
            i = 0;
            x92Var = this;
            break;
        }
        if (i == 0) {
            return null;
        }
        return x92Var.W.getAndSet(i, null);
    }

    public Object g(Object obj) {
        return obj;
    }
}
