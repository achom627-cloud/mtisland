package defpackage;

import java.util.List;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class lu0 extends e67 implements o93 {
    public final /* synthetic */ int Y;
    public /* synthetic */ List Z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ lu0(int i, int i2, rp1 rp1Var) {
        super(i, rp1Var);
        this.Y = i2;
    }

    @Override // defpackage.o93
    public final Object h(Object obj, Object obj2, Object obj3) {
        int i = this.Y;
        mm7 mm7Var = mm7.a;
        int i2 = 3;
        switch (i) {
            case 0:
                List list = (List) obj;
                new lu0(i2, 0, (rp1) obj3).Z = list;
                fy9.e(mm7Var);
                return list;
            case 1:
                ((Boolean) obj).getClass();
                List list2 = (List) obj2;
                new lu0(i2, 1, (rp1) obj3).Z = list2;
                fy9.e(mm7Var);
                return list2;
            case 2:
                List list3 = (List) obj2;
                new lu0(i2, 2, (rp1) obj3).Z = list3;
                fy9.e(mm7Var);
                return list3;
            default:
                List list4 = (List) obj2;
                new lu0(i2, i2, (rp1) obj3).Z = list4;
                fy9.e(mm7Var);
                return list4;
        }
    }

    @Override // defpackage.u00
    public final Object x(Object obj) {
        int i = this.Y;
        List list = this.Z;
        switch (i) {
            case 0:
                fy9.e(obj);
                break;
            case 1:
                fy9.e(obj);
                break;
            case 2:
                fy9.e(obj);
                break;
            default:
                fy9.e(obj);
                break;
        }
        return list;
    }
}
