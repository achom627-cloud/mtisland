package defpackage;

import androidx.compose.ui.input.pointer.PointerInputEventHandler;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class q15 implements PointerInputEventHandler {
    public static final q15 b = new q15(0);
    public static final q15 c = new q15(1);
    public static final q15 d = new q15(2);
    public static final q15 e = new q15(3);
    public final /* synthetic */ int a;

    public /* synthetic */ q15(int i) {
        this.a = i;
    }

    @Override // androidx.compose.ui.input.pointer.PointerInputEventHandler
    public final Object invoke(pq5 pq5Var, rp1 rp1Var) {
        int i = this.a;
        hr1 hr1Var = hr1.U;
        mm7 mm7Var = mm7.a;
        switch (i) {
            case 0:
                Object objX0 = ((l67) pq5Var).X0(new qt1(2, 1, null), rp1Var);
                return objX0 == hr1Var ? objX0 : mm7Var;
            case 1:
                Object objX1 = ((l67) pq5Var).X0(new qt1(2, 2, null), rp1Var);
                return objX1 == hr1Var ? objX1 : mm7Var;
            case 2:
            default:
                return mm7Var;
        }
    }
}
