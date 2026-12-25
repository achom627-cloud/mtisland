package defpackage;

import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class qx7 extends e67 implements n93 {
    public final /* synthetic */ int Y;
    public final /* synthetic */ rx7 Z;
    public final /* synthetic */ String a0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ qx7(rx7 rx7Var, String str, rp1 rp1Var, int i) {
        super(2, rp1Var);
        this.Y = i;
        this.Z = rx7Var;
        this.a0 = str;
    }

    @Override // defpackage.n93
    public final Object k(Object obj, Object obj2) {
        int i = this.Y;
        mm7 mm7Var = mm7.a;
        gr1 gr1Var = (gr1) obj;
        rp1 rp1Var = (rp1) obj2;
        switch (i) {
            case 0:
                ((qx7) v(rp1Var, gr1Var)).x(mm7Var);
                break;
            default:
                ((qx7) v(rp1Var, gr1Var)).x(mm7Var);
                break;
        }
        return mm7Var;
    }

    @Override // defpackage.u00
    public final rp1 v(rp1 rp1Var, Object obj) {
        int i = this.Y;
        String str = this.a0;
        rx7 rx7Var = this.Z;
        switch (i) {
            case 0:
                return new qx7(rx7Var, str, rp1Var, 0);
            default:
                return new qx7(rx7Var, str, rp1Var, 1);
        }
    }

    @Override // defpackage.u00
    public final Object x(Object obj) {
        Object value;
        ArrayList arrayList;
        int i = this.Y;
        mm7 mm7Var = mm7.a;
        String str = this.a0;
        rx7 rx7Var = this.Z;
        switch (i) {
            case 0:
                fy9.e(obj);
                tz6 tz6Var = rx7Var.m;
                do {
                    value = tz6Var.getValue();
                    List<ch5> list = (List) value;
                    arrayList = new ArrayList(ye1.r(list, 10));
                    for (ch5 ch5Var : list) {
                        sx7 sx7Var = (sx7) ch5Var.U;
                        Boolean bool = (Boolean) ch5Var.V;
                        arrayList.add(sx7Var.a.equals(str) ? new ch5(sx7Var, Boolean.valueOf(!bool.booleanValue())) : new ch5(sx7Var, bool));
                    }
                } while (!tz6Var.j(value, arrayList));
                break;
            default:
                fy9.e(obj);
                tz6 tz6Var2 = rx7Var.j;
                eb1 eb1VarA = eb1.a((eb1) tz6Var2.getValue(), false, str, 3);
                tz6Var2.getClass();
                tz6Var2.l(null, eb1VarA);
                break;
        }
        return mm7Var;
    }
}
