package defpackage;

import java.io.Serializable;
import java.util.HashMap;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class h49 implements wr2 {
    public Object U;
    public Serializable V;
    public Object W;

    @Override // defpackage.wr2
    public /* bridge */ /* synthetic */ wr2 b(Class cls, w85 w85Var) {
        ((HashMap) this.U).put(cls, w85Var);
        ((HashMap) this.V).remove(cls);
        return this;
    }
}
