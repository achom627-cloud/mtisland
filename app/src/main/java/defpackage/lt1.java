package defpackage;

import java.util.ArrayList;
import java.util.Collection;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class lt1 implements z83 {
    public final /* synthetic */ int U;
    public final /* synthetic */ int V;
    public final /* synthetic */ Object W;

    public /* synthetic */ lt1(int i, Object obj, int i2) {
        this.U = i2;
        this.V = i;
        this.W = obj;
    }

    @Override // defpackage.z83
    public final Object n(Object obj) {
        int i = this.U;
        rp1 rp1Var = null;
        int i2 = 0;
        mm7 mm7Var = mm7.a;
        int i3 = this.V;
        Object obj2 = this.W;
        switch (i) {
            case 0:
                mk mkVar = (mk) obj;
                mkVar.getClass();
                return (mkVar.c() == null || obj2 == null) ? mkVar.a(new bp1(ys2.b, zw2.b), null) : mkVar.a(new bp1(ts2.e(u2a.f(i3, 0, null, 6), 2), ts2.g(u2a.f(i3, 0, null, 6), 2)), null);
            case 1:
                boolean zF1 = ((b53) obj).f1(i3);
                ((j26) obj2).U = Boolean.valueOf(zF1);
                return Boolean.valueOf(zF1);
            case 2:
                c64 c64Var = (c64) obj;
                c64Var.getClass();
                ((uk3) obj2).d.put(Integer.valueOf(i3), c64Var);
                return mm7Var;
            case 3:
                q6 q6Var = (q6) obj2;
                x25 x25Var = ((Boolean) obj).booleanValue() ? x25.U : x25.V;
                q6Var.getClass();
                xq7.I(q6Var, new p5(q6Var, x25Var, rp1Var, 4));
                int iE = m58.e(i3, x25Var);
                if (iE != i3) {
                    xq7.I(q6Var, new r3(q6Var, iE, rp1Var, 1));
                }
                return mm7Var;
            case 4:
                c64 c64Var2 = (c64) obj;
                c64Var2.getClass();
                ((tw6) obj2).set(i3, g8a.a(c64Var2));
                return mm7Var;
            case 5:
                zk6 zk6Var = (zk6) obj;
                zk6Var.getClass();
                xk6.e(zk6Var, i3 + " " + ((String) obj2));
                xk6.k(zk6Var, 0);
                return mm7Var;
            case 6:
                return Boolean.valueOf(((List) obj).addAll(i3, (Collection) obj2));
            default:
                ArrayList arrayList = (ArrayList) obj2;
                sl5 sl5Var = (sl5) obj;
                sl5Var.getClass();
                int size = arrayList.size();
                while (i2 < size) {
                    Object obj3 = arrayList.get(i2);
                    i2++;
                    tl5 tl5Var = (tl5) obj3;
                    sl5Var.i(tl5Var, (-tl5Var.U) / 2, (i3 - tl5Var.V) / 2, 0.0f);
                }
                return mm7Var;
        }
    }

    public /* synthetic */ lt1(Object obj, int i, int i2) {
        this.U = i2;
        this.W = obj;
        this.V = i;
    }
}
