package defpackage;

import androidx.compose.ui.input.pointer.PointerInputEventHandler;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class aa0 implements PointerInputEventHandler {
    public final /* synthetic */ int a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;

    public /* synthetic */ aa0(int i, oy4 oy4Var, Object obj) {
        this.a = i;
        this.c = oy4Var;
        this.b = obj;
    }

    @Override // androidx.compose.ui.input.pointer.PointerInputEventHandler
    public final Object invoke(pq5 pq5Var, rp1 rp1Var) {
        int i = this.a;
        mm7 mm7Var = mm7.a;
        hr1 hr1Var = hr1.U;
        int i2 = 6;
        rp1 rp1Var2 = null;
        Object obj = this.c;
        Object obj2 = this.b;
        switch (i) {
            case 0:
                return w0a.b(pq5Var, new z90((da0) obj2, (oy4) obj, null), rp1Var);
            case 1:
                Object objD = l69.d(new q5(pq5Var, (ka7) obj2, (rb7) obj, (rp1) null, 3), rp1Var);
                return objD == hr1Var ? objD : mm7Var;
            case 2:
                return i87.d(pq5Var, null, null, new ni(26, pq5Var, (oy4) obj, (List) obj2), rp1Var, 7);
            case 3:
                oy4 oy4Var = (oy4) obj;
                return hi2.g(pq5Var, new tf1(pq5Var, oy4Var, 1), new nh4(oy4Var, (oy4) obj2, 1), new l84(oy4Var, 9), new ow4(i2, pq5Var, oy4Var), rp1Var);
            case 4:
                Object objD2 = l69.d(new zx5(pq5Var, (nx4) obj2, (bv6) obj, (rp1) null, 12), rp1Var);
                return objD2 == hr1Var ? objD2 : mm7Var;
            default:
                return w0a.b(pq5Var, new vt1((dt7) obj2, (en7) obj, rp1Var2, i2), rp1Var);
        }
    }

    public /* synthetic */ aa0(int i, Object obj, Object obj2) {
        this.a = i;
        this.b = obj;
        this.c = obj2;
    }
}
