package defpackage;

import androidx.compose.ui.input.pointer.PointerInputEventHandler;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class i60 implements PointerInputEventHandler {
    public final /* synthetic */ int a;
    public final /* synthetic */ oy4 b;

    public /* synthetic */ i60(oy4 oy4Var, int i) {
        this.a = i;
        this.b = oy4Var;
    }

    @Override // androidx.compose.ui.input.pointer.PointerInputEventHandler
    public final Object invoke(pq5 pq5Var, rp1 rp1Var) {
        int i = this.a;
        oy4 oy4Var = this.b;
        switch (i) {
            case 0:
                return w0a.b(pq5Var, new h60(oy4Var, null, 0), rp1Var);
            case 1:
                return w0a.b(pq5Var, new h60(oy4Var, null, 1), rp1Var);
            default:
                return w0a.b(pq5Var, new h60(oy4Var, null, 2), rp1Var);
        }
    }
}
