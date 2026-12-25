package defpackage;

import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public abstract class qg6 {
    public static final ng6 a = new ng6(new byte[0], 0, 0, false, false);
    public static final int b;
    public static final AtomicReference[] c;

    static {
        int iHighestOneBit = Integer.highestOneBit((Runtime.getRuntime().availableProcessors() * 2) - 1);
        b = iHighestOneBit;
        AtomicReference[] atomicReferenceArr = new AtomicReference[iHighestOneBit];
        for (int i = 0; i < iHighestOneBit; i++) {
            atomicReferenceArr[i] = new AtomicReference();
        }
        c = atomicReferenceArr;
    }

    public static final void a(ng6 ng6Var) {
        ng6Var.getClass();
        if (ng6Var.f != null || ng6Var.g != null) {
            ev2.o("Failed requirement.");
            return;
        }
        if (ng6Var.d) {
            return;
        }
        AtomicReference atomicReference = c[(int) (Thread.currentThread().getId() & (((long) b) - 1))];
        ng6 ng6Var2 = a;
        ng6 ng6Var3 = (ng6) atomicReference.getAndSet(ng6Var2);
        if (ng6Var3 == ng6Var2) {
            return;
        }
        int i = ng6Var3 != null ? ng6Var3.c : 0;
        if (i >= 65536) {
            atomicReference.set(ng6Var3);
            return;
        }
        ng6Var.f = ng6Var3;
        ng6Var.b = 0;
        ng6Var.c = i + 8192;
        atomicReference.set(ng6Var);
    }

    public static final ng6 b() {
        AtomicReference atomicReference = c[(int) (Thread.currentThread().getId() & (((long) b) - 1))];
        ng6 ng6Var = a;
        ng6 ng6Var2 = (ng6) atomicReference.getAndSet(ng6Var);
        if (ng6Var2 == ng6Var) {
            return new ng6();
        }
        if (ng6Var2 == null) {
            atomicReference.set(null);
            return new ng6();
        }
        atomicReference.set(ng6Var2.f);
        ng6Var2.f = null;
        ng6Var2.c = 0;
        return ng6Var2;
    }
}
