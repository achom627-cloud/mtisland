package defpackage;

import java.util.Iterator;
import java.util.List;
import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
@r15("composable")
public final class ek1 extends s15 {
    public final ji5 c = a5a.k(Boolean.FALSE);

    @Override // defpackage.s15
    public final j05 a() {
        return new dk1(this, oj1.a);
    }

    @Override // defpackage.s15
    public final void d(List list, y05 y05Var) {
        Iterator it = list.iterator();
        while (it.hasNext()) {
            b().g((uz4) it.next());
        }
        this.c.setValue(Boolean.FALSE);
    }

    @Override // defpackage.s15
    public final void f(uz4 uz4Var, boolean z) {
        b().e(uz4Var, z);
        this.c.setValue(Boolean.TRUE);
    }

    public final void h(uz4 uz4Var) {
        yz4 yz4VarB = b();
        uz4Var.getClass();
        tz6 tz6Var = yz4VarB.c;
        tz6Var.l(null, wm6.f((Set) tz6Var.getValue(), uz4Var));
        b05 b05Var = yz4VarB.h.b;
        b05Var.getClass();
        if (b05Var.f.contains(uz4Var)) {
            uz4Var.d(sb4.X);
        } else {
            ev2.r("Cannot transition entry that is not in the back stack");
        }
    }
}
