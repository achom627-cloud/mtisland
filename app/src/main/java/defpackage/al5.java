package defpackage;

import java.util.Collection;
import java.util.Iterator;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class al5 extends h1 implements cu3, Collection, h34 {
    public static final al5 X;
    public final Object U;
    public final Object V;
    public final rk5 W;

    static {
        ro3 ro3Var = ro3.n0;
        X = new al5(ro3Var, ro3Var, rk5.W);
    }

    public al5(Object obj, Object obj2, rk5 rk5Var) {
        this.U = obj;
        this.V = obj2;
        this.W = rk5Var;
    }

    @Override // defpackage.y
    public final int b() {
        return this.W.V;
    }

    @Override // defpackage.y, java.util.Collection, java.util.Set
    public final boolean contains(Object obj) {
        return this.W.containsKey(obj);
    }

    @Override // java.util.Collection, java.lang.Iterable, java.util.Set
    public final Iterator iterator() {
        return new kb3(this.U, this.W);
    }
}
