package defpackage;

import androidx.compose.ui.input.pointer.PointerInputEventHandler;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class yt1 implements PointerInputEventHandler {
    public final /* synthetic */ int a;
    public final /* synthetic */ z83 b;
    public final /* synthetic */ z83 c;

    public /* synthetic */ yt1(z83 z83Var, z83 z83Var2, int i) {
        this.a = i;
        this.b = z83Var;
        this.c = z83Var2;
    }

    @Override // androidx.compose.ui.input.pointer.PointerInputEventHandler
    public final Object invoke(pq5 pq5Var, rp1 rp1Var) {
        int i = this.a;
        z83 z83Var = this.c;
        z83 z83Var2 = this.b;
        switch (i) {
            case 0:
                return hi2.g(pq5Var, new xt1(z83Var2, z83Var, 0), new pr0(7, z83Var2), new pr0(8, z83Var2), new v61(1, z83Var), rp1Var);
            default:
                return w0a.b(pq5Var, new p20(z83Var2, z83Var, null, 6), rp1Var);
        }
    }
}
