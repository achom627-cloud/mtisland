package defpackage;

import java.util.concurrent.atomic.AtomicReferenceArray;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public abstract class rg6 {
    public static final mg6 a = new mg6(new byte[0], 0, 0, null);
    public static final int b;
    public static final int c;
    public static final int d;
    public static final int e;
    public static final AtomicReferenceArray f;
    public static final AtomicReferenceArray g;

    static {
        int iIntValue;
        int i = 0;
        int iHighestOneBit = Integer.highestOneBit((Runtime.getRuntime().availableProcessors() * 2) - 1);
        b = iHighestOneBit;
        int i2 = iHighestOneBit / 2;
        int i3 = i2 >= 1 ? i2 : 1;
        c = i3;
        String property = System.getProperty("kotlinx.io.pool.size.bytes", oz3.d(System.getProperty("java.vm.name"), "Dalvik") ? "0" : "4194304");
        property.getClass();
        Integer numU = y27.u(property);
        if (numU != null && (iIntValue = numU.intValue()) >= 0) {
            i = iIntValue;
        }
        d = i;
        int i4 = i / i3;
        if (i4 < 8192) {
            i4 = 8192;
        }
        e = i4;
        f = new AtomicReferenceArray(iHighestOneBit);
        g = new AtomicReferenceArray(i3);
    }

    public static final void a(mg6 mg6Var) {
        mg6 mg6Var2 = a;
        mg6Var.getClass();
        if (mg6Var.f != null || mg6Var.g != null) {
            ev2.o("Failed requirement.");
            return;
        }
        k26 k26Var = mg6Var.d;
        if (k26Var != null && k26Var.a != 0) {
            int iDecrementAndGet = k26.b.decrementAndGet(k26Var);
            if (iDecrementAndGet >= 0) {
                return;
            }
            if (iDecrementAndGet != -1) {
                b66.f("Shared copies count is negative: ", iDecrementAndGet + 1);
                return;
            }
            k26Var.a = 0;
        }
        AtomicReferenceArray atomicReferenceArray = f;
        int id = (int) ((((long) b) - 1) & Thread.currentThread().getId());
        mg6Var.b = 0;
        mg6Var.e = true;
        while (true) {
            mg6 mg6Var3 = (mg6) atomicReferenceArray.get(id);
            if (mg6Var3 != mg6Var2) {
                int i = mg6Var3 != null ? mg6Var3.c : 0;
                if (i < 65536) {
                    mg6Var.f = mg6Var3;
                    mg6Var.c = i + 8192;
                    while (!atomicReferenceArray.compareAndSet(id, mg6Var3, mg6Var)) {
                        if (atomicReferenceArray.get(id) != mg6Var3) {
                        }
                    }
                    return;
                }
                if (d <= 0) {
                    return;
                }
                mg6Var.b = 0;
                mg6Var.e = true;
                int id2 = (int) ((((long) c) - 1) & Thread.currentThread().getId());
                AtomicReferenceArray atomicReferenceArray2 = g;
                int i2 = 0;
                while (true) {
                    mg6 mg6Var4 = (mg6) atomicReferenceArray2.get(id2);
                    if (mg6Var4 != mg6Var2) {
                        int i3 = (mg6Var4 != null ? mg6Var4.c : 0) + 8192;
                        if (i3 <= e) {
                            mg6Var.f = mg6Var4;
                            mg6Var.c = i3;
                            while (!atomicReferenceArray2.compareAndSet(id2, mg6Var4, mg6Var)) {
                                if (atomicReferenceArray2.get(id2) != mg6Var4) {
                                }
                            }
                            return;
                        }
                        int i4 = c;
                        if (i2 >= i4) {
                            return;
                        }
                        i2++;
                        id2 = (id2 + 1) & (i4 - 1);
                    }
                }
            }
        }
    }

    public static final mg6 b() {
        AtomicReferenceArray atomicReferenceArray;
        mg6 mg6Var;
        mg6 mg6Var2;
        int id = (int) ((((long) b) - 1) & Thread.currentThread().getId());
        do {
            atomicReferenceArray = f;
            mg6Var = a;
            mg6Var2 = (mg6) atomicReferenceArray.getAndSet(id, mg6Var);
        } while (oz3.d(mg6Var2, mg6Var));
        if (mg6Var2 != null) {
            atomicReferenceArray.set(id, mg6Var2.f);
            mg6Var2.f = null;
            mg6Var2.c = 0;
            return mg6Var2;
        }
        atomicReferenceArray.set(id, null);
        if (d <= 0) {
            return new mg6();
        }
        int i = c;
        int id2 = (int) (Thread.currentThread().getId() & (((long) i) - 1));
        int i2 = 0;
        while (true) {
            AtomicReferenceArray atomicReferenceArray2 = g;
            mg6 mg6Var3 = (mg6) atomicReferenceArray2.getAndSet(id2, mg6Var);
            if (!oz3.d(mg6Var3, mg6Var)) {
                if (mg6Var3 != null) {
                    atomicReferenceArray2.set(id2, mg6Var3.f);
                    mg6Var3.f = null;
                    mg6Var3.c = 0;
                    return mg6Var3;
                }
                atomicReferenceArray2.set(id2, null);
                if (i2 >= i) {
                    return new mg6();
                }
                id2 = (id2 + 1) & (i - 1);
                i2++;
            }
        }
    }
}
