package defpackage;

import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import sun.misc.Unsafe;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public class sf4 {
    public static final /* synthetic */ AtomicReferenceFieldUpdater a = AtomicReferenceFieldUpdater.newUpdater(sf4.class, Object.class, "_cur$volatile");
    public static final /* synthetic */ long b = fb0.a.objectFieldOffset(sf4.class.getDeclaredField("_cur$volatile"));
    private volatile /* synthetic */ Object _cur$volatile = new uf4(8, false);

    public final boolean a(Runnable runnable) {
        sf4 sf4Var;
        while (true) {
            a.getClass();
            Unsafe unsafe = fb0.a;
            long j = b;
            uf4 uf4Var = (uf4) unsafe.getObjectVolatile(this, j);
            int iA = uf4Var.a(runnable);
            if (iA == 0) {
                return true;
            }
            if (iA == 1) {
                uf4 uf4VarD = uf4Var.d();
                while (true) {
                    Unsafe unsafe2 = fb0.a;
                    sf4Var = this;
                    if (unsafe2.compareAndSwapObject(sf4Var, b, uf4Var, uf4VarD) || unsafe2.getObjectVolatile(sf4Var, j) != uf4Var) {
                        break;
                    }
                    this = sf4Var;
                }
            } else {
                if (iA == 2) {
                    return false;
                }
                sf4Var = this;
            }
            this = sf4Var;
        }
    }

    public final void b() {
        sf4 sf4Var;
        while (true) {
            a.getClass();
            Unsafe unsafe = fb0.a;
            long j = b;
            uf4 uf4Var = (uf4) unsafe.getObjectVolatile(this, j);
            if (uf4Var.c()) {
                return;
            }
            uf4 uf4VarD = uf4Var.d();
            while (true) {
                Unsafe unsafe2 = fb0.a;
                sf4Var = this;
                if (unsafe2.compareAndSwapObject(sf4Var, b, uf4Var, uf4VarD) || unsafe2.getObjectVolatile(sf4Var, j) != uf4Var) {
                    break;
                } else {
                    this = sf4Var;
                }
            }
            this = sf4Var;
        }
    }

    public final int c() {
        a.getClass();
        uf4 uf4Var = (uf4) fb0.a.getObjectVolatile(this, b);
        uf4Var.getClass();
        long j = uf4.f.get(uf4Var);
        return 1073741823 & (((int) ((j & 1152921503533105152L) >> 30)) - ((int) (1073741823 & j)));
    }

    public final Object d() {
        sf4 sf4Var;
        while (true) {
            a.getClass();
            Unsafe unsafe = fb0.a;
            long j = b;
            uf4 uf4Var = (uf4) unsafe.getObjectVolatile(this, j);
            Object objE = uf4Var.e();
            if (objE != uf4.g) {
                return objE;
            }
            uf4 uf4VarD = uf4Var.d();
            while (true) {
                Unsafe unsafe2 = fb0.a;
                sf4Var = this;
                if (unsafe2.compareAndSwapObject(sf4Var, b, uf4Var, uf4VarD) || unsafe2.getObjectVolatile(sf4Var, j) != uf4Var) {
                    break;
                }
                this = sf4Var;
            }
            this = sf4Var;
        }
    }
}
