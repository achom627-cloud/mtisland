package defpackage;

import androidx.compose.ui.input.pointer.PointerInputEventHandler;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class wt1 implements PointerInputEventHandler {
    public final /* synthetic */ int a;
    public final /* synthetic */ dt7 b;
    public final /* synthetic */ oy4 c;

    public /* synthetic */ wt1(dt7 dt7Var, oy4 oy4Var, int i) {
        this.a = i;
        this.b = dt7Var;
        this.c = oy4Var;
    }

    @Override // androidx.compose.ui.input.pointer.PointerInputEventHandler
    public final Object invoke(pq5 pq5Var, rp1 rp1Var) {
        int i = this.a;
        oy4 oy4Var = this.c;
        dt7 dt7Var = this.b;
        switch (i) {
            case 0:
                return w0a.b(pq5Var, new vt1(dt7Var, oy4Var, null, 0), rp1Var);
            default:
                return i87.d(pq5Var, null, null, new ni(29, dt7Var, pq5Var, oy4Var), rp1Var, 7);
        }
    }
}
