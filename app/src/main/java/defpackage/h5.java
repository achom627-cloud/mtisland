package defpackage;

import android.content.Context;
import com.pryshedko.mtisland.widget.WidgetPickerActivity;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class h5 implements x83 {
    public final /* synthetic */ int U;
    public final /* synthetic */ Object V;
    public final /* synthetic */ Object W;
    public final /* synthetic */ Object X;

    public /* synthetic */ h5(int i, Object obj, Object obj2, Object obj3) {
        this.U = i;
        this.W = obj;
        this.X = obj2;
        this.V = obj3;
    }

    @Override // defpackage.x83
    public final Object c() {
        String strE;
        int i = this.U;
        mm7 mm7Var = mm7.a;
        Object obj = this.V;
        Object obj2 = this.X;
        Object obj3 = this.W;
        switch (i) {
            case 0:
                r5 r5Var = (r5) obj3;
                oq3 oq3Var = (oq3) obj2;
                g5 g5Var = new g5(0, (q05) obj);
                if (!r5Var.k) {
                    r5Var.k = true;
                    t04 t04Var = r5Var.e;
                    rp1 rp1Var = null;
                    if (t04Var != null) {
                        t04Var.m(null);
                    }
                    r5Var.e = xq7.I(r5Var, new q5(r5Var, oq3Var, g5Var, rp1Var, 0));
                }
                break;
            case 1:
                j21 j21Var = ((qc3) obj2).h;
                k21 k21Var = ((y31) obj3).a;
                int iOrdinal = k21Var.c.ordinal();
                if (iOrdinal == 0) {
                    strE = lc6.b.e(k21Var.a, j21Var);
                } else if (iOrdinal == 1) {
                    strE = mc6.b.e(k21Var.a, j21Var);
                } else if (iOrdinal != 2) {
                    strE = iOrdinal != 6 ? lc6.b.e(k21Var.a, j21.X) : dc6.b.e(k21Var.a, j21Var);
                } else {
                    List list = jc6.b;
                    strE = j33.n(k21Var.a, "add_player/");
                }
                xq7.T((q05) obj, strE, false);
                break;
            case 2:
                tm4 tm4Var = (tm4) obj3;
                if (tm4Var != null) {
                    String str = tm4Var.a;
                    ((dt7) obj2).e();
                    tz6 tz6Var = ((dr3) obj).d;
                    tz6Var.getClass();
                    tz6Var.l(null, str);
                }
                break;
            case 3:
                td7 td7Var = ((sd7) obj3).c;
                String str2 = td7Var.W;
                if (str2 == null) {
                    List list2 = vd7.a;
                    ((oy4) obj).setValue(td7Var);
                } else {
                    xq7.M((Context) obj2, str2);
                }
                break;
            default:
                ((dt7) obj3).e();
                int i2 = WidgetPickerActivity.A0;
                rx7 rx7VarX = ((WidgetPickerActivity) obj2).x();
                xq7.I(rx7VarX, new qx7(rx7VarX, ((sx7) ((ch5) obj).U).a, null, 0));
                break;
        }
        return mm7Var;
    }
}
