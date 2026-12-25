package defpackage;

import com.pryshedko.mtisland.utils.shizuku.ShadeBlockUserService;
import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public abstract class og6 extends vl1 implements p45 {
    public static final /* synthetic */ AtomicIntegerFieldUpdater Z = AtomicIntegerFieldUpdater.newUpdater(og6.class, "cleanedAndPointers$volatile");
    public final long Y;
    private volatile /* synthetic */ int cleanedAndPointers$volatile;

    public og6(long j, og6 og6Var, int i) {
        super(og6Var);
        this.Y = j;
        this.cleanedAndPointers$volatile = i << 16;
    }

    @Override // defpackage.vl1
    public final boolean g() {
        return Z.get(this) == l() && d() != null;
    }

    public final boolean k() {
        return Z.addAndGet(this, -65536) == l() && d() != null;
    }

    public abstract int l();

    public abstract void m(int i, xq1 xq1Var);

    public final void n() {
        if (Z.incrementAndGet(this) == l()) {
            i();
        }
    }

    public final boolean o() {
        AtomicIntegerFieldUpdater atomicIntegerFieldUpdater;
        int i;
        do {
            atomicIntegerFieldUpdater = Z;
            i = atomicIntegerFieldUpdater.get(this);
            if (i == l() && d() != null) {
                return false;
            }
        } while (!atomicIntegerFieldUpdater.compareAndSet(this, i, ShadeBlockUserService.DISABLE_EXPAND + i));
        return true;
    }
}
