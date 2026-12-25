package defpackage;

import android.content.Context;
import java.nio.charset.Charset;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class yq0 implements t13 {
    public final /* synthetic */ int U;
    public final /* synthetic */ t13 V;
    public final /* synthetic */ Object W;
    public final /* synthetic */ Object X;
    public final /* synthetic */ Object Y;

    public /* synthetic */ yq0(t13 t13Var, Object obj, Object obj2, Object obj3, int i) {
        this.U = i;
        this.V = t13Var;
        this.W = obj;
        this.X = obj2;
        this.Y = obj3;
    }

    /* JADX WARN: Code duplicated, block: B:13:0x003f  */
    @Override // defpackage.t13
    public final Object a(u13 u13Var, rp1 rp1Var) {
        vq0 vq0Var;
        int i = this.U;
        mm7 mm7Var = mm7.a;
        hr1 hr1Var = hr1.U;
        Object obj = this.Y;
        Object obj2 = this.X;
        Object obj3 = this.W;
        t13 t13Var = this.V;
        switch (i) {
            case 0:
                if (rp1Var instanceof vq0) {
                    vq0Var = (vq0) rp1Var;
                    int i2 = vq0Var.Y;
                    if ((i2 & Integer.MIN_VALUE) != 0) {
                        vq0Var.Y = i2 - Integer.MIN_VALUE;
                    } else {
                        vq0Var = new vq0(this, rp1Var);
                    }
                } else {
                    vq0Var = new vq0(this, rp1Var);
                }
                Object obj4 = vq0Var.X;
                int i3 = vq0Var.Y;
                if (i3 == 0) {
                    fy9.e(obj4);
                    xq0 xq0Var = new xq0(u13Var, (Context) obj3, (oy4) obj2, (oy4) obj, 0);
                    vq0Var.Y = 1;
                    return t13Var.a(xq0Var, vq0Var) == hr1Var ? hr1Var : mm7Var;
                }
                if (i3 == 1) {
                    fy9.e(obj4);
                    return mm7Var;
                }
                ev2.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            default:
                Object objA = ((tw0) t13Var).a(new xq0(u13Var, (Charset) obj3, (pj7) obj2, (ob0) obj, 2), rp1Var);
                return objA == hr1Var ? objA : mm7Var;
        }
    }
}
