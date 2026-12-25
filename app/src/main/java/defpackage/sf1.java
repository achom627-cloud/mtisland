package defpackage;

import androidx.compose.ui.input.pointer.PointerInputEventHandler;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class sf1 implements PointerInputEventHandler {
    public final /* synthetic */ oy4 a;
    public final /* synthetic */ oy4 b;
    public final /* synthetic */ float c;
    public final /* synthetic */ oy4 d;

    public sf1(oy4 oy4Var, oy4 oy4Var2, float f, oy4 oy4Var3) {
        this.a = oy4Var;
        this.b = oy4Var2;
        this.c = f;
        this.d = oy4Var3;
    }

    public static final void a(pq5 pq5Var, float f, oy4 oy4Var, float f2) {
        l67 l67Var = (l67) pq5Var;
        float fB = (l67Var.b() * f) / 2.0f;
        float fB2 = xu9.b((f2 - fB) / (((int) (l67Var.s0 >> 32)) - (fB * 2.0f)), 0.0f, 1.0f);
        xy6 xy6Var = vf1.a;
        ((z83) oy4Var.getValue()).n(Float.valueOf(fB2 * 360.0f));
    }

    @Override // androidx.compose.ui.input.pointer.PointerInputEventHandler
    public final Object invoke(pq5 pq5Var, rp1 rp1Var) {
        return w0a.b(pq5Var, new rf1(this.a, this.b, pq5Var, this.c, this.d, (rp1) null), rp1Var);
    }
}
