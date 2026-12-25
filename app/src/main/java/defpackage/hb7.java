package defpackage;

import androidx.compose.ui.input.pointer.PointerInputEventHandler;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class hb7 implements PointerInputEventHandler {
    public final /* synthetic */ gr1 a;
    public final /* synthetic */ oy4 b;
    public final /* synthetic */ nx4 c;
    public final /* synthetic */ oy4 d;

    public hb7(gr1 gr1Var, oy4 oy4Var, nx4 nx4Var, oy4 oy4Var2) {
        this.a = gr1Var;
        this.b = oy4Var;
        this.c = nx4Var;
        this.d = oy4Var2;
    }

    @Override // androidx.compose.ui.input.pointer.PointerInputEventHandler
    public final Object invoke(pq5 pq5Var, rp1 rp1Var) {
        gb7 gb7Var = new gb7(this.a, this.b, this.c, null);
        sh shVar = new sh(this.d, 25);
        xi2 xi2Var = i87.a;
        Object objD = l69.d(new gf(pq5Var, gb7Var, shVar, new ss5(pq5Var), (rp1) null, 20), rp1Var);
        mm7 mm7Var = mm7.a;
        hr1 hr1Var = hr1.U;
        if (objD != hr1Var) {
            objD = mm7Var;
        }
        return objD == hr1Var ? objD : mm7Var;
    }
}
