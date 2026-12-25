package defpackage;

import androidx.compose.ui.input.pointer.PointerInputEventHandler;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class un1 implements PointerInputEventHandler {
    public final /* synthetic */ int a;
    public final /* synthetic */ x83 b;

    public /* synthetic */ un1(int i, x83 x83Var) {
        this.a = i;
        this.b = x83Var;
    }

    @Override // androidx.compose.ui.input.pointer.PointerInputEventHandler
    public final Object invoke(pq5 pq5Var, rp1 rp1Var) {
        int i = this.a;
        rp1 rp1Var2 = null;
        mm7 mm7Var = mm7.a;
        hr1 hr1Var = hr1.U;
        x83 x83Var = this.b;
        switch (i) {
            case 0:
                Object objX0 = ((l67) pq5Var).X0(new tn1(x83Var, rp1Var2, 0), rp1Var);
                return objX0 == hr1Var ? objX0 : mm7Var;
            case 1:
                Object objX1 = ((l67) pq5Var).X0(new tn1(x83Var, rp1Var2, 1), rp1Var);
                return objX1 == hr1Var ? objX1 : mm7Var;
            case 2:
                Object objD = i87.d(pq5Var, null, null, new cq0(5, x83Var), rp1Var, 7);
                return objD == hr1Var ? objD : mm7Var;
            case 3:
                return w0a.b(pq5Var, new ff5(x83Var, null), rp1Var);
            default:
                Object objD2 = i87.d(pq5Var, null, null, new cq0(6, x83Var), rp1Var, 7);
                return objD2 == hr1Var ? objD2 : mm7Var;
        }
    }
}
