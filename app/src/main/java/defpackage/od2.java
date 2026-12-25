package defpackage;

import java.util.Iterator;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
@r15("dialog")
public final class od2 extends s15 {
    @Override // defpackage.s15
    public final j05 a() {
        return new nd2(this, new qd2(7, false), rj1.a);
    }

    @Override // defpackage.s15
    public final void d(List list, y05 y05Var) {
        Iterator it = list.iterator();
        while (it.hasNext()) {
            b().f((uz4) it.next());
        }
    }

    @Override // defpackage.s15
    public final void f(uz4 uz4Var, boolean z) {
        b().e(uz4Var, z);
        int iJ = df1.J((Iterable) b().f.U.getValue(), uz4Var);
        int i = 0;
        for (Object obj : (Iterable) b().f.U.getValue()) {
            int i2 = i + 1;
            if (i < 0) {
                qz8.q();
                throw null;
            }
            uz4 uz4Var2 = (uz4) obj;
            if (i > iJ) {
                b().c(uz4Var2);
            }
            i = i2;
        }
    }
}
