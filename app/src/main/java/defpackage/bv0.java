package defpackage;

import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class bv0 extends e67 implements o93 {
    public final /* synthetic */ int Y;
    public int Z;
    public /* synthetic */ u13 a0;
    public /* synthetic */ Object[] b0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ bv0(int i, int i2, rp1 rp1Var) {
        super(i, rp1Var);
        this.Y = i2;
    }

    @Override // defpackage.o93
    public final Object h(Object obj, Object obj2, Object obj3) {
        int i = this.Y;
        mm7 mm7Var = mm7.a;
        int i2 = 3;
        u13 u13Var = (u13) obj;
        Object[] objArr = (Object[]) obj2;
        rp1 rp1Var = (rp1) obj3;
        switch (i) {
            case 0:
                bv0 bv0Var = new bv0(i2, 0, rp1Var);
                bv0Var.a0 = u13Var;
                bv0Var.b0 = objArr;
                return bv0Var.x(mm7Var);
            case 1:
                bv0 bv0Var2 = new bv0(i2, 1, rp1Var);
                bv0Var2.a0 = u13Var;
                bv0Var2.b0 = objArr;
                return bv0Var2.x(mm7Var);
            default:
                bv0 bv0Var3 = new bv0(i2, 2, rp1Var);
                bv0Var3.a0 = u13Var;
                bv0Var3.b0 = objArr;
                return bv0Var3.x(mm7Var);
        }
    }

    @Override // defpackage.u00
    public final Object x(Object obj) {
        int i = this.Y;
        mm7 mm7Var = mm7.a;
        hr1 hr1Var = hr1.U;
        int i2 = 0;
        switch (i) {
            case 0:
                u13 u13Var = this.a0;
                Object[] objArr = this.b0;
                int i3 = this.Z;
                if (i3 != 0) {
                    if (i3 == 1) {
                        fy9.e(obj);
                        return mm7Var;
                    }
                    ev2.r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                fy9.e(obj);
                ArrayList arrayList = new ArrayList();
                for (ch5 ch5Var : (ch5[]) objArr) {
                    if (((Boolean) ch5Var.V).booleanValue()) {
                        arrayList.add(ch5Var);
                    }
                }
                ArrayList arrayList2 = new ArrayList(ye1.r(arrayList, 10));
                int size = arrayList.size();
                while (i2 < size) {
                    Object obj2 = arrayList.get(i2);
                    i2++;
                    arrayList2.add(new Long(((Number) ((ch5) obj2).U).longValue()));
                }
                this.a0 = null;
                this.b0 = null;
                this.Z = 1;
                return u13Var.b(arrayList2, this) == hr1Var ? hr1Var : mm7Var;
            case 1:
                u13 u13Var2 = this.a0;
                Object[] objArr2 = this.b0;
                int i4 = this.Z;
                if (i4 != 0) {
                    if (i4 == 1) {
                        fy9.e(obj);
                        return mm7Var;
                    }
                    ev2.r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                fy9.e(obj);
                List[] listArr = (List[]) objArr2;
                List list = listArr[0];
                list.getClass();
                List list2 = listArr[1];
                list2.getClass();
                List list3 = listArr[2];
                list3.getClass();
                List list4 = listArr[3];
                list4.getClass();
                List list5 = listArr[4];
                list5.getClass();
                List list6 = listArr[5];
                list6.getClass();
                List list7 = listArr[6];
                list7.getClass();
                List list8 = listArr[7];
                list8.getClass();
                pg1 pg1Var = new pg1(list, list2, list3, list4, list5, list6, list7, list8);
                this.a0 = null;
                this.b0 = null;
                this.Z = 1;
                return u13Var2.b(pg1Var, this) == hr1Var ? hr1Var : mm7Var;
            default:
                u13 u13Var3 = this.a0;
                Object[] objArr3 = this.b0;
                int i5 = this.Z;
                if (i5 != 0) {
                    if (i5 == 1) {
                        fy9.e(obj);
                        return mm7Var;
                    }
                    ev2.r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                fy9.e(obj);
                ArrayList arrayList3 = new ArrayList();
                for (ch5 ch5Var2 : (ch5[]) objArr3) {
                    xc3 xc3Var = (xc3) ch5Var2.V;
                    if (xc3Var.a && xc3Var.c == 23) {
                        arrayList3.add(ch5Var2);
                    }
                }
                ArrayList arrayList4 = new ArrayList(ye1.r(arrayList3, 10));
                int size2 = arrayList3.size();
                while (i2 < size2) {
                    Object obj3 = arrayList3.get(i2);
                    i2++;
                    ch5 ch5Var3 = (ch5) obj3;
                    arrayList4.add(new ch5((j21) ch5Var3.U, ((xc3) ch5Var3.V).v));
                }
                this.a0 = null;
                this.b0 = null;
                this.Z = 1;
                return u13Var3.b(arrayList4, this) == hr1Var ? hr1Var : mm7Var;
        }
    }
}
