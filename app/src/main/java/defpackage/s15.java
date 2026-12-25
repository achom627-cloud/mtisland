package defpackage;

import java.util.List;
import java.util.ListIterator;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public abstract class s15 {
    public yz4 a;
    public boolean b;

    public abstract j05 a();

    public final yz4 b() {
        yz4 yz4Var = this.a;
        if (yz4Var != null) {
            return yz4Var;
        }
        ev2.r("You cannot access the Navigator's state until the Navigator is attached");
        return null;
    }

    public void d(List list, y05 y05Var) {
        zz2 zz2Var = new zz2(new a03(new y77(new cf1(0, list), new h84(14, this, y05Var), 1), false, new ri6(6)));
        while (zz2Var.hasNext()) {
            b().f((uz4) zz2Var.next());
        }
    }

    public void e(yz4 yz4Var) {
        this.a = yz4Var;
        this.b = true;
    }

    public void f(uz4 uz4Var, boolean z) {
        List list = (List) b().e.U.getValue();
        if (!list.contains(uz4Var)) {
            e83.m("popBackStack was called with ", uz4Var, " which does not exist in back stack ", list);
            return;
        }
        ListIterator listIterator = list.listIterator(list.size());
        uz4 uz4Var2 = null;
        while (g()) {
            uz4Var2 = (uz4) listIterator.previous();
            if (oz3.d(uz4Var2, uz4Var)) {
                break;
            }
        }
        if (uz4Var2 != null) {
            b().d(uz4Var2, z);
        }
    }

    public boolean g() {
        return true;
    }

    public j05 c(j05 j05Var) {
        return j05Var;
    }
}
