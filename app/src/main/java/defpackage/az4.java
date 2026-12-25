package defpackage;

import java.util.concurrent.CancellationException;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class az4 {
    public final AtomicReference a = new AtomicReference(null);
    public final ez4 b = new ez4();

    public static final void a(az4 az4Var, yy4 yy4Var) {
        AtomicReference atomicReference = az4Var.a;
        while (true) {
            yy4 yy4Var2 = (yy4) atomicReference.get();
            if (yy4Var2 != null && yy4Var.a.compareTo(yy4Var2.a) < 0) {
                throw new CancellationException("Current mutation had a higher priority");
            }
            do {
                if (atomicReference.compareAndSet(yy4Var2, yy4Var)) {
                    if (yy4Var2 != null) {
                        yy4Var2.b.m(new y03("Mutation interrupted", 0));
                        return;
                    }
                    return;
                }
            } while (atomicReference.get() == yy4Var2);
        }
    }

    public static Object b(az4 az4Var, z83 z83Var, sp1 sp1Var) {
        az4Var.getClass();
        return l69.d(new dr0(vy4.U, az4Var, z83Var, (rp1) null, 6), sp1Var);
    }
}
