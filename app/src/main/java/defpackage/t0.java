package defpackage;

import java.util.Random;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public abstract class t0 extends rz5 {
    @Override // defpackage.rz5
    public final int a(int i) {
        return (j().nextInt() >>> (32 - i)) & ((-i) >> 31);
    }

    @Override // defpackage.rz5
    public final boolean b() {
        return j().nextBoolean();
    }

    @Override // defpackage.rz5
    public final float c() {
        return j().nextFloat();
    }

    @Override // defpackage.rz5
    public final int d() {
        return j().nextInt();
    }

    @Override // defpackage.rz5
    public final int e(int i) {
        return j().nextInt(i);
    }

    @Override // defpackage.rz5
    public final long g() {
        return j().nextLong();
    }

    public abstract Random j();
}
