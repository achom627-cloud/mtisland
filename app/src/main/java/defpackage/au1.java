package defpackage;

import androidx.compose.ui.input.pointer.PointerInputEventHandler;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class au1 implements PointerInputEventHandler {
    public final /* synthetic */ float a;
    public final /* synthetic */ mt0 b;
    public final /* synthetic */ v92 c;
    public final /* synthetic */ z83 d;
    public final /* synthetic */ z83 e;

    public au1(float f, mt0 mt0Var, v92 v92Var, z83 z83Var, z83 z83Var2) {
        this.a = f;
        this.b = mt0Var;
        this.c = v92Var;
        this.d = z83Var;
        this.e = z83Var2;
    }

    @Override // androidx.compose.ui.input.pointer.PointerInputEventHandler
    public final Object invoke(pq5 pq5Var, rp1 rp1Var) {
        float f = this.a;
        return w0a.b(pq5Var, new zt1(f * 0.8f, f, this.b, this.c, this.d, this.e, null), rp1Var);
    }
}
