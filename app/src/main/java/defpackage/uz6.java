package defpackage;

import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class uz6 extends j1 {
    public final AtomicReference a = new AtomicReference(null);

    @Override // defpackage.j1
    public final boolean a(i1 i1Var) {
        AtomicReference atomicReference = this.a;
        if (atomicReference.get() != null) {
            return false;
        }
        atomicReference.set(ws9.a);
        return true;
    }

    @Override // defpackage.j1
    public final rp1[] b(i1 i1Var) {
        this.a.set(null);
        return v90.a;
    }
}
