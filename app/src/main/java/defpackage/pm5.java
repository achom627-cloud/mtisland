package defpackage;

import java.util.Random;
import java.util.concurrent.ThreadLocalRandom;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class pm5 extends t0 {
    @Override // defpackage.rz5
    public final int f(int i, int i2) {
        return ThreadLocalRandom.current().nextInt(i, i2);
    }

    @Override // defpackage.rz5
    public final long h() {
        return ThreadLocalRandom.current().nextLong(1000L);
    }

    @Override // defpackage.rz5
    public final long i() {
        return ThreadLocalRandom.current().nextLong(0L, 1000L);
    }

    @Override // defpackage.t0
    public final Random j() {
        ThreadLocalRandom threadLocalRandomCurrent = ThreadLocalRandom.current();
        threadLocalRandomCurrent.getClass();
        return threadLocalRandomCurrent;
    }
}
