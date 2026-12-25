package defpackage;

import com.pryshedko.mtisland.R;
import com.pryshedko.mtisland.widget.WidgetPickerActivity;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class db7 implements n93 {
    public final /* synthetic */ int U;

    @Override // defpackage.n93
    public final Object k(Object obj, Object obj2) {
        int i = this.U;
        mm7 mm7Var = mm7.a;
        switch (i) {
            case 0:
                return Integer.valueOf(((nn4) obj).c0(((Integer) obj2).intValue()));
            case 1:
                kb7 kb7Var = (kb7) obj2;
                return qz8.l(Float.valueOf(kb7Var.a.i()), Boolean.valueOf(((vd5) kb7Var.f.getValue()) == vd5.U));
            case 2:
                ((Integer) obj2).getClass();
                aaa.d(hv9.j(1), (ra3) obj);
                return mm7Var;
            case 3:
                ((Integer) obj).getClass();
                sd7 sd7Var = (sd7) obj2;
                sd7Var.getClass();
                return sd7Var.a;
            case 4:
                vq1 vq1Var = (vq1) obj2;
                if (!(vq1Var instanceof zd7)) {
                    return obj;
                }
                Integer num = obj instanceof Integer ? (Integer) obj : null;
                int iIntValue = num != null ? num.intValue() : 1;
                return iIntValue == 0 ? vq1Var : Integer.valueOf(iIntValue + 1);
            case 5:
                zd7 zd7Var = (zd7) obj;
                vq1 vq1Var2 = (vq1) obj2;
                if (zd7Var != null) {
                    return zd7Var;
                }
                if (vq1Var2 instanceof zd7) {
                    return (zd7) vq1Var2;
                }
                return null;
            case 6:
                ee7 ee7Var = (ee7) obj;
                vq1 vq1Var3 = (vq1) obj2;
                if (vq1Var3 instanceof zd7) {
                    zd7 zd7Var2 = (zd7) vq1Var3;
                    xq1 xq1Var = ee7Var.a;
                    Object objB = zd7Var2.b();
                    Object[] objArr = ee7Var.b;
                    int i2 = ee7Var.d;
                    objArr[i2] = objB;
                    zd7[] zd7VarArr = ee7Var.c;
                    ee7Var.d = i2 + 1;
                    zd7VarArr[i2] = zd7Var2;
                }
                return ee7Var;
            case 7:
                m7a.c0.n(obj);
                return mm7Var;
            case 8:
                ra3 ra3Var = (ra3) obj;
                int iIntValue2 = ((Integer) obj2).intValue();
                int i3 = WidgetPickerActivity.A0;
                if (ra3Var.R(iIntValue2 & 1, (iIntValue2 & 3) != 2)) {
                    uq3.a(no8.e(R.drawable.ic_search, ra3Var, 6), null, j33.f(nt6.q(iu4.b, 3)), ((hn4) ra3Var.j(jn4.a)).a.s, ra3Var, 48, 0);
                } else {
                    ra3Var.U();
                }
                return mm7Var;
            default:
                ((Integer) obj).getClass();
                ch5 ch5Var = (ch5) obj2;
                int i4 = WidgetPickerActivity.A0;
                ch5Var.getClass();
                return ((sx7) ch5Var.U).a;
        }
    }

    public /* synthetic */ db7(int i, byte b) {
        this.U = i;
    }
}
