package defpackage;

import androidx.compose.ui.input.pointer.PointerInputEventHandler;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class he implements PointerInputEventHandler {
    public final /* synthetic */ int a;
    public final /* synthetic */ Object b;

    public /* synthetic */ he(int i, Object obj) {
        this.a = i;
        this.b = obj;
    }

    @Override // androidx.compose.ui.input.pointer.PointerInputEventHandler
    public final Object invoke(pq5 pq5Var, rp1 rp1Var) {
        int i = this.a;
        int i2 = 3;
        int i3 = 1;
        mm7 mm7Var = mm7.a;
        hr1 hr1Var = hr1.U;
        rp1 rp1Var2 = null;
        Object obj = this.b;
        switch (i) {
            case 0:
                Object objB = w0a.b(pq5Var, new ge((ie) obj, rp1Var2, 0), rp1Var);
                return objB == hr1Var ? objB : mm7Var;
            case 1:
                return i87.d(pq5Var, null, null, new zq((qx0) obj, i2), rp1Var, 7);
            case 2:
                return i87.d(pq5Var, null, null, new u4(19, (z83) obj), rp1Var, 7);
            case 3:
                return w0a.b(pq5Var, new ge((w41) obj, rp1Var2, 2), rp1Var);
            case 4:
                return w0a.b(pq5Var, new sk3((tk3) obj, null), rp1Var);
            case 5:
                Object objD = l69.d(new hn3(pq5Var, (ug5) obj, rp1Var2, i3), rp1Var);
                return objD == hr1Var ? objD : mm7Var;
            case 6:
                Object objX0 = ((l67) pq5Var).X0(new ge((bq1) obj, rp1Var2, 4), rp1Var);
                return objX0 == hr1Var ? objX0 : mm7Var;
            case 7:
                Object objB2 = w0a.b(pq5Var, new p20((e37) obj, rp1Var2, 5), rp1Var);
                return objB2 == hr1Var ? objB2 : mm7Var;
            case 8:
                Object objB3 = w0a.b(pq5Var, new ge(new p(1, (u97) obj, u97.class, "tryShowContextMenu", "tryShowContextMenu-k-4lQ0M(J)V", 0, 0, 9), rp1Var2, i2), rp1Var);
                if (objB3 != hr1Var) {
                    objB3 = mm7Var;
                }
                return objB3 == hr1Var ? objB3 : mm7Var;
            case 9:
                rb7 rb7Var = (rb7) obj;
                x8a x8aVar = rb7Var.z;
                pb7 pb7Var = rb7Var.y;
                l67 l67Var = (l67) pq5Var;
                l67Var.getClass();
                Object objB4 = w0a.b(pq5Var, new p20(new cf(x99.h(l67Var).u0), x8aVar, pb7Var, null, 4), rp1Var);
                if (objB4 != hr1Var) {
                    objB4 = mm7Var;
                }
                return objB4 == hr1Var ? objB4 : mm7Var;
            case 10:
                Object objD2 = l69.d(new wc3(pq5Var, (ka7) obj, rp1Var2, i3), rp1Var);
                if (objD2 != hr1Var) {
                    objD2 = mm7Var;
                }
                return objD2 == hr1Var ? objD2 : mm7Var;
            default:
                bv6 bv6Var = (bv6) obj;
                Object objD3 = i87.d(pq5Var, null, new ww7(bv6Var, null), new iu6(bv6Var, 6), rp1Var, 3);
                return objD3 == hr1Var ? objD3 : mm7Var;
        }
    }
}
