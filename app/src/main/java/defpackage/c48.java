package defpackage;

import java.lang.ref.PhantomReference;
import java.lang.ref.ReferenceQueue;
import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class c48 extends PhantomReference {
    public final Set a;
    public final lq2 b;

    public /* synthetic */ c48(vb1 vb1Var, ReferenceQueue referenceQueue, Set set) {
        super(vb1Var, referenceQueue);
        this.a = set;
        this.b = lq2.V;
    }
}
