package defpackage;

import android.content.Context;
import android.widget.Toast;
import com.pryshedko.mtisland.R;
import java.util.Iterator;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class wi6 implements u13 {
    public final /* synthetic */ boolean[] U;
    public final /* synthetic */ ug5 V;
    public final /* synthetic */ int W;
    public final /* synthetic */ Context X;
    public final /* synthetic */ oy4 Y;
    public final /* synthetic */ oy4 Z;
    public final /* synthetic */ oy4 a0;

    public wi6(boolean[] zArr, ug5 ug5Var, int i, Context context, oy4 oy4Var, oy4 oy4Var2, oy4 oy4Var3) {
        this.U = zArr;
        this.V = ug5Var;
        this.W = i;
        this.X = context;
        this.Y = oy4Var;
        this.Z = oy4Var2;
        this.a0 = oy4Var3;
    }

    /* JADX WARN: Code duplicated, block: B:8:0x0014  */
    public final Object a(boolean z, rp1 rp1Var) {
        vi6 vi6Var;
        int i;
        if (rp1Var instanceof vi6) {
            vi6Var = (vi6) rp1Var;
            int i2 = vi6Var.a0;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                vi6Var.a0 = i2 - Integer.MIN_VALUE;
            } else {
                vi6Var = new vi6(this, rp1Var);
            }
        } else {
            vi6Var = new vi6(this, rp1Var);
        }
        vi6 vi6Var2 = vi6Var;
        Object obj = vi6Var2.Y;
        int i3 = vi6Var2.a0;
        Object obj2 = null;
        mm7 mm7Var = mm7.a;
        if (i3 == 0) {
            fy9.e(obj);
            if (!this.U[0]) {
                int iK = this.V.k();
                ql1 ql1Var = dj6.a;
                oy4 oy4Var = this.Y;
                if (((Boolean) ((z83) oy4Var.getValue()).n(new Integer(iK))).booleanValue()) {
                    Iterator it = xu9.i(0, this.W).iterator();
                    while (((nx3) it).X) {
                        Object next = ((m91) it).next();
                        if (!((Boolean) ((z83) oy4Var.getValue()).n(new Integer(((Number) next).intValue()))).booleanValue()) {
                            obj2 = next;
                        }
                    }
                    Integer num = (Integer) obj2;
                    if (num != null) {
                        int iIntValue = num.intValue();
                        Toast.makeText(this.X, R.string.select_pro_item_toast, 0).show();
                        vi6Var2.X = iIntValue;
                        vi6Var2.a0 = 1;
                        Object objF = dj6.f(this.W, this.U, this.V, iIntValue, true, vi6Var2);
                        hr1 hr1Var = hr1.U;
                        if (objF == hr1Var) {
                            return hr1Var;
                        }
                        i = iIntValue;
                    }
                }
            }
            return mm7Var;
        }
        if (i3 != 1) {
            ev2.r("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        i = vi6Var2.X;
        fy9.e(obj);
        ql1 ql1Var2 = dj6.a;
        if (((Number) this.Z.getValue()).intValue() != i) {
            ((z83) this.a0.getValue()).n(new Integer(i));
        }
        return mm7Var;
    }

    @Override // defpackage.u13
    public final /* bridge */ /* synthetic */ Object b(Object obj, rp1 rp1Var) {
        return a(((Boolean) obj).booleanValue(), rp1Var);
    }
}
