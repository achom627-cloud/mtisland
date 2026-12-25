package defpackage;

import java.util.LinkedHashMap;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class kc implements z83 {
    public final /* synthetic */ int U;
    public final /* synthetic */ int V;

    public /* synthetic */ kc(v94 v94Var, int i) {
        this.U = 10;
        this.V = i;
    }

    @Override // defpackage.z83
    public final Object n(Object obj) {
        int i = this.U;
        mm7 mm7Var = mm7.a;
        int i2 = 0;
        int i3 = this.V;
        switch (i) {
            case 0:
                return Boolean.valueOf(((b53) obj).f1(i3));
            case 1:
                return Boolean.valueOf(((b53) obj).f1(i3));
            case 2:
                ((Integer) obj).intValue();
                throw new IndexOutOfBoundsException("Collection doesn't contain element at index " + i3 + '.');
            case 3:
                mk mkVar = (mk) obj;
                mkVar.getClass();
                return mkVar.a(new bp1(ts2.e(u2a.f(i3, 0, null, 6), 2), ts2.g(u2a.f(i3, 0, null, 6), 2)), ln4.d(2));
            case 4:
                mk mkVar2 = (mk) obj;
                mkVar2.getClass();
                return mkVar2.a(new bp1(ts2.m(u2a.f(i3, 0, null, 6), new ta1(21)).a(ts2.e(u2a.f(i3, 0, null, 6), 2)), new zw2(new ei7((by2) null, new tt6(u2a.f(i3, 0, null, 6), new ss2(3, new g1(24))), (o81) null, (lb6) null, (LinkedHashMap) null, 125)).a(ts2.g(u2a.f(i3, 0, null, 6), 2))), ln4.d(2));
            case 5:
                return Boolean.valueOf(((b53) obj).f1(i3));
            case 6:
                return Boolean.valueOf(((b53) obj).f1(i3));
            case 7:
                return Boolean.valueOf(((b53) obj).X0(i3));
            case 8:
                j94 j94Var = (j94) obj;
                j94Var.getClass();
                j94.g(j94Var, null, new ij1(753089589, true, new mh3(i3, i2)), 3);
                return mm7Var;
            case 9:
                List list = (List) obj;
                list.getClass();
                return "cat_" + i3 + "_" + df1.O(list, null, null, null, new an3(12), 31);
            case 10:
                u84 u84Var = (u84) obj;
                dw6 dw6VarD = x4a.d();
                x4a.g(dw6VarD, x4a.e(dw6VarD), dw6VarD != null ? dw6VarD.e() : null);
                int i4 = u84Var.a;
                int i5 = i4 != -1 ? i4 : 2;
                while (i2 < i5) {
                    u84Var.a(i3 + i2);
                    i2++;
                }
                return mm7Var;
            default:
                gy6 gy6Var = (gy6) obj;
                gy6Var.getClass();
                return Boolean.valueOf(gy6Var.b == i3);
        }
    }

    public /* synthetic */ kc(int i, int i2) {
        this.U = i2;
        this.V = i;
    }
}
