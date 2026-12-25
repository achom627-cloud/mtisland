package defpackage;

import androidx.compose.ui.input.pointer.PointerInputEventHandler;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class zx6 implements PointerInputEventHandler {
    public final /* synthetic */ fy6 a;
    public final /* synthetic */ boolean b;
    public final /* synthetic */ int c;
    public final /* synthetic */ oy4 d;

    public zx6(fy6 fy6Var, boolean z, int i, oy4 oy4Var) {
        this.a = fy6Var;
        this.b = z;
        this.c = i;
        this.d = oy4Var;
    }

    @Override // androidx.compose.ui.input.pointer.PointerInputEventHandler
    public final Object invoke(pq5 pq5Var, rp1 rp1Var) {
        return w0a.b(pq5Var, new yx6(this.a, this.b, this.c, this.d, null), rp1Var);
    }
}
