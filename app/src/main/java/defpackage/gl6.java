package defpackage;

import java.util.concurrent.atomic.AtomicReferenceArray;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class gl6 extends og6 {
    public final /* synthetic */ AtomicReferenceArray a0;

    public gl6(long j, gl6 gl6Var, int i) {
        super(j, gl6Var, i);
        this.a0 = new AtomicReferenceArray(fl6.f);
    }

    @Override // defpackage.og6
    public final int l() {
        return fl6.f;
    }

    @Override // defpackage.og6
    public final void m(int i, xq1 xq1Var) {
        this.a0.set(i, fl6.e);
        n();
    }

    public final String toString() {
        return "SemaphoreSegment[id=" + this.Y + ", hashCode=" + hashCode() + ']';
    }
}
