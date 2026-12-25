package defpackage;

import androidx.compose.ui.input.pointer.PointerInputEventHandler;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class o20 implements PointerInputEventHandler {
    public final /* synthetic */ int a;
    public final /* synthetic */ xg7 b;

    public /* synthetic */ o20(xg7 xg7Var, int i) {
        this.a = i;
        this.b = xg7Var;
    }

    @Override // androidx.compose.ui.input.pointer.PointerInputEventHandler
    public final Object invoke(pq5 pq5Var, rp1 rp1Var) {
        int i = this.a;
        mm7 mm7Var = mm7.a;
        hr1 hr1Var = hr1.U;
        rp1 rp1Var2 = null;
        xg7 xg7Var = this.b;
        switch (i) {
            case 0:
                Object objD = l69.d(new n20(pq5Var, xg7Var, rp1Var2, 0), rp1Var);
                return objD == hr1Var ? objD : mm7Var;
            default:
                Object objD2 = l69.d(new n20(pq5Var, xg7Var, rp1Var2, 1), rp1Var);
                return objD2 == hr1Var ? objD2 : mm7Var;
        }
    }
}
