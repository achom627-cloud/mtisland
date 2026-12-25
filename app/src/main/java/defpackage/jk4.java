package defpackage;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class jk4 extends e67 implements p93 {
    public /* synthetic */ p94 Y;
    public /* synthetic */ p94 Z;
    public final /* synthetic */ dt7 a0;
    public final /* synthetic */ oy4 b0;
    public final /* synthetic */ oy4 c0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public jk4(dt7 dt7Var, oy4 oy4Var, oy4 oy4Var2, rp1 rp1Var) {
        super(4, rp1Var);
        this.a0 = dt7Var;
        this.b0 = oy4Var;
        this.c0 = oy4Var2;
    }

    @Override // defpackage.p93
    public final Object s(Object obj, Object obj2, Object obj3, Object obj4) {
        oy4 oy4Var = this.b0;
        oy4 oy4Var2 = this.c0;
        jk4 jk4Var = new jk4(this.a0, oy4Var, oy4Var2, (rp1) obj4);
        jk4Var.Y = (p94) obj2;
        jk4Var.Z = (p94) obj3;
        mm7 mm7Var = mm7.a;
        jk4Var.x(mm7Var);
        return mm7Var;
    }

    @Override // defpackage.u00
    public final Object x(Object obj) {
        int i;
        p94 p94Var = this.Y;
        p94 p94Var2 = this.Z;
        fy9.e(obj);
        s86 s86Var = lk4.a;
        oy4 oy4Var = this.b0;
        List list = (List) oy4Var.getValue();
        if (list == null && (list = (List) this.c0.getValue()) == null) {
            list = kr2.U;
        }
        Iterator it = list.iterator();
        int i2 = 0;
        int i3 = 0;
        while (true) {
            i = -1;
            if (!it.hasNext()) {
                i3 = -1;
                break;
            }
            if (((nk4) it.next()).U.equals(p94Var.k)) {
                break;
            }
            i3++;
        }
        Iterator it2 = list.iterator();
        while (it2.hasNext()) {
            if (((nk4) it2.next()).U.equals(p94Var2.k)) {
                i = i2;
                break;
            }
            i2++;
        }
        if (i3 >= 0 && i >= 0 && i3 != i) {
            ArrayList arrayList = new ArrayList(list);
            arrayList.add(i, arrayList.remove(i3));
            oy4Var.setValue(arrayList);
            this.a0.d();
        }
        return mm7.a;
    }
}
