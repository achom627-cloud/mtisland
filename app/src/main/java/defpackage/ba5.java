package defpackage;

import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class ba5 implements x83 {
    public final /* synthetic */ int U;

    public /* synthetic */ ba5(int i) {
        this.U = i;
    }

    @Override // defpackage.x83
    public final Object c() {
        int i = 0;
        switch (this.U) {
            case 0:
                return new z95(new y95());
            case 1:
                return new pd0(new z95(new y95()));
            case 2:
                return a5a.k(Boolean.FALSE);
            case 3:
                return a5a.k(Boolean.FALSE);
            case 4:
                i07 i07Var = gf5.a;
                return null;
            case 5:
                return iu4.b;
            case 6:
                i07 i07Var2 = gf5.a;
                return mm7.a;
            case 7:
                return new if5();
            case 8:
                return k2a.d();
            case 9:
                ql1 ql1Var = hl5.a;
                return null;
            case 10:
                da2 da2Var = af2.a;
                return o92.W;
            case 11:
                i07 i07Var3 = mm5.a;
                return null;
            case 12:
                i07 i07Var4 = lp5.a;
                return Boolean.FALSE;
            case 13:
                int i2 = tr5.a;
                return Boolean.FALSE;
            case 14:
                return new ch2(22.0f);
            case 15:
                return new gi5(0);
            case 16:
                List listG0 = df1.g0((List) dm6.a.getValue(), new e53(29));
                ArrayList arrayList = new ArrayList();
                int size = listG0.size();
                while (i < size) {
                    ((ja5) listG0.get(i)).getClass();
                    arrayList.add(new ch5(new c35(new ba5(1)), m26.a(ko7.class)));
                    i++;
                }
                return arrayList;
            case 17:
                List listG1 = df1.g0((List) dm6.b.getValue(), new x06(i));
                ArrayList arrayList2 = new ArrayList();
                if (listG1.size() <= 0) {
                    return arrayList2;
                }
                listG1.get(0).getClass();
                e83.s();
                return null;
            case 18:
                return lj9.a;
            case 19:
                return new ia6(new LinkedHashMap());
            case 20:
                i07 i07Var5 = ma6.a;
                return null;
            case 21:
                return a5a.k(Boolean.FALSE);
            case 22:
                float f = pd6.a;
                return null;
            case 23:
                return new ze6(0);
            case 24:
                return a5a.k(Boolean.FALSE);
            case 25:
                return a5a.k(uj6.V);
            case 26:
                ql1 ql1Var2 = dj6.a;
                return null;
            case a85.ANIM_SPEED_LEFT_FIELD_NUMBER /* 27 */:
                ql1 ql1Var3 = dj6.a;
                return Boolean.FALSE;
            case a85.ANIM_SPEED_RIGHT_FIELD_NUMBER /* 28 */:
                return a5a.k(Boolean.FALSE);
            default:
                ql1 ql1Var4 = lk6.a;
                return null;
        }
    }
}
