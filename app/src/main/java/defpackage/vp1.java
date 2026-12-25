package defpackage;

import java.util.Map;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class vp1 {
    private volatile /* synthetic */ Object current = lr2.U;

    static {
        AtomicReferenceFieldUpdater.newUpdater(vp1.class, Object.class, "current");
    }

    public final Object a(g68 g68Var) {
        g68Var.getClass();
        return ((Map) this.current).get(g68Var);
    }
}
