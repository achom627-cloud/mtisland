package defpackage;

import java.util.Iterator;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class hn1 implements ll6 {
    public final AtomicReference a;

    public hn1(ll6 ll6Var) {
        this.a = new AtomicReference(ll6Var);
    }

    @Override // defpackage.ll6
    public final Iterator iterator() {
        ll6 ll6Var = (ll6) this.a.getAndSet(null);
        if (ll6Var != null) {
            return ll6Var.iterator();
        }
        ev2.r("This sequence can be consumed only once.");
        return null;
    }
}
